<#import "layout.ftl" as u>

<@u.layout>
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a href="${contextPath!}/home">Каталог</a></li>
            <li class="breadcrumb-item active">${book.title}</li>
        </ol>
    </nav>

    <div class="card shadow-sm border-0 mt-4">
        <div class="row g-0">
            <div class="col-md-4 text-center p-4 bg-white border-end">
                <img src="${contextPath!}/${book.photoUrl!"static/img/no-cover.png"}"
                     class="img-fluid rounded shadow"
                     alt="${book.title}"
                     style="max-height: 450px;">
            </div>
            <div class="col-md-8">
                <div class="card-body p-4">
                    <h1 class="display-5 fw-bold">${book.title}</h1>
                    <h4 class="text-muted mb-4">${book.author}</h4>

                    <div class="mb-4">
                        <span class="badge bg-primary fs-6">${book.category}</span>
                        <span class="badge bg-secondary fs-6 ms-2">${book.language!"Українська"}</span>
                    </div>

                    <p class="lead">${book.description!"Опис відсутній."}</p>

                    <div class="bg-light p-3 rounded mb-4">
                        <div class="row">
                            <div class="col-sm-6">
                                <strong>Видавництво:</strong> ${book.publisher!"-"}
                            </div>
                            <div class="col-sm-6">
                                <strong>Рік видання:</strong> ${book.publishedDate!"-"}
                            </div>
                        </div>
                    </div>

                    <div class="d-flex align-items-center justify-content-between mt-auto">
                        <h2 class="text-success fw-bold mb-0">${book.price} грн</h2>

                        <div class="btn-group">
                            <button class="btn btn-primary btn-lg buy-btn" data-book-id="${book.id}">
                                🛒 Купити зараз
                            </button>

                            <#if (currentUserRole!) == "ADMIN">
                                <a href="${contextPath!}/admin/edit-book?id=${book.id}" class="btn btn-warning btn-lg mx-2">
                                    ✏️ Редагувати
                                </a>
                                <button class="btn btn-danger btn-lg delete-btn" data-book-id="${book.id}">
                                    🗑️ Видалити
                                </button>
                            </#if>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script>
        document.querySelector('.delete-btn')?.addEventListener('click', function() {
            if(confirm("Видалити цю книгу назавжди?")) {
                const id = this.getAttribute('data-book-id');
                fetch('${contextPath!}/admin/delete-book?id=' + id, { method: 'POST' })
                    .then(res => {
                        if(res.ok) window.location.href = '${contextPath!}/home';
                        else alert('Помилка видалення');
                    });
            }
        });
    </script>
</@u.layout>