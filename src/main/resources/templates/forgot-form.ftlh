<#include "menu.ftlh">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Восстановление пароля</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        :root {
            --primary-color: #4361ee;
            --secondary-color: #3a0ca3;
        }
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', system-ui, -apple-system, sans-serif;
        }
        .auth-card {
            max-width: 500px;
            margin: 2rem auto;
            padding: 2.5rem;
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
        }
        .auth-header {
            text-align: center;
            margin-bottom: 2rem;
        }
        .auth-header h2 {
            color: var(--primary-color);
            font-weight: 600;
        }
        .auth-icon {
            font-size: 2.5rem;
            color: var(--primary-color);
            margin-bottom: 1rem;
        }
        .form-control {
            padding: 12px 15px;
            border-radius: 8px;
        }
        .btn-primary {
            background-color: var(--primary-color);
            border-color: var(--primary-color);
            padding: 12px;
            font-weight: 500;
            transition: all 0.3s ease;
        }
        .btn-primary:hover {
            background-color: var(--secondary-color);
            border-color: var(--secondary-color);
            transform: translateY(-2px);
            box-shadow: 0 4px 12px rgba(58, 12, 163, 0.2);
        }
        .back-to-login {
            text-align: center;
            margin-top: 1.5rem;
        }
        .spinner-border {
            display: none;
            width: 1.2rem;
            height: 1.2rem;
            margin-left: 0.5rem;
        }
    </style>
</head>
<body>
<@menu/>

<div class="container">
    <div class="auth-card">
        <div class="auth-header">
            <div class="auth-icon">
                <i class="bi bi-shield-lock"></i>
            </div>
            <h2>Восстановление пароля</h2>
            <p class="text-muted">Введите email, указанный при регистрации</p>
        </div>

        <form id="passwordResetForm" action="/auth/forgot-password" method="post">
            <#if message??>
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>${message}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </#if>

            <div class="mb-4">
                <label for="email" class="form-label">Email адрес</label>
                <div class="input-group">
                    <span class="input-group-text">
                        <i class="bi bi-envelope"></i>
                    </span>
                    <input type="email"
                           class="form-control"
                           id="email"
                           name="email"
                           placeholder="ваш@email.com"
                           required>
                </div>
                <div class="form-text">Мы отправим код подтверждения на этот адрес</div>
                <div id="emailFeedback" class="invalid-feedback"></div>
            </div>

            <div class="d-grid gap-2">
                <button type="submit" class="btn btn-primary" id="submitBtn">
                    <i class="bi bi-send-check me-2"></i>Отправить код
                    <span class="spinner-border spinner-border-sm" id="submitSpinner"></span>
                </button>
            </div>

            <div class="back-to-login">
                <a href="/login" class="text-decoration-none">
                    <i class="bi bi-arrow-left"></i> Вернуться к входу
                </a>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script>
    const emailInput = document.getElementById('email');
    const emailFeedback = document.getElementById('emailFeedback');
    const submitBtn = document.getElementById('submitBtn');
    const form = document.getElementById('passwordResetForm');
    const spinner = document.getElementById('submitSpinner');

    emailInput.addEventListener('input', debounce(checkEmailExists, 500));

    async function checkEmailExists() {
        const email = emailInput.value.trim();

        if (!email) {
            return;
        }

        try {
            spinner.style.display = 'inline-block';
            submitBtn.disabled = true;

            const response = await fetch('/api/user/check-email', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ email: email })
            });

            if (!response.ok) {
                throw new Error('Ошибка сервера');
            }

            const data = await response.json();

            if (!data.exists) {
                emailInput.classList.add('is-invalid');
                emailFeedback.textContent = 'Аккаунт с таким email не найден';
                submitBtn.disabled = true;
            } else {
                emailInput.classList.remove('is-invalid');
                emailFeedback.textContent = '';
                submitBtn.disabled = false;
            }
        } catch (error) {
            console.error('Ошибка при проверке email:', error);
            emailInput.classList.add('is-invalid');
            emailFeedback.textContent = 'Ошибка при проверке email';
            submitBtn.disabled = true;
        } finally {
            spinner.style.display = 'none';
        }
    }

    function debounce(func, timeout = 300) {
        let timer;
        return (...args) => {
            clearTimeout(timer);
            timer = setTimeout(() => { func.apply(this, args); }, timeout);
        };
    }
</script>
</body>
</html>