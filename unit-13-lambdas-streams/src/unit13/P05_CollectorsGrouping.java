package unit13;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * P05 - Collectors: turning a stream into lists, sets, maps, groups, strings and statistics.
 *   toList / toSet / toMap / joining
 *   groupingBy(key)                      -> Map<key, List<T>>
 *   groupingBy(key, counting())          -> Map<key, Long>
 *   groupingBy(key, averagingDouble(..)) -> Map<key, Double>
 *   partitioningBy(condition)            -> Map<Boolean, List<T>>
 *   summarizingDouble                    -> count, sum, min, average, max in one go
 *
 * @author sandeeprsuthar
 */
public class P05_CollectorsGrouping {

    static class Sale {
        final String city, product, salesperson; final double amount;
        Sale(String city, String product, String salesperson, double amount) { this.city = city; this.product = product; this.salesperson = salesperson; this.amount = amount; }
        String getCity() { return city; }
        String getProduct() { return product; }
        double getAmount() { return amount; }
    }

    public static void main(String[] args) {
        List<Sale> sales = Arrays.asList(
            new Sale("Ahmedabad", "Laptop", "Rina", 55000), new Sale("Nadiad", "Mobile", "Ketan", 18000),
            new Sale("Ahmedabad", "Mobile", "Rina", 22000), new Sale("Vadodara", "Laptop", "Om", 61000),
            new Sale("Nadiad", "Tablet", "Ketan", 26000), new Sale("Vadodara", "Mobile", "Om", 15000),
            new Sale("Ahmedabad", "Tablet", "Ishan", 31000), new Sale("Nadiad", "Laptop", "Ketan", 48000));

        Map<String, List<String>> productsByCity = sales.stream().collect(Collectors.groupingBy(Sale::getCity, TreeMap::new,
                Collectors.mapping(Sale::getProduct, Collectors.toList())));
        System.out.println("groupingBy city -> products : " + productsByCity);

        Map<String, Long> countByProduct = sales.stream().collect(Collectors.groupingBy(Sale::getProduct, TreeMap::new, Collectors.counting()));
        System.out.println("groupingBy product, counting : " + countByProduct);

        Map<String, Double> revenueByCity = sales.stream().collect(Collectors.groupingBy(Sale::getCity, TreeMap::new, Collectors.summingDouble(Sale::getAmount)));
        System.out.println("revenue by city             : " + revenueByCity);

        Map<String, Double> avgByProduct = sales.stream().collect(Collectors.groupingBy(Sale::getProduct, TreeMap::new, Collectors.averagingDouble(Sale::getAmount)));
        System.out.println("average sale by product     : " + avgByProduct);

        Map<Boolean, List<Double>> bigDeals = sales.stream().collect(Collectors.partitioningBy(s -> s.amount >= 30000, Collectors.mapping(Sale::getAmount, Collectors.toList())));
        System.out.println("partitioningBy >= 30000     : " + bigDeals);

        Map<String, Double> best = sales.stream().collect(Collectors.toMap(s -> s.salesperson, Sale::getAmount, Double::sum, TreeMap::new));
        System.out.println("toMap salesperson -> total  : " + best);

        Set<String> cities = sales.stream().map(Sale::getCity).collect(Collectors.toCollection(java.util.TreeSet::new));
        System.out.println("toCollection(TreeSet) cities: " + cities);
        System.out.println("joining                     : " + cities.stream().collect(Collectors.joining(" | ", "<", ">")));

        DoubleSummaryStatistics stats = sales.stream().collect(Collectors.summarizingDouble(Sale::getAmount));
        System.out.printf("summarizing: count %d, total %.0f, min %.0f, avg %.2f, max %.0f%n",
                stats.getCount(), stats.getSum(), stats.getMin(), stats.getAverage(), stats.getMax());

        String topCity = revenueByCity.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println("Top city by revenue: " + topCity);
    }
}

/*
=================================== OUTPUT ===================================
Command: java unit13.P05_CollectorsGrouping
--------------------------------------------------------------------------------
groupingBy city -> products : {Ahmedabad=[Laptop, Mobile, Tablet], Nadiad=[Mobile, Tablet, Laptop], Vadodara=[Laptop, Mobile]}
groupingBy product, counting : {Laptop=3, Mobile=3, Tablet=2}
revenue by city             : {Ahmedabad=108000.0, Nadiad=92000.0, Vadodara=76000.0}
average sale by product     : {Laptop=54666.666666666664, Mobile=18333.333333333332, Tablet=28500.0}
partitioningBy >= 30000     : {false=[18000.0, 22000.0, 26000.0, 15000.0], true=[55000.0, 61000.0, 31000.0, 48000.0]}
toMap salesperson -> total  : {Ishan=31000.0, Ketan=92000.0, Om=76000.0, Rina=77000.0}
toCollection(TreeSet) cities: [Ahmedabad, Nadiad, Vadodara]
joining                     : <Ahmedabad | Nadiad | Vadodara>
summarizing: count 8, total 276000, min 15000, avg 34500.00, max 61000
Top city by revenue: Ahmedabad
*/
