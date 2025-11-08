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
                    <h2 class="card-title text-center mb-4">Регистрация</h2>

                    <@spring.bind "registrationFormDto"/>
                    <form action="<@spring.url '/registration'/>" method="post">

                        <div class="mb-3">
                            <label class="form-label">Имя</label>
                            <@spring.formInput "registrationFormDto.firstName" 'class="form-control" placeholder="Введите имя" required' "text"/>
                            <@spring.showErrors "<br>" "error-message"/>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Фамилия</label>
                            <@spring.formInput "registrationFormDto.secondName" 'class="form-control" placeholder="Введите фамилию" required' "text"/>
                            <@spring.showErrors "<br>" "error-message"/>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <@spring.formInput "registrationFormDto.email" 'class="form-control" placeholder="example@mail.com" required' "email"/>
                            <@spring.showErrors "<br>" "error-message"/>
                        </div>

                        <div class="mb-4">
                            <label class="form-label">Пароль</label>
                            <@spring.formInput "registrationFormDto.password" 'class="form-control" placeholder="Пароль" required' "password"/>
                            <@spring.showErrors "<br>" "error-message"/>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary">Зарегистрироваться</button>
                        </div>
                    </form>
                </div>
                <a href="/oauth2/authorize/google" class="btn btn-outline-danger">Войти через Google</a>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>