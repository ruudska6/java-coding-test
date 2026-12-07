

SELECT MONTH(start_date) MONTH, CAR_ID, count(*) as RECORDS
FROM
    car_rental_company_rental_history
where
    car_id in (
            SELECT car_id
            FROM
                car_rental_company_rental_history
            WHERE
                YEAR(START_DATE) = 2022 AND
                MONTH(START_DATE) >= 8 AND 
                MONTH(START_DATE) <= 10
            GROUP BY
                car_id
            HAVING
                count(start_date) >= 5     
    )
    AND 
    YEAR(START_DATE) = 2022 AND
    MONTH(START_DATE) >= 8 AND 
    MONTH(START_DATE) <= 10
    
GROUP BY
    MONTH(START_DATE), CAR_ID
ORDER BY
    MONTH(START_DATE) asc, car_id desc