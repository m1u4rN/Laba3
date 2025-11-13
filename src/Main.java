import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel("Учебная гостиница");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Меню гостиницы \"" + hotel.getName() + "\" ===");
            System.out.println("1. Добавить обычный номер");
            System.out.println("2. Добавить номер со скидкой");
            System.out.println("3. Показать все номера");
            System.out.println("4. Вычислить среднюю стоимость по всем номерам");
            System.out.println("5. Вычислить среднюю стоимость по типу номера");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addRegularRoom(scanner, hotel);
                        break;
                    case "2":
                        addDiscountRoom(scanner, hotel);
                        break;
                    case "3":
                        printRooms(hotel);
                        break;
                    case "4":
                        printAveragePrice(hotel);
                        break;
                    case "5":
                        printAveragePriceByType(scanner, hotel);
                        break;
                    case "0":
                        System.out.println("Выход из программы.");
                        return;
                    default:
                        System.out.println("Неизвестный пункт меню.");
                }
            } catch (HotelException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void addRegularRoom(Scanner scanner, Hotel hotel) throws HotelException {
        System.out.println("\nДобавление обычного номера");
        int number = readInt(scanner, "Введите номер комнаты (1..9999): ");
        RoomType type = readRoomType(scanner);
        double price = readDouble(scanner, "Введите базовую цену за ночь (1..100000): ");
        hotel.addRegularRoom(number, type, price);
        System.out.println("Номер добавлен.");
    }

    private static void addDiscountRoom(Scanner scanner, Hotel hotel) throws HotelException {
        System.out.println("\nДобавление номера со скидкой");
        int number = readInt(scanner, "Введите номер комнаты (1..9999): ");
        RoomType type = readRoomType(scanner);
        double price = readDouble(scanner, "Введите базовую цену за ночь (1..100000): ");
        double discount = readDouble(scanner, "Введите процент скидки (0..100): ");
        hotel.addDiscountRoom(number, type, price, discount);
        System.out.println("Номер со скидкой добавлен.");
    }

    private static void printRooms(Hotel hotel) {
        System.out.println("\nСписок номеров:");
        if (hotel.getRooms().isEmpty()) {
            System.out.println("Номера отсутствуют.");
            return;
        }
        for (RoomBase room : hotel.getRooms()) {
            System.out.println(
                    "Комната " + room.getNumber() +
                            " | Тип: " + room.getType().getLabel() +
                            " | Вид: " + room.getKindName() +
                            " | Базовая цена: " + room.getBasePricePerNight() +
                            " | Стратегия: " + room.getDiscountName() +
                            " | Итоговая цена: " + room.getFinalPricePerNight()
            );
        }
    }

    private static void printAveragePrice(Hotel hotel) throws HotelException {
        double avg = hotel.averageFinalPrice();
        System.out.println("\nСредняя итоговая стоимость по всем номерам: " + avg);
    }

    private static void printAveragePriceByType(Scanner scanner, Hotel hotel) throws HotelException {
        RoomType type = readRoomType(scanner);
        double avg = hotel.averageFinalPriceByType(type);
        System.out.println("\nСредняя итоговая стоимость по типу \"" +
                type.getLabel() + "\": " + avg);
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число. Пример: 101");
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String line = scanner.nextLine().trim();
            try {
                // поддержка ввода с запятой
                return Double.parseDouble(line.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести число. Пример: 3500 или 10.5");
            }
        }
    }

    private static RoomType readRoomType(Scanner scanner) {
        while (true) {
            System.out.println("Выберите тип номера:");
            System.out.println("1. " + RoomType.STANDARD.getLabel());
            System.out.println("2. " + RoomType.BUSINESS.getLabel());
            System.out.println("3. " + RoomType.SUITE.getLabel());
            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return RoomType.STANDARD;
                case "2":
                    return RoomType.BUSINESS;
                case "3":
                    return RoomType.SUITE;
                default:
                    System.out.println("Неверный выбор типа номера.");
            }
        }
    }
}
