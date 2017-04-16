package hotelmaster.hotelstructure;
/**
 * Specifies whether the price is a one-time cost or a daily expense.
 */
public enum PriceTimeType {
    /**
     * The cost will be calculated for each day.
     */
    daily,
    /**
     * The cost will be added only once.
     */
    onceOnly;
}
