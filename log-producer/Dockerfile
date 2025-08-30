FROM crpi-40txdcvqvc39rbwu.cn-qingdao.personal.cr.aliyuncs.com/metaphy/arm64v8/python:3.9
#FROM arm64v8/python:3.9
WORKDIR /app
COPY producer.py .
COPY requirements.txt .
RUN pip install -r requirements.txt
CMD ["python", "producer.py"]

