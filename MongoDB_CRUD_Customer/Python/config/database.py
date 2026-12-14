import os
from pymongo import MongoClient

MONGODB_URI = os.environ.get(
    "MONGODB_URI",
    "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop",
)

client = MongoClient(MONGODB_URI)

db = client["oop"]
