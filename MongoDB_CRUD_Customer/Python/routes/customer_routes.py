# =============================================================
#  RUTAS: aquí se USA la conexión (CRUD completo)
# =============================================================
from flask import Blueprint, jsonify, request
from models.customer import Customer, customer_collection

customer_bp = Blueprint("customer_bp", __name__)

# {"_id": 0} oculta el ObjectId de Mongo (no se puede convertir a JSON directamente)
HIDE_ID = {"_id": 0}


# READ: todos
@customer_bp.route("/customers", methods=["GET"])
def get_customers():
    try:
        return jsonify(list(customer_collection.find({}, HIDE_ID)))
    except Exception as e:
        return jsonify({"message": str(e)}), 500


# Estadísticas
@customer_bp.route("/customers/stats", methods=["GET"])
def get_customer_stats():
    try:
        customers = list(customer_collection.find({}, HIDE_ID))
        if not customers:
            return jsonify({"message": "No hay clientes registrados para calcular estadísticas."}), 404

        total_spent = sum(c.get("moneySpent", 0) for c in customers)
        total_age = sum(c.get("age", 0) for c in customers)
        top = max(customers, key=lambda c: c.get("moneySpent", 0))
        oldest = max(customers, key=lambda c: c.get("age", 0))
        youngest = min(customers, key=lambda c: c.get("age", 0))

        return jsonify({
            "totalCustomers": len(customers),
            "totalSpent": round(total_spent, 2),
            "averageSpent": round(total_spent / len(customers), 2),
            "topSpender": {"id": top["id"], "name": top["name"], "moneySpent": top.get("moneySpent")},
            "averageAge": round(total_age / len(customers), 2),
            "oldestCustomer": {"id": oldest["id"], "name": oldest["name"], "age": oldest.get("age")},
            "youngestCustomer": {"id": youngest["id"], "name": youngest["name"], "age": youngest.get("age")},
        })
    except Exception as e:
        return jsonify({"message": str(e)}), 500


# READ: uno por id
@customer_bp.route("/customers/<int:id>", methods=["GET"])
def get_customer(id):
    customer = customer_collection.find_one({"id": id}, HIDE_ID)
    if not customer:
        return jsonify({"message": "Cliente no encontrado"}), 404
    return jsonify(customer)


# CREATE
@customer_bp.route("/customers", methods=["POST"])
def create_customer():
    try:
        customer = Customer.from_dict(request.get_json())
        if customer_collection.find_one({"id": customer.id}):
            return jsonify({"message": "Ya existe un cliente con ese id"}), 400
        customer_collection.insert_one(customer.to_dict())
        return jsonify(customer.to_dict()), 201
    except (KeyError, ValueError, TypeError) as e:
        return jsonify({"message": f"Datos inválidos: {e}"}), 400


# UPDATE
@customer_bp.route("/customers/<int:id>", methods=["PUT"])
def update_customer(id):
    changes = request.get_json() or {}
    changes.pop("id", None)  # no se permite cambiar el id
    result = customer_collection.update_one({"id": id}, {"$set": changes})
    if result.matched_count == 0:
        return jsonify({"message": "Cliente no encontrado"}), 404
    return jsonify(customer_collection.find_one({"id": id}, HIDE_ID))


# DELETE
@customer_bp.route("/customers/<int:id>", methods=["DELETE"])
def delete_customer(id):
    result = customer_collection.delete_one({"id": id})
    if result.deleted_count == 0:
        return jsonify({"message": "Cliente no encontrado"}), 404
    return jsonify({"message": "Cliente eliminado"})
