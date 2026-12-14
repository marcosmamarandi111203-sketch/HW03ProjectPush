import os
from pymongo import MongoClient

DEFAULT_URI = "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/"
DATABASE_NAME = "oop"

_client = None


def get_database():
    global _client
    if _client is None:
        _client = MongoClient(os.environ.get("MONGODB_URI", DEFAULT_URI), serverSelectionTimeoutMS=8000)
    return _client[DATABASE_NAME]


def get_collection(name):
    return get_database()[name]


def test_connection():
    try:
        get_database().command("ping")
        return True
    except Exception as e:
        print(f"[ERROR] No se pudo conectar a MongoDB: {e}")
        return False
