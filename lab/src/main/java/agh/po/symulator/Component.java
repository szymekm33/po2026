package agh.po.symulator;

public abstract class Component {
    String manufacturer;
    String model;
    int weight;
    int price;


    public String getManufacturer() {
        return manufacturer;
    }
    public String getModel() {
        return model;
    }
    public int getWeight() {
        return weight;
    }
    public int getPrice() {
        return price;
    }
    public Component(String manufacturer, String model, int weight, int price) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.weight = weight;
        this.price = price;
    }
}
