import json
import time
import random
import sys
from kafka import KafkaProducer
from kafka.errors import KafkaError

def get_producer(): 
    try:
        producer = KafkaProducer(
            bootstrap_servers='kafka:9092',
            security_protocol="PLAINTEXT",
            api_version=(0, 10, 1),
            # Add retry settings
            retries=3,
            retry_backoff_ms=1000
        )
        return producer
    except KafkaError as e:
        print(f"Failed to create Kafka producer: {e}")
        sys.exit(1)

levels = ['INFO', 'INFO', 'INFO', 'INFO', 'WARN', 'ERROR']
services = ['user-service', 'order-service', 'payment-service']

while True:
    producer = get_producer()
    print('Get the producer!!')
    log = {
        "timestamp": time.strftime('%Y-%m-%dT%H:%M:%SZ', time.gmtime()),
        "level": random.choice(levels),
        "service": random.choice(services),
        "message": "Simulated log message",
        "userId": f"u{random.randint(1000,9999)}"
    }
    producer.send('logs', json.dumps(log).encode('utf-8'))
    print(f"Sent log: {log['level']} {log['userId']}")
    time.sleep(1)
