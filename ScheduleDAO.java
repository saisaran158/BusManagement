package com.wipro.bus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;

public class ScheduleDAO {

	public String createSchedule(ScheduleBean scheduleBean) {
		try {
		Connection con=DBUtil.getDBConnection();
		PreparedStatement ps=con.prepareStatement("INSERT INTO SCHEDULE_TBL VALUES(?,?,?,?,?)");
		ps.setString(1, scheduleBean.getScheduleId());
		ps.setString(2, scheduleBean.getSource());
		ps.setString(3, scheduleBean.getDestination());
		ps.setString(4, scheduleBean.getStartTime());
		ps.setString(5, scheduleBean.getArrivalTime());
		int a=ps.executeUpdate();
		if(a!=0) {
		return "SUCCESS";
		}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return "FAILED";
	}
	public String generateID(String source, String destination) {
		String ID="";
		try {
		ID+=source.substring(0,2);
		ID+=destination.substring(0,2);
		Connection con=DBUtil.getDBConnection();
		PreparedStatement ps=con.prepareStatement("SELECT SCHEDULE_SEQ.NEXTVAL FROM DUAL");
		ResultSet rs=ps.executeQuery();
		ID=ID.toUpperCase();
		if(rs.next()) {
			int z=rs.getInt(1);
			String y=String.valueOf(z);
			ID+=y;
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return ID;
	}
	public ArrayList<ScheduleBean>viewSchedule(String source,String destination){
		ArrayList<ScheduleBean> arr=new ArrayList<>();
		try {
			Connection con=DBUtil.getDBConnection();
			PreparedStatement ps=con.prepareStatement("SELECT * FROM SCHEDULE_TBL WHERE SOURCE=? AND DESTINATION=?");
			ps.setString(1, source);
			ps.setString(2, destination);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				ScheduleBean sb=new ScheduleBean(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5));
				arr.add(sb);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return arr;
	}

}
