const mongoose = require("mongoose");

const customerSchema = new mongoose.Schema(
  {
    id: { type: Number, required: true, unique: true },
    name: { type: String, required: true },
    age: { type: Number },
    moneySpent: { type: Number, default: 0 }
  },
  { collection: "Customer", versionKey: false }
);

module.exports = mongoose.model("Customer", customerSchema);
