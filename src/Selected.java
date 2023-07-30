import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Selected {
    private final LocalDate date;
    private Map<Integer, Item> selectedItems;

    public Selected(LocalDate date, Map<Integer, Item> selectedItems) {
        this.date = date;
        selectedItems = new HashMap<>();
    }

    public void addItem(int row){

    }
}
