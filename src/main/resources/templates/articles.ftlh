<#include "menu.ftlh">

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Список статей</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<@menu/>
<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h1 class="display-5 fw-bold">
            <#if recommended?? && recommended>
                Рекомендованные статьи
            <#else>
                Все статьи
            </#if>
        </h1>

        <#if user??>
            <div class="mb-4">
                <#if recommended?? && recommended>
                    <a href="/articles" class="btn btn-outline-primary">
                        Все статьи
                    </a>
                <#else>
                    <a href="/articles/recommended" class="btn btn-outline-primary">
                        Рекомендованные статьи
                    </a>
                </#if>
            </div>
        </#if>

        <div>
            <a href="/articles?sort=asc" class="btn btn-outline-secondary btn-sm <#if sort?? && sort == "asc">active</#if>">
                По возрастанию
            </a>
            <a href="/articles?sort=desc" class="btn btn-outline-secondary btn-sm <#if sort?? && sort == "desc">active</#if>">
                По убыванию
            </a>
        </div>
    </div>

    <div class="list-group">
        <#list articles as article>
            <a href="/articles/${article.id}" class="list-group-item list-group-item-action py-4">
                <div class="d-flex w-100 justify-content-between">
                    <h5 class="mb-1">${article.title}</h5>
                    <small class="text-muted">👍 ${article.countOfLikes} лайков</small>
                </div>
                <p class="mb-1 text-muted">Автор: ${article.author}</p>
            </a>
        </#list>
    </div>
</div>

</body>
</html>
