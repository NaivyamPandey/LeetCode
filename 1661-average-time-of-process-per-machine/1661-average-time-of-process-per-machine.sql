# Write your MySQL query statement below
WITH start_cte AS(
    SELECT machine_id, process_id, timestamp
    FROM Activity
    WHERE activity_type = 'start'
),

end_cte AS(
    SELECT machine_id, process_id, timestamp
    FROM Activity
    WHERE activity_type = 'end'
)

SELECT 
    s.machine_id, 
    ROUND(SUM(e.timestamp - s.timestamp) / COUNT(s.machine_id), 3) AS processing_time
FROM start_cte s
INNER JOIN end_cte e
    ON s.machine_id = e.machine_id
    AND s.process_id = e.process_id
GROUP BY s.machine_id
