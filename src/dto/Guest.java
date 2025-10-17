package dto;

public class Guest {
    private String telNo = null;
    private int point = 1000;

    public Guest() {
        telNo = new String();
    }

    public Guest(String telNo, int point) {
        this.telNo = telNo;
        this.point = point;
    }

    public String getTelNo() {
        return telNo;
    }

    public void setTelNo(String telNo) {
        this.telNo = telNo;
    }

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }
}
