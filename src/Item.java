import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Item {
    public String location;
    public String barcode;
    public String name;
    public String partNumber;
    public String serialNumber;
    public String dueDate;
    public String status;

    public Item(String location, String barcode, String name, String partNumber, String serialNumber, String dueDate, String status) {
        this.location = location;
        this.barcode = barcode;
        this.partNumber = partNumber;
        this.serialNumber = serialNumber;
        this.dueDate = dueDate;
        this.status = status;
    }

    public ArrayList<String> arrayOfItems(){
        ArrayList<String> list = new ArrayList<>(Arrays.asList(location, barcode, partNumber, serialNumber, dueDate, status));
        return list;
    }

}
