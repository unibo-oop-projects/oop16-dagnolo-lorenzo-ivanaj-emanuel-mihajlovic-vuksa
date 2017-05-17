package hotelmaster.pricing;

import java.util.HashMap;
import java.util.Map;

import hotelmaster.utility.numbers.CustomFunction;
import net.objecthunter.exp4j.Expression;

public class Exp4jPriceFormulaBuilder {

    private final Map<String, Expression> expressions;
    private final Map<String, CustomFunction> functions;

    private Exp4jPriceFormulaBuilder() {
        expressions = new HashMap<>();
        functions = new HashMap<>();
    }

    public Exp4jPriceFormulaBuilder addExpression(final String name, final Expression expression) {
        this.expressions.put(name, expression);
        return this;
    }

    public Exp4jPriceFormulaBuilder addCustomFunction(final String name, final CustomFunction function) {
        this.functions.put(name, function);
        return this;
    }

    public Exp4jPriceFormula build() throws IllegalStateException {
        if (!expressions.containsKey("main")) {
            throw new IllegalStateException("A main expression hasn't been added");
        }
        return null;
    }

    public static Exp4jPriceFormulaBuilder create() {
        return new Exp4jPriceFormulaBuilder();
    }
}
