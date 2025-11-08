<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Ошибка</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<@menu/>
<div class="container py-5">
    <div class="alert alert-danger text-center">
        <h2>⚠ Произошла ошибка</h2>
        <p>${errorMessage!''}</p>
        <a href="/welcome" class="btn btn-primary mt-3">Вернуться на главную</a>
    </div>
</div>
</body>
</html>
