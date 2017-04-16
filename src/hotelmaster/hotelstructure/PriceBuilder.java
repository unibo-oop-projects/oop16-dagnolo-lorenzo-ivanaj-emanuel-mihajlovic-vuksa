package hotelmaster.hotelstructure;

/**
 * Builds a new Price from scratch through the Builder Pattern.
 */
public interface PriceBuilder {
    /**
     * Set the value of the Price to be built.
     * @param value the value of the Price to be built
     * @return function pattern - this function returns the object itself 
     */
    PriceBuilder value(double value);

    /**
     * Set the plan type for the price.
     * @param planType the plan type for the price
     * @return function pattern - this function returns the object itself 
     */
    PriceBuilder planType(PricePlanType planType);

    /**
     * Set the time type for the price.
     * @param timeType the time type for the price
     * @return function pattern - this function returns the object itself 
     */
    PriceBuilder timeType(PriceTimeType timeType);

    /**
     * Set the addition type for the price.
     * @param additionType the addition type for the price
     * @return function pattern - this function returns the object itself 
     */
    PriceBuilder additionType(PriceAdditionType additionType);

    /**
     * Finalizes the Price into an instanced object.
     * @return the Price instance
     */
    Price build();
}
