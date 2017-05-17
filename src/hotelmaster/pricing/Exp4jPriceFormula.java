package hotelmaster.pricing;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableSet;

import hotelmaster.reservations.Stay;
import hotelmaster.structure.Hotel;
import hotelmaster.utility.numbers.CustomFunction;
import net.objecthunter.exp4j.Expression;

/**
 * An implementation of PriceFormula done through exp4j.
 */
public class Exp4jPriceFormula implements PriceFormula {

    private static final Set<String> STAY_VARIABLES;
    private final Map<String, Expression> expressions;
    private final Map<String, CustomFunction> functions;

    static {
        STAY_VARIABLES = new HashSet<>();
        STAY_VARIABLES.add("stayType");
        STAY_VARIABLES.add("stayExtra");
        STAY_VARIABLES.add("roomType");
        STAY_VARIABLES.add("roomExtra");
        STAY_VARIABLES.add("personType");
        STAY_VARIABLES.add("peopleAmount");
        STAY_VARIABLES.add("season");
    }

    Exp4jPriceFormula(final Map<String, Expression> expressions, final Map<String, CustomFunction> functions) {
        this.expressions = expressions;
        this.functions = functions;
    }

    @Override
    public double calculate(final Stay stay) {
        double total = 0.0;
        // TODO
        Set<SeasonPriceDescriber> relevantSeasons = Hotel.instance().getPriceView(SeasonPriceDescriber.class).stream()
                .filter(season -> season.getPeriod().overlaps(stay.getDates())).collect(Collectors.toSet());
        return total;
    }

    /**
     * Returns the names of the variables relative to the stay which can be used
     * when building the function.
     * 
     * @return the variables
     */
    public static Set<String> getStayVariables() {
        return ImmutableSet.copyOf(STAY_VARIABLES);
    }
}
