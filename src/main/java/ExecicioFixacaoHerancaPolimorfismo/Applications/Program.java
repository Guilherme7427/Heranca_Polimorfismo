package ExecicioFixacaoHerancaPolimorfismo.Applications;

import ExecicioFixacaoHerancaPolimorfismo.Entities.ImportedProduct;
import ExecicioFixacaoHerancaPolimorfismo.Entities.PriceTagBuilder;
import ExecicioFixacaoHerancaPolimorfismo.Entities.Product;
import ExecicioFixacaoHerancaPolimorfismo.Entities.UsedProduct;
import ExecicioFixacaoHerancaPolimorfismo.Entities.enums.SysOutputs;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        PriceTagBuilder builder = new PriceTagBuilder();

        System.out.println("Enter the number o products: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Product #" + i + " data:");
            char cui;

            System.out.println("Common, used or imported? (c/u/i):");
            do {
                cui = sc.next().charAt(0);
                sc.nextLine(); // limpar buffer

                if (cui != 'c' && cui != 'u' && cui != 'i') {
                    System.out.println(SysOutputs.INVALID_ANSWER);
                }
            } while (cui != 'c' && cui != 'u' && cui != 'i');

            if (cui == 'c') {
                System.out.println("Name:");
                String name = sc.nextLine();
                System.out.println("Price:");
                double price = sc.nextDouble();

                Product product = new Product(name, price);
                builder.tagBuilder(product);
            } else if (cui == 'u') {
                System.out.println("Name:");
                String name = sc.nextLine();
                System.out.println("Price:");
                double price = sc.nextDouble();
                sc.nextLine(); //Limpar buffer
                System.out.println("Manufacture date (dd/MM/yyy)");
                String dateStr = sc.nextLine();

                try {
                    Date manufactureDate = formato.parse(dateStr);
                    Product product = new UsedProduct(name, price, manufactureDate);
                    builder.tagBuilder(product);
                } catch (ParseException e) {
                    System.out.println(SysOutputs.INVALID_DATE_FORMAT);
                }
            } else {
                System.out.println("Name:");
                String name = sc.nextLine();
                System.out.println("Price:");
                double price = sc.nextDouble();
                sc.nextLine(); //Limpar buffer
                System.out.println("Custom fee:");
                double customFee = sc.nextDouble();

                Product product = new ImportedProduct(name, price, customFee);
                builder.tagBuilder(product);
            }
        }

        System.out.println(builder.toString());
        sc.close();
    }
}