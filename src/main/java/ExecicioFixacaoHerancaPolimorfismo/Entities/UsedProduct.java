package ExecicioFixacaoHerancaPolimorfismo.Entities;

import java.util.Date;

public final class UsedProduct extends Product {
    private Date manufactureDate;

    public UsedProduct(String name, double price, Date manufactureDate) {
        super(name, price);
        this.manufactureDate= manufactureDate;
    }

    @Override
    public String priceTag() {
        return super.priceTag() + " (Manufacture date: "+manufactureDate+")" ;
    }
}