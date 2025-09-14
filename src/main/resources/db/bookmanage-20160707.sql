-- phpMyAdmin SQL Dump
-- version 3.2.3
-- http://www.phpmyadmin.net
--
-- 호스트: 127.0.0.1
-- 처리한 시간: 16-07-07 12:36 
-- 서버 버전: 5.1.41
-- PHP 버전: 5.4.45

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
('b00001', '소설같은자바', '소설같은자바_지은이', '소설같은자바_출판사', 11000, 0, 2),
('b00002', '성경책', '성경책_지은이', '성경책_출판사', 20000, 1, 1),
('b00003', '표준전과', '표준전과_지은이', '표준전과_출판사', 20100, 1, 2),
('b00004', 'C#', 'C#_지은이', 'C#_출판사', 10300, 0, 2),
('b00005', 'C++', 'C++_지은이', 'C++_출판사', 14000, 1, 1),
('b00006', 'Java', 'Java_지은이', 'Java_출판사', 12300, 1, 0),
('b00007', '동아전과', '동아전과_지은이', '동아전과_출판사', 21000, 0, 3),
('b00008', '육개장사발면', '육개장사발면_지은이', '육개장사발면_출판사', 32000, 1, 0),
('b00009', '홍길동영웅전', '홍길동', '길벗출판사', 12500, 1, 0),
('b00010', '이순신영웅전', '이순신영웅전_저자', '빗고을출판사', 23000, 1, 0),
('b00011', '세계는넓다', '이근팔', '파란마음', 21000, 1, 0),
('b00012', '초등국어', '초등국어_지은이', '초등출판사', 21000, 1, 0);

-- --------------------------------------------------------

--
-- 테이블 구조 `member`
--

CREATE TABLE IF NOT EXISTS `member` (
  `member_code` char(6) NOT NULL,
  `member_name` varchar(10) DEFAULT NULL,
  `member_tel` varchar(15) DEFAULT NULL,
  `member_lending_count` int(11) DEFAULT NULL,
  PRIMARY KEY (`member_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- 테이블의 덤프 데이터 `member`
--

INSERT INTO `member` (`member_code`, `member_name`, `member_tel`, `member_lending_count`) VALUES
('m00001', '김철수', '010-4752-9370', 2),
('m00002', '정미현', '010-9821-1871', 1),
('m00003', '최나연', '010-1812-8121', 2),
('m00004', '이다연', '010-9123-1351', 2),
('m00005', '홍길동', '070-8793-9393', 1),
('m00006', '이순신', '010-2301-3123', 0),
('m00007', '김유신', '010-7243-2093', 0),
('m00008', '유관순', '017-1894-6512', 1),
('m00009', '하루방', '010-8713-9412', 1),
('m00010', '맥아더', '018-0312-8431', 0),
('m00011', '노무현', '010-4098-1233', 1),
('m00012', '레이건', '018-0231-2311', 0),
('m00013', '이승철', '010-6123-8212', 0),
('m00014', '김교범', '010-2301-3193', 0),
('m00015', '서승호', '010-7102-9032', 0);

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
('m00003', 'b00003', '2016-06-01', '2016-07-04'),
('m00009', 'b00007', '2016-06-05', '2016-07-05'),
('m00005', 'b00002', '2016-06-04', '2016-07-05'),
('m00001', 'b00007', '2016-06-04', '2016-07-04'),
('m00004', 'b00001', '2016-07-04', '2016-07-05'),
('m00011', 'b00005', '2016-07-05', '2016-07-05'),
('m00002', 'b00003', '2016-06-05', '2016-07-05'),
('m00008', 'b00004', '2016-07-05', '2016-07-05'),
('m00001', 'b00007', '2016-06-05', NULL),
('m00003', 'b00001', '2016-07-06', NULL),
('m00004', 'b00004', '2016-07-07', NULL);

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

CREATE ALGORITHM=UNDEFINED DEFINER=`book_user`@`localhost` SQL SECURITY DEFINER VIEW `return_manage_view` AS select `r`.`book_code` AS `도서코드`,`b`.`book_name` AS `도서명`,`b`.`book_author` AS `저자`,`b`.`book_made` AS `출판사`,`b`.`book_price` AS `가격`,`b`.`book_lending_count` AS `총대여횟수`,`r`.`member_code` AS `회원코드`,`m`.`member_name` AS `성명`,`m`.`member_tel` AS `전화번호`,`r`.`lending_date` AS `대여일` from ((`book` `b` join `member` `m`) join `receiptspayments` `r`) where ((`b`.`book_lending_possible` = 0) and isnull(`r`.`return_date`) and (`r`.`book_code` = `b`.`book_code`) and (`r`.`member_code` = `m`.`member_code`));

-- --------------------------------------------------------

--
-- Structure for view `return_view`
--
DROP TABLE IF EXISTS `return_view`;

CREATE ALGORITHM=UNDEFINED DEFINER=`book_user`@`localhost` SQL SECURITY DEFINER VIEW `return_view` AS select `r`.`book_code` AS `book_code`,`b`.`book_name` AS `book_name`,`r`.`member_code` AS `member_code`,`m`.`member_name` AS `member_name`,`r`.`lending_date` AS `lending_date` from ((`book` `b` join `member` `m`) join `receiptspayments` `r`) where ((`b`.`book_lending_possible` = 0) and isnull(`r`.`return_date`) and (`r`.`book_code` = `b`.`book_code`) and (`r`.`member_code` = `m`.`member_code`));

-- --------------------------------------------------------

--
-- Structure for view `search_book_view`
--
DROP TABLE IF EXISTS `search_book_view`;

CREATE ALGORITHM=UNDEFINED DEFINER=`book_user`@`localhost` SQL SECURITY DEFINER VIEW `search_book_view` AS select `r`.`book_code` AS `도서코드`,`b`.`book_name` AS `도서명`,`r`.`lending_date` AS `대여일`,`r`.`return_date` AS `반납일`,`m`.`member_code` AS `멤버코드` from ((`book` `b` join `member` `m`) join `receiptspayments` `r`) where ((`m`.`member_code` = `r`.`member_code`) and (`r`.`book_code` = `b`.`book_code`));

-- --------------------------------------------------------

--
-- Structure for view `statistics_by_member_view`
--
DROP TABLE IF EXISTS `statistics_by_member_view`;

CREATE ALGORITHM=UNDEFINED DEFINER=`book_user`@`localhost` SQL SECURITY DEFINER VIEW `statistics_by_member_view` AS select `r`.`member_code` AS `member_code`,`m`.`member_name` AS `member_name`,`r`.`book_code` AS `book_code`,`b`.`book_name` AS `book_name`,`b`.`book_made` AS `book_made`,`b`.`book_author` AS `book_author`,`b`.`book_price` AS `book_price`,`r`.`lending_date` AS `lending_date`,`r`.`return_date` AS `return_date`,(case when ((to_days(ifnull(`r`.`return_date`,curdate())) - to_days(`r`.`lending_date`)) >= 7) then 'Y' else 'N' end) AS `overdue` from ((`book` `b` join `receiptspayments` `r`) join `member` `m`) where ((`m`.`member_code` = `r`.`member_code`) and (`r`.`book_code` = `b`.`book_code`));

--
-- Constraints for dumped tables
--

--
-- Constraints for table `receiptspayments`
--
ALTER TABLE `receiptspayments`
  ADD CONSTRAINT `receiptspayments_ibfk_2` FOREIGN KEY (`book_code`) REFERENCES `book` (`book_code`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `receiptspayments_ibfk_1` FOREIGN KEY (`member_code`) REFERENCES `member` (`member_code`) ON DELETE CASCADE ON UPDATE CASCADE;
