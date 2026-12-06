-- 부서별로 점수 합계가 가장 높은 직원
SELECT
    sum(score), he.emp_no, emp_name, position, email
FROM 
    hr_employees he
JOIN
    hr_department hd
    ON he.dept_id = hd.dept_id
JOIN
    hr_grade hg
    ON he.emp_no = hg.emp_no
GROUP BY
    he.emp_no
ORDER BY sum(score) desc
LIMIT 1;