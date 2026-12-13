from flask import Flask
from pymongo import MongoClient

app = Flask(__name__)

client = MongoClient("mongodb://mongodb:27017/")
db = client["ontap"]

@app.route("/")
def home():
    db.command("ping")

    return """
    <h1>Nguyen Dang Khanh Duy</h1>
    <h2>Project 2 - Python + Nginx + MongoDB</h2>
    <h3>Ket noi MongoDB thanh cong</h3>
    """

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)