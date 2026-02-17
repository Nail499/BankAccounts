import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList();

        customers.add(new Customer("Ali", 1000));
        customers.add(new Customer("Veli", 1500));
        customers.add(new Customer("Aysel", 2000));
        customers.add(new Customer("Nail", 2500));
        customers.add(new Customer("Murad", 3000));
        customers.add(new Customer("Leyla", 3500));
        customers.add(new Customer("Rashad", 4000));
        customers.add(new Customer("Nigar", 4500));
        customers.add(new Customer("Tural", 5000));
        customers.add(new Customer("Sabina", 5500));
        customers.add(new Customer("Elvin", 6000));
        customers.add(new Customer("Gunel", 6500));
        customers.add(new Customer("Orxan", 7000));
        customers.add(new Customer("Ayan", 7500));
        customers.add(new Customer("Samir", 8000));
        customers.add(new Customer("Fidan", 8500));
        customers.add(new Customer("Kamal", 9000));
        customers.add(new Customer("Ulvi", 9500));
        customers.add(new Customer("Laman", 10000));
        customers.add(new Customer("Emin", 11000));
        customers.add(new Customer("Rena", 12000));
        customers.add(new Customer("Farid", 13000));
        customers.add(new Customer("Sevda", 14000));
        customers.add(new Customer("Ilham", 15000));
        customers.add(new Customer("Konul", 16000));
        customers.add(new Customer("Zaur", 17000));
        customers.add(new Customer("Amina", 18000));
        customers.add(new Customer("Nihat", 19000));
        customers.add(new Customer("Emil", 19500));
        customers.add(new Customer("Lala", 20000));

        for (Customer customer : customers) {
            System.out.println(customer.toString());
        }

        Predicate<Double> isPositive =(balans) -> balans > 5000;

        System.out.println("----------------------------------------");
        System.out.println("BALANSI 5000 den YUXARI OLAN MUSTERILER !!!");
        for(int i =0; i < customers.size(); i++) {
                if(isPositive.test(customers.get(i).getBalance())) {
                    System.out.println(customers.get(i).toString());
                }
        }

        // FUNCTIONN

        Function<Customer,Double> bonuss = (balans) -> balans.getBalance()*1.1;

        for(int j =0; j < customers.size(); j++) {
            customers.get(j).setBalance(bonuss.apply(customers.get(j)));
        }


        System.out.println("----------------------------");
        System.out.println("SADIQLIK BONUSU");

        //Consumer


        Consumer<Customer> printCustomer = c ->
                System.out.println("Müştəri: " + c.getName() + ", Yeni Balans: " + c.getBalance());

     
        customers.forEach(printCustomer);

    }
}
