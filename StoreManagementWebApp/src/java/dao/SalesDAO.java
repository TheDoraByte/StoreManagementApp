package dao;

import util.DBConnection;
import model.Sale;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesDAO {

    public void makeSale(int productId, int qty) {
        try (Connection con = DBConnection.getConnection()) {

            String fetch = "SELECT price, quantity FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(fetch);
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("quantity");
                double price = rs.getDouble("price");

                if (stock < qty) return;

                double total = price * qty;

                String saleSql = "INSERT INTO sales(product_id, quantity, total) VALUES(?,?,?)";
                PreparedStatement sps = con.prepareStatement(saleSql);
                sps.setInt(1, productId);
                sps.setInt(2, qty);
                sps.setDouble(3, total);
                sps.executeUpdate();

                String update = "UPDATE products SET quantity=quantity-? WHERE product_id=?";
                PreparedStatement ups = con.prepareStatement(update);
                ups.setInt(1, qty);
                ups.setInt(2, productId);
                ups.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Sale> getAllSales() {
        List<Sale> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM sales";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getInt("quantity"),
                    rs.getDouble("total"),
                    rs.getTimestamp("sale_date")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
