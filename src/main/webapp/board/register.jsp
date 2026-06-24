<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- register.jsp -->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>글쓰기 페이지</h1>
	<form method="post" action="/brd/insert" enctype="multipart/form-data">
		제목: <input type="text" name="title" placeholder="제목을 입력할것">
		<br>
		작성자: <input type="text" name="writer" placeholder="작성자를 입력할것">
		<br>
		내용: <textarea rows="10" cols="30" placeholder="내용을 입력하시오" name="contents"></textarea>
		<br>
		
		file: <input type="file" name="imagefile">
		<button type="submit">전송싸개</button>
		<button type="reset">취소</button>
		
		
	</form>

</body>
</html>