
    <%@ page isELIgnored="false" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>

 <a href="home">Back</a>
 <a href="taskAddForm">Add Task</a>

<h1 >Your Task List</h1>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Status</th>
        <th>Due Date</th>
        <th>Actions</th>
        <th>Update</th>
        <th>Delete</th>
    </tr>
    <c:forEach var="task" items="${list}">
        <tr>
            <td>${task.id}</td>
            <td>${task.title}</td>
            <td>${task.description}</td>
            <td>${task.status}</td>
            <td>${task.dueDate}</td>
            <td> <a href="view/${task.getId()}">view</a> </td>
            <td> <a href="edit/${task.getId()}">edit</a> </td>
            <td> <a href="delete/${task.getId()}">delete</a> </td>
        </tr>
    </c:forEach>
</table>


</body>





</html>