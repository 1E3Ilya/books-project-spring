<#import "/spring.ftl" as spring/>
<#include "menu.ftlh" />
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Регистрация</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<@menu/>
<body class="bg-light">
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-body">
                    <h2 class="card-title text-center mb-4">Вход</h2>

                    <form action="<@spring.url '/login'/>" method="post">
                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <input type="email" class="form-control" name="username" placeholder="example@mail.com" required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label">Пароль</label>
                            <input type="password" class="form-control" name="password" placeholder="Пароль" required>
                        </div>


                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary">Войти</button>
                        </div>

                    </form>

                    <#if message??>
                        <div class="alert alert-success" role="alert">
                            ${message}
                        </div>
                    </#if>

                    <#if error??>
                        <div class="alert alert-danger" role="alert">
                            ${error}
                        </div>
                    </#if>
                    <a href="/auth/forgot-password">Забыли пароль?</a>

                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>