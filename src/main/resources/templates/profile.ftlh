<#include "menu.ftlh">

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Профиль ${user.firstName!''} ${user.lastName!''}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .profile-avatar {
            width: 200px;
            height: 200px;
            object-fit: cover;
            border: 3px solid #fff;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
        }
        .gradient-bg {
            background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
        }
    </style>
</head>
<body class="gradient-bg">
<@menu/>

<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-5">
        <h1 class="display-5 fw-bold">Профиль</h1>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#editProfileModal">
            <i class="bi bi-pencil-square"></i> Редактировать
        </button>
    </div>

    <div class="modal fade" id="editProfileModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Редактирование профиля</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <form action="/profile/edit" method="post" enctype="multipart/form-data">
                    <div class="modal-body">
                        <div class="mb-3">
                            <label class="form-label">Имя</label>
                            <input type="text" class="form-control" name="firstName" value="${user.firstName!''}">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Фамилия</label>
                            <input type="text" class="form-control" name="lastName" value="${user.lastName!''}">
                        </div>
                        <div class="mb-3">
                            <label class="form-label">О себе</label>
                            <textarea class="form-control" name="aboutMe">${user.aboutMe!''}</textarea>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Аватар</label>
                            <input type="file" class="form-control" name="avatar">
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="submit" class="btn btn-primary">Сохранить</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <div class="row g-5">
        <div class="col-lg-4">
            <div class="card border-0 shadow-sm text-center p-4 position-relative">
                <div class="position-relative">
                    <img src="${user.avatarUrl!'/default-avatar.png'}"
                         alt="Аватар"
                         class="profile-avatar rounded-circle mb-3">
                </div>

                <h2 class="h3 mb-3">
                    ${user.firstName!''} ${user.lastName!''}
                </h2>

                <div class="d-flex flex-column gap-2">
                    <div class="text-muted">
                        <i class="bi bi-envelope me-2"></i>
                        ${user.email}
                    </div>
                    <#if user.registrationDate??>
                        <div class="text-muted">
                            <i class="bi bi-calendar-check me-2"></i>
                            Дата регистрации: ${user.registrationDate}
                        </div>
                    </#if>
                    <#if user.aboutMe?? && user.aboutMe?has_content>
                        <div class="text-muted mt-3">
                            <h5 class="mb-2">О себе:</h5>
                            <div class="bg-light p-3 rounded-2">
                                ${user.aboutMe}
                            </div>
                        </div>
                    </#if>
                </div>
            </div>
        </div>

        <div class="col-lg-8">
            <div class="row row-cols-2 row-cols-md-3 g-4 mb-5">
                <div class="col">
                    <div class="card border-0 shadow-sm h-100 text-center p-3">
                        <div class="card-body">
                            <h3 class="h5">${user.forums?size}</h3>
                            <p class="text-muted small mb-0">Создано форумов</p>
                        </div>
                    </div>
                </div>
                <div class="col">
                    <div class="card border-0 shadow-sm h-100 text-center p-3">
                        <div class="card-body">
                            <h3 class="h5">${user.messages?size}</h3>
                            <p class="text-muted small mb-0">Написано сообщений</p>
                        </div>
                    </div>
                </div>
                <div class="col">
                    <div class="card border-0 shadow-sm h-100 text-center p-3">
                        <div class="card-body">
                            <h3 class="h5">${0}</h3>
                            <p class="text-muted small mb-0">Написано отзывов</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>