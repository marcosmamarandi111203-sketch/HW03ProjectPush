const mongoose = require("mongoose");

const MONGODB_URI =
  process.env.MONGODB_URI ||
  "mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop";

function connectDatabase() {
  mongoose.connect(MONGODB_URI);

  const db = mongoose.connection;

  db.on("error", (error) => console.error("Error de conexión:", error.message));
  db.once("open", () => console.log("System connected to MongoDb Database"));
}

module.exports = connectDatabase;
