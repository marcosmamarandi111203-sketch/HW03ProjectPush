# CRUD de clientes con MongoDB (Java, Node.js y Python)

Basado en el taller **ws28customerMongoDB** (Clavón). Las 3 versiones hacen exactamente lo mismo.

## La idea de la conexión (en las 3 versiones)

```
URI (dirección + usuario + contraseña)  →  Cliente  →  Base "oop"  →  Colección "Customer"  →  find / insert / update / delete
```

| Paso | Java | Node.js (Mongoose) | Python (PyMongo) |
|---|---|---|---|
| Conectar | `MongoClients.create(uri)` | `mongoose.connect(uri)` | `MongoClient(uri)` |
| Base de datos | `client.getDatabase("oop")` | va al final de la URI: `/oop` | `client["oop"]` |
| Colección | `db.getCollection("Customer")` | `{ collection: "Customer" }` en el esquema | `db["Customer"]` |
| Leer | `collection.find()` | `Customer.find()` | `collection.find()` |
| Insertar | `insertOne(doc)` | `new Customer(...).save()` | `insert_one(dict)` |
| Actualizar | `updateOne(filtro, $set)` | `findOneAndUpdate(...)` | `update_one(filtro, $set)` |
| Borrar | `deleteOne(filtro)` | `findOneAndDelete(...)` | `delete_one(filtro)` |

Dónde está la conexión en cada versión:
- Java: `Java/CustomerApp/src/main/java/ec/edu/espe/customerapp/utils/MongoConnection.java`
- Node.js: `NodeJS/config/database.js`
- Python: `Python/config/database.py`

## 1. Poner tu URI de MongoDB Atlas

En Atlas: **Connect → Drivers** y copia la URI. Tienes dos opciones:

- **Opción A (rápida):** pega la URI en el archivo de conexión, en lugar de
  `mongodb+srv://USUARIO:CONTRASEÑA@cluster0.xxxxxxx.mongodb.net/oop`.
  ⚠️ Si haces eso, **no subas ese cambio a GitHub**: el repositorio es público.
- **Opción B (segura):** crea una variable de entorno `MONGODB_URI` con tu URI.
  - Windows (PowerShell): `$env:MONGODB_URI="mongodb+srv://..."`
  - En NetBeans: clic derecho en el proyecto → Properties → Run → Environment → `MONGODB_URI=...`

No te olvides de que en Atlas, en **Network Access**, tiene que estar permitida tu IP (o `0.0.0.0/0`).

## 2. Ejecutar

**Java (NetBeans):** abre `Java/CustomerApp`, haz *Clean and Build* (descarga el driver) y corre `CustomerApp.java`. Puerto **3013**.

**Node.js:**
```bash
cd NodeJS
npm install
node index.js        # puerto 3006
```

**Python:**
```bash
cd Python
pip install -r requirements.txt
python index.py      # puerto 3013
```

Si la conexión funciona vas a ver: `System connected to MongoDb Database` (en Python el error aparece apenas arrancas, si la URI está mal).

## 3. Rutas (iguales en las 3 versiones)

| Método | Ruta | Qué hace |
|---|---|---|
| GET | `/computerstore/customers` | Lista todos |
| GET | `/computerstore/customers/stats` | Estadísticas |
| GET | `/computerstore/customers/{id}` | Busca uno |
| POST | `/computerstore/customers` | Crea uno |
| PUT | `/computerstore/customers/{id}` | Modifica uno |
| DELETE | `/computerstore/customers/{id}` | Elimina uno |

Ejemplo de JSON para POST (en Postman o Thunder Client, Body → raw → JSON):
```json
{ "id": 1, "name": "Ana", "age": 20, "moneySpent": 150.5 }
```

Los GET los puedes probar directamente en el navegador, por ejemplo `http://localhost:3006/computerstore/customers`.

## Errores comunes
- `Name or service not known` / `DNS query name does not exist` → la URI está mal (o aún tiene `xxxxxxx`).
- `bad auth : authentication failed` → el usuario o la contraseña están mal.
- Se queda esperando y da timeout → tu IP no está permitida en Network Access.
- La lista sale vacía → el nombre de la base o la colección no coincide (`Customer` ≠ `customer`).

Autor: Marcos Mamarandi, ESPE
