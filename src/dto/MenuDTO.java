package dto;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class MenuDTO extends Menu {
    private SimpleStringProperty nameProperty;
    private SimpleIntegerProperty priceProperty;

    public MenuDTO() {
        super();
        this.nameProperty = new SimpleStringProperty();
        this.priceProperty = new SimpleIntegerProperty();
    }

    public MenuDTO(String name, int price) {
        super(name, price);
        this.nameProperty = new SimpleStringProperty(name);
        this.priceProperty = new SimpleIntegerProperty(price);
    }

    public SimpleStringProperty getNameProperty() {
        return nameProperty;
    }

    public SimpleIntegerProperty getPriceProperty() {
        return priceProperty;
    }

    @Override
    public void setName(String name) {
        super.setName(name);
        this.nameProperty.set(name);
    }

    @Override
    public void setPrice(int price) {
        super.setPrice(price);
        this.priceProperty.set(price);
    }
}
