const express = require("express");
const connectDatabase = require("./config/database");
const customerRouter = require("./routes/customerRoutes");

const port = 3006;
const app = express();

connectDatabase();
app.use(express.json());
app.use("/computerstore", customerRouter);

app.listen(port, () => console.log(`Marcos Computers Store Server is ${port}`));
