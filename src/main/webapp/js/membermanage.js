function insertMemberSave() {
	
	var form = document.insert_member_form;
	
	if (!form.memberCode.value) {
		alert("회원코드 입력하세요.");

		form.memberCode.focus();
		
		return false;
	}
	
	if (!form.memberName.value) {
		alert("이름을 입력하세요.");
		
		form.memberName.focus();
		
		return false;
	}
	
	if (!form.memberEmail.value) {
		alert("E-Mail을 입력하세요.");
		
		form.memberEmail.focus();
		
		return false;
	}
	
	if (validateSmartEmail(form.memberEmail.value) == false) {
		alert("이메일 형식이 맞지 않습니다. \n ex) abcde@gmail.com");

		form.memberEmail.focus();

		return false;
	}	
	
	if (!form.memberTel.value) {
		alert("전화번호를 입력하세요.");

		form.memberTel.focus();
		
		return false;
	}
	
	if (validateSmartPhone(form.memberTel.value) == false) {
		alert("전화번호 형식이 맞지 않습니다.\nex) 010-1234-5678");

		form.memberTel.focus();
		
		return false;
	}	
	
	return true;
}

function updateMemberSave() {
	var form = document.update_member_form;

//	if (!update_member_form.memberCode.value) {
//		alert("회원코드 입력하세요.");
//
//		update_member_form.memberCode.focus();
//		
//		return false;
//	}
	
	if (!form.memberName.value) {
		alert("이름을 입력하세요.");
		
		form.memberName.focus();
		
		return false;
	}
	
	if (!form.memberEmail.value) {
		alert("E-Mail을 입력하세요.");
		
		form.memberEmail.focus();
		
		return false;
	}	
	
	if (validateSmartEmail(form.memberEmail.value) == false) {
		alert("이메일 형식이 맞지 않습니다. \n ex) abcde@gmail.com");

		form.memberEmail.focus();

		return false;
	}
	
	if (!form.memberTel.value) {
		alert("전화번호를 입력하세요.");

		form.memberTel.focus();
		
		return false;
	}

	if (validateSmartPhone(form.memberTel.value) == false) {
		alert("전화번호 형식이 맞지 않습니다.\nex) 010-1234-5678");

		form.memberTel.focus();
		
		return false;
	}
	
	return true;
}

function memberUpdateFormServlet(memberCode) {

//	alert('memberCode = ' + memberCode);
	
//	document.location.href = "MemberUpdateServlet?memberCode=" + memberCode;
//	document.form.action  = "MemberUpdateServlet?memberCode=" + memberCode;
//	
//	alert('document.form.action = ' + document.form.action);
//	
//	document.form.submit();
	
	var url = 'MemberUpdateFormServlet';
	
	url += '?' + "memberCode=" + memberCode;
	
//	location.href = url;
	
//	alert('url : ' + url);
	
//	window.open(url, 'update', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function memberDeleteFormServlet(memberCode) {

//	alert('memberCode = ' + memberCode);
	
//	document.location.href = "MemberUpdateServlet?memberCode=" + memberCode;
//	document.form.action  = "MemberUpdateServlet?memberCode=" + memberCode;
//	
//	alert('document.form.action = ' + document.form.action);
//	
//	document.form.submit();
	
	if (confirm("삭제하겠습니까?")) {
		
		var url = 'MemberDeleteProServlet';
		
		url += '?' + "memberCode=" + memberCode;

//		alert('url : ' + url);
		location.href = url;		
		
//		window.open(url, '', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	}
	
	return false;	
}

function memberInsertFormServlet() {

	var url = 'MemberInsertFormServlet';
	
//	alert('url : ' + url);
	
	// 팝업창 속도를 빠르기 하기 위해서 2번째 인자를 '' 로 한다.
//	window.open(url, 'insert', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function memberCheckOutFormServlet(memberCode) {

	var url = 'MemberCheckOutFormServlet';
	
	url += '?' + "memberCode=" + memberCode;	
//	location.href = url;	
//	alert('url : ' + url);
	
//	window.open(url, 'checkout', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	window.open(url, '', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	
	return false;	
}

function memberCheckInFormServlet(memberCode) {

	var url = 'MemberCheckInFormServlet';
	
	url += '?' + "memberCode=" + memberCode;	
//	location.href = url;	
//	alert('url : ' + url);
	
	window.open(url, 'checkin', 'width=400, height=300, menubar=no, status=no, toolbar=no');
	
	return false;	
}