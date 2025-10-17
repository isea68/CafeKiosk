/*
CREATE TABLE guest(
    tel_no VARCHAR2(11),
    point NUMBER
)
 */
package dto;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class GuestDTO extends Guest {
    private SimpleStringProperty phoneNumProperty;
    private SimpleIntegerProperty pointProperty;

    public GuestDTO() {
        super();
        this.phoneNumProperty = new SimpleStringProperty(super.getTelNo());
        this.pointProperty = new SimpleIntegerProperty(getPoint());
    }

    public GuestDTO(String phoneNum, int point) {
        super(phoneNum, point);
        this.phoneNumProperty = new SimpleStringProperty(phoneNum);
        this.pointProperty = new SimpleIntegerProperty(point);
    }

    public SimpleStringProperty getPhoneNumProperty() {
        return phoneNumProperty;
    }

    public SimpleIntegerProperty getPointProperty() {
        return pointProperty;
    }

    @Override
    public void setTelNo(String telNo) {
        super.setTelNo(telNo);
        this.phoneNumProperty.set(telNo);
    }

    @Override
    public void setPoint(int point) {
        super.setPoint(point);
        this.pointProperty.set(point);
    }
}
