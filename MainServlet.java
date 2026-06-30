package com.wipro.bus.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	public String addSchedule(HttpServletRequest request) {
		String res = "";
		try {
			ScheduleBean sb = new ScheduleBean();
			sb.setSource(request.getParameter("source"));
			sb.setDestination(request.getParameter("destination"));
			sb.setStartTime(request.getParameter("stime"));
			sb.setArrivalTime(request.getParameter("atime"));

			Administrator aa = new Administrator();
			res = aa.addSchedule(sb);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request) {
		ArrayList<ScheduleBean> arr = new ArrayList<>();
		try {
			Administrator aa = new Administrator();
			arr = aa.viewSchedule(request.getParameter("source"), request.getParameter("destination"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arr;
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		if("newSchedule".equals(request.getParameter("operation"))){
			String res = addSchedule(request);
			if("SUCCESS".equals(res)) {
				RequestDispatcher rd1 = request.getRequestDispatcher("/success.jsp");
				rd1.forward(request, response);
			} else {
				RequestDispatcher rd2 = request.getRequestDispatcher("/errorInserting.html");
				rd2.forward(request, response);
			}
		}
		else if("viewSchedule".equals(request.getParameter("operation"))) {
			ArrayList<ScheduleBean> arr = viewSchedule(request);
			request.setAttribute("lists", arr);
			RequestDispatcher rd3 = request.getRequestDispatcher("/displaySchedule.jsp");
			rd3.forward(request, response);
		}
	}

}
