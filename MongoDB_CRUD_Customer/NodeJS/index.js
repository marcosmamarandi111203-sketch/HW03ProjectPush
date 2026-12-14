// =============================================================
//  SERVIDOR (Express) - Computer Store
//  Ejecutar:  npm install   y luego   node index.js
// =============================================================
const express = require("express");
const connectDatabase = require("./config/database");
const customerRouter = require("./routes/customerRoutes");

const port = 3006;
const app = express();

connectDatabase();          // 1) conectar a MongoDB
app.use(express.json());    // 2) permitir recibir JSON en POST y PUT
app.use("/computerstore", customerRouter); // 3) registrar las rutas

app.listen(port, () => console.log(`Marcos Computers Store Server is ${port}`));
