<%@ page language="java" contentType="text/html; charset=UTF-8" 
	pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Atelya</title>
</head>
<body>

	<h1>Atelya</h1>
	
	<a href="${pageContext.request.contextPath}/CorController">Cor</a>
	
	<form action="./CorController" method="POST">
		
		<input type="hidden" name="action" value="add">
		
		<label>Nome:</label>
		<input type="text" name="nome" required>
		
		<label>Descricao:</label>
		<input type="text" name="descricao" required>
		
		<button type="submit">Cadastrar</button>
		
	</form>

</body>
</html>