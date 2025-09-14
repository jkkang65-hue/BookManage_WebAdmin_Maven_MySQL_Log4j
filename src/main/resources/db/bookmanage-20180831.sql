-- phpMyAdmin SQL Dump
-- version 3.2.3
-- http://www.phpmyadmin.net
--
-- 호스트: localhost
-- 처리한 시간: 18-08-31 22:38 
-- 서버 버전: 5.1.41
-- PHP 버전: 5.2.12

SET SQL_MODE="NO_AUTO_VALUE_ON_ZERO";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

--
-- 데이터베이스: `bookmanage`
--

-- --------------------------------------------------------

--
-- 테이블 구조 `book`
--

CREATE TABLE IF NOT EXISTS `book` (
  `book_code` char(6) NOT NULL,
  `book_name` varchar(50) DEFAULT NULL,
  `book_author` varchar(40) DEFAULT NULL,
  `book_made` varchar(40) DEFAULT NULL,
  `book_price` int(11) DEFAULT NULL,
  `book_lending_possible` tinyint(1) DEFAULT NULL,
  `book_lending_count` int(11) DEFAULT NULL,
  PRIMARY KEY (`book_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- 테이블의 덤프 데이터 `book`
--

INSERT INTO `book` (`book_code`, `book_name`, `book_author`, `book_made`, `book_price`, `book_lending_possible`, `book_lending_count`) VALUES
('b00001', '소설같은자바', '소설같은자바_지은이', '소설같은자바_출판사', 13000, 0, 6),
('b00002', '성경책', '성경책_지은이', '성경책_출판사', 21000, 0, 3),
('b00003', '표준전과1', '표준전과_지은이', '표준전과_출판사', 20200, 1, 5),
('b00004', 'C#', 'C#_지은이', 'C#_출판사', 10300, 0, 3),
('b00005', 'C++', 'C++_지은이', 'C++_출판사', 14000, 0, 2),
('b00006', 'Java', 'Java_지은이', 'Java_출판사', 12300, 0, 1),
('b00007', '동아전과', '동아전과_지은이', '동아전과_출판사', 21000, 0, 5),
('b00008', '육개장사발면', '육개장사발면_지은이', '육개장사발면_출판사', 33000, 0, 3),
('b00009', 'CPP', 'CPP_저자', 'CPP_출판사', 21000, 1, 0),
('b00010', '자바스크립트', '자바스크립트_저자', '자바스크립트', 15000, 1, 0),
('b00011', '현모양처', '현모양처_저자', '현모양처_출판사', 9500, 1, 0);

-- --------------------------------------------------------

--
-- 테이블 구조 `member`
--

CREATE TABLE IF NOT EXISTS `member` (
  `member_code` char(6) NOT NULL,
  `member_name` varchar(10) DEFAULT NULL,
  `member_email` varchar(50) NOT NULL,
  `member_tel` varchar(15) DEFAULT NULL,
  `member_lending_count` int(11) DEFAULT NULL,
  PRIMARY KEY (`member_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- 테이블의 덤프 데이터 `member`
--

INSERT INTO `member` (`member_code`, `member_name`, `member_email`, `member_tel`, `member_lending_count`) VALUES
('m00001', '김철수1', 'cskim@hanmail.net', '010-7512-1092', 5),
('m00002', '한종옥', 'jyhan@gmail.com', '016-2314-4442', 1),
('m00003', '최나연1', 'nychoi@naver.com', '010-1234-5634', 2),
('m00004', '이다연', 'dylee@google.com', '011-1234-5533', 4),
('m00005', '우주인', 'jiwoo@seoul.co.kr', '010-4092-1245', 0),
('m00006', '정보름1', 'bljeong@daum.net', '010-8024-4432', 1),
('m00007', '김유신', 'yskim@jbnu.com', '010-7243-2093', 0),
('m00008', '유관순', 'ksyou@hanmail.com', '017-1894-6512', 1),
('m00009', '하루방', 'rbha@gmail.com', '010-8713-9412', 3),
('m00010', '맥아더', 'admac@business.com', '018-0312-8432', 1),
('m00011', '사미자', 'mjsa@gmail.co.kr', '010-2321-3333', 0),
('m00012', '레이건', 'dklee@onmail.com', '018-0231-2311', 0),
('m00013', '이승철', 'sclee@hanmail.net', '010-6123-8212', 1),
('m00014', '김미현', 'mhkim@yahoo.com', '010-9102-4311', 3),
('m00015', '신현덕', 'hdshin@yahoo.co.kr', '010-2322-1333', 1),
('m00016', '박달재', 'djpark@naver.com', '010-2331-3213', 0),
('m00017', '한석병', 'sbhan@empas.com', '010-7102-3412', 0),
('m00018', '한석봉', 'sbhan@hanmail.net', '010-2122-1111', 0);

-- --------------------------------------------------------

--
-- 테이블 구조 `receiptspayments`
--

CREATE TABLE IF NOT EXISTS `receiptspayments` (
  `member_code` char(6) NOT NULL,
  `book_code` char(6) NOT NULL,
  `lending_date` date DEFAULT NULL,
  `return_date` date DEFAULT NULL,
  KEY `member_code` (`member_code`),
  KEY `book_code` (`book_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- 테이블의 덤프 데이터 `receiptspayments`
--

INSERT INTO `receiptspayments` (`member_code`, `book_code`, `lending_date`, `return_date`) VALUES
('m00003', 'b00003', '2016-07-04', '2016-07-04'),
('m00009', 'b00007', '2016-07-05', '2016-07-05'),
('m00001', 'b00007', '2016-07-04', '2016-07-04'),
('m00004', 'b00001', '2016-07-04', '2016-07-05'),
('m00008', 'b00004', '2016-07-05', '2016-07-05'),
('m00001', 'b00007', '2016-07-05', '2016-07-10'),
('m00003', 'b00001', '2016-07-06', '2016-07-10'),
('m00004', 'b00001', '2016-07-10', '2016-07-10'),
('m00014', 'b00001', '2016-07-01', '2016-08-15'),
('m00009', 'b00002', '2016-07-13', '2016-08-03'),
('m00014', 'b00004', '2016-07-13', '2016-08-03'),
('m00010', 'b00008', '2016-07-12', '2016-08-03'),
('m00001', 'b00003', '2016-08-03', '2016-08-03'),
('m00001', 'b00002', '2016-08-03', NULL),
('m00002', 'b00006', '2016-08-09', NULL),
('m00009', 'b00008', '2016-08-10', NULL),
('m00001', 'b00005', '2016-08-10', NULL),
('m00014', 'b00004', '2016-08-10', NULL),
('m00013', 'b00003', '2016-08-10', '2016-08-18'),
('m00006', 'b00007', '2016-08-10', '2016-08-18'),
('m00015', 'b00001', '2016-08-18', NULL),
('m00004', 'b00007', '2016-09-07', NULL);

-- --------------------------------------------------------

--
-- Stand-in structure for view `return_manage_view`
--
CREATE TABLE IF NOT EXISTS `return_manage_view` (
`도서코드` char(6)
,`도서명` varchar(50)
,`저자` varchar(40)
,`출판사` varchar(40)
,`가격` int(11)
,`총대여횟수` int(11)
,`회원코드` char(6)
,`성명` varchar(10)
,`전화번호` varchar(15)
,`대여일` date
);
-- --------------------------------------------------------

--
-- Stand-in structure for view `return_view`
--
CREATE TABLE IF NOT EXISTS `return_view` (
`book_code` char(6)
,`book_name` varchar(50)
,`member_code` char(6)
,`member_name` varchar(10)
,`lending_date` date
);
-- --------------------------------------------------------

--
-- Stand-in structure for view `search_book_view`
--
CREATE TABLE IF NOT EXISTS `search_book_view` (
`도서코드` char(6)
,`도서명` varchar(50)
,`대여일` date
,`반납일` date
,`멤버코드` char(6)
);
-- --------------------------------------------------------

--
-- Stand-in structure for view `statistics_by_book_view`
--
CREATE TABLE IF NOT EXISTS `statistics_by_book_view` (
`member_code` char(6)
,`member_name` varchar(10)
,`book_code` char(6)
,`book_name` varchar(50)
,`book_made` varchar(40)
,`book_author` varchar(40)
,`book_price` int(11)
,`lending_date` date
,`return_date` date
,`overdue` varchar(1)
);
-- --------------------------------------------------------

--
-- Stand-in structure for view `statistics_by_member_view`
--
CREATE TABLE IF NOT EXISTS `statistics_by_member_view` (
`member_code` char(6)
,`member_name` varchar(10)
,`book_code` char(6)
,`book_name` varchar(50)
,`book_made` varchar(40)
,`book_author` varchar(40)
,`book_price` int(11)
,`lending_date` date
,`return_date` date
,`overdue` varchar(1)
);
-- --------------------------------------------------------

--
-- Structure for view `return_manage_view`
--
DROP TABLE IF EXISTS `return_manage_view`;
-- 사용중(#1142 - SHOW VIEW command denied to user 'book_user'@'localhost' for table 'return_manage_view')

-- --------------------------------------------------------

--
-- Structure for view `return_view`
--
DROP TABLE IF EXISTS `return_view`;
-- 사용중(#1142 - SHOW VIEW command denied to user 'book_user'@'localhost' for table 'return_view')

-- --------------------------------------------------------

--
-- Structure for view `search_book_view`
--
DROP TABLE IF EXISTS `search_book_view`;
-- 사용중(#1142 - SHOW VIEW command denied to user 'book_user'@'localhost' for table 'search_book_view')

-- --------------------------------------------------------

--
-- Structure for view `statistics_by_book_view`
--
DROP TABLE IF EXISTS `statistics_by_book_view`;
-- 사용중(#1142 - SHOW VIEW command denied to user 'book_user'@'localhost' for table 'statistics_by_book_view')

-- --------------------------------------------------------

--
-- Structure for view `statistics_by_member_view`
--
DROP TABLE IF EXISTS `statistics_by_member_view`;
-- 사용중(#1142 - SHOW VIEW command denied to user 'book_user'@'localhost' for table 'statistics_by_member_view')

--
-- Constraints for dumped tables
--

--
-- Constraints for table `receiptspayments`
--
ALTER TABLE `receiptspayments`
  ADD CONSTRAINT `receiptspayments_ibfk_1` FOREIGN KEY (`member_code`) REFERENCES `member` (`member_code`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `receiptspayments_ibfk_2` FOREIGN KEY (`book_code`) REFERENCES `book` (`book_code`) ON DELETE CASCADE ON UPDATE CASCADE;
