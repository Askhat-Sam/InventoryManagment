import java.time.LocalDate;

public record Item(int row, String location, String barcode, String name, String partNumber, String serialNumber, String dueDate, String Status) {

}
