import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hotel {

    // Ограничения для адекватного ввода
    private static final int MIN_ROOM_NUMBER = 1;
    private static final int MAX_ROOM_NUMBER = 9999;

    private static final double MIN_PRICE_PER_NIGHT = 1.0;
    private static final double MAX_PRICE_PER_NIGHT = 100_000.0;

    private static final double MIN_DISCOUNT_PERCENT = 0.0;
    private static final double MAX_DISCOUNT_PERCENT = 100.0;

    private final String name;
    private final List<RoomBase> rooms = new ArrayList<>();

    public Hotel(String name) {
        if (name == null || name.trim().isEmpty()) {
            this.name = "Без названия";
        } else {
            this.name = name;
        }
    }

    public String getName() {
        return name;
    }

    public void addRegularRoom(int number,
                               RoomType type,
                               double pricePerNight) throws HotelException {

        if (type == null) {
            throw new HotelException("Тип номера не указан.");
        }

        validateRoomNumber(number);
        validatePrice(pricePerNight);
        ensureUniqueNumber(number);

        rooms.add(new RegularRoom(number, type, pricePerNight));
    }

    public void addDiscountRoom(int number,
                                RoomType type,
                                double pricePerNight,
                                double discountPercent) throws HotelException {

        if (type == null) {
            throw new HotelException("Тип номера не указан.");
        }

        validateRoomNumber(number);
        validatePrice(pricePerNight);
        validateDiscountPercent(discountPercent);
        ensureUniqueNumber(number);

        rooms.add(new DiscountRoom(number, type, pricePerNight, discountPercent));
    }

    private void validateRoomNumber(int number) throws HotelException {
        if (number < MIN_ROOM_NUMBER || number > MAX_ROOM_NUMBER) {
            throw new HotelException(
                    "Номер комнаты должен быть в диапазоне от "
                            + MIN_ROOM_NUMBER + " до " + MAX_ROOM_NUMBER + "."
            );
        }
    }

    private void validatePrice(double pricePerNight) throws HotelException {
        if (pricePerNight < MIN_PRICE_PER_NIGHT || pricePerNight > MAX_PRICE_PER_NIGHT) {
            throw new HotelException(
                    "Цена за ночь должна быть в диапазоне от "
                            + MIN_PRICE_PER_NIGHT + " до " + MAX_PRICE_PER_NIGHT + "."
            );
        }
    }

    private void validateDiscountPercent(double discountPercent) throws HotelException {
        if (discountPercent < MIN_DISCOUNT_PERCENT || discountPercent > MAX_DISCOUNT_PERCENT) {
            throw new HotelException(
                    "Процент скидки должен быть в диапазоне от "
                            + MIN_DISCOUNT_PERCENT + " до " + MAX_DISCOUNT_PERCENT + "."
            );
        }
    }

    private void ensureUniqueNumber(int number) throws HotelException {
        for (RoomBase room : rooms) {
            if (room.getNumber() == number) {
                throw new HotelException("Комната с номером " + number + " уже существует.");
            }
        }
    }

    public List<RoomBase> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public double averageFinalPrice() throws HotelException {
        if (rooms.isEmpty()) {
            throw new HotelException("В гостинице нет ни одного номера.");
        }
        double sum = 0.0;
        for (RoomBase room : rooms) {
            sum += room.getFinalPricePerNight();
        }
        return sum / rooms.size();
    }

    public double averageFinalPriceByType(RoomType type) throws HotelException {
        if (type == null) {
            throw new HotelException("Тип номера не указан.");
        }
        double sum = 0.0;
        int count = 0;
        for (RoomBase room : rooms) {
            if (room.getType() == type) {
                sum += room.getFinalPricePerNight();
                count++;
            }
        }
        if (count == 0) {
            throw new HotelException("Номера типа \"" + type.getLabel() + "\" не найдены.");
        }
        return sum / count;
    }
}
