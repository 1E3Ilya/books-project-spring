<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Подтверждение кода</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .auth-container {
            max-width: 500px;
            margin: 50px auto;
            padding: 30px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0,0,0,0.1);
        }
        .auth-header {
            text-align: center;
            margin-bottom: 30px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        .btn-submit {
            width: 100%;
            padding: 10px;
            margin-top: 10px;
        }
    </style>
</head>
<body>
<@menu/>

<div class="container">
    <div class="auth-container">
        <div class="auth-header">
            <h2>Подтверждение кода</h2>
            <p class="text-muted">Введите 6-значный код из письма</p>
        </div>

        <form action="/auth/validate-code" method="post">
            <input type="hidden" name="email" value="${email}">

            <#if error??>
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    ${error}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </#if>

            <div class="form-group">
                <label for="code" class="form-label">Код подтверждения</label>
                <input type="text"
                       class="form-control form-control-lg"
                       id="code"
                       name="code"
                       required
                       placeholder="XXXXXX"
                       pattern="\d{6}"
                       title="Введите 6 цифр">
                <div class="form-text">Проверьте вашу электронную почту</div>
            </div>

            <button type="submit" class="btn btn-primary btn-submit">
                Продолжить
            </button>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    document.getElementById('code').addEventListener('input', function(e) {
        if (this.value.length === 6) {
            this.form.submit();
        }
    });
</script>
</body>
</html>