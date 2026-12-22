INSERT INTO book (title, author_id) VALUES ('Алга', 9);

    SQL Error [23503]: ERROR: insert or update on table "book" violates foreign key constraint "book_author_id_fkey"
    Detail: Key (author_id)=(9) is not present in table "author".

INSERT INTO book (author_id) VALUES (1);

    SQL Error [23502]: ERROR: null value in column "title" of relation "book" violates not-null constraint
    Detail: Failing row contains (6, null, null, f, 1).

INSERT INTO book (title, year, author_id) VALUES ('Тал нутаг', 2020, 2);

       id|title     |year|borrowed|author_id|
       --+----------+----+--------+---------+
        1|Цагаан сар|1998|false   |        1|
        2|Хөх морь  |2005|false   |        2|
        3|Говийн зам|2012|false   |        1|
        4|Тал нутаг |2020|false   |        2|

SELECT id, title FROM book ORDER BY id;

       id|title     |
       --+----------+
        1|Цагаан сар|
        2|Хөх морь  |
        3|Говийн зам|
        4|Тал нутаг |