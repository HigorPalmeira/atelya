<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="br.com.atelya.model.Caixa" %>
<%@ page import="java.util.ArrayList" %>   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Atelya - Caixas</title>
</head>
<body>

	<main>
	
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Categoria</th>
					<th>Tipo</th>
					<th>Status</th>
					<th>Valor (R$)</th>
					<th>Data</th>
				</tr>
			</thead>
			
			<tbody>
			
				<c:forEach items="${listaCaixas}" var="caixa"> 
					<tr>
						<td><a href="${pageContext.request.contextPath}/CaixaController?id=${caixa.id}">${String.format("#CX-%03d", caixa.id)}</a></td>
						<td>${caixa.categoriaCaixa.nome}</td>
						<td>${caixa.tipo.tipoCaixa}</td>
						<td>${caixa.status.statusCaixa}</td>
						<td>${String.format("R$ %.2f", caixa.valor)}</td>
						<td>${caixa.data}</td>
					</tr>
				</c:forEach>
			
			</tbody>
			
		</table>
		
	</main>

</body>
</html>