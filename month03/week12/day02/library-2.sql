-- 12-р долоо хоног, Мягмар: номын сангийн өгөгдлийн сан (library) — өнөөдрийн өгөгдөл
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)
-- Даваагийн хоёр хүснэгтийг дахин үүсгэж, 4 зохиолч, 10 ном оруулна.

DROP TABLE IF EXISTS loan;      -- 0Б-ийн хүснэгтүүд book, member-ийг заадаг тул эхэлж
DROP TABLE IF EXISTS member;
DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE book (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(200) NOT NULL,
    year      INTEGER,
    borrowed  BOOLEAN NOT NULL DEFAULT FALSE,
    author_id INTEGER NOT NULL REFERENCES author(id)
);

INSERT INTO author (name) VALUES ('Ганбат'), ('Сараа'), ('Номин'), ('Болд');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Цагаан сар',   1998, FALSE, 1),
    ('Хөх морь',     2005, FALSE, 2),
    ('Говийн зам',   2012, FALSE, 1),
    ('Тал нутаг',    2020, TRUE,  2),
    ('Хөх тэнгэр',   1987, TRUE,  3),
    ('Алтан намар',  2015, FALSE, 3),
    ('Хар сүүдэр',   NULL, FALSE, 4),   -- он нь мэдэгдэхгүй
    ('Цагаан шувуу', 2001, TRUE,  1),
    ('Нарны зам',    2019, FALSE, 4),
    ('Говийн шөнө',  1995, FALSE, 3);

SELECT * FROM author;
SELECT * FROM book;

SELECT title, year FROM book ORDER BY year;
/*
	title       |year|
	------------+----+
	Хөх тэнгэр  |1987|
	Говийн шөнө |1995|
	Цагаан сар  |1998|
	Цагаан шувуу|2001|
	Хөх морь    |2005|
	Говийн зам  |2012|
	Алтан намар |2015|
	Нарны зам   |2019|
	Тал нутаг   |2020|
	Хар сүүдэр  |    |
*/


SELECT title, year FROM book ORDER BY year DESC LIMIT 3;
/*	title     |year|
	----------+----+
	Хар сүүдэр|    |
	Тал нутаг |2020|
	Нарны зам |2019|*/

SELECT COUNT(*) FROM book;
--	count|
--	-----+
--	   10|
SELECT COUNT(*) FROM book WHERE borrowed = TRUE;
--	count|
--	-----+
--	    3|

SELECT COUNT(year) FROM book;
--	count|
--	-----+
--	    9|

SELECT name FROM author ORDER BY name;
--	name  |
--	------+
--	Болд  |
--	Ганбат|
--	Номин |
--	Сараа |

SELECT title, year FROM book WHERE year < 2010 ORDER BY year;
--	title       |year|
--	------------+----+
--	Хөх тэнгэр  |1987|
--	Говийн шөнө |1995|
--	Цагаан сар  |1998|
--	Цагаан шувуу|2001|
--	Хөх морь    |2005|

SELECT title, year FROM book WHERE borrowed = TRUE AND year < 2010;
--	title       |year|
--	------------+----+
--	Хөх тэнгэр  |1987|
--	Цагаан шувуу|2001|

SELECT title, year FROM book WHERE author_id = 3 OR year > 2018;
--	title      |year|
--	-----------+----+
--	Тал нутаг  |2020|
--	Хөх тэнгэр |1987|
--	Алтан намар|2015|
--	Нарны зам  |2019|
--	Говийн шөнө|1995|

SELECT title FROM book WHERE year < 2000 OR year >= 2000;
--	title       |
--	------------+
--	Цагаан сар  |
--	Хөх морь    |
--	Говийн зам  |
--	Тал нутаг   |
--	Хөх тэнгэр  |
--	Алтан намар |
--	Цагаан шувуу|
--	Нарны зам   |
--	Говийн шөнө |

SELECT title FROM book WHERE year IS NULL;
--	title     |
--	----------+
--	Хар сүүдэр|

SELECT title FROM book WHERE title LIKE 'Хөх%';
--	title     |
--	----------+
--	Хөх морь  |
--	Хөх тэнгэр|

SELECT title FROM book WHERE title LIKE '%зам';
--	title     |
--	----------+
--	Говийн зам|
--	Нарны зам |

SELECT title FROM book WHERE title LIKE 'хөх%';
--	title|
--	-----+

SELECT title, year FROM book ORDER BY year;
--	title       |year|
--	------------+----+
--	Хөх тэнгэр  |1987|
--	Говийн шөнө |1995|
--	Цагаан сар  |1998|
--	Цагаан шувуу|2001|
--	Хөх морь    |2005|
--	Говийн зам  |2012|
--	Алтан намар |2015|
--	Нарны зам   |2019|
--	Тал нутаг   |2020|
--	Хар сүүдэр  |    |
SELECT title, year FROM book ORDER BY year DESC LIMIT 3;
--	title     |year|
--	----------+----+
--	Хар сүүдэр|    |
--	Тал нутаг |2020|
--	Нарны зам |2019|