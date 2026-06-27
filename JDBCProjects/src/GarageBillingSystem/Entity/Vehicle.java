package GarageBillingSystem.Entity;

public class Vehicle {

    private int customer_id;

    private String numberPlate;

    private  String model;

    public Vehicle(int customer_id, String numberPlate, String model) {
        this.customer_id = customer_id;
        this.numberPlate = numberPlate;
        this.model = model;
    }


    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getNumberPlate() {
        return numberPlate;
    }

    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "customer_id=" + customer_id +
                ", numberPlate='" + numberPlate + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
