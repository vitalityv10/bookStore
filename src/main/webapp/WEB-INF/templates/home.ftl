<#import "layout.ftl" as u>

<@u.layout>
    <#assign title="Каталог книг | BookStore">

    <div class="row mb-4">
        <div class="col">
            <h2 class="display-6">📚 Наші книги</h2>
            <p class="text-muted">Твій затишний куточок з найкращими книгами</p>
        </div>
    </div>

    <form action="${contextPath!}/home" method="GET" class="row g-3 mb-5 shadow-sm p-3 bg-light rounded">
        <div class="col-md-6">
            <input type="text" name="search" class="form-control"
                   placeholder="Пошук за назвою або автором..." value="${searchQuery!}">
        </div>
        <div class="col-md-4">
            <select name="category" class="form-select">
                <option value="">Всі категорії</option>
                <option value="Classic" ${(selectedCategory! == 'Classic')?string('selected', '')}>Класика</option>
                <option value="Dystopian" ${(selectedCategory! == 'Dystopian')?string('selected', '')}>Антиутопія</option>
                <option value="Fantasy" ${(selectedCategory! == 'Fantasy')?string('selected', '')}>Фентезі</option>
                <option value="Programming" ${(selectedCategory! == 'Programming')?string('selected', '')}>Програмування</option>
                <option value="Philosophy" ${(selectedCategory! == 'Philosophy')?string('selected', '')}>Філософія</option>
                <option value="Sci-Fi" ${(selectedCategory! == 'Sci-Fi')?string('selected', '')}>Наукова фантастика</option>
                <option value="Mystery" ${(selectedCategory! == 'Mystery')?string('selected', '')}>Містика/Детектив</option>
            </select>
        </div>
        <div class="col-md-2">
            <button type="submit" class="btn btn-primary w-100">🔍 Знайти</button>
        </div>
    </form>

    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
        <#list (books)![] as book>
            <div class="col">
                <div class="card h-100 shadow-sm border-0">
                    <div class="text-center p-3 bg-white">
                        <img src="${contextPath!}/${book.photoUrl!"https://via.placeholder.com/150x220?text=No+Cover"}"
                             class="card-img-top rounded shadow-sm"
                             alt="${book.title}"
                             style="max-width: 160px; height: 240px; object-fit: cover;">
                    </div>

                    <div class="card-body d-flex flex-column text-center">
                        <h5 class="card-title fw-bold">${book.title}</h5>
                        <p class="card-text text-muted mb-2"><em>${book.author}</em></p>

                        <div class="mt-auto">
                            <p class="fs-4 fw-bold text-success mb-3">${book.price} грн</p>

                            <div class="d-grid gap-2">
                                <a href="${contextPath!}/book/details?id=${book.id}" class="btn btn-info text-white">
                                    📄 Детальніше
                                </a>

                                <button class="btn btn-primary buy-btn" data-book-id="${book.id}">
                                    🛒 Купити
                                </button>

                                <#if (currentUserRole!) == "ADMIN">
                                    <hr class="my-1">
                                    <div class="btn-group w-100">
                                        <a href="${contextPath!}/admin/edit-book?id=${book.id}" class="btn btn-sm btn-warning">
                                            ✏️ Ред.
                                        </a>
                                        <button class="btn btn-sm btn-danger delete-btn" data-book-id="${book.id}">
                                            🗑️ Видалити
                                        </button>
                                    </div>
                                </#if>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        <#else>
            <div class="col-12 text-center py-5">
                <div class="alert alert-info">
                    На жаль, за вашим запитом нічого не знайдено.
                </div>
            </div>
        </#list>
    </div>

    <#if (totalPages > 1)>
        <nav class="mt-5">
            <ul class="pagination justify-content-center">
                <#list 1..totalPages as p>
                    <li class="page-item ${ (p == currentPage)?string('active', '') }">
                        <a class="page-link"
                           href="?page=${p}&search=${searchQuery!}&category=${selectedCategory!}">${p}</a>
                    </li>
                </#list>
            </ul>
        </nav>
    </#if>

    <div class="modal fade" id="orderModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">📦 Оформлення замовлення</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form id="orderForm">
                    <div class="modal-body">
                        <input type="hidden" id="modalBookId" name="bookId">

                        <div class="mb-3">
                            <label class="form-label">Кількість</label>
                            <div class="input-group">
                                <button type="button" class="btn btn-outline-secondary" onclick="changeQty(-1)">-</button>
                                <input type="number" id="modalQuantity" name="quantity" class="form-control text-center" value="1" min="1" readonly>
                                <button type="button" class="btn btn-outline-secondary" onclick="changeQty(1)">+</button>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Адреса доставки</label>
                            <textarea class="form-control" name="address" placeholder="Місто, відділення пошти або вулиця" required></textarea>
                        </div>

                        <hr>
                        <h6>💳 Оплата картою</h6>
                        <div class="mb-3">
                            <input type="text" class="form-control mb-2" placeholder="Номер карти (16 цифр)" required pattern="\d{16}">
                            <div class="row">
                                <div class="col-6">
                                    <input type="text" class="form-control" placeholder="ММ/РР" required pattern="\d{2}/\d{2}">
                                </div>
                                <div class="col-6">
                                    <input type="password" class="form-control" placeholder="CVV" required pattern="\d{3}">
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Скасувати</button>
                        <button type="submit" class="btn btn-success">Підтвердити оплату</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    <script>
        let orderModal;

        document.addEventListener('DOMContentLoaded', function() {
            const modalElement = document.getElementById('orderModal');

            if (modalElement) {
                orderModal = new bootstrap.Modal(modalElement);
            }

            document.querySelectorAll('.buy-btn').forEach(btn => {
                btn.addEventListener('click', function() {
                    if (!window['appConfig'] || !window['appConfig']['auth']['isAuthenticated']) {
                        alert("Будь ласка, увійдіть в акаунт, щоб купувати книги!");
                        window.location.href = (window['appConfig'] ? window['appConfig']['contextPath'] : "") + "/user/login";
                        return;
                    }

                    const bookId = this.getAttribute('data-book-id');
                    const modalBookIdInput = document.getElementById('modalBookId');
                    const modalQtyInput = document.getElementById('modalQuantity');

                    if (modalBookIdInput) modalBookIdInput.value = bookId;
                    if (modalQtyInput) modalQtyInput.value = 1;

                    if (orderModal) orderModal.show();
                });
            });

            const orderForm = document.getElementById('orderForm');
            if (orderForm) {
                orderForm.addEventListener('submit', function(e) {
                    e.preventDefault();
                    alert("Дякуємо! Оплата пройшла успішно. Ваше замовлення готується до відправки.");
                    if (orderModal) orderModal.hide();
                });
            }

            document.querySelectorAll('.delete-btn').forEach(btn => {
                btn.addEventListener('click', function() {
                    if (confirm("Ви впевнені, що хочете видалити цю книгу?")) {
                        const bookId = this.getAttribute('data-book-id');
                        fetch("${contextPath!}/admin/delete-book?id=" + bookId, {
                            method: 'POST'
                        }).then(response => {
                            if (response.ok) {
                                location.reload();
                            } else {
                                alert("Помилка при видаленні");
                            }
                        });
                    }
                });
            });
        });

        function changeQty(delta) {
            const input = document.getElementById('modalQuantity');
            if (input) {
                let val = parseInt(input.value) + delta;
                if (val < 1) val = 1;
                input.value = val;
            }
        }
    </script>
</@u.layout>