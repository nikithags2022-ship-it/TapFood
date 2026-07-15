package util;

import daoimpl.RestaurantDAOImpl;
import model.Restaurant; 

public class RestaurantTest {

	public static void main(String[] args) {
		RestaurantDAOImpl dao = new RestaurantDAOImpl();

		Restaurant restaurant = new Restaurant(
		        1,
		        "KFC",
		        "Bangalore",
		        4.5f,
		        "kfc.jpg"
		);

		dao.addRestaurant(restaurant);

	}

}
