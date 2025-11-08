<#include "menu.ftlh">

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Каталог книг</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .book-card {
            transition: transform 0.3s, box-shadow 0.3s;
            height: 100%;
        }
        .book-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 0.5rem 1rem rgba(0, 0, 0, 0.15);
            cursor: pointer;
        }
        .book-cover {
            height: 300px;
            object-fit: contain;
            padding: 15px;
        }
        .genre-badge {
            position: absolute;
            top: 10px;
            right: 10px;
        }
    </style>
</head>
<body class="bg-light">
<@menu/>

<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1 class="display-5 fw-bold">Каталог книг</h1>
    </div>
    <#if books?size == 0>
        <div class="alert alert-info text-center">
            Книг пока нет в каталоге
        </div>
    <#else>
        <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
            <#list books as book>
                <div class="col">
                    <a href="/books/${book.id}" class="text-decoration-none text-dark">
                        <div class="card book-card h-100 border-0 shadow-sm">
                            <!-- Бейдж жанра -->
                            <span class="badge bg-success genre-badge">${book.genre}</span>

                            <!-- Обложка -->
                            <img src="${book.imageUrl}"
                                 alt="Обложка ${book.title}"
                                 class="book-cover card-img-top">

                            <!-- Тело карточки -->
                            <div class="card-body">
                                <h5 class="card-title mb-3">${book.title}</h5>
                                <p class="card-subtitle text-muted">
                                    Автор:
                                    <span class="fw-medium">${book.author.fullName}</span>
                                </p>
                            </div>
                        </div>
                    </a>
                </div>
            </#list>
        </div>
    </#if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>