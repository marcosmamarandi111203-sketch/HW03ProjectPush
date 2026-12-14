// =============================================================
//  MODELO: así se pasa la clase Customer del diagrama UML a código.
//  Cada atributo del diagrama es un campo del esquema.
// =============================================================
const mongoose = require("mongoose");

const customerSchema = new mongoose.Schema(
  {
    id: { type: Number, required: true, unique: true },
    name: { type: String, required: true },
    age: { type: Number },
    moneySpent: { type: Number, default: 0 }
  },
  { collection: "Customer", versionKey: false } // nombre exacto de la colección en Atlas
);

module.exports = mongoose.model("Customer", customerSchema);
