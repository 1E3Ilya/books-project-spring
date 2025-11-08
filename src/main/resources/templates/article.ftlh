<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>${article.title}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<@menu/>
<div class="container py-5">
    <a href="/articles" class="btn btn-link mb-4">&larr; Назад ко всем статьям</a>

    <div class="card shadow-sm">
        <div class="card-body">
            <h1 class="card-title mb-3">${article.title}</h1>
            <h6 class="card-subtitle mb-2 text-muted">Автор: ${article.author}</h6>

            <hr>

            <p class="card-text fs-5">
                ${article.content}
            </p>

            <div class="d-flex align-items-center justify-content-between mt-4">
                <div id="like-container"
                     data-article-id="${article.id}"
                     data-user-logged-in="${user?has_content?string("true", "false")}">
                    <button id="like-btn" class="btn btn-outline-danger">
                        ❤ <span id="like-count">${article.countOfLikes}</span>
                    </button>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
<script>
    document.addEventListener("DOMContentLoaded", () => {
        const likeBtn = document.getElementById("like-btn");
        const likeCount = document.getElementById("like-count");
        const container = document.getElementById("like-container");

        const isLoggedIn = container.dataset.userLoggedIn === "true";

        if (!isLoggedIn) {
            likeBtn.disabled = true;
            likeBtn.title = "Войдите в аккаунт, чтобы поставить лайк";
            return;
        }

        likeBtn.addEventListener("click", (e) => {
            e.preventDefault();

            fetch(`/api/articles/${article.id}/like`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                }
            })
                .then(res => res.json())
                .then(data => {
                    likeCount.textContent = data.likesCount;
                    if (data.liked) {
                        likeBtn.classList.remove("btn-outline-danger");
                        likeBtn.classList.add("btn-danger");
                    } else {
                        likeBtn.classList.remove("btn-danger");
                        likeBtn.classList.add("btn-outline-danger");
                    }
                })
                .catch(console.error);
        });
    });
</script>


</html>
