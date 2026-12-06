SELECT sum(score) as SCORE, he.EMP_NO, EMP_NAME, POSITION, EMAIL
FROM
    hr_employees he
JOIN
    hr_grade hg
    ON he.emp_no = hg.emp_no
GROUP BY he.emp_no
ORDER BY SCORE desc
LIMIT 1;