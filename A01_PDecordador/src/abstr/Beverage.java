package abstr;

/**
 *
 * @author jonyco
 */
public abstract class Beverage {

    protected String description = "Bebida desconocida";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}
