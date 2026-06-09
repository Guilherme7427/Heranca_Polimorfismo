package ExecicioFixacaoHerancaPolimorfismo.Entities;

public class PriceTagBuilder {
    private String tag= "Price Tags:\n";

    public void tagBuilder(Product product) {
        tag+= product.priceTag()+"\n";
    }

    public String toString() {
        return tag;
    }
}
