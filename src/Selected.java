import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Selected {
    private final LocalDate date;
    private final Map<String, Item> selectedItems;

    public Selected(LocalDate date) {
        this.date = date;
        selectedItems = new HashMap<>();
    }

    public void addItem(String barcode, Map<String, Item> inventory){
        selectedItems.put(barcode, inventory.get(barcode));
    }

    public void printSelectedItems(){
        selectedItems.values().forEach(System.out::println);
    }

}
