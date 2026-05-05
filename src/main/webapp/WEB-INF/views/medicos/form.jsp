<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Formulario Médico</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">

<h2 class="mb-4">🩺 Formulario Médico</h2>

<c:choose>
    <c:when test="${medico.medicoId != null}">
        <form action="/medicos/edit/${medico.medicoId}" method="post">
    </c:when>
    <c:otherwise>
        <form action="/medicos/new" method="post">
    </c:otherwise>
</c:choose>

<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

<div class="mb-3">
    <label>Nombre</label>
    <input type="text" class="form-control" name="nombre"
           value="${medico.nombre}" required>
</div>

<div class="mb-3">
    <label>Apellido</label>
    <input type="text" class="form-control" name="apellido"
           value="${medico.apellido}" required>
</div>

<div class="mb-3">
    <label>Especialidad</label>
    <input type="text" class="form-control" name="especialidad"
           value="${medico.especialidad}">
</div>

<button class="btn btn-success">Guardar</button>
<a href="/medicos" class="btn btn-secondary">Cancelar</a>

</form>

</body>
</html>>