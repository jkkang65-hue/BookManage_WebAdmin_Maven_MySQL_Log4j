function goPage(url, pages, lines) {
	
//	alert("####");
	
//	var url = 'GetAllMemberInfoServlet';
	
	url += '?' + "pages=" + pages + "&lines=" + lines;
	
//	alert("url = " + url);
	
	location.href = url;	
}

//3, 5, 10, 20, 50 보기 select option 설정
function initSelectOption(cnt)
{
	// Start of 갯수보기 설정 (3, 5, 10, 20, 50)
	var lines = getQueryParam("lines");
	
	if (lines == false)
		lines = cnt;
//		lines = 5;
	
// 	alert("lines : " + lines);
	$("#select_count").val(lines).attr('selected',true);
	// End of 갯수보기 설정
}

// 인터넷에서 구한 소스코드
function getQueryParam(param) {
	
    var result =  window.location.search.match(
        new RegExp("(\\?|&)" + param + "(\\[\\])?=([^&]*)")
    );

    return result ? result[3] : false;
}

// 휴대폰번호 체크 정규식
function validateSmartPhone(phone) {
	//var regExp = /^\d{3}-\d{3,4}-\d{4}$/;
	//var regExp = /^01([0|1|6|7|8|9]?)-?([0-9]{3,4})-?([0-9]{4})$/;
	var regExp = /^(01[016789]{1}|070|02|0[3-9]{1}[0-9]{1})-[0-9]{3,4}-[0-9]{4}$/;
	
	return regExp.test(phone);
}

//이메일 체크 정규식
function validateSmartEmail(email) {
	
	var regExp =  /^([\w-]+(?:\.[\w-]+)*)@((?:[\w-]+\.)*\w[\w-]{0,66})\.([a-z]{2,6}(?:\.[a-z]{2})?)$/i;
	
	return regExp.test(email);
}