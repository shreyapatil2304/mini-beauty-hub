package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.http.*;

public class Registration extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		res.setContentType("text/html");
		PrintWriter out = res.getWriter();

		String username = req.getParameter("username");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String city = req.getParameter("city");
		String mobile = req.getParameter("mobile");

		// Generate OTP
		Random rand = new Random();
		int otp = 100000 + rand.nextInt(900000);

		// Store data in session (TEMP)
		HttpSession session = req.getSession();
		session.setAttribute("username", username);
		session.setAttribute("email", email);
		session.setAttribute("password", password);
		session.setAttribute("city", city);
		session.setAttribute("mobile", mobile);
		session.setAttribute("otp", otp);

		// Send Email
		EmailUtil.sendEmail(email, otp);

		// Redirect to OTP page
		res.sendRedirect("verifyOtp.html");
	}
}