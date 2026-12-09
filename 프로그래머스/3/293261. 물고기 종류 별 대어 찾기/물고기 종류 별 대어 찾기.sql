
SELECT 
    ID, FISH_NAME, LENGTH
FROM
    fish_info fi
JOIN 
    fish_name_info fni
ON fi.fish_type = fni.fish_type
WHERE
    (fi.fish_type, length) IN (
        -- 물고기 종류별로 가장 큰 물고기의 ID
        SELECT fish_type, max(length)
        FROM fish_info
        group by fish_type
    )


