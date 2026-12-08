-- 코드를 입력하세요

SELECT 
    a.car_id, IF(b.car_id IS NULL, "대여 가능", "대여중") as AVAILABILITY
FROM
    car_rental_company_rental_history a
LEFT JOIN
    -- 2022년 10월 16일 대여 중인 차
    (
    SELECT car_id
    FROM car_rental_company_rental_history
    WHERE START_DATE <= '2022-10-16' AND END_DATE >= '2022-10-16'
    ) b
    ON a.car_id = b.car_id
GROUP BY a.car_id
ORDER BY a.car_id desc;