package hotelmaster.pricing;

import hmutility.numbers.Percentage;

public class StayTypePriceDescriber extends PriceDescriber<Percentage> {

    private final Percentage missingPrice;
    private final int maxPeople;

    public StayTypePriceDescriber(final String description, final Percentage price, final Percentage missingPrice,
            final int maxPeople) {
        super(description, price);
        if (maxPeople < 1) {
            throw new IllegalArgumentException("A room can accomodate at least 1 person.");
        }
        this.missingPrice = missingPrice;
        this.maxPeople = maxPeople;
    }

    public Percentage getMissingPrice() {
        return this.missingPrice;
    }

    public int getMaxPeople() {
        return this.maxPeople;
    }

}
