-- 12-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library)
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- TODO 1: book хүснэгт
--   id        SERIAL PRIMARY KEY
--   title     VARCHAR(200), хоосон байж болохгүй
--   year      INTEGER
--   borrowed  BOOLEAN, хоосон байж болохгүй, анхдагч утга FALSE
--   author_id INTEGER, хоосон байж болохгүй, author(id)-г заана

CREATE TABLE book (
    id   SERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    year INTEGER,
    borrowed BOOLEAN DEFAULT FALSE,
    author_id INTEGER REFERENCES author(id)
);

INSERT INTO author (name) VALUES ('Ганбат'), ('Сараа');

--  id|name  |
--  --+------+
--   1|Ганбат|
--   2|Сараа |

INSERT INTO author (name) values ('Номин');
--  id|name  |
--  --+------+
--   1|Ганбат|
--   2|Сараа |
--   3|Номин |

-- TODO 2: гурван ном нэм
--   «Цагаан сар» (Ганбат, 1998), «Хөх морь» (Сараа, 2005), «Говийн зам» (Ганбат, 2012)

INSERT INTO book (title, "year", author_id)
VALUES 
('Цагаан сар', 1998, 1),
('Хөх морь', 2005, 2),
('Говийн зам', 2012, 1);
SELECT * FROM book;

SELECT * FROM author;
