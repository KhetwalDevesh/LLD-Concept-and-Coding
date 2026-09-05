package CarRentalSystem2.models;

import CarRentalSystem2.enums.CarStatus;
import CarRentalSystem2.enums.CarType;

public class Car {
    private final String licenseNumber;
    private final CarType type;
    private final String model;
    private CarStatus status;
    private final double rentalPricePerDay;
    private boolean isAvailable;

    public Car(String licenseNumber, CarType type, String model, double rentalPricePerDay, boolean isAvailable){
        this.licenseNumber = licenseNumber;
        this.type = type;
        this.model = model;
        this.status = CarStatus.AVAILABLE;
        this.rentalPricePerDay = rentalPricePerDay;
        this.isAvailable = isAvailable;
    }

    public CarType getType(){
        return type;
    }

    public String getModel(){
        return model;
    }

    public CarStatus getStatus(){
        return status;
    }

    public String getLicenseNumber(){
        return licenseNumber;
    }

    public double getRentalPricePerDay(){
        return rentalPricePerDay;
    }

    public void setAvailable(boolean status){
        this.isAvailable = status;
    }
}
