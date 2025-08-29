import json, time, random
from kafka import KafkaProducer

producer = KafkaProducer(bootstrap_servers='kafka:9092')

levels = ['INFO', 'INFO', 'INFO', 'INFO', 'WARN', 'ERROR']
services = ['user-service', 'order-service', 'payment-service']

while True:
    log = {
        "timestamp": time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime()),
        "level": random.choice(levels),
        "service": random.choice(services),
        "message": "Simulated log message",
        "userId": f"u{random.randint(1000,9999)}"
    }
    producer.send('logs', json.dumps(log).encode('utf-8'))
    time.sleep(1)
