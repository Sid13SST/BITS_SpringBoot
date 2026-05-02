<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Books & Authors Directory</title>
    <style>
        :root {
            --bg: #0f172a;
            --surface: #1e293b;
            --primary: #38bdf8;
            --primary-hover: #0ea5e9;
            --text: #f8fafc;
            --text-muted: #94a3b8;
            --border: #334155;
            --danger: #ef4444;
            --danger-hover: #dc2626;
            --success: #10b981;
        }
        * {
            box-sizing: border-box;
            margin: 0;
            padding: 0;
        }
        body {
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
            background-color: var(--bg);
            color: var(--text);
            padding: 40px 20px;
            line-height: 1.5;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
        }
        header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 40px;
            border-bottom: 1px solid var(--border);
            padding-bottom: 20px;
        }
        h1 {
            font-size: 2.25rem;
            color: var(--text);
            font-weight: 700;
        }
        .btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            padding: 10px 20px;
            font-size: 0.875rem;
            font-weight: 600;
            border-radius: 8px;
            text-decoration: none;
            cursor: pointer;
            transition: all 0.2s ease-in-out;
            border: none;
        }
        .btn-primary {
            background-color: var(--primary);
            color: #0f172a;
        }
        .btn-primary:hover {
            background-color: var(--primary-hover);
        }
        .btn-danger {
            background-color: var(--danger);
            color: white;
        }
        .btn-danger:hover {
            background-color: var(--danger-hover);
        }
        .btn-sm {
            padding: 6px 12px;
            font-size: 0.75rem;
        }
        .filter-section {
            background-color: var(--surface);
            padding: 20px;
            border-radius: 12px;
            border: 1px solid var(--border);
            margin-bottom: 30px;
            display: flex;
            align-items: center;
            gap: 15px;
        }
        .filter-form {
            display: flex;
            align-items: center;
            gap: 15px;
            width: 100%;
        }
        .form-control {
            flex: 1;
            background-color: var(--bg);
            color: var(--text);
            border: 1px solid var(--border);
            padding: 10px 16px;
            border-radius: 8px;
            font-size: 0.875rem;
            outline: none;
            transition: border-color 0.15s ease-in-out;
        }
        .form-control:focus {
            border-color: var(--primary);
        }
        .section-grid {
            display: grid;
            grid-template-columns: 1fr;
            gap: 40px;
        }
        @media (min-width: 1024px) {
            .section-grid {
                grid-template-columns: 1fr 1fr;
            }
        }
        .card {
            background-color: var(--surface);
            border: 1px solid var(--border);
            border-radius: 12px;
            padding: 25px;
            box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
        }
        .card-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
            border-bottom: 1px solid var(--border);
            padding-bottom: 12px;
        }
        .card-title {
            font-size: 1.25rem;
            font-weight: 600;
        }
        .table-responsive {
            overflow-x: auto;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            text-align: left;
            font-size: 0.875rem;
        }
        th, td {
            padding: 12px 16px;
            border-bottom: 1px solid var(--border);
        }
        th {
            background-color: rgba(255, 255, 255, 0.03);
            color: var(--text-muted);
            font-weight: 600;
            text-transform: uppercase;
            font-size: 0.75rem;
            letter-spacing: 0.05em;
        }
        tr:hover td {
            background-color: rgba(255, 255, 255, 0.02);
        }
        .actions {
            display: flex;
            gap: 8px;
        }
        .badge {
            display: inline-block;
            padding: 2px 8px;
            font-size: 0.75rem;
            font-weight: 600;
            border-radius: 4px;
            background-color: rgba(56, 189, 248, 0.15);
            color: var(--primary);
        }
    </style>
</head>
<body>
    <div class="container">
        <header>
            <div>
                <h1>Books & Authors</h1>
                <p style="color: var(--text-muted); margin-top: 4px;">Manage your entities and their relations seamlessly</p>
            </div>
            <div style="display: flex; gap: 12px;">
                <a href="/authors/add" class="btn btn-primary">Add Author</a>
                <a href="/books/add" class="btn btn-primary">Add Book</a>
            </div>
        </header>

        <section class="filter-section">
            <form action="/books/filter" method="get" class="filter-form">
                <label style="font-weight: 600; font-size: 0.875rem;" for="nationality">Filter Books by Author Nationality:</label>
                <input type="text" id="nationality" name="nationality" value="<c:out value='${selectedNationality}'/>" placeholder="e.g. British, American" class="form-control" />
                <button type="submit" class="btn btn-primary">Filter</button>
                <a href="/" class="btn btn-danger">Clear</a>
            </form>
        </section>

        <div class="section-grid">
            <!-- Authors Section -->
            <div class="card">
                <div class="card-header">
                    <h2 class="card-title">Authors Directory</h2>
                    <span class="badge"><c:out value="${authors.size()}"/> Authors</span>
                </div>
                <div class="table-responsive">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Nationality</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="author" items="${authors}">
                                <tr>
                                    <td><c:out value="${author.id}"/></td>
                                    <td style="font-weight:600;"><c:out value="${author.name}"/></td>
                                    <td><c:out value="${author.nationality}"/></td>
                                    <td>
                                        <div class="actions">
                                            <a href="/authors/update/<c:out value='${author.id}'/>" class="btn btn-primary btn-sm">Edit</a>
                                            <a href="/authors/delete/<c:out value='${author.id}'/>" onclick="return confirm('Delete this author and all their associated books?')" class="btn btn-danger btn-sm">Delete</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- Books Section -->
            <div class="card">
                <div class="card-header">
                    <h2 class="card-title">Books Directory</h2>
                    <span class="badge"><c:out value="${books.size()}"/> Books</span>
                </div>
                <div class="table-responsive">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Title</th>
                                <th>Author</th>
                                <th>Genre</th>
                                <th>Price</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="book" items="${books}">
                                <tr>
                                    <td><c:out value="${book.id}"/></td>
                                    <td style="font-weight:600;"><c:out value="${book.title}"/></td>
                                    <td>
                                        <c:out value="${book.author.name}"/> 
                                        <br/>
                                        <small style="color:var(--text-muted);"><c:out value="${book.author.nationality}"/></small>
                                    </td>
                                    <td><c:out value="${book.genre}"/></td>
                                    <td>$<c:out value="${book.price}"/></td>
                                    <td>
                                        <div class="actions">
                                            <a href="/books/update/<c:out value='${book.id}'/>" class="btn btn-primary btn-sm">Edit</a>
                                            <a href="/books/delete/<c:out value='${book.id}'/>" onclick="return confirm('Delete this book?')" class="btn btn-danger btn-sm">Delete</a>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
