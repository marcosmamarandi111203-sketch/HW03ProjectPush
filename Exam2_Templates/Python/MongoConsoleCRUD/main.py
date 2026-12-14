from controller import CustomerController
from database import test_connection
from model import Customer
from view import ConsoleView, InputReader


class App:
    def __init__(self):
        self.controller = CustomerController()
        self.view = ConsoleView()

    def build_customer(self, id_customer: int) -> Customer:
        data = self.view.read_customer_data()
        return Customer(id_customer, data["name"], data["age"], data["money_spent"])

    def create(self):
        id_customer = InputReader.read_int("ID: ", 1)
        if self.controller.find_by_id(id_customer):
            self.view.show_message("Ya existe un cliente con ese ID.")
            return
        customer = self.build_customer(id_customer)
        if self.controller.create(customer):
            self.view.show_message(f"Customer saved: {customer}")

    def list_all(self):
        self.view.show_list(self.controller.find_all())

    def find_one(self):
        customer = self.controller.find_by_id(InputReader.read_int("ID to find: ", 1))
        self.view.show_message(str(customer) if customer else "No encontrado.")

    def update(self):
        id_customer = InputReader.read_int("ID to update: ", 1)
        current = self.controller.find_by_id(id_customer)
        if not current:
            self.view.show_message("No encontrado.")
            return
        print(f"Actual: {current}")
        customer = self.build_customer(id_customer)
        if self.controller.update(customer):
            self.view.show_message(f"Customer updated: {customer}")

    def delete(self):
        id_customer = InputReader.read_int("ID to delete: ", 1)
        current = self.controller.find_by_id(id_customer)
        if not current:
            self.view.show_message("No encontrado.")
            return
        if InputReader.read_yes_no(f"Delete {current.name}?") and self.controller.delete(id_customer):
            self.view.show_message("Customer deleted.")

    def start(self):
        actions = {1: self.create, 2: self.list_all, 3: self.find_one, 4: self.update, 5: self.delete}
        while True:
            self.view.show_menu()
            option = InputReader.read_int("Select an option: ", 1, 6)
            if option == 6:
                print("Exiting system...")
                break
            try:
                actions[option]()
            except Exception as e:
                print(f"[ERROR] Problema con la base de datos: {e}")


if __name__ == "__main__":
    print("Conectando a MongoDB...")
    if test_connection():
        print("Conectado a MongoDB Atlas correctamente.")
        App().start()
    else:
        print("Revise la URI, el usuario/clave y Network Access en Atlas.")
