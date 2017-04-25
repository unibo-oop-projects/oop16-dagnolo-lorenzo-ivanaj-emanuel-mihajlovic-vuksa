package hotelmaster.pricing;

import hmutility.numbers.Price;

// is this a real error?
public abstract class PriceDescriber<T extends Price> {

    private final String description;
    private final T price;

    PriceDescriber(final String description, final T price) {
        this.description = description;
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public T getValue() {
        return price;
    }

}
