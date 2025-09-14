-- 사전 조치사항
--drop database bookmanage;
--create database bookmanage;
--use bookmanage;
--grant select,drop,insert,update,create,delete on bookmanage.* to book_user identified by 'rootroot';


-- 1. book 테이블 생성
CREATE TABLE book (
	book_code CHAR(6) PRIMARY KEY,
	book_name VARCHAR(50),
	book_author VARCHAR(40),
	book_made VARCHAR(40),
	book_price INT,
	book_lending_possible BOOL,
	book_lending_count INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8;


-- 2. member 테이블 생성
CREATE TABLE member(
	member_code CHAR(6) PRIMARY KEY,
	member_name VARCHAR(10),
	member_email VARCHAR(50),
	member_tel VARCHAR(15),
	member_lending_count INT
) ENGINE=InnoDB DEFAULT CHARSET=utf8;


-- 3. receiptspayments 테이블 생성, Foreign Key 제약조건 생성
CREATE TABLE receiptspayments(
	member_code CHAR(6) NOT NULL,
	book_code CHAR(6) NOT NULL,
	lending_date DATE,
	return_date DATE
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

ALTER TABLE receiptspayments ADD FOREIGN KEY (member_code) REFERENCES member
(member_code) ON DELETE CASCADE ON UPDATE CASCADE;

ALTER TABLE receiptspayments ADD FOREIGN KEY (book_code) REFERENCES book
(book_code) ON DELETE CASCADE ON UPDATE CASCADE;



-- 4. "반납 관리" 프로그램 내 반납필요 도서목록 view, 반납대상 도서목록
CREATE VIEW return_view AS
SELECT r.book_code, b.book_name, r.member_code, m.member_name, r.lending_date
FROM book b, member m, receiptspayments r
WHERE b.book_lending_possible = false
AND r.return_date IS null
AND r.book_code = b.book_code 
AND r.member_code = m.member_code;


-- 5. "반납 관리" 프로그램 내 반납관련 데이터 view, 반납대상 도서목록을 좀더 자세이
CREATE VIEW return_manage_view AS
SELECT r.book_code '도서코드', b.book_name '도서명', b.book_author '저자', b.book_made '출판사', b.book_price '가격', b.book_lending_count '총대여횟수', 
r.member_code '회원코드', m.member_name '성명', m.member_tel '전화번호', r.lending_date '대여일'
FROM book b, member m, receiptspayments r
WHERE book_lending_possible = false
AND return_date IS null
AND r.book_code = b.book_code
AND r.member_code = m.member_code;


-- 6. "회원 검색" 프로그램 내 대여정보 데이터 view
CREATE VIEW search_book_view AS
SELECT r.book_code '도서코드', b.book_name '도서명', r.lending_date '대여일', r.return_date '반납일',m.member_code '멤버코드'
FROM book b, member m, receiptspayments r
WHERE m.member_code = r.member_code
AND r.book_code = b.book_code;


-- 7. "도서대출 통계 - 회원별" View
CREATE VIEW statistics_by_member_view AS
SELECT r.member_code, m.member_name, r.book_code, b.book_name, b.book_made,
		b.book_author, b.book_price, r.lending_date, r.return_date, 
		(
		CASE
			WHEN DATEDIFF(ifnull(r.return_date, curdate()), r.lending_date) >= 7 
				THEN 'Y'
			ELSE 'N'
		END
		) AS overdue
		FROM book b, receiptspayments r, member m
		WHERE m.member_code = r.member_code AND r.book_code = b.book_code
		ORDER BY r.member_code;
		
		
-- 8. "도서대출 통계 - 도서별" View
CREATE VIEW statistics_by_book_view AS
SELECT r.member_code, m.member_name, r.book_code, b.book_name, b.book_made,
		b.book_author, b.book_price, r.lending_date, r.return_date, 
		(
		CASE
			WHEN DATEDIFF(ifnull(r.return_date, curdate()), r.lending_date) >= 7 
				THEN 'Y'
			ELSE 'N'
		END
		) AS overdue
		FROM book b, receiptspayments r, member m
		WHERE m.member_code = r.member_code AND r.book_code = b.book_code
		ORDER BY r.book_code;		

-- 여기까지가 마지막 작업
		
		
--		CREATE VIEW statistics_by_member_view AS
--SELECT r.member_code, m.member_name, r.book_code, b.book_name, b.book_made,
--		b.book_author, b.book_price, r.lending_date, r.return_date, 
--		(
--		CASE
--			WHEN r.return_date IS NOT null
--				THEN 'N' 
--			WHEN DATEDIFF(ifnull(r.return_date, curdate()), r.lending_date) >= 7 
--				THEN 'Y'
--			ELSE 'N'
--		END
--		) AS overdue
--		FROM book b, receiptspayments r, member m
--		WHERE m.member_code = r.member_code AND r.book_code = b.book_code;
		
		
		

		
		
select * from statistics_by_member_view;
select * from book;
select m.member_code, m.member_name, r.lending_date , r.return_date ,(case when DATEDIFF(r.return_date,r.lending_date ) >=3 then 'Y' else 'N' end ) from book b, receiptspayments r,  
member m where m.member_code = r.member_code and r.book_code = b.book_code  
and b.book_code = 'A001';

select * from bookmanage.receiptspayments;

insert into bookmanage.receiptspayments values('d123','a001','2015-12-14',null);
insert into bookmanage.receiptspayments values('d123','a001','2015-12-13',null);

select m.member_code, m.member_name, r.lending_date , r.return_date ,
(case 
when r.return_date is not null then 'N' 
when DATEDIFF(ifnull(r.return_date,curdate()),r.lending_date )>=3 
then 'Y' else 'N' end ) 
from book b, receiptspayments r, member m 
where m.member_code = r.member_code and r.book_code = b.book_code and b.book_code = 'A001'