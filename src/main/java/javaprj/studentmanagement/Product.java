package javaprj.studentmanagement;

public class Product {
	private long prId;
	private String prName;
	private double prPrice;
	private double prRating;
	private double prQty;
	public Product(long prId, String prName, double prPrice, double prRating, double prQty) {
		super();
		this.prId = prId;
		this.prName = prName;
		this.prPrice = prPrice;
		this.prRating = prRating;
		this.prQty = prQty;
	}
	@Override
	public String toString() {
		return "Product [prId=" + prId + ", prName=" + prName + ", prPrice=" + prPrice + ", prRating=" + prRating
				+ ", prQty=" + prQty + "]";
	}


}
