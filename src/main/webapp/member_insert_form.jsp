<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

<style type="text/css">
	#mcode_check {
		color: red;
		font-size: 10pt;
	}
</style>

<!-- <script src="https://code.jquery.com/jquery-1.12.4.min.js"   integrity="sha256-ZosEbRLbNQzLpnKIkEdrPv7lOy9C27hHQ+Xp8a4MxAQ="   crossorigin="anonymous"></script> -->

<!-- <script>
$(document).ready(function() {

 	$("#mcode").keyup(function() {
		
 		alert("keyup() is called...");
 	});
 });
</script> -->

<script type="text/javascript" src="./js/script.js"></script>
<script type="text/javascript" src="./js/membermanage.js"></script>
<link rel="stylesheet" href="./css/table.css" type="text/css">

</head>
<body>

<br>
<center>
	<form method="post" name="insert_member_form" action="MemberInsertProServlet" onsubmit="return insertMemberSave()">
		<table width='350' border='0'>
			<tr>
				<td colspan=2><b>@ Insert</b></td>
			</tr>		
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>
			<tr>
				<td align="right" width='70'>회원코드</td>
				<td align="left">
					<input type="text" size="6" maxlength="6" style="ime-mode:disabled" name="memberCode" id="mcode" onkeyup="memberCodeCheck()"/>
<!-- 					<input type="button" value="중복체크" onclick="javascript:checkIsMemberCode()"/> -->
					<span id="mcode_check"></span>
				</td>
			</tr>
			<tr>
				<td align="right">이름</td>
				<td align="left">
					<input type="text" size="10" maxlength="10" name="memberName" />
				</td>
			</tr>
			<tr>
				<td align="right">E-Mail</td>
				<td align="left">
					<input type="text" size="20" maxlength="50" name="memberEmail" />
				</td>
			</tr>			
			<tr>
				<td align="right">전화번호</td>
				<td align="left">
					<input type="text" size="13" maxlength="13" name="memberTel" />
				</td>
			</tr>			
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>									
			<tr>
			    <td colspan=2 align="center"> 
	      			<input type="submit" value="저장">
				</td>
			</tr>
		</table>
	</form>
</center>

</body>
</html>