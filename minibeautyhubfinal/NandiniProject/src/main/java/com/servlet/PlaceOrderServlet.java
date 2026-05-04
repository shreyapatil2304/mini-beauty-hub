package com.servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

import org.json.JSONArray;
import org.json.JSONObject;

public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        StringBuilder sb = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;

        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        JSONArray cartArray = new JSONArray(sb.toString());

        HttpSession session = req.getSession();
        String username = (String) session.getAttribute("username");

        if(username == null){
            username = "guest"; // fallback if not logged in
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ecommerce", "root", ""
            );

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO order_items(username, product_name, price) VALUES (?, ?, ?)"
            );

            for (int i = 0; i < cartArray.length(); i++) {
                JSONObject obj = cartArray.getJSONObject(i);

                ps.setString(1, username);
                ps.setString(2, obj.getString("name"));
                ps.setInt(3, obj.getInt("price"));

                ps.executeUpdate();
            }

            res.getWriter().write("SUCCESS");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}