package CarRentalSystem.models;

public class Customer {
    private final String name;
    private final String contactInfo;
    private final String licenseNumber;

    public Customer(String name, String contactInfo, String licenseNumber){
        this.name = name;
        this.contactInfo = contactInfo;
        this.licenseNumber = licenseNumber;
    }
}
