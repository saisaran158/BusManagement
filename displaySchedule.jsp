<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.wipro.bus.bean.ScheduleBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	ArrayList<ScheduleBean> arr = (ArrayList<ScheduleBean>) request.getAttribute("lists");
	if (arr == null) {
	%>
	<p>No Matching Schedules exists! Please try again!</p>
	<%
	} else {
	%>
	<table border="1">
		<thead>
			<tr>
				<th>Schedule ID</th>
				<th>Source</th>
				<th>Destination</th>
				<th>Start Time</th>
				<th>End time</th>
			</tr>
		</thead>
		<tbody>
			<%
			for (ScheduleBean item : arr) {
			%>
			<tr>
				<td><%=item.getScheduleId()%></td>
				<td><%=item.getSource()%></td>
				<td><%=item.getDestination()%></td>
				<td><%=item.getStartTime()%></td>
				<td><%=item.getArrivalTime()%></td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>
	<%
	}
	%>


</body>
</html>