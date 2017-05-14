package hotelmaster.pricing;

import hotelmaster.utility.time.FixedPeriod;

/**
 * A season wherein the price of everything is modified by a certain amount.
 */
public class SeasonPriceDescriber extends PriceDescriber {

    private final FixedPeriod seasonDuration;

    /**
     * Creates a new season with the given description and price.
     * 
     * @param description
     *            the description
     * @param price
     *            the price
     * @param duration
     *            the duration of the season
     */
    public SeasonPriceDescriber(final String description, final Percentage price, final FixedPeriod duration) {
        super(description, price);
        this.seasonDuration = duration;
    }

    /**
     * Returns the duration of this season.
     * 
     * @return the duration
     */
    public FixedPeriod getPeriod() {
        return this.seasonDuration;
    }

    @Override
    public boolean isSingleType() {
        return false;
    }

}
