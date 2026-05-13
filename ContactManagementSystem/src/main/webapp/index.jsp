<!DOCTYPE html>
<html>
<head>
<style>
body { font-family: Arial; margin:0; text-align:center; }

.home {
    background:#222;
    color:white;
    padding:100px;
    font-size:40px;
    cursor:pointer;
}

.nav { display:none; }

.nav div {
    padding:20px;
    color:white;
    cursor:pointer;
}

.add { background:red; }
.search { background:blue; }
.update { background:green; }
.delete { background:purple; }

.form { display:none; padding:20px; }
</style>

<script>
function showSection() {
    document.getElementById("home").style.display="none";
    document.getElementById("nav").style.display="block";
}

function showForm(id) {
    document.querySelectorAll('.form').forEach(f => f.style.display='none');
    document.getElementById(id).style.display='block';
}
</script>
</head>

<body>

<div id="home" class="home" onclick="showSection()">
Contact Management System<br>
<small>Click to Continue</small>
</div>

<div id="nav" class="nav">
<div class="add" onclick="showForm('addForm')">Add</div>
<div class="search" onclick="showForm('searchForm')">Search</div>
<div class="update" onclick="showForm('updateForm')">Update</div>
<div class="delete" onclick="showForm('deleteForm')">Delete</div>
</div>

<%
String msg = (String) request.getAttribute("message");
if (msg != null) {
%>
<h2 style="color:green;"><%= msg %></h2>
<% } %>

<%
String result = (String) request.getAttribute("result");
if (result != null) {
%>
<h3><%= result %></h3>
<% } %>

<div id="addForm" class="form">
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="add">
Name:<input name="name"><br>
Phone:<input name="phone"><br>
Email:<input name="email"><br>
<button>Add</button>
</form>
</div>

<div id="searchForm" class="form">
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="search">
Name:<input name="name"><br>
<button>Search</button>
</form>
</div>

<div id="updateForm" class="form">
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="update">
Name:<input name="name"><br>
Phone:<input name="phone"><br>
Email:<input name="email"><br>
<button>Update</button>
</form>
</div>

<div id="deleteForm" class="form">
<form method="post" action="ContactServlet">
<input type="hidden" name="action" value="delete">
Name:<input name="name"><br>
<button>Delete</button>
</form>
</div>

</body>
</html>