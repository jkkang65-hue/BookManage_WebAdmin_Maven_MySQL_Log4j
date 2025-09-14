<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

<script type="text/javascript" src="./js/script.js"></script>
<script type="text/javascript" src="./js/membermanage.js"></script>

<link rel="stylesheet" href="./css/table.css" type="text/css">
</head>
<body>

<br>
<center>
	<form method="post" name="update_member_form" action="MemberUpdateProServlet" onsubmit="return updateMemberSave();">
	<input type="hidden" name="memberCode" value="${memberVO.memberCode}">
		<table width='350' border='0'>		
			<tr>
				<td colspan=2><b>@ Update</b></td>
			</tr>		
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>
			<tr>
				<td align="right" width='70'>회원코드</td>
				<td align="left">
					<input type="text" size="6" maxlength="6" name="memberCode" value="${memberVO.memberCode}" disabled />
				</td>
			</tr>
			<tr>
				<td align="right">이름</td>
				<td align="left">
					<input type="text" size="10" maxlength="10" name="memberName" value="${memberVO.memberName}" />
				</td>
			</tr>
			<tr>
				<td align="right">E-Mail</td>
				<td align="left">
					<input type="text" size="20" maxlength="50" name="memberEmail" value="${memberVO.memberEmail}" />
				</td>
			</tr>			
			<tr>
				<td align="right">전화번호</td>
				<td align="left">
					<input type="text" size="13" maxlength="13" name="memberTel" value="${memberVO.memberTel}" />
				</td>
			</tr>			
			<tr>
				<td align="right">대출횟수</td>
				<td align="left">
					<input type="text" size="4" maxlength="4" name="memberLendingCount" value="${memberVO.memberLendingCount}" disabled />
				</td>
			</tr>
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>									
			<tr>
			    <td colspan=2 align="center"> 
<!-- 	      			<input type="submit" value="수정" onclick="document.location.href='book_update_pro.jsp%>'"> -->
	      			<input type="submit" value="수정">
<!-- 	      			<input type="submit" value="수정" onclick="closePopup();"> -->
				</td>
			</tr>
		</table>
	</form>
</center>

</body>
</html>