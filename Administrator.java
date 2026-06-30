package com.wipro.bus.service;

import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;

public class Administrator {

	public String addSchedule(ScheduleBean scheduleBean) throws InvalidInputException{
		if(scheduleBean==null) {
			throw new InvalidInputException();
		}
		if(scheduleBean.getSource()==null || scheduleBean.getDestination()==null) {
			throw new InvalidInputException();
		}
		if(scheduleBean.getSource().length()<2 || scheduleBean.getDestination().length()<2) {
			throw new InvalidInputException();
		}
		if(scheduleBean.getSource().equalsIgnoreCase(scheduleBean.getDestination()))
		{
		    return "Source and Destination are same";
		}
		ScheduleDAO sd=new ScheduleDAO();
		String ID=sd.generateID(scheduleBean.getSource(), scheduleBean.getDestination());
		scheduleBean.setScheduleId(ID);
		String result=sd.createSchedule(scheduleBean);
		return result;
	}
	public ArrayList<ScheduleBean> viewSchedule(String source,String destination) throws InvalidInputException{
		if(source==null || destination==null) {
			return null;
		}
		if(source.equalsIgnoreCase(destination))
		{
		    return null;
		}
		ScheduleDAO sd=new ScheduleDAO();
		return sd.viewSchedule(source, destination);
	}
}
