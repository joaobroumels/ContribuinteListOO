import entities.TaxPayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        List<TaxPayer> list = new ArrayList<>();

        System.out.print("Quantos contribuintes você vai digitar?");
        int contributor = sc.nextInt();

        for (int i = 0; i < contributor; i++) {

            System.out.println();
            System.out.println("Digite os dados do " + (i + 1) +  "o contribuinte:");

            System.out.print("Renda anual com salário: ");
            double salary = sc.nextDouble();

            System.out.print("Renda anual com prestação de serviço: ");
            double services = sc.nextDouble();

            System.out.print("Renda anual com ganho de capital: ");
            double capital = sc.nextDouble();

            System.out.print("Gastos médicos: ");
            double medical = sc.nextDouble();

            System.out.print("Gastos educacionais: ");
            double education = sc.nextDouble();

            TaxPayer taxPayer = new TaxPayer(salary, services, capital, medical, education);
            list.add(taxPayer);
        }

        int contador = 1;

        for (TaxPayer tp : list) {
            System.out.println();
            System.out.println("Resumo do " + contador + "º contribuinte:");

            System.out.printf("Imposto bruto total: %.2f%n", tp.grossTax());
            System.out.printf("Abatimento: %.2f%n", tp.taxRebate());
            System.out.printf("Imposto devido: %.2f%n", tp.netTax());

            contador++;
        }

        sc.close();
    }
}