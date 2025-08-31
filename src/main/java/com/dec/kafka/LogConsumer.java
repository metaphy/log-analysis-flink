package com.dec.kafka;

import org.apache.flink.api.common.eventtime.WatermarkStrategy;
import org.apache.flink.api.common.functions.FilterFunction;
import org.apache.flink.api.common.functions.MapFunction;
import org.apache.flink.api.common.typeinfo.Types;
import org.apache.flink.api.java.tuple.Tuple2;
import org.apache.flink.connector.kafka.source.KafkaSource;
import org.apache.flink.connector.kafka.source.enumerator.initializer.OffsetsInitializer;
import org.apache.flink.connector.kafka.source.reader.deserializer.KafkaRecordDeserializationSchema;
import org.apache.flink.streaming.api.datastream.DataStream;
import org.apache.flink.streaming.api.environment.StreamExecutionEnvironment;
import org.apache.flink.streaming.api.windowing.assigners.TumblingProcessingTimeWindows;
import org.apache.flink.streaming.api.windowing.time.Time;
import org.apache.kafka.common.serialization.StringDeserializer;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class LogConsumer {

    public static void main(String[] args) throws Exception {
        final StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();

        Properties props = new Properties();
        try (InputStream input = LogProducer.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Error: Unable to find application.properties");
                return;
            }
            props.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
            return;
        }

        String bootstrapServers = props.getProperty("kafka.bootstrap.servers");
        String topic = props.getProperty("kafka.topic");

        KafkaSource<String> source = KafkaSource.<String>builder()
                .setBootstrapServers(bootstrapServers)
                .setTopics(topic)
                .setGroupId("log-consumer-group")
                .setStartingOffsets(OffsetsInitializer.latest())
                .setDeserializer(KafkaRecordDeserializationSchema.valueOnly(StringDeserializer.class))
                .build();

        DataStream<String> kafkaStream = env.fromSource(source, WatermarkStrategy.noWatermarks(), "Kafka Source");

        DataStream<Tuple2<String, Integer>> errorCounts = kafkaStream
                .filter((FilterFunction<String>) log -> log.contains(" - ERROR - "))
                .map((MapFunction<String, Tuple2<String, Integer>>) value -> new Tuple2<>("ERROR", 1))
                .returns(Types.TUPLE(Types.STRING, Types.INT))
                .windowAll(TumblingProcessingTimeWindows.of(Time.minutes(1)))
                .sum(1);

        errorCounts.print();

        env.execute("Kafka Log Consumer Job");
    }
}
