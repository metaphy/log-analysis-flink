* Log Analysis Flink Application *

![Architecture](./log-flink-architect.png)

1. 首先使用方法，把下面镜像先拿到本地
docker_pull bitnami/zookeeper:latest
docker_pull bitnami/kafka:latest
 
2. 启动 Kafka
$ docker-compose up 

3. 工程构建为： log-analysis-flink-1.0.jar

4. 运行 Producer
$ java -cp target/log-analysis-flink-1.0.jar com.dec.kafka.LogProducer

5. 运行 Consumer

$ java --add-opens=java.base/java.lang=ALL-UNNAMED \
    --add-opens=java.base/java.nio=ALL-UNNAMED \
    --add-opens=java.base/java.net=ALL-UNNAMED \
    --add-opens=java.base/java.util=ALL-UNNAMED \
    -jar target/log-analysis-flink-1.0.jar

6. Output sample 
Producer:

2025-08-31 17:52:23.740 - INFO - stephany - Item removed from cart
2025-08-31 17:52:26.828 - INFO - stephany - User logged in
2025-08-31 17:52:29.830 - INFO - andy - User place an order
2025-08-31 17:52:32.836 - WARN - stephany - User logged out
2025-08-31 17:52:35.842 - INFO - stephany - User logged in
2025-08-31 17:52:38.848 - ERROR - stephany - Payment action
2025-08-31 17:52:41.850 - INFO - stephany - Payment action
2025-08-31 17:52:44.856 - INFO - andy - User place an order
2025-08-31 17:52:47.863 - INFO - jimmy - Item added to cart
2025-08-31 17:52:50.866 - INFO - jimmy - Payment action
2025-08-31 17:52:53.870 - ERROR - andy - Item removed from cart
2025-08-31 17:52:56.875 - WARN - andy - User place an order
2025-08-31 17:52:59.881 - WARN - jimmy - Item removed from cart

Consumer:
10> (ERROR,2)
1> (ERROR,2)
2> (ERROR,3)
3> (ERROR,4)