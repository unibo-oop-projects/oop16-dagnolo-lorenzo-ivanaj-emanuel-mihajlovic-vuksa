package hotelmaster.pricing;

import hmutility.numbers.Additive;

public class StayExtraPriceDescriber extends PriceDescriber<Additive> {

    private final boolean perPerson;

    public StayExtraPriceDescriber(final String description, final Additive price, final boolean perPerson) {
        super(description, price);
        this.perPerson = perPerson;
    }

    public boolean isPerPerson() {
        return this.perPerson;
    }

}
