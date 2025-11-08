<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Все форумы</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .forum-card {
            transition: transform 0.2s;
            border-left: 4px solid #0d6efd;
        }
        .forum-card:hover {
            transform: translateX(5px);
            cursor: pointer;
        }
    </style>
</head>
<body class="bg-light">
<@menu/>

<div class="container py-5">
    <!-- Шапка с кнопкой -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1 class="display-5 fw-bold">Форумы</h1>
        <#if user??>
            <a href="/forum/new" class="btn btn-primary">
                <i class="bi bi-plus-lg"></i> Новый форум
            </a>
        </#if>
    </div>

    <!-- Список форумов -->
    <div class="row g-4">
        <#list forums as forum>
            <div class="col-12">
                <a href="/forums/${forum.id}" class="text-decoration-none text-dark">
                    <div class="card forum-card shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">${forum.title}</h5>
                            <div class="text-muted small">
                                Автор: ${forum.author.fullName}
                                <span class="ms-2">${forum.createdAt}</span>
                            </div>
                        </div>
                    </div>
                </a>
            </div>
        <#else>
            <div class="col-12 text-center text-muted">
                Пока нет форумов
            </div>
        </#list>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>