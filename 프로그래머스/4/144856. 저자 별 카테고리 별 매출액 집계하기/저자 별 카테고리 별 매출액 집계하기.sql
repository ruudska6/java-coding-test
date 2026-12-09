-- 코드를 입력하세요
SELECT 
    a.author_id, author_name, category, sum(price * sales)
FROM 
    book_sales bs
JOIN
    book b
    ON bs.book_id = b.book_id
JOIN
    author a
    ON b.author_id = a.author_id

WHERE
    YEAR(SALES_DATE) = 2022 AND MONTH(SALES_DATE) = 1
GROUP BY
    author_name, category

ORDER BY
    a.author_id asc, category desc
