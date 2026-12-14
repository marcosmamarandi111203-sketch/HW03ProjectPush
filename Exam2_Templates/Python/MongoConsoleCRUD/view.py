class InputReader:
    @staticmethod
    def read_text(message: str) -> str:
        while True:
            text = input(message).strip()
            if text:
                return text
            print("  [!] No puede estar vacio.")

    @staticmethod
    def read_int(message: str, minimum: int = 0, maximum: int = 2_147_483_647) -> int:
        while True:
            try:
                value = int(input(message).strip())
                if minimum <= value <= maximum:
                    return value
                print(f"  [!] Debe estar entre {minimum} y {maximum}.")
            except ValueError:
                print("  [!] Ingrese un numero entero valido.")

    @staticmethod
    def read_float(message: str, minimum: float = 0.0) -> float:
        while True:
            try:
                value = float(input(message).strip().replace(",", "."))
                if value >= minimum:
                    return value
                print(f"  [!] Debe ser mayor o igual a {minimum}.")
            except ValueError:
                print("  [!] Ingrese un numero valido.")

    @staticmethod
    def read_yes_no(message: str) -> bool:
        while True:
            answer = input(f"{message} (s/n): ").strip().lower()
            if answer in ("s", "n"):
                return answer == "s"
            print("  [!] Responda s o n.")


class ConsoleView:
    @staticmethod
    def show_menu():
        print("\n===== ACME COMPANY: CUSTOMER MANAGEMENT =====")
        print("1. Create customer")
        print("2. List customers")
        print("3. Find customer by ID")
        print("4. Update customer")
        print("5. Delete customer")
        print("6. Exit")

    @staticmethod
    def read_customer_data() -> dict:
        return {
            "name": InputReader.read_text("Name: "),
            "age": InputReader.read_int("Age: ", 0, 120),
            "money_spent": InputReader.read_float("Money spent: ", 0),
        }

    @staticmethod
    def show_message(message: str):
        print(f"[INFO] {message}")

    @staticmethod
    def show_list(items: list):
        if not items:
            print("No hay registros.")
        for item in items:
            print(item)
