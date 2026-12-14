from config.database import db

customer_collection = db["Customer"]


class Customer:
    def __init__(self, id, name, age, money_spent):
        self.id = id
        self.name = name
        self.age = age
        self.money_spent = money_spent

    def to_dict(self):
        return {
            "id": self.id,
            "name": self.name,
            "age": self.age,
            "moneySpent": self.money_spent,
        }

    @staticmethod
    def from_dict(data):
        return Customer(
            int(data["id"]),
            str(data["name"]),
            int(data.get("age", 0)),
            float(data.get("moneySpent", 0)),
        )
