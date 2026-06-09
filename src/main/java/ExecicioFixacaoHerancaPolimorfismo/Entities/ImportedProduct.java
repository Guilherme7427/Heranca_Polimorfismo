package ExecicioFixacaoHerancaPolimorfismo.Entities;

public class ImportedProduct extends Product{
    private Double customFee;

    public ImportedProduct(String name, Double price, Double customFee) {
    super(name, price);
    this.customFee = customFee;
    }

    public Double totalPrice() {
        return getPrice() + customFee;
    }
    @Override
    public String toString() {
        return getName() + "$" + String.format("%.2f", totalPrice());
    }
    @Override
    public String priceTag() {
        return toString();
    }
}
