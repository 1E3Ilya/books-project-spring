<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>${forum.title} - Форум</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .message-card {
            border-left: 3px solid #0d6efd;
            background-color: #f8f9fa;
            transition: transform 0.2s;
        }
        .message-card:hover {
            transform: translateX(5px);
        }
        .message-author-avatar {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            object-fit: cover;
        }
    </style>
</head>
<body class="bg-light">
<@menu/>

<div class="container py-5">
    <!-- Заголовок форума -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h1 class="display-5 fw-bold">${forum.title}</h1>
            <div class="text-muted small">
                Создал: ${forum.author.fullName}
                <span class="ms-2">${forum.createdAt}</span>
            </div>
        </div>
        <#if user??>
            <a href="#new-message-form" class="btn btn-primary">
                <i class="bi bi-chat-dots"></i> Новое сообщение
            </a>
        </#if>
    </div>

    <!-- Список сообщений -->
    <div class="row g-3 mb-5">
        <#if forum.messages?size == 0>
            <div class="col-12 text-center text-muted py-4">
                Пока нет сообщений. Будьте первым!
            </div>
        <#else>
            <#list forum.messages as message>
                <div class="col-12">
                    <div class="card message-card shadow-sm mb-3">
                        <div class="card-body">
                            <div class="d-flex align-items-start gap-3">
                                <!-- Аватар автора -->
                                <img src="${message.messageAuthor.avatarUrl!'/default-avatar.png'}"
                                     class="message-author-avatar"
                                     alt="Аватар">

                                <div class="flex-grow-1">
                                    <!-- Заголовок сообщения -->
                                    <div class="d-flex justify-content-between align-items-center mb-2">
                                        <div>
                                            <span class="fw-medium">${message.messageAuthor.fullName}</span>
                                            <span class="text-muted small ms-2">
                                                ${message.createdAt}
                                            </span>
                                        </div>
                                        <#if user?? && user.id == message.messageAuthor.id>
                                            <div class="dropdown">
                                                <button class="btn btn-link text-muted p-0"
                                                        type="button"
                                                        data-bs-toggle="dropdown">
                                                    <i class="bi bi-three-dots"></i>
                                                </button>
                                            </div>
                                        </#if>
                                    </div>

                                    <div class="mb-2">
                                        ${message.content}
                                    </div>

                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </#list>
        </#if>
    </div>
    <#if user??>
        <div class="card border-0 shadow-sm" id="new-message-form">
            <div class="card-body">
                <form action="/forums/${forum.id}/message" method="post">
                    <div class="mb-3">
                        <label class="form-label">Новое сообщение</label>
                        <textarea class="form-control"
                                  name="content"
                                  rows="4"
                                  required
                                  placeholder="Напишите ваше сообщение..."></textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-send"></i> Отправить
                    </button>
                </form>
            </div>
        </div>
    <#else>
        <div class="alert alert-info text-center">
            <a href="/login" class="text-decoration-none">Войдите</a>, чтобы оставлять сообщения
        </div>
    </#if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>