
    
-- 저 갯수를 가진 식당을 갖고오면되잖아

SELECT 
    food_type, rest_id, rest_name, favorites
FROM
    rest_info
WHERE
    (food_type, favorites) IN
    (
    -- 음식 종류 별 가장 많은 즐겨찾기 갯수 
SELECT food_type, max(favorites)
FROM
    rest_info
GROUP BY 
    food_type
    )
ORDER BY food_type desc;