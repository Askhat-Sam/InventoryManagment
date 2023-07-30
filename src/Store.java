import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Store {
    private Map<String, Item> inventory;
    public static void main(String[] args) {
        Store myStore = new Store();
        myStore.stockStore();
        myStore.printInventory();
    }

    private void stockStore(){
        inventory = new HashMap<>();
        List<Item> items = new ArrayList<>(List.of(
                new Item("Main Store", "7682346", "Torque wrench", "E34453345", "99564", "01.01.2024", "Serviceable"),
                new Item("Tool Store", "9793487", "Multimeter", "R8768468", "5675567", "01.02.2024", "Serviceable"),
                new Item("Main Store", "345345", "Torque wrench", "Y464564", "656757", "01.01.2025", "Serviceable"),
                new Item("Main Store", "453435", "Torque wrench", "U7686", "568678", "12.01.2024", "Unserviceable"),
                new Item("Main Store", "453345", "Multimeter", "T34436346", "67656", "15.01.2024", "Serviceable"),
                new Item("Tool Store", "654645", "Torque wrench", "V3453453", "6789", "01.01.2024", "Unserviceable"),
                new Item("Main Store", "345543", "Torque wrench", "B2343255", "4657", "19.01.2024", "Serviceable"),
                new Item("Main Store", "7894564", "Torque wrench", "N354543", "3464564", "21.01.2024", "Serviceable"),
                new Item("Tool Store", "3455", "Torque wrench", "TR3453453", "257865678", "01.07.2024", "Unserviceable"),
                new Item("Main Store", "3455345", "Torque wrench", "3454533453", "2535675", "11.01.2025", "Serviceable"),
                new Item("Tool Store", "57656", "Multimeter", "W2434354", "578464", "01.09.2024", "Serviceable"),
                new Item("Tool Store", "343545", "Torque wrench", "F234253", "23423256", "01.07.2024", "Unserviceable"),
                new Item("Main Store", "657677", "Multimeter", "R876F657588468", "8683534", "01.01.2017", "Serviceable"),
                new Item("Tool Store", "3533455", "Torque wrench", "G45645645", "345656756", "01.01.2024", "Unserviceable")
        ));
        items.forEach(i -> inventory.put(i.barcode(), i));
    }

    public void printInventory(){
//        inventory.values().forEach(System.out::println);
        System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", "LOCATION", "BARCODE", "NAME", "PART NUMBER", "SERIAL NUMBER", "DUE DATE", "STATUS");
        System.out.println("-".repeat(150));
        inventory.values().forEach(i -> System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", i.location(), i.barcode(), i.name(), i.partNumber(), i.serialNumber(), i.dueDate(), i.Status()));

    }

}
