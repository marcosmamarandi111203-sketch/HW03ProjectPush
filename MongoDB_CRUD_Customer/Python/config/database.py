# =============================================================
#  CONEXIÓN A MONGODB (Python + PyMongo)
# =============================================================
import os
from pymongo import MongoClient

# 1) LA URI: la "dirección" de tu base de datos en MongoDB Atlas.
#    Se lee de la variable de entorno MONGODB_URI. Si no existe,
#    se usa el texto de abajo: reemplaza USUARIO, CONTRASEÑA y el cluster.
#    (No subas tu contraseña real a GitHub: el repositorio es público.)
MONGODB_URI = os.environ.get(
    "MONGODB_URI",
    "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop",
)

# 2) Conectarse al servidor
client = MongoClient(MONGODB_URI)

# 3) Elegir la base de datos
db = client["oop"]
