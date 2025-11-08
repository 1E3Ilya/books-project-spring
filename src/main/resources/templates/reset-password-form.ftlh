<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Смена пароля</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #4361ee;
            --secondary-color: #3f37c9;
        }
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .password-container {
            max-width: 500px;
            margin: 2rem auto;
            padding: 2.5rem;
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
        }
        .password-header {
            text-align: center;
            margin-bottom: 2rem;
        }
        .password-header h2 {
            color: var(--primary-color);
            font-weight: 600;
        }
        .form-floating label {
            color: #6c757d;
        }
        .password-toggle {
            position: absolute;
            right: 10px;
            top: 50%;
            transform: translateY(-50%);
            cursor: pointer;
            color: #6c757d;
        }
        .btn-primary {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
            padding: 0.5rem 1.5rem;
            font-weight: 500;
            transition: all 0.3s ease;
        }
        .btn-primary:hover {
            background-color: var(--secondary-color);
            border-color: var(--secondary-color);
            transform: translateY(-2px);
        }
        .password-strength {
            height: 4px;
            margin-top: 0.5rem;
            background-color: #e9ecef;
            border-radius: 2px;
            overflow: hidden;
        }
        .strength-bar {
            height: 100%;
            width: 0;
            transition: width 0.3s ease;
        }
    </style>
</head>
<body>
<@menu/>

<div class="container">
    <div class="password-container">
        <div class="password-header">
            <h2><i class="bi bi-shield-lock"></i> Смена пароля</h2>
            <p class="text-muted">Введите новый пароль для вашего аккаунта</p>
        </div>

        <form action="/auth/reset-password" method="post">
            <input type="hidden" name="token" value="${token}">

            <#if error??>
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>${error}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </#if>

            <div class="form-floating mb-3 position-relative">
                <input type="password"
                       class="form-control"
                       id="newPassword"
                       name="newPassword"
                       placeholder="Новый пароль">
                <label for="newPassword">Новый пароль</label>
                <i class="bi bi-eye-slash password-toggle" onclick="togglePassword('newPassword', this)"></i>
                <div class="password-strength mt-2">
                    <div class="strength-bar" id="passwordStrength"></div>
                </div>
                <div class="form-text">
                    Минимум 8 символов, цифры, заглавные и строчные буквы
                </div>
            </div>

            <div class="form-floating mb-4 position-relative">
                <input type="password"
                       class="form-control"
                       id="confirmPassword"
                       name="confirmPassword"
                       placeholder="Подтвердите пароль"
                       required
                       oninput="checkPasswordMatch()">
                <label for="confirmPassword">Подтвердите пароль</label>
                <i class="bi bi-eye-slash password-toggle" onclick="togglePassword('confirmPassword', this)"></i>
                <div class="invalid-feedback" id="passwordMatchError">
                    Пароли не совпадают
                </div>
            </div>

            <div class="d-grid">
                <button type="submit" class="btn btn-primary btn-lg" id="submitBtn" disabled>
                    <i class="bi bi-check-circle me-2"></i>Сохранить новый пароль
                </button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    function togglePassword(inputId, icon) {
        const input = document.getElementById(inputId);
        if (input.type === 'password') {
            input.type = 'text';
            icon.classList.replace('bi-eye-slash', 'bi-eye');
        } else {
            input.type = 'password';
            icon.classList.replace('bi-eye', 'bi-eye-slash');
        }
    }

    function checkPasswordMatch() {
        const password = document.getElementById('newPassword').value;
        const confirmPassword = document.getElementById('confirmPassword').value;
        const errorElement = document.getElementById('passwordMatchError');
        const submitBtn = document.getElementById('submitBtn');

        if (confirmPassword && password !== confirmPassword) {
            document.getElementById('confirmPassword').classList.add('is-invalid');
            errorElement.style.display = 'block';
            submitBtn.disabled = true;
        } else {
            document.getElementById('confirmPassword').classList.remove('is-invalid');
            errorElement.style.display = 'none';
            submitBtn.disabled = !password || password.length < 8;
        }
    }
</script>
</body>
</html>