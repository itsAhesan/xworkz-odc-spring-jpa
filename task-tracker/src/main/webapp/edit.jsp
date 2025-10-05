 <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
     <%@ page isELIgnored="false" %>

<html>
<body>

 <a href="/task-tracker/home">Back</a> |
<a href="/task-tracker/taskList">List Task</a> |
<a href="/task-tracker/taskAddForm">Add Task</a>  |
<a href="/task-tracker/taskList">Back</a>

 <h1>Task Update</h1>
      <form action="/task-tracker/taskUpdate" method="post">

        ID:<input type="text" name="id" value="${task.id}" readonly>
      	Title:<input type="text"  name="title" value="${task.title}">
      	Description:<input type="text"  name="description" value="${task.description}">
	    Status:<input type="text"  name="status" value="${task.status}">
	    Due Date:<input type="date" name="dueDate" value="${task.dueDate}">

	    <button type="submit">Update</button>

      </form>

</body>
</html>