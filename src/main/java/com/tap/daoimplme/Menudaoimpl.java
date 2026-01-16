
	

package com.tap.daoimplme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Menudao;
import com.tap.model.Menu;
import com.tap.utility.DBconnection;

public  class Menudaoimpl implements Menudao {

    // 🔹 SQL QUERIES
    public static final String INSERT_MENU =
        "insert into menu (restaurantid, menuname, menudesc, menuprice, menuratings, menuimageurl, menuisavaialable) "
      + "values (?,?,?,?,?,?,?)";

    public static final String GET_MENU_BY_ID =
        "select * from menu where menuid=?";

    public static final String UPDATE_MENU_AVAILABILITY =
        "update menu set menuisavaialable=? where menuid=?";

    public static final String DELETE_MENU_BY_ID =
        "delete from menu where menuid=?";

    public static final String GET_ALL_MENUS =
        "select * from menu";

    public static final String GET_MENU_BY_RESTAURANT_ID =
        "select * from menu where restaurantid=?";

	

    // 🔹 Constructor
    public Menudaoimpl() {
    }

    // 🔹 ADD MENU
    @Override
    public int addMenu(Menu menu) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_MENU)) {

            pstmt.setInt(1, menu.getRestaurantId());
            pstmt.setString(2, menu.getMenuName());
            pstmt.setString(3, menu.getMenuDesc());
            pstmt.setDouble(4, menu.getMenuPrice());
            pstmt.setString(5, menu.getMenuRatings());
            pstmt.setString(6, menu.getMenuImageUrl());
            pstmt.setString(7, menu.getMenuIsAvaialable());

            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 GET MENU BY ID
    @Override
    public Menu getMenuById(int menuid) {

        Menu menu = null;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(GET_MENU_BY_ID)) {

            pstmt.setInt(1, menuid);
            ResultSet res = pstmt.executeQuery();

            if (res.next()) {

                int menu_id = res.getInt("menuid");
                int restaurant_id = res.getInt("restaurantid");
                String menu_name = res.getString("menuname");
                String menu_desc = res.getString("menudesc");
                String  menu_price = res.getString("menuprice");
                String menu_ratings = res.getString("menuratings");
                String menu_image_url = res.getString("menuimageurl");
                String menu_is_avaialable = res.getString("menuisavaialable");

                menu = new Menu(
                        restaurant_id,
                        restaurant_id, menu_name,
                        menu_desc,
                        menu_price,
                        menu_ratings,
                        menu_image_url,
                        menu_is_avaialable
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menu;
    }

    // 🔹 UPDATE MENU AVAILABILITY
    
    @Override
    public int updateMenu(String active, int menuid) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_MENU_AVAILABILITY)) {

            pstmt.setString(1, active);
            pstmt.setInt(2, menuid);

            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 DELETE MENU
    @Override
    public int deleteMenu(int menuid) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_MENU_BY_ID)) {

            pstmt.setInt(1, menuid);
            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 GET ALL MENUS
    @Override
    public List<Menu> getAllMenus() {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DBconnection.getconnection();
             Statement stmt = con.createStatement()) {

            ResultSet res = stmt.executeQuery(GET_ALL_MENUS);

            while (res.next()) {

                Menu menu = new Menu(
                        res.getInt("menuid"),
                        res.getInt("restaurantid"),
                        res.getString("menuname"),
                        res.getString("menudesc"),
                        res.getString("menuprice"),
                        res.getString("menuratings"),
                        res.getString("menuimageurl"),
                        res.getString("menuisavaialable")
                );

                list.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 GET MENUS BY RESTAURANT ID
    
    @Override
    public List<Menu> getAllMenusByRestaurantId(int restaurantid) {

        List<Menu> list = new ArrayList<>();
        
        Menu menu=null;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(GET_MENU_BY_RESTAURANT_ID)) {

            pstmt.setInt(1, restaurantid);
            ResultSet res = pstmt.executeQuery();

            while (res.next()) {

                  menu = new Menu(
                        res.getInt("menuid"),
                        res.getInt("restaurantid"),
                        res.getString("menuname"),
                        res.getString("menudesc"),
                        res.getString("menuprice"),
                        res.getString("menuratings"),
                        res.getString("menuimageurl"),
                        res.getString("menuisavaialable")
                );

                list.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

	

}
