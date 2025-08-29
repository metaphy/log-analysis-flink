1. 制作 log-producer 镜像

$ cd log-producer
$ docker build -t log-producer:latest .


2. 启动 Kafka


$ docker-compose up --build

3. 





mvn clean package
./bin/flink run -c LogAnalysisJob target/flink-job.jar
