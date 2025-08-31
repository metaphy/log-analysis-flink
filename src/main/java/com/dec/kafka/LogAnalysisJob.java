//package com.dec.kafka;
//
//public class LogAnalysisJob {
//    public static void main(String[] args) throws Exception {
//        StreamExecutionEnvironment env = StreamExecutionEnvironment.getExecutionEnvironment();
//
//        Properties props = new Properties();
//        props.setProperty("bootstrap.servers", "localhost:9092");
//        props.setProperty("group.id", "log-consumer");
//
//        FlinkKafkaConsumer<String> consumer = new FlinkKafkaConsumer<>("logs", new SimpleStringSchema(), props);
//        DataStream<String> stream = env.addSource(consumer);
//
//        DataStream<Tuple2<String, Integer>> result = stream
//            .map(json -> {
//                JSONObject obj = new JSONObject(json);
//                return obj.getString("service");
//            })
//            .returns(Types.STRING)
//            .map(service -> Tuple2.of(service, 1))
//            .returns(Types.TUPLE(Types.STRING, Types.INT))
//            .keyBy(value -> value.f0)
//            .window(TumblingProcessingTimeWindows.of(Time.seconds(10)))
//            .sum(1);
//
//        result.print();
//
//        env.execute("Log Analysis Job");
//    }
//}