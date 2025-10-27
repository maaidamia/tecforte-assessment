-- [PostgreSQL] Given 3 database tables: team, player and player_match_stat.
-- 1 team can have multiple players, meanwhile 1 player can have multipler player_match_stat with different match_date.
------------------------------------------------------------
-- Query 1
-- Query to list all players name from team that call “Chicago Bulls”, 
-- and each players average score and average assist.
------------------------------------------------------------
SELECT 
    a.name AS player_name,
    ROUND(AVG(c.score), 2) AS avg_score,
    ROUND(AVG(c.assist), 2) AS avg_assist
FROM player a
JOIN team b ON a.team_id = b.id
JOIN player_match_stat c ON a.id = c.player_id
WHERE b.name = 'Chicago Bulls'
GROUP BY a.name;

------------------------------------------------------------
-- Query 2
-- Query to list Top 5 players with highest total score within Year 2021. 
-- The result should show team name, player Name and total score. 
-- The result also should display highest score player first.
------------------------------------------------------------
SELECT 
    c.name AS team_name,
    b.name AS player_name,
    SUM(a.score) AS total_score
FROM player_match_stat a
JOIN player b ON a.player_id = b.id
JOIN team c ON b.team_id = c.id
WHERE EXTRACT(YEAR FROM a.match_date) = 2021
GROUP BY c.name, b.name
ORDER BY total_score DESC
LIMIT 5;

------------------------------------------------------------
-- Query 3
-- Query that have “Jordan” as input, and return results if match any team name or player name. 
-- The search is case insensitive and by wildcard. 
-- The result should return “Name”(either team name or player name) and result type (“Player” or “Team”). 
-- Example: “Michael Jordan”, “Player”
------------------------------------------------------------
SELECT 
    name AS result_name,
    'Player' AS result_type
FROM player
WHERE name ILIKE '%Jordan%'

UNION ALL

SELECT 
    name AS result_name,
    'Team' AS result_type
FROM team
WHERE name ILIKE '%Jordan%';
