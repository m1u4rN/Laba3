public enum RoomType {
    STANDARD("Стандарт"),
    BUSINESS("Бизнес"),
    SUITE("Люкс");

    private final String label;

    RoomType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
