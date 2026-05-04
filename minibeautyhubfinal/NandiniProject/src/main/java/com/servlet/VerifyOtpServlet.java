package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

public class VerifyOtpServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

        PrintWriter out = res.getWriter();

        String userOtp = req.getParameter("otp");

        HttpSession session = req.getSession();

        int otp = (int) session.getAttribute("otp");

        if (Integer.parseInt(userOtp) == otp) {

            Connection con = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/ecommerce","root",""
                );

                PreparedStatement st = con.prepareStatement(
                        "insert into user values(?,?,?,?,?)"
                );

                st.setString(1, (String) session.getAttribute("username"));
                st.setString(2, (String) session.getAttribute("email"));
                st.setString(3, (String) session.getAttribute("password"));
                st.setString(4, (String) session.getAttribute("city"));
                st.setString(5, (String) session.getAttribute("mobile"));

                st.executeUpdate();

                res.sendRedirect("First1.html");

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (con != null) con.close();
            }
        } else {
            out.print("Invalid OTP");
        }
    }
}