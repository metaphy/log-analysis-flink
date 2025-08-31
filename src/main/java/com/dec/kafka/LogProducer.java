package com.dec.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Random;

public class LogProducer {
    private Properties configProps() {
        Properties props = new Properties();
        try (InputStream input = LogProducer.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Error: Unable to find application.properties");
                return null;
            }
            props.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return props;
    }

    private String constructLog(Random random ) {
        String[] levels = {"INFO", "WARN", "ERROR"};   // 70, 25, 5
        String[] users = {"jimmy", "andy", "stephany"}; // 20, 30, 50


    }



    public void sendLogs(int logCount) {
        Properties props = configProps();

        Properties kafkaProps = new Properties();
        kafkaProps.put("bootstrap.servers", props.getProperty("kafka.bootstrap.servers"));
        kafkaProps.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        kafkaProps.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

        String topic = props.getProperty("kafka.topic");

        try (KafkaProducer<String, String> producer = new KafkaProducer<>(kafkaProps)) {
            Random random = new Random();
            String[] levels = {"INFO", "WARN", "ERROR", "DEBUG"};
            String[] messages = {
                "User logged in",
                "User logged out",
                "Payment successful",
                "Payment failed",
                "Item added to cart",
                "Item removed from cart",
                "Database connection timeout",
                "Invalid user input"
            };

            for (int i = 0; i < logCount; i++) {
                String level = levels[random.nextInt(levels.length)];
                String message = messages[random.nextInt(messages.length)];
                long timestamp = System.currentTimeMillis();

                // format timestamp
                String formattedTimestamp = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new java.util.Date(timestamp));
                String log = String.format("%s - %s - %s - %d", formattedTimestamp, level, message, i);

                ProducerRecord<String, String> record = new ProducerRecord<>(topic, log);
                producer.send(record);
                System.out.println("Sent log: " + log);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    public static void main(String[] args) {
        LogProducer producer = new LogProducer();
        producer.sendLogs(10000);
    }
}