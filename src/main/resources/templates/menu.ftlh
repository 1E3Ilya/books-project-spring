<#macro menu>
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-lg">
        <div class="container">
            <a class="navbar-brand d-flex align-items-center" href="/">
                <svg xmlns="http://www.w3.org/2000/svg" width="28" height="28" fill="currentColor" class="bi bi-book me-2" viewBox="0 0 16 16">
                    <path d="M1 2.828c.885-.37 2.154-.769 3.388-.893 1.33-.134 2.458.063 3.112.752v9.746c-.935-.53-2.12-.603-3.213-.493-1.18.12-2.37.461-3.287.811zm7.5-.141c.654-.689 1.782-.886 3.112-.752 1.234.124 2.503.523 3.388.893v9.923c-.918-.35-2.107-.692-3.287-.81-1.094-.111-2.278-.039-3.213.492zM8 1.783C7.015.936 5.587.81 4.287.94c-1.514.153-3.042.672-3.994 1.105A.5.5 0 0 0 0 2.5v11a.5.5 0 0 0 .707.455c.882-.4 2.303-.881 3.68-1.02 1.409-.142 2.59.087 3.223.877a.5.5 0 0 0 .78 0c.633-.79 1.814-1.019 3.222-.877 1.378.139 2.8.62 3.681 1.02A.5.5 0 0 0 16 13.5v-11a.5.5 0 0 0-.293-.455c-.952-.433-2.48-.952-3.994-1.105C10.413.809 8.985.936 8 1.783"/>
                </svg>
                BookHub
            </a>


            <div class="collapse navbar-collapse" id="mainNavbar">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link hover-underline" href="/books">
                            <i class="bi bi-book me-1"></i> Книги
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link hover-underline" href="/forums">
                            <i class="bi bi-chat-dots me-1"></i> Форум
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link hover-underline" href="/authors">
                            <i class="bi bi-person-badge me-1"></i> Авторы
                        </a>
                    </li>

                    <li class="nav-item">
                        <a class="nav-link hover-underline" href="/articles">
                            <i class="bi bi-person-badge me-1"></i> Статьи
                        </a>
                    </li>

                </ul>

                <div class="d-flex align-items-center">
                    <#if user??>
                        <div class="dropdown">
                            <a class="btn btn-link text-light text-decoration-none dropdown-toggle d-flex align-items-center"
                               href="#"
                               role="button"
                               data-bs-toggle="dropdown">
                                <div class="avatar-container me-2" style="width: 36px; height: 36px; overflow: hidden; border-radius: 50%;">
                                    <img src="${user.avatarUrl!'/default-avatar.png'}"
                                         class="h-100 w-100 object-fit-cover"
                                         alt="Аватар">
                                </div>
                                ${user.firstName}
                            </a>
                            <ul class="dropdown-menu dropdown-menu-end">
                                <li>
                                    <a class="dropdown-item" href="/profile">
                                        <i class="bi bi-person-circle me-2"></i>Профиль
                                    </a>
                                </li>
                                <li><hr class="dropdown-divider"></li>
                                <li>
                                    <a class="dropdown-item text-danger" href="/logout">
                                        <i class="bi bi-box-arrow-right me-2"></i>Выйти
                                    </a>
                                </li>
                            </ul>
                        </div>
                    <#else>
                        <a href="/login" class="btn btn-outline-light me-2">
                            <i class="bi bi-box-arrow-in-right"></i> Войти
                        </a>
                        <a href="/registration" class="btn btn-light">
                            <i class="bi bi-person-add"></i> Регистрация
                        </a>
                    </#if>
                </div>
            </div>
        </div>
    </nav>

    <style>
        .hover-underline {
            position: relative;
            transition: color 0.3s;
        }
        .hover-underline::after {
            content: '';
            position: absolute;
            bottom: -3px;
            left: 0;
            width: 0;
            height: 2px;
            background: white;
            transition: width 0.3s;
        }
        .hover-underline:hover::after {
            width: 100%;
        }
        .dropdown-menu {
            border: none;
            box-shadow: 0 0.5rem 1rem rgba(0,0,0,0.15);
        }
        .navbar {
            padding: 0.8rem 0;
            background: linear-gradient(135deg, #2c3e50, #3498db);
        }
        .object-fit-cover {
            object-fit: cover;
            object-position: center;
        }
    </style>
</#macro>