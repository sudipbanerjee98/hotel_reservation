package model;

import java.sql.Date;

public class Reservation {
    private int id;
    private String customerName;
    private int roomNumber;
    private Date checkIn;
    private Date checkOut;

    public Reservation(int id, String customerName, int roomNumber, Date checkIn, Date checkOut) {
        this.id = id;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
    public Reservation(String customerName, int roomNumber, Date checkIn, Date checkOut) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(int roomNumber) {
		this.roomNumber = roomNumber;
	}

	public Date getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}

	public Date getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}

	@Override
	public String toString() {
		return "Reservation [id=" + id + ", customerName=" + customerName + ", roomNumber=" + roomNumber + ", checkIn="
				+ checkIn + ", checkOut=" + checkOut + "]";
	}
}
