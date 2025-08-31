1. 首先使用方法，把下面镜像先拿到本地
bitnami/zookeeper:latest
bitnami/kafka:latest
python:3.9

2. 基于本地的python镜像制作 log-producer 

$ cd log-producer
$ docker build -t log-producer:latest .


2. 启动 Kafka


$ docker-compose up --build

3. 





mvn clean package
./bin/flink run -c com.dec.kafka.LogAnalysisJob target/flink-job.jar
