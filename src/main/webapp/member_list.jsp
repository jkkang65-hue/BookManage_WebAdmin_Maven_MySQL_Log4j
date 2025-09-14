<%@ page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>전체 회원정보 조회결과</title>

<script type="text/javascript" src="./js/membermanage.js"></script>
<script type="text/javascript" src="./js/script.js"></script>
<script src="https://code.jquery.com/jquery-1.12.4.min.js"></script>

<link rel="stylesheet" href="./css/table.css" type="text/css">
</head>

<script>
$(document).ready(function() {
	
	// Start of 갯수보기 설정 (3, 5, 10, 20)	
	var cnt = ${paging.recordsPerPage};
	
	initSelectOption(cnt);

	$("#select_count").change(function() {

// 		alert("선택값 : " + $(this).val());
		
		// Javascript style
		// var loc = window.location.pathname;
		
		// jQuery style
		var loc = $(location).attr('pathname');
		
//		alert("jQuery loc : " + loc + "\n" + "loc.lastIndexOf('/') : " + loc.lastIndexOf('/'));
// 		alert("str : " + loc.substring(loc.lastIndexOf('/')+1));
// 		var pathName = loc.substring(0, loc.pathname.lastIndexOf('/') + 1);
		
// 		alert("window.location.pathname : " + window.location.pathname);		
// 		window.location = 'BookCheckInAdmin?lines=' + $(this).val();
		window.location = loc.substring(loc.lastIndexOf('/')+1) + "?lines=" + $(this).val();

// 		alert("선택값 " + $("#select_count option:selected").val());
// 		alert("$(this).id : " + $(this).attr('id') + "\n" +
// 		"$(this).name : " + $(this).attr('name'));
	});
});

</script>
<body>

<table border=2 bordercolor=red width=98% align=center>
	<tr>
		<td align="left" colspan=3><jsp:include page="menu.jsp"/><br><br></td>
	</tr>
	<tr valign="top">
		<td width=15% align=center>
			<br><br>
			<a href="GetAllMemberInfoServlet">회원관리</a><br><br>
			<a href='GetAllBookInfoServlet'>도서관리</a><br><br>			
		</td>
		<td width=70% align=center>
			<table width=100%>
				<tr>
					<td align="left" colspan=6><b>회원관리 (총 ${paging.numberOfRecords} 명)</b></td>
					<td align="right">
						<jsp:include page="select_count.jsp"/>					
<!-- 						<select id="select_count" name="select_count_name"> -->
<!-- 							<option value=3>3개 보기</option> -->
<!-- 							<option value=5>5개 보기</option> -->
<!-- 							<option value=10>10개 보기</option> -->
<!-- 							<option value=20>20개 보기</option> -->
<!-- 						</select>					 -->
						<input type="button" value="회원추가" onclick="return memberInsertFormServlet();">
					</td>
				</tr>
			</table>
			<table width=100% class="table8_12">
				<tr>
					<th align="center"><b>순번</b></th>
					<th align="center"><b>회원코드</b></th>
					<th align="center"><b>이름</b></th>
					<th align="center"><b>E-Mail</b></th>
					<th align="center"><b>전화번호</b></th>
					<th align="center"><b>대출횟수</b></th>
					<th align="center"><b>수정/삭제</b></th>
				</tr>
				<c:forEach var="list" items="${requestScope.memberList}" varStatus="index">
					<tr>
<%-- 						<td align="center">${index.count}</td> --%>
						<td align="center">${(paging.currentPageNo - 1) * paging.recordsPerPage + index.count}</td>
						<td align="center">${list.memberCode}</td>
						<td align="center">${list.memberName}</td>
						<td align="center">${list.memberEmail}</td>
						<td align="center">${list.memberTel}</td>
						<td align="center">${list.memberLendingCount}</td>
						<td align="center">
							<input type="button" value="수정" onclick="return memberUpdateFormServlet('${list.memberCode}');">
							<input type="button" value="삭제" onclick="return memberDeleteFormServlet('${list.memberCode}');">
<!-- 							<input type="button" value="삭제" onclick="document.location.href='delete.jsp?id=32'"> -->
						</td>
					</tr>
				</c:forEach>
			</table>
	
			<!-- Paging -->
			<table border='0' width='100%'>
				<tr>
					<td>&nbsp;</td>
				</tr>
				<tr>
					<td align="center">
						<jsp:include page="paging.jsp" flush="true">
							<jsp:param name="servletPath" value="${servletPath}" />
							<jsp:param name="recordsPerPage" value="${paging.recordsPerPage}" />
						    <jsp:param name="firstPageNo" value="${paging.firstPageNo}" />
						    <jsp:param name="prevPageNo" value="${paging.prevPageNo}" />
						    <jsp:param name="startPageNo" value="${paging.startPageNo}" />
						    <jsp:param name="currentPageNo" value="${paging.currentPageNo}" />
						    <jsp:param name="endPageNo" value="${paging.endPageNo}" />
						    <jsp:param name="nextPageNo" value="${paging.nextPageNo}" />
						    <jsp:param name="finalPageNo" value="${paging.finalPageNo}" />
						</jsp:include>
					</td>
				</tr>
			</table>
		</td>
<!-- 		<td width=15% align=center> ADVT </td> </tr> <tr><td align=center colspan=3> <br><br> FOOTER <br><br> </td> -->
		<td width=15% align=center> ADVT </td> </tr> <tr><td align=center colspan=3><br> FOOTER <br></td>		
	</tr>
</table>

</body>
</html>