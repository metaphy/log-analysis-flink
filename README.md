1. 首先使用方法，把下面镜像先拿到本地
docker_pull bitnami/zookeeper:latest
docker_pull bitnami/kafka:latest
 
2. 启动 Kafka
$ docker-compose up 

3. 工程构建为： log-analysis-flink-1.0.jar

4. 运行producer
$ java -cp target/log-analysis-flink-1.0.jar com.dec.kafka.LogProducer

5. 






mvn clean package
./bin/flink run -c com.dec.kafka.LogAnalysisJob target/flink-job.jar
