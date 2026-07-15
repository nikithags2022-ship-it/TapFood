package model;

public class Restaurant {

	private int restaurantId;
	private String name;
	private String address;
	private float rating;
	private String image;

	public Restaurant() {
}
	
	public Restaurant(int restaurantId, String name, String address, float rating, String image) {
		this.setRestaurantId(restaurantId);
		this.setName(name);
		this.setAddress(address);
		this.setRating(rating);
		this.setImage(image);
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
}

