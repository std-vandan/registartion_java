<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<head>
    <title>User Registration</title>
</head>
<body>
<h2>User Registration Form</h2>

<form action="register" method="post">
    Name: <input type="text" name="name"><br><br>
    Address: <textarea name="address"></textarea><br><br>
    Age: <input type="text" name="age"><br><br>

    Gender:
    <input type="radio" name="gender" value="Male">Male
    <input type="radio" name="gender" value="Female">Female<br><br>

    City:
    <select name="city">
        <option value="">Select City</option>
        <option value="Ahmedabad">Ahmedabad</option>
        <option value="Surat">Surat</option>
        <option value="Rajkot">Rajkot</option>
    </select><br><br>

    <input type="submit" value="Register">
</form>

<font color="red">
    ${error}
</font>

</body>
</html>
