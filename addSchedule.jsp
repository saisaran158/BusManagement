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
	<h1>Enter Book Details</h1>
	<p>Source:</p>
	<input type="text" name="source" />
	<p>Destination:</p>
	<input type="text" name="destination" />
	<p>Start time:</p>
	<input type="text" name="stime" />
	<p>Arrival time:</p>
	<input type="text" name="atime" />
	<button type="submit">Create Schedule</button>
	<input type="hidden" name="operation" value="newSchedule">
</form>
</body>
</html>