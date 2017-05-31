package hotelmaster.test;

import static org.junit.Assert.fail;

import org.junit.BeforeClass;

import hotelmaster.database.factory.EmptyDataFactory;
import hotelmaster.pricing.PriceDescriber;
import hotelmaster.structure.Hotel;
import hotelmaster.structure.Room;

/**
 * Tests for creation of elements, such as {@link PriceDescriber} or
 * {@link Room}. Some test classes which require Hotel.instance extend this
 * class, so that the data source is set.
 */
@SuppressWarnings("PMD")
public class DataSourceTest {

    /**
     * 
     */
    protected DataSourceTest() {

    }

    /**
     * 
     */
    @BeforeClass
    public static void dataSource() {
        try {
            Hotel.instance().getClientView();
            fail("Data source not set, test should have failed");
        } catch (Exception e) {
            // all good
        }
        Hotel.instance().setDataSource(new EmptyDataFactory());
        try {
            Hotel.instance().getPriceView(PriceDescriber.class);
        } catch (Exception e) {
            fail("Should not have thrown an exception");
        }
    }
}
