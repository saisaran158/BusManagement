<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="MainServlet" method="post">
		<p>Enter Source:</p>
		<input type="text" name="source" />
		<p>Enter Destination:</p>
		<input type="text" name="destination" /> 
		<input type="hidden" name="operation" value="viewSchedule">
		<button type="submit">Search Schedule</button>
	</form>
</body>
</html>