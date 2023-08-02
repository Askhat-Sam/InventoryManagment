import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.util.*;

public class Store {
    private Map<String, Item> inventory;
    private  LocalDate date;
    private final Map<String, Item> selectedItems = new HashMap<>();


    public static void main(String[] args) {
        Store myStore = new Store();

        printInventory(myStore.stockStore());
//        myStore.addItemToSelected("7682");
//
//        printInventory(myStore.selectedItems);
//
//        myStore.removeItemToSelected("7682");
//        printInventory(myStore.selectedItems);
        myStore.initialize();
//        myStore.searchItem("4534");

        Scanner scan = new Scanner(System.in);
        Boolean key = true;
        while (key) {
            String input = scan.nextLine();
            switch (input) {
                case "1": {
                    System.out.println("Add barcode of item to be added into selected list:");
                    String input1 = scan.nextLine();
                    myStore.addItemToSelected(input1);
                    break;
                }
                case "2": {
                    System.out.println(2);
                    break;
                }
                case "3": {
                    printInventory(myStore.selectedItems);
                    break;
                }
                case "4": {
                    System.out.println(4);
                    break;
                }
                case "5": {
                    System.out.println(5);
                    break;
                }
                default:  System.out.println("Default"); break;
            }
        }

    }

    private Map<String, Item> stockStore(){
        inventory = new HashMap<>();
        List<Item> items = new ArrayList<>(List.of(
                new Item("Main Store", "7682", "Torque wrench", "E34453345", "99564", "01.01.2024", "Serviceable"),
                new Item("Tool Store", "9793", "Multimeter", "R8768468", "5675567", "01.02.2024", "Serviceable"),
                new Item("Main Store", "3453", "Torque wrench", "Y464564", "656757", "01.01.2025", "Serviceable"),
                new Item("Main Store", "4534", "Torque wrench", "U7686", "568678", "12.01.2024", "Unserviceable"),
                new Item("Main Store", "4533", "Multimeter", "T34436346", "67656", "15.01.2024", "Serviceable"),
                new Item("Tool Store", "6546", "Torque wrench", "V3453453", "6789", "01.01.2024", "Unserviceable"),
                new Item("Main Store", "3455", "Torque wrench", "B2343255", "4657", "19.01.2024", "Serviceable"),
                new Item("Main Store", "7894", "Torque wrench", "N354543", "3464564", "21.01.2024", "Serviceable"),
                new Item("Tool Store", "3455", "Torque wrench", "TR3453453", "257865678", "01.07.2024", "Unserviceable"),
                new Item("Main Store", "3459", "Torque wrench", "3454533453", "2535675", "11.01.2025", "Serviceable"),
                new Item("Tool Store", "5765", "Multimeter", "W2434354", "578464", "01.09.2024", "Serviceable"),
                new Item("Tool Store", "3431", "Torque wrench", "F234253", "23423256", "01.07.2024", "Unserviceable"),
                new Item("Main Store", "6576", "Multimeter", "R876F657588468", "8683534", "01.01.2017", "Serviceable"),
                new Item("Tool Store", "9971", "Torque wrench", "G45645645", "345656756", "01.01.2024", "Unserviceable")
        ));
        items.forEach(i -> inventory.put(i.barcode, i));
        return inventory;
    }

    public static void printInventory(Map<String, Item> inventoryMap){
        System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", "LOCATION", "BARCODE", "NAME", "PART NUMBER", "SERIAL NUMBER", "DUE DATE", "STATUS");
        System.out.println("-".repeat(150));
        inventoryMap.values().forEach(i -> System.out.printf("%-20s | %-20s | %-20s | %-20s | %-20s | %-20s | %-20s%n", i.location, i.barcode, i.name, i.partNumber, i.serialNumber, i.dueDate, i.status));
        System.out.println("-".repeat(150));
        System.out.println();
    }


    public Map<String, Item> addItemToSelected(String barcode){
        selectedItems.put(barcode, inventory.get(barcode));
        System.out.println("Item with barcode: " + barcode + " was added into selected list");
        return selectedItems;
    }

    public Map<String, Item> removeItemToSelected(String barcode){
        selectedItems.remove(barcode, inventory.get(barcode));
        System.out.println("Item with barcode: " + barcode + " was removed");
        return selectedItems;
    }


    public void printSelectedItems(Map<String, Item> inventoryMap){
        System.out.println("-".repeat(30));
        System.out.println("SELECTED ITEMS LIST:");

    }

    public void searchItem(String searchText){
        inventory.values().forEach(p -> {
//            System.out.println(p.arrayOfItems());
            for (String i : p.arrayOfItems()){
                if (i.equals(searchText)) {
                    System.out.println(p.arrayOfItems());
                    System.out.println("Found in row " + p);
                } else {
//                    System.out.println("Not found");
                }
            }
        });
    }

    public void initialize(){
        System.out.println("Please choose required action");
        System.out.println("1. Add item to selected" +
                "\n2. Delete item from selected" +
                "\n3. Print selected list");
    }

}
