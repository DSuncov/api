package enums;

public enum CurrencyName {
    USD("USD"),
    EUR("EUR"),
    RUB("RUB");

    private final String currencyName;

    CurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public String getCurrencyName() {
        return currencyName;
    }
}
