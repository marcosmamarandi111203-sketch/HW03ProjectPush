// =============================================================
//  CONEXIÓN A MONGODB (Node.js + Mongoose)
//  Basado en el taller ws28customerMongoDB (Clavón)
// =============================================================
const mongoose = require("mongoose");

// 1) LA URI: la "dirección" de tu base de datos en MongoDB Atlas.
//    Se lee de la variable de entorno MONGODB_URI. Si no existe,
//    se usa el texto de abajo: reemplaza USUARIO, CONTRASEÑA y el cluster.
//    (No subas tu contraseña real a GitHub: el repositorio es público.)
const MONGODB_URI =
  process.env.MONGODB_URI ||
  "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop";

function connectDatabase() {
  // 2) Conectarse. "/oop" al final de la URI es el nombre de la base.
  mongoose.connect(MONGODB_URI);

  const db = mongoose.connection;

  // 3) Avisar si funcionó o si falló.
  db.on("error", (error) => console.error("Error de conexión:", error.message));
  db.once("open", () => console.log("System connected to MongoDb Database"));
}

module.exports = connectDatabase;
