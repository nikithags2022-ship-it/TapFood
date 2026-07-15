package dao;

import java.util.List;
import model.Menu;

public interface MenuDAO {

    void addMenu(Menu menu);

    Menu getMenu(int menuId);

    List<Menu> getAllMenus();

    List<Menu> getMenuByRestaurant(int restaurantId);   // <-- Add this line

    void updateMenu(Menu menu);

    void deleteMenu(int menuId);
}