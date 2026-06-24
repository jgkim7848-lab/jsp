<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!-- modify.jsp -->
<html>
<head>
<meta charset="UTF-8">
<title>게시글 수정</title>

</head>
<body>
	<h1>회원정보수정 및 탈퇴</h1>

	<form action="/user/update" method="post">
		id: <input type="text" name="id" value="${ses.id }"
			readonly="readonly"><br> password: <input
			type="password" name="pw" value="${ses.pw }" placeholder="password"><br>
		email: <input type="text" name="email" value="${ses.email }"><br>
		phone: <input type="text" name="phone" value="${ses.phone }"><br>


		최종 로그인: <span>${ses.lastlogin }</span> 등록일: <span>${ses.regdate }</span>

		<button type="submit">회원 정보 수정</button>
		<button type="reset">취소</button> <!-- 이샛기도 작동하는질모르겠네 수정은작동하는데 -->
	</form>
	<form action="/user/delete" method="post">
		<input type="hidden" name="id" value="${ses.id}">
		<button type="submit">회원 탈퇴</button>
	</form>
	<a><button>home</button></a> <!-- 기능안함 ㅅㅂㅋㅋㅋㅋ -->
</body>
</html>

