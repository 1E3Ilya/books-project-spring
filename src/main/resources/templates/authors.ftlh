<#-- authors-list.ftlh -->
<#include "menu.ftlh">

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Наши авторы</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .author-card {
            transition: transform 0.3s, box-shadow 0.3s;
            height: 100%;
        }
        .author-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 0.25rem 0.75rem rgba(0, 0, 0, 0.1);
            cursor: pointer;
        }
        .author-photo {
            height: 250px;
            object-fit: contain;
            padding: 20px;
            border-radius: 50% !important;
        }
        .birth-date {
            font-size: 0.9rem;
            color: #6c757d;
        }
        .books-count {
            position: absolute;
            top: 15px;
            left: 15px;
            background: rgba(108, 117, 125, 0.9);
            color: white;
        }
    </style>
</head>
<body class="bg-light">
<@menu/>

<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1 class="display-5 fw-bold">Авторы</h1>
    </div>
    <#if authors?size == 0>
        <div class="alert alert-info text-center">
            Авторы пока не добавлены
        </div>
    <#else>
        <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 row-cols-xl-4 g-4">
            <#list authors as author>
                <div class="col">
                    <a href="/authors/${author.id}" class="text-decoration-none text-dark">
                        <div class="card author-card h-100 border-0 shadow-sm position-relative">
                            <!-- Количество книг -->
                            <#if author.booksCount??>
                                <span class="badge books-count rounded-pill px-3 py-2">
                                    ${author.booksCount}
                                </span>
                            </#if>

                            <!-- Фото автора -->
                            <img src="${author.photoUrl!"/default-author.png"}"
                                 alt="${author.firstName} ${author.lastName}"
                                 class="author-photo card-img-top">

                            <!-- Информация -->
                            <div class="card-body text-center">
                                <h3 class="card-title mb-2">
                                    ${author.fullName}
                                </h3>

                                <#if author.birthDate??>
                                    <div class="birth-date mb-3">
                                        ${author.birthDate}
                                    </div>
                                </#if>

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