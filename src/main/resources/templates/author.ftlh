<#include "menu.ftlh">

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${author.fullName} - Профиль автора</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .author-photo {
            width: 100%;
            max-height: 500px;
            object-fit: contain;
            border-radius: 1rem;
        }
        .bio-block {
            background: rgba(248, 249, 250, 0.8);
            border-radius: 1rem;
            backdrop-filter: blur(10px);
        }
        .book-card {
            transition: transform 0.3s;
        }
        .book-card:hover {
            transform: translateY(-5px);
        }
        .age-badge {
            background: #e83e8c;
            font-size: 1.1rem;
        }
    </style>
</head>
<body class="bg-light">
<@menu/>

<div class="container py-5">

    <div class="row g-5">
        <!-- Фото и основная информация -->
        <div class="col-lg-4">
            <div class="card border-0 shadow-lg h-100">
                <img src="${author.photoUrl!"/default-author.png"}"
                     alt="${author.fullName}"
                     class="author-photo card-img-top p-3">

                <div class="card-body text-center">
                    <h1 class="display-5 fw-bold mb-3">
                        ${author.fullName}
                    </h1>

                    <div class="d-flex justify-content-center gap-3 mb-4">
                        <#if author.birthDate??>
                            <div class="d-flex align-items-center">
                                <span class="badge age-badge rounded-pill p-2">
                                    ${author.birthDate}
                                    <#if author.age??>
                                        (${author.age} лет)
                                    </#if>
                                </span>
                            </div>
                        </#if>

                        <#if author.booksCount??>
                            <div class="d-flex align-items-center">
                                <span class="badge bg-success rounded-pill p-2">
                                    Книг: ${author.booksCount}
                                </span>
                            </div>
                        </#if>
                    </div>

                    <#if author.country??>
                        <div class="mb-3">
                            Страна: ${author.country}
                        </div>
                    </#if>
                </div>
            </div>
        </div>

        <!-- Биография и книги -->
        <div class="col-lg-8">
            <!-- Блок биографии -->
            <#if author.bio?has_content>
                <div class="card border-0 shadow-sm mb-5 bio-block">
                    <div class="card-body">
                        <h2 class="h3 text-primary mb-4">Биография</h2>
                        <div class="lead fs-5 line-clamp-10">
                            ${author.bio}
                        </div>
                    </div>
                </div>
            </#if>

            <!-- Книги автора -->
            <div>
                <h3 class="h2 mb-4">Книги автора</h3>
                <div class="row row-cols-1 row-cols-md-2 g-3">
                    <#if books?? && books?size gt 0>
                        <#list books as book>
                            <div class="col">
                                <a href="/books/${book.id}" class="text-decoration-none text-dark">
                                    <div class="card book-card h-100 border-0 shadow-sm d-flex flex-column">
                                        <img src="${book.imageUrl}"
                                             alt="Обложка ${book.title}"
                                             class="card-img-top"
                                             style="height: 200px; object-fit: cover; padding: 15px;">
                                        <div class="card-body d-flex flex-column">
                                            <h5 class="card-title">${book.title}</h5>
                                            <p class="text-muted">${book.genre}</p>
                                            <div class="mt-auto">
                                                <#if book.publishDate??>
                                                    <small class="text-secondary">${book.publishDate}</small>
                                                </#if>
                                            </div>
                                        </div>
                                    </div>
                                </a>
                            </div>
                        </#list>
                    <#else>
                        <div class="col-12">
                            <div class="alert alert-info">
                                😕 У автора пока нет книг в каталоге
                            </div>
                        </div>
                    </#if>
                </div>
            </div>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>