<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>

<link href="./resources/jquery-ui-themes-1.11.4/themes/smoothness/jquery-ui.css" rel="stylesheet">	
<script src="./resources/jquery-ui-1.11.4/external/jquery/jquery.js"></script>
<script src="./resources/jquery-ui-1.11.4/jquery-ui.js"></script>

<!--  6. jQuery UI 1.10.4 Datepicker -->
<script	src="./resources/jquery-ui-1.10.4/ui/jquery.ui.datepicker.js"></script>
<script	src="./resources/jquery-ui-1.10.4/ui/i18n/jquery.ui.datepicker-ko.js"></script>


<script type="text/javascript" src="./js/script.js"></script>
<link rel="stylesheet" href="./css/table.css" type="text/css">

<style>
/* This is the style for the trigger icon.
The margin-bottom value causes the icon to shift down to center it. */
.ui-datepicker-trigger {
   	vertical-align: middle;
   	margin-left:1px;
    	margin-top: 1px;
   	margin-bottom: 3px;
}
 
.ui-datepicker {
	margin-left: 1px;
  	margin-top: 90px;
}

.ui-datepicker { font-size: 12px; width: 180px; }
.ui-datepicker select.ui-datepicker-month { width: 35%; font-size: 11px; }
.ui-datepicker select.ui-datepicker-year { width: 45%; font-size: 11px; }
.ui-datepicker .ui-datepicker-buttonpane { height: 10; }
.ui-datepicker button.ui-datepicker-current { heihgt: 20; font-size: 11px; }
.ui-datepicker button.ui-datepicker-close { heihgt: 20; font-size: 11px; }
 
</style>

<script>
	$(function()
	{
		$("#datepicker").datepicker(
		{
			//appendText : "(yy-mm-dd)",
			showOn: 'button',					// 우측에 달력 icon 보여주기 (button, both로 해야 나옮)
// 			buttonImage: 'images/calendar.gif',
 			buttonImage: 'images/calendar-blue.png',	
			buttonImageOnly: true,				// 입력박스뒤에 달력 icon만 표시한다. ('...' 생략)
												// false로 하면 아이콘뒤에 버튼이 보인다.
			changeYear: true,
			changeMonth: true,
			showButtonPanel: true,
			dateFormat : "yy-mm-dd",	// default : mm/dd/yy
			yearRange: "2000:2020"/*,
// 			monthNames: ['1월','2월','3월','4월','5월','6월','7월','8월','9월','10월','11월','12월'],
// 			dayNamesMin : [ '일', '월', '화', '수', '목', '금', '토' ],
			beforeShow: function(input) {

			    var i_offset= $(input).offset(); //클릭된 input의 위치값 체크

			    setTimeout(function() {

			       $('#ui-datepicker-div').css({ top: i_offset.top, bottom: '', left: '100px' });      //datepicker의 div의 포지션을 강제로 input 위치에 그리고 좌측은 모바일이여서 작기때문에 무조건 10px에 놓았다.
			    });
			}*/

			
			/*,
			beforeShow: function (input, inst) {
				var rect = input.getBoundingClient();
				
				setTimeout(
					function() {
						alert("rect.top : " + rect.top+40);
					
						inst.dpDiv.css({ top: rect.top + 40, left: rect.left + 0});
					}
				, 0);
			}*/
		});
		
// 		$.datepicker.setDefaults($.datepicker.regional['ko']);         //default셋팅
	});

</script>	
	
</head>
<body>

<center>
<!-- 	<form method="post" name="checkin_form" action="BookCheckInProServlet" onsubmit="return updateSave()"> -->
	<form method="post" name="checkout_form" action="BookCheckOutProServlet">	
	 	<input type="hidden" name="bookCode" value="${BookVO.bookCode}">
	 	
		<table width=100%>
			<tr>
				<td colspan=2><b>@ 대출하기</b></td>
			</tr>		
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>
			<tr>
				<td align="right">대출자</td>
				<td>
					<select name="memberCode">
					<c:forEach var="member" items="${MemberNameList}" varStatus="status">
						<option value="${member.member_code}">${member.member_name}</option>
					</c:forEach>
					</select>
				</td>
			</tr>
			<tr>
				<td align="right">대출일자</td>
				<td align="left">
					<input type="text" size="10" maxlength="10" name="checkOutDate" id="datepicker" value="${currentDate}" />
				</td>
			</tr>			
			<tr>
				<td align="right">도서코드</td>
				<td align="left">
					<input type="text" size="4" maxlength="4" name="bookCode" value="${BookVO.bookCode}" disabled />
				</td>
			</tr>
			<tr>
				<td align="right">도서이름</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookName" value="${BookVO.bookName}" disabled />
				</td>
			</tr>
			<tr>
				<td align="right">저자</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookAuthor" value="${BookVO.bookAuthor}" disabled />
				</td>
			</tr>			
			<tr>
				<td align="right">출판사</td>
				<td align="left">
					<input type="text" size="40" maxlength="40" name="bookMade" value="${BookVO.bookMade}" disabled />
				</td>
			</tr>
			<tr>
				<td align="right">가격</td>
				<td align="left">
					<input type="text" size="10" maxlength="10" name="bookPrice" value="${BookVO.bookPrice}" disabled />
				</td>
			</tr>
			<tr>
				<td align="right">대출횟수</td>
				<td align="left">
					<input type="text" size="2" maxlength="2" name="bookLendingCount" value="${BookVO.bookLendingCount}" disabled />
				</td>
			</tr>			
			<tr>
				<td colspan=2>&nbsp;</td>
			</tr>									
			<tr>
			    <td colspan=2 align="center"> 
	      			<input type="submit" value="대출">
				</td>
			</tr>
		</table>
	</form>
</center>

</body>
</html>