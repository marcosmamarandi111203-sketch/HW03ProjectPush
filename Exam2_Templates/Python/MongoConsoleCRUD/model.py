class Customer:
    def __init__(self, id_customer: int, name: str, age: int, money_spent: float):
        self.id = id_customer
        self.name = name
        self.age = age
        self.money_spent = money_spent

    def compute_discount(self) -> float:
        return self.money_spent * 0.10 if self.money_spent >= 1000 else 0.0

    def to_document(self) -> dict:
        return {
            "id": self.id,
            "name": self.name,
            "age": self.age,
            "moneySpent": self.money_spent,
        }

    @staticmethod
    def from_document(doc: dict) -> "Customer":
        return Customer(
            int(doc.get("id", 0)),
            str(doc.get("name", "")),
            int(doc.get("age", 0)),
            float(doc.get("moneySpent", 0)),
        )

    def __str__(self):
        return (f"ID: {self.id} | Name: {self.name} | Age: {self.age} | "
                f"Money spent: ${self.money_spent:.2f} | Discount: ${self.compute_discount():.2f}")
