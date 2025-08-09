package com.dao.imp;

import com.dao.ProductDao;
import com.entity.Product;
import com.util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImp implements ProductDao {
    @Override
    public List<Product> findAll() {
        Connection conn = null;
        CallableStatement cs = null;
        List<Product> list = null;
        try {
            conn = ConnectionDB.getConnection();
            cs = conn.prepareCall("{call get_all_product()}");

            ResultSet rs = cs.executeQuery();
            list = new ArrayList<>();
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setDescriptions(rs.getString("descriptions"));
                product.setImage(rs.getString("image"));
                list.add(product);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, cs);
        }
        return list;
    }

    @Override
    public boolean save(Product product) {
        Connection conn = null;
        CallableStatement cs = null;
        boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            cs = conn.prepareCall("{call add_product(?,?,?)}");
            cs.setString(1, product.getName());
            cs.setString(2, product.getDescriptions());
            cs.setString(3, product.getImage());
            cs.executeUpdate();
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionDB.closeConnection(conn, cs);
        }
        return result;
    }

    @Override
    public Product findById(int id) {
        Connection conn = null;
        CallableStatement cs = null;
        Product product = null;
        try {
            conn = ConnectionDB.getConnection();
            cs = conn.prepareCall("{call find_Product_By_Id(?)}");
            cs.setInt(1, id);
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setDescriptions(rs.getString("descriptions"));
                product.setImage(rs.getString("image"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, cs);
        }
        return product;
    }

    @Override
    public boolean update(Product product) {
        Connection conn = null;
        CallableStatement cs = null;
        boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            cs = conn.prepareCall("{call uppdate_product(?,?,?,?)}");
            cs.setInt(1, product.getId());
            cs.setString(2, product.getName());
            cs.setString(3, product.getDescriptions());
            cs.setString(4, product.getImage());
            cs.executeUpdate();
            result = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, cs);
        }
        return result;
    }
    @Override
    public boolean delete(int id){
        Connection conn = null;
        CallableStatement cs = null;
        boolean result = false;
        try {
            conn = ConnectionDB.getConnection();
            cs = conn.prepareCall("{call delete_product(?)}");
            cs.setInt(1, id);
            ResultSet rs = cs.executeQuery();
            result = true;
        }catch (SQLException e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn, cs);
        }
        return result;
    }

}
