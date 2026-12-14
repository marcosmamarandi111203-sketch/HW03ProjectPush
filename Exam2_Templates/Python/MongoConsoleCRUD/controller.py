from database import get_collection
from model import Customer

COLLECTION_NAME = "Customer"


class CustomerController:
    def __init__(self):
        self.collection = get_collection(COLLECTION_NAME)

    def create(self, customer: Customer) -> bool:
        if self.find_by_id(customer.id) is not None:
            return False
        self.collection.insert_one(customer.to_document())
        return True

    def find_all(self) -> list:
        return [Customer.from_document(doc) for doc in self.collection.find()]

    def find_by_id(self, id_customer: int):
        doc = self.collection.find_one({"id": id_customer})
        return Customer.from_document(doc) if doc else None

    def update(self, customer: Customer) -> bool:
        result = self.collection.replace_one({"id": customer.id}, customer.to_document())
        return result.matched_count > 0

    def delete(self, id_customer: int) -> bool:
        return self.collection.delete_one({"id": id_customer}).deleted_count > 0
