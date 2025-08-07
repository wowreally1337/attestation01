import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class attestation {
    //Класс Product
    static class Product {
        private String name;
        private int price;

        public Product(String name, int price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return name;
        }
    }
    //Класс Person
    static class Person {
        private String name;
        private int money;
        private List<Product> bag;

        public Person(String name, int money) {
            this.name = name;
            this.money = money;
            this.bag = new ArrayList<>();
        }

        public String getName() {
            return name;
        }

        public int getMoney() {
            return money;
        }

        public List<Product> getBag() {
            return bag;
        }

        public boolean canAfford(Product product) {
            return money >= product.getPrice();
        }

        public void buyProduct(Product product) {
            bag.add(product);
            money -= product.getPrice();
        }

        @Override
        public String toString() {
            if (bag.isEmpty()) {
                return name + " - Ничего не куплено";
            }
            StringBuilder sb = new StringBuilder(name + " - ");
            for (int i = 0; i < bag.size(); i++) {
                sb.append(bag.get(i).getName());
                if (i < bag.size() - 1) sb.append(", ");
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод покупателей
        List<Person> people = new ArrayList<>();
        System.out.println("Введите покупателей в формате: Имя = Сумма");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;

            try {
                String[] parts = input.split("=");
                if (parts.length != 2) {
                    System.out.println("Ошибка формата! Используйте: Имя = Сумма");
                    continue;
                }

                String name = parts[0].trim();
                String moneyStr = parts[1].trim();

                // Валидация имени
                if (name.isEmpty()) {
                    System.out.println("Имя не может быть пустым");
                    continue;
                }
                if (name.length() < 3) {
                    System.out.println("Имя не может быть короче 3 символов");
                    continue;
                }

                int money = Integer.parseInt(moneyStr);
                if (money < 0) {
                    System.out.println("Деньги не могут быть отрицательными");
                    continue;
                }

                people.add(new Person(name, money));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Сумма должна быть числом");
            }
        }

        // Ввод продуктов
        List<Product> products = new ArrayList<>();
        System.out.println("Введите продукты в формате: Название = Цена");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) break;

            try {
                String[] parts = input.split("=");
                if (parts.length != 2) {
                    System.out.println("Ошибка формата! Используйте: Название = Цена");
                    continue;
                }

                String name = parts[0].trim();
                String priceStr = parts[1].trim();

                // Валидация названия
                if (name.isEmpty()) {
                    System.out.println("Название продукта не может быть пустым");
                    continue;
                }

                int price = Integer.parseInt(priceStr);
                if (price < 0) {
                    System.out.println("Стоимость продукта не может быть отрицательной");
                    continue;
                }

                products.add(new Product(name, price));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Цена должна быть числом");
            }
        }

        // Обработка покупок
        System.out.println("Введите покупки в формате: Имя - Продукт (END для завершения)");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("END")) break;

            String[] parts = input.split("-");
            if (parts.length != 2) {
                System.out.println("Ошибка формата! Используйте: Имя - Продукт");
                continue;
            }

            String personName = parts[0].trim();
            String productName = parts[1].trim();

            // Поиск покупателя
            Person person = null;
            for (Person p : people) {
                if (p.getName().equals(personName)) {
                    person = p;
                    break;
                }
            }
            if (person == null) {
                System.out.println("Покупатель '" + personName + "' не найден");
                continue;
            }

            // Поиск продукта
            Product product = null;
            for (Product p : products) {
                if (p.getName().equals(productName)) {
                    product = p;
                    break;
                }
            }
            if (product == null) {
                System.out.println("Продукт '" + productName + "' не найден");
                continue;
            }

            // Обработка покупки
            if (person.canAfford(product)) {
                person.buyProduct(product);
                System.out.println(person.getName() + " купил " + product.getName());
            } else {
                System.out.println(person.getName() + " не может позволить себе " + product.getName());
            }
        }

        // Вывод результатов
        System.out.println("Результаты:");
        for (Person person : people) {
            System.out.println(person);
        }
    }
}
