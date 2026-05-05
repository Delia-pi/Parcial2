<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Médicos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">

<div class="d-flex justify-content-between mb-4">
    <h2>👨‍⚕️ Médicos</h2>
    <a href="/medicos/new" class="btn btn-success">Nuevo Médico</a>
</div>

<table class="table table-bordered table-striped">
    <thead class="table-dark">
        <tr>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Especialidad</th>
            <th>Acciones</th>
        </tr>
    </thead>

    <tbody>
        <c:forEach var="m" items="${medicos}">
            <tr>
                <td>${m.nombre}</td>
                <td>${m.apellido}</td>
                <td>${m.especialidad}</td>
                <td>
                    <a href="/medicos/edit/${m.medicoId}" class="btn btn-warning btn-sm">Editar</a>
                    <a href="/medicos/delete/${m.medicoId}" class="btn btn-danger btn-sm">Eliminar</a>
                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>