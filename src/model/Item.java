package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public abstract class Item {
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private int id;
    private String name;
    private Category category;
    private String description;
    private Location location;
    private LocalDate date;
    private ItemStatus status;
    private String reporterUsername;

    private String receivedBy;
    private LocalDate returnedDate;

    public Item(int id, String name, Category category, String description,
                Location location, LocalDate date, ItemStatus status, String reporterUsername) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.location = location;
        this.date = date;
        this.status = status;
        this.reporterUsername = reporterUsername;
    }


    public abstract String getType();

    public abstract String getTypeLabel();

    protected abstract String getCodePrefix();

    protected abstract String getDateLabel();

    protected abstract String getExtraInfo();

    public abstract String getExtraData();

    protected abstract String getPublicNote();

    protected abstract String getLocationLabel();

    public String getPickupLocation() {
        return null;
    }


    public String getCode() {
        return getCodePrefix() + String.format("%04d", id);
    }

    public boolean isOpen() {
        return status != ItemStatus.RETURNED;
    }

    public void markAsReturned(String receivedBy, LocalDate returnedDate) {
        this.status = ItemStatus.RETURNED;
        this.receivedBy = receivedBy;
        this.returnedDate = returnedDate;
    }

    public String getDetailText() {
        StringBuilder sb = new StringBuilder();
        sb.append("Kode: ").append(getCode()).append("\n");
        sb.append("Jenis: Barang ").append(getTypeLabel()).append("\n");
        sb.append("Nama barang: ").append(name).append("\n");
        sb.append("Kategori: ").append(category.getLabel()).append("\n");
        sb.append(getLocationLabel()).append(": ").append(location).append("\n");
        sb.append(getDateLabel()).append(": ").append(date.format(DATE_FORMAT)).append("\n");
        sb.append("Status: ").append(status.getLabel()).append("\n");
        sb.append("Pelapor (NIM): ").append(reporterUsername).append("\n\n");
        sb.append("Deskripsi / ciri-ciri:\n").append(isBlank(description) ? "-" : description).append("\n\n");

        if (status == ItemStatus.RETURNED && !isBlank(receivedBy)) {
            sb.append("Serah terima:\n")
              .append("Diterima oleh NIM ").append(receivedBy)
              .append(returnedDate == null ? "" : " pada " + returnedDate.format(DATE_FORMAT))
              .append("\n\n");
        }
        sb.append(getExtraInfo());
        return sb.toString();
    }

    public String getPublicDetailText() {
        return "Nama barang: " + name + "\n"
             + "Kategori: " + category.getLabel() + "\n"
             + getLocationLabel() + ": " + location.getShortText() + "\n"
             + (getPickupLocation() == null ? "" : "Lokasi pengambilan: " + getPickupLocation() + "\n")
             + "Tanggal: " + date.format(DATE_FORMAT) + "\n\n"
             + getPublicNote();
    }

    protected static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    public int getId()                   { return id; }
    public String getName()              { return name; }
    public Category getCategory()        { return category; }
    public String getDescription()       { return description; }
    public Location getLocation()        { return location; }
    public LocalDate getDate()           { return date; }
    public ItemStatus getStatus()        { return status; }
    public String getReporterUsername()  { return reporterUsername; }
    public String getReceivedBy()        { return receivedBy; }
    public LocalDate getReturnedDate()   { return returnedDate; }

    public void setId(int id)                       { this.id = id; }
    public void setName(String name)                { this.name = name; }
    public void setCategory(Category category)      { this.category = category; }
    public void setDescription(String description)  { this.description = description; }
    public void setLocation(Location location)      { this.location = location; }
    public void setDate(LocalDate date)             { this.date = date; }
    public void setStatus(ItemStatus status)        { this.status = status; }
    public void setReceivedBy(String receivedBy)    { this.receivedBy = receivedBy; }
    public void setReturnedDate(LocalDate d)        { this.returnedDate = d; }
}
