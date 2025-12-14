package model;

public class Product {
	private int id;
	private String title;
	private int price;
	private String brand;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public Product() {
		super();
	}
	public Product(int id, String title, int price, String brand) {
		super();
		this.id = id;
		this.title = title;
		this.price = price;
		this.brand = brand;
	}
	
	
	
}
