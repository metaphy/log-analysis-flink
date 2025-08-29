FROM python:3.9
WORKDIR /app
COPY producer.py .
COPY requirements.txt .
RUN pip install -r requirements.txt
CMD ["python", "producer.py"]

