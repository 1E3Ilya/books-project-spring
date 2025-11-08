<#include "menu.ftlh" />
<!DOCTYPE html>
<html lang="ru" xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${book.title} - Детали книги</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .book-cover {
            max-height: 600px;
            object-fit: contain;
            transition: transform 0.3s;
        }
        .book-cover:hover {
            transform: scale(1.03);
        }
        .genre-badge {
            background-color: #6f42c1;
            font-size: 1.1rem;
        }
        .author-link {
            text-decoration: none;
            border-bottom: 2px dotted #0d6efd;
        }
    </style>
</head>
<@menu/>
<body class="bg-light">
<div class="container py-5">
    <div class="row g-5">
        <div class="col-lg-4">
            <div class="card border-0 shadow-lg h-100">
                <img src="${book.imageUrl}"
                     alt="Обложка книги ${book.title}"
                     class="card-img-top book-cover p-3">
            </div>
        </div>

        <div class="col-lg-8">
            <div class="card border-0 shadow-sm h-100">
                <div class="card-body">

                    <h1 class="display-4 fw-bold mb-3 text-primary">${book.title}</h1>

                    <div class="d-flex align-items-center mb-4">
                        <span class="me-2">📖 Автор:</span>
                        <a href="/authors/${book.author.id}"
                           class="h4 author-link text-dark">${book.author.fullName}</a>
                    </div>

                    <div class="mb-4">
                        <span class="badge genre-badge rounded-pill p-3">${book.genre}</span>
                    </div>

                    <div class="mb-4">
                        <h3 class="h4 text-muted mb-3">О книге</h3>
                        <p class="lead fs-5 text-secondary">${book.description}</p>
                    </div>

                    <div class="mt-auto">
                        <ul class="list-group list-group-flush">
                            <#if book.publishDate??>
                                <li class="list-group-item">
                                    📅 Год издания: ${book.publishDate}
                                </li>
                            </#if>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="mt-5">
        <h2 class="mb-4">Отзывы</h2>

        <#if reviews?? && reviews?size gt 0>
            <ul class="list-group mb-4" id="review-list">
                <#list reviews as review>
                    <li class="list-group-item d-flex justify-content-between align-items-start" data-review-id="${review.id}">
                        <div class="ms-2 me-auto">
                            <div class="fw-bold">${review.user.fullName}</div>
                            <p class="mb-1 review-text">${review.text}</p>
                            <form class="edit-form d-none mt-2">
                                <div class="input-group">
                                    <input type="text" class="form-control edit-input" value="${review.text}">
                                    <button type="submit" class="btn btn-success">💾</button>
                                    <button type="button" class="btn btn-secondary cancel-edit-btn">✖</button>
                                </div>
                            </form>

                            <small class="text-muted">${review.createdAt}</small>
                        </div>
                        <#if user?? && review.user.id == user.id>
                            <div class="btn-group btn-group-sm" role="group">
                                <button class="btn btn-outline-secondary edit-review-btn">✏</button>
                                <button class="btn btn-outline-danger delete-review-btn"
                                        data-review-id="${review.id}"
                                        data-book-id="${book.id}">🗑</button>
                            </div>
                        </#if>
                    </li>
                </#list>
            </ul>
        <#else>
            <p class="text-muted">Пока нет отзывов. Будьте первым!</p>
        </#if>

        <#if user??>
            <form id="review-form" class="mt-4">
                <div class="mb-3">
                    <label for="review-content" class="form-label">Ваш отзыв:</label>
                    <textarea class="form-control" id="review-content" rows="3" required></textarea>
                </div>
                <button type="submit" class="btn btn-primary">Отправить</button>
            </form>
        <#else>
            <p class="text-muted">Войдите, чтобы оставить отзыв.</p>
        </#if>
    </div>


    <div class="mt-4 text-center">
        <a href="/books" class="btn btn-lg btn-outline-primary px-5">
            ← Назад к списку
        </a>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    const bookId = ${book.id};

    document.getElementById("review-form")?.addEventListener("submit", function (e) {
        e.preventDefault();
        const content = document.getElementById("review-content").value.trim();
        if (!content) return;

        fetch(`/api/books/${book.id}/reviews`, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify({text: content})
        }).then(res => location.reload());
    });

    document.querySelectorAll(".delete-review-btn").forEach(btn => {
        btn.addEventListener("click", function () {
            const reviewId = this.dataset.reviewId;

            fetch(`/api/books/${book.id}/reviews/`+reviewId, {
                method: "DELETE"
            }).then(res => location.reload());
        });
    });

    document.querySelectorAll(".edit-review-btn").forEach(btn => {
        btn.addEventListener("click", function () {
            const li = this.closest("li");
            li.querySelector(".review-text").classList.add("d-none");
            li.querySelector(".edit-form").classList.remove("d-none");
        });
    });

    document.querySelectorAll(".cancel-edit-btn").forEach(btn => {
        btn.addEventListener("click", function () {
            const li = this.closest("li");
            li.querySelector(".edit-form").classList.add("d-none");
            li.querySelector(".review-text").classList.remove("d-none");
        });
    });

    document.querySelectorAll(".edit-form").forEach(form => {
        form.addEventListener("submit", function (e) {
            e.preventDefault();
            const li = this.closest("li");
            const id = li.dataset.reviewId;
            const input = form.querySelector(".edit-input");
            const newText = input.value.trim();

            if (!newText) return;

            fetch(`/api/books/${book.id}/reviews/` + id, {
                method: "PUT",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify({text: newText})
            }).then(res => location.reload());
        });
    });



</script>

</body>
</html>