<#import "../layout.ftl" as u>

<@u.layout>
    <div class="card shadow-sm p-4">
        <h2 class="mb-4">${(book.id)?? ?string("✏️ Редагувати книгу", "➕ Додати нову книгу")}</h2>

        <form action="${contextPath!}/admin/add-book" method="POST" class="row g-3">
            <input type="hidden" name="id" value="${(book.id)!}">

            <div class="col-md-6">
                <label class="form-label fw-bold">Назва</label>
                <input type="text" name="title" class="form-control" value="${(book.title)!}" required>
            </div>

            <div class="col-md-6">
                <label class="form-label fw-bold">Автор</label>
                <input type="text" name="author" class="form-control" value="${(book.author)!}" required>
            </div>

            <div class="col-md-4">
                <label class="form-label fw-bold">Категорія</label>
                <select name="category" class="form-select" required>
                    <#list ["Classic", "Dystopian", "Fantasy", "Programming", "Philosophy", "Sci-Fi", "Mystery"] as cat>
                        <option value="${cat}" ${((book.category)! == cat)?string('selected', '')}>${cat}</option>
                    </#list>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label fw-bold">Ціна (грн)</label>
                <input type="number" step="0.01" name="price" class="form-control" value="${(book.price)!}" required>
            </div>

            <div class="col-md-4">
                <label class="form-label fw-bold">Мова</label>
                <input type="text" name="language" class="form-control" value="${(book.language)!"Українська"}">
            </div>

            <div class="col-md-6">
                <label class="form-label fw-bold">Видавництво</label>
                <input type="text" name="publisher" class="form-control" value="${(book.publisher)!}">
            </div>

            <div class="col-md-6">
                <label class="form-label fw-bold">Дата публікації</label>
                <input type="text" name="publishedDate" class="form-control" value="${(book.publishedDate)!}" placeholder="напр. 2024">
            </div>

            <div class="col-12">
                <label class="form-label fw-bold">Шлях до фото (static/img/...)</label>
                <input type="text" name="photoUrl" class="form-control" value="${(book.photoUrl)!}" placeholder="static/img/filename.jpg">
            </div>

            <div class="col-12">
                <label class="form-label fw-bold">Опис</label>
                <textarea name="description" class="form-control" rows="3">${(book.description)!}</textarea>
            </div>

            <div class="col-12 mt-4">
                <button type="submit" class="btn btn-success px-4">Зберегти</button>
                <a href="${contextPath!}/home" class="btn btn-secondary px-4">Скасувати</a>
            </div>
        </form>
    </div>
</@u.layout>