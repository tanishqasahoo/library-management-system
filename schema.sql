CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE `book` (
                        `BOOK_ID` int NOT NULL,
                        `TITLE` varchar(100) NOT NULL,
                        `AUTHOR` varchar(50) DEFAULT NULL,
                        `COPIES` int DEFAULT '1',
                        PRIMARY KEY (`BOOK_ID`),
                        CONSTRAINT `book_chk_1` CHECK ((`COPIES` >= 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci

CREATE TABLE `issue` (
                         `ISSUE_ID` int NOT NULL AUTO_INCREMENT,
                         `MEMBER_ID` int DEFAULT NULL,
                         `BOOK_ID` int DEFAULT NULL,
                         `ISSUE_DATE` date DEFAULT NULL,
                         `DUE_DATE` date DEFAULT NULL,
                         `RETURN_DATE` date DEFAULT NULL,
                         `FINE` int DEFAULT '0',
                         PRIMARY KEY (`ISSUE_ID`),
                         KEY `MEMBER_ID` (`MEMBER_ID`),
                         KEY `BOOK_ID` (`BOOK_ID`),
                         CONSTRAINT `issue_ibfk_1` FOREIGN KEY (`MEMBER_ID`) REFERENCES `member` (`MEMBER_ID`),
                         CONSTRAINT `issue_ibfk_2` FOREIGN KEY (`BOOK_ID`) REFERENCES `book` (`BOOK_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci

CREATE TABLE `member` (
                          `MEMBER_ID` int NOT NULL AUTO_INCREMENT,
                          `NAME` varchar(50) NOT NULL,
                          `EMAIL` varchar(80) DEFAULT NULL,
                          PRIMARY KEY (`MEMBER_ID`),
                          UNIQUE KEY `EMAIL` (`EMAIL`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci