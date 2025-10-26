package streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Streams {

    public Streams() {

        List<Vehicle> vehicles = new ArrayList<>() {{
            add(new Vehicle("Toyota", "Corolla", "White pearl", 190000.00, 2025, 0, 240));
            add(new Vehicle("Toyota", "Corolla", "Grey", 90000.00, 2020, 60000, 240));
            add(new Vehicle("Toyota", "Corolla", "Dark blue", 60000.00, 2015, 160000, 240));
            add(new Vehicle("Honda", "Civic", "Grey", 180000.00, 2025, 0, 240));
            add(new Vehicle("Honda", "City", "White", 110000.00, 2010, 75000, 220));
            add(new Vehicle("Nissan", "Kicks", "Grey", 120000.00, 2025, 0, 240));
            add(new Vehicle("Renault", "Fluence", "White", 100000.00, 2025, 0, 240));
            add(new Vehicle("Volkswagen", "Jetta", "Black", 120000.00, 2025, 0, 240));
        }};

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.toString());
        }

        List<Vehicle> ordered = vehicles.stream()
                .sorted(Comparator.comparing(Vehicle::getPrice))
                .collect(Collectors.toList());
        System.out.println(ordered);

        List<Vehicle> brand = vehicles.stream()
                .filter(vehicle -> vehicle.getColor().equalsIgnoreCase("Grey"))
                .toList();
        System.out.println(brand);

        double averagePrice = vehicles.stream()
                .mapToDouble(Vehicle::getPrice)
                .average()
                .orElse(0);
        System.out.println("Average price: " + averagePrice);

        double maxPrice = vehicles.stream()
                .mapToDouble(Vehicle::getPrice)
                .max()
                .orElse(0);
        System.out.println("Max price: " + maxPrice);

        double minPrice = vehicles.stream()
                .mapToDouble(Vehicle::getPrice)
                .min()
                .orElse(0);
        System.out.println("Min price: " + minPrice);

        double totalPrice = vehicles.stream()
                .mapToDouble(Vehicle::getPrice)
                .sum();
        System.out.println("Total price: " + totalPrice);

        double averageByBrand = vehicles.stream()
                .filter(vehicle -> vehicle.getBrand().equalsIgnoreCase("Toyota"))
                .mapToDouble(Vehicle::getPrice)
                .average()
                .orElse(0);
        System.out.println("Average by brand: " + averageByBrand);

    }
}