<#import "layout.ftl" as u>

<@u.layout>
    <#assign title="Каталог книг | OrangeStore">

    <div class="row mb-4">
        <div class="col">
            <h2 class="display-6">📚 Наші книги</h2>
            <p class="text-muted">Твій затишний куточок з найкращими книгами</p>
        </div>
    </div>

    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
        <#list (books)![]as book>
            <div class="col">
                <div class="card h-100 shadow-sm border-0">
                    <div class="text-center p-3 bg-white">
                        <img src="${book.photoUrl!"https://via.placeholder.com/150x220?text=No+Cover"}"
                             class="card-img-top rounded shadow-sm"
                             alt="${book.title}"
                             style="max-width: 160px; height: 240px; object-fit: cover;">
                    </div>

                    <div class="card-body d-flex flex-column text-center">
                        <h5 class="card-title fw-bold">${book.title}</h5>
                        <p class="card-text text-muted mb-2 italic"><em>${book.author}</em></p>

                        <div class="mt-auto">
                            <p class="fs-4 fw-bold text-success mb-3">${book.price} грн</p>

                            <div class="d-grid gap-2">
                                <button class="btn btn-primary buy-btn"
                                        data-book-id="${book.id}">
                                    🛒 Купити
                                </button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        <#else>
            <div class="col-12 text-center py-5">
                <div class="alert alert-info">
                    На жаль, книг поки що немає в наявності.
                </div>
            </div>
        </#list>
    </div>

    <script>
        document.querySelectorAll('.buy-btn').forEach(btn => {
            btn.addEventListener('click', function() {
                if (!window.appConfig.auth.isAuthenticated) {
                    alert("Будь ласка, увійдіть в акаунт, щоб купувати книги!");
                    window.location.href = window.appConfig.contextPath + "/user/login";
                    return;
                }
                const bookId = this.getAttribute('data-book-id');
                console.log("Додано в кошик книгу з ID:", bookId);
            });
        });
    </script>
</@u.layout>