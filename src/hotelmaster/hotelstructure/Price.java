package hotelmaster.hotelstructure;

// equals deve guardare: planType, timeType, additionType
/**
 * An instance of Price defines a price which is or makes up part of a
 * PriceDescriber. The point at which a price is calculated is determined by the
 * enum values.
 */
public interface Price {
    /**
     * The PricePlanType relevant to the instanced Price.
     * 
     * @return the value of the enum
     */
    PricePlanType getPlanType();

    /**
     * The PriceTimeType relevant to the instanced Price.
     * 
     * @return the value of the enum
     */
    PriceTimeType getTimeType();

    /**
     * The PriceAdditionType relevant to the instanced Price.
     * 
     * @return the value of the enum
     */
    PriceAdditionType getAdditionType();

    /**
     * Get the numeric value of the Price.
     * 
     * @return the numeric value of the price
     */
    double getValue();

    /**
     * Get a builder for Price.
     * 
     * @return a builder for Price
     */
    static PriceBuilder builder() {
        return new PriceBuilderImpl();
    }
}
