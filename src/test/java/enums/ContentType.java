package enums;

public enum ContentType {
    APPLICATION_JSON("application/json");

    private final String header = "Content-Type";
    private final String type;

    ContentType(String type) {
        this.type = type;
    }

    public String getHeader() {
        return header;
    }

    public String getType() {
        return type;
    }
}
