package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.userDAO;
import com.tap.model.user;
import com.tap.utility.DBConnection;

public class userDAOImpl implements userDAO {

    Connection con = DBConnection.getConnection();

    // INSERT USER
    @Override
    public void addUser(user user) {

        String INSERT_QUERY =
                "INSERT INTO `user`(username,password,email,address,role,createDate,lastLoginDate) VALUES(?,?,?,?,?,?,?)";

        try {

            PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);

            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getAddress());
            stmt.setString(5, user.getRole());

            java.sql.Timestamp currentTime =
                    new java.sql.Timestamp(System.currentTimeMillis());

            stmt.setTimestamp(6, currentTime);
            stmt.setTimestamp(7, currentTime);

            int i = stmt.executeUpdate();

            System.out.println(i + " Row Inserted Successfully");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // GET SINGLE USER
    @Override
    public user getUser(int userid) {

        String GET_USER_QUERY = "SELECT * FROM `user` WHERE userid=?";

        user u = null;

        try {

            PreparedStatement stmt = con.prepareStatement(GET_USER_QUERY);

            stmt.setInt(1, userid);

            ResultSet res = stmt.executeQuery();

            if (res.next()) {

                u = new user(
                        res.getInt("userid"),
                        res.getString("username"),
                        res.getString("password"),
                        res.getString("email"),
                        res.getString("address"),
                        res.getString("role"),
                        res.getTimestamp("createDate"),
                        res.getTimestamp("lastLoginDate")
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return u;
    }

    // UPDATE USER
    @Override
    public void updateuser(user user) {

        String UPDATE_QUERY =
                "UPDATE `user` SET username=?,password=?,email=?,address=?,role=? WHERE userid=?";

        try {

            PreparedStatement stmt = con.prepareStatement(UPDATE_QUERY);

            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getAddress());
            stmt.setString(5, user.getRole());
            stmt.setInt(6, user.getUserId());

            int i = stmt.executeUpdate();

            System.out.println(i + " Row Updated Successfully");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // DELETE USER
    @Override
    public void deleteuser(int userid) {

        String DELETE_QUERY = "DELETE FROM `user` WHERE userid=?";

        try {

            PreparedStatement stmt = con.prepareStatement(DELETE_QUERY);

            stmt.setInt(1, userid);

            int i = stmt.executeUpdate();

            System.out.println(i + " Row Deleted Successfully");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    // GET ALL USERS
    @Override
    public List<user> getAllusers() {

        String GET_ALL_USERS = "SELECT * FROM `user`";

        List<user> userList = new ArrayList<>();

        try {

            PreparedStatement stmt = con.prepareStatement(GET_ALL_USERS);

            ResultSet res = stmt.executeQuery();

            while (res.next()) {

                user u = new user(
                        res.getInt("userid"),
                        res.getString("username"),
                        res.getString("password"),
                        res.getString("email"),
                        res.getString("address"),
                        res.getString("role"),
                        res.getTimestamp("createDate"),
                        res.getTimestamp("lastLoginDate")
                );

                userList.add(u);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return userList;
    }
}