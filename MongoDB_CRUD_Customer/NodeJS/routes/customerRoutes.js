const express = require("express");
const Customer = require("../models/customer");
const router = express.Router();

router.get("/customers", async (req, res) => {
  try {
    const customers = await Customer.find();
    res.json(customers);
  } catch (err) {
    res.status(500).json({ message: err.message });
  }
});

router.get("/customers/stats", async (req, res) => {
  try {
    const customers = await Customer.find();
    if (customers.length === 0) {
      return res.status(404).json({ message: "No hay clientes registrados para calcular estadísticas." });
    }

    const totalSpent = customers.reduce((sum, c) => sum + (c.moneySpent || 0), 0);
    const totalAge = customers.reduce((sum, c) => sum + (c.age || 0), 0);
    const topSpender = customers.reduce((max, c) => ((c.moneySpent || 0) > (max.moneySpent || 0) ? c : max));
    const oldest = customers.reduce((o, c) => ((c.age || 0) > (o.age || 0) ? c : o));
    const youngest = customers.reduce((y, c) => ((c.age || 0) < (y.age || 0) ? c : y));

    res.json({
      totalCustomers: customers.length,
      totalSpent: Number(totalSpent.toFixed(2)),
      averageSpent: Number((totalSpent / customers.length).toFixed(2)),
      topSpender: { id: topSpender.id, name: topSpender.name, moneySpent: topSpender.moneySpent },
      averageAge: Number((totalAge / customers.length).toFixed(2)),
      oldestCustomer: { id: oldest.id, name: oldest.name, age: oldest.age },
      youngestCustomer: { id: youngest.id, name: youngest.name, age: youngest.age }
    });
  } catch (err) {
    res.status(500).json({ message: err.message });
  }
});

router.get("/customers/:id", async (req, res) => {
  try {
    const customer = await Customer.findOne({ id: Number(req.params.id) });
    if (!customer) return res.status(404).json({ message: "Cliente no encontrado" });
    res.json(customer);
  } catch (err) {
    res.status(500).json({ message: err.message });
  }
});

router.post("/customers", async (req, res) => {
  try {
    const customer = new Customer(req.body);
    const saved = await customer.save();
    res.status(201).json(saved);
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

router.put("/customers/:id", async (req, res) => {
  try {
    const updated = await Customer.findOneAndUpdate(
      { id: Number(req.params.id) },
      req.body,
      { new: true, runValidators: true }
    );
    if (!updated) return res.status(404).json({ message: "Cliente no encontrado" });
    res.json(updated);
  } catch (err) {
    res.status(400).json({ message: err.message });
  }
});

router.delete("/customers/:id", async (req, res) => {
  try {
    const deleted = await Customer.findOneAndDelete({ id: Number(req.params.id) });
    if (!deleted) return res.status(404).json({ message: "Cliente no encontrado" });
    res.json({ message: "Cliente eliminado", customer: deleted });
  } catch (err) {
    res.status(500).json({ message: err.message });
  }
});

module.exports = router;
