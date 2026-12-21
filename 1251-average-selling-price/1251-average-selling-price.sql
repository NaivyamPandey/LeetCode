# Write your MySQL query statement below
WITH temp as(
    SELECT 
        p.product_id, 
        COALESCE(SUM(u.units), 0) AS x, 
        COALESCE(SUM(p.price * u.units), 0) AS y
    FROM Prices p
    LEFT JOIN UnitsSold u
        ON p.product_id = u.product_id
        AND p.start_date <= u.purchase_date 
        AND p.end_date >= u.purchase_date 
    GROUP BY p.product_id
)

SELECT product_id,
CASE
    WHEN x = 0 THEN 0
    ELSE ROUND((y/x), 2)
END AS average_price
FROM temp