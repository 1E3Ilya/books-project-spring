<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Создание форума</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<@menu/>
<body class="bg-light">
<div class="container mt-5">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            <h3 class="mb-0">Создать новый форум</h3>
        </div>
        <div class="card-body">
            <form action="/forums/create" method="post">
                <div class="mb-3">
                    <label for="title" class="form-label">Название форума</label>
                    <input type="text" class="form-control" id="title" name="title" placeholder="Введите название" required>
                </div>

                <div class="form-check mb-3">
                    <input class="form-check-input" type="checkbox" id="closed" name="closed">
                    <label class="form-check-label" for="closed">
                        Закрыт
                    </label>
                </div>

                <button type="submit" class="btn btn-success">Создать форум</button>
                <a href="/forums" class="btn btn-secondary">Отмена</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
