<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- modify.jsp -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>게시글 수정</title>
<style>
    body {
        font-family: Arial, sans-serif;
    }
    h1 {
        text-align: center;
        margin-top: 30px;
    }
    form {
        width: 60%;
        margin: 20px auto;
        padding: 20px;
        border: 1px solid #ddd;
        border-radius: 6px;
        box-shadow: 0 2px 6px rgba(0,0,0,0.1);
        background-color: #fafafa;
    }
    label {
        display: block;
        margin-top: 10px;
        font-weight: bold;
    }
    input[type="text"], textarea {
        width: 100%;
        padding: 8px;
        margin-top: 5px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    textarea {
        height: 150px;
    }
    .btn {
        margin: 10px;
        padding: 10px 20px;
        background-color: #4CAF50;
        color: white;
        border: none;
        border-radius: 4px;
        cursor: pointer;
    }
    .btn:hover {
        background-color: #45a049;
    }
    .btn-cancel {
        background-color: #ccc;
        color: #000;
    }
    .center {
        text-align: center;
    }
</style>
</head>
<body>
    <h1>게시글 수정</h1>
    <!-- 컨트롤러의 update case로 POST 요청 -->
    <form action="/brd/update" method="post">
        <label for="bno">번호</label>
        <input type="text" id="bno" name="bno" value="${board.bno}" readonly>

        <label for="title">제목</label>
        <input type="text" id="title" name="title" value="${board.title}">

        <label for="writer">작성자</label>
        <input type="text" id="writer" name="writer" value="${board.writer}" readonly>

        <label for="regdate">작성일</label>
        <input type="text" id="regdate" value="${board.regdate}" readonly>

        <label for="moddate">수정일</label>
        <input type="text" id="moddate" value="${board.moddate}" readonly>

        <label for="contents">내용</label>
        <textarea id="contents" name="contents">${board.contents}</textarea>

        <div class="center">
            <!-- 수정 버튼: DB 업데이트 실행 -->
            <button type="submit" class="btn">수정하기</button>

            <!-- 취소 버튼: detail 페이지로 이동 -->
            <a href="/brd/detail?bno=${board.bno}">
                <button type="button" class="btn btn-cancel">취소</button>
            </a>
        </div>
    </form>
</body>
</html>

