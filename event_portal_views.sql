-- event_portal_views.sql
-- Common report views for the Local Community Event Portal

USE community_portal;

CREATE OR REPLACE VIEW v_user_upcoming_events AS
SELECT
    u.user_id,
    u.full_name,
    e.event_id,
    e.title,
    e.city,
    e.start_date
FROM Users u
JOIN Registrations r ON r.user_id = u.user_id
JOIN Events e ON e.event_id = r.event_id
WHERE e.status = 'upcoming'
  AND e.city = u.city;

CREATE OR REPLACE VIEW v_event_feedback_summary AS
SELECT
    e.event_id,
    e.title,
    COUNT(f.feedback_id) AS feedback_count,
    AVG(f.rating) AS average_rating
FROM Events e
LEFT JOIN Feedback f ON f.event_id = e.event_id
GROUP BY e.event_id, e.title;

CREATE OR REPLACE VIEW v_top_feedback_providers AS
SELECT
    u.user_id,
    u.full_name,
    COUNT(f.feedback_id) AS feedback_count
FROM Users u
JOIN Feedback f ON f.user_id = u.user_id
GROUP BY u.user_id, u.full_name
ORDER BY feedback_count DESC;

CREATE OR REPLACE VIEW v_event_resource_counts AS
SELECT
    e.event_id,
    e.title,
    SUM(r.resource_type = 'pdf') AS pdf_count,
    SUM(r.resource_type = 'image') AS image_count,
    SUM(r.resource_type = 'link') AS link_count,
    COUNT(r.resource_id) AS total_resources
FROM Events e
LEFT JOIN Resources r ON r.event_id = e.event_id
GROUP BY e.event_id, e.title;

CREATE OR REPLACE VIEW v_event_session_counts AS
SELECT
    e.event_id,
    e.title,
    COUNT(s.session_id) AS session_count
FROM Events e
LEFT JOIN Sessions s ON s.event_id = e.event_id
GROUP BY e.event_id, e.title;

CREATE OR REPLACE VIEW v_user_engagement AS
SELECT
    u.user_id,
    u.full_name,
    COUNT(DISTINCT r.event_id) AS events_attended,
    COUNT(DISTINCT f.feedback_id) AS feedback_submitted
FROM Users u
LEFT JOIN Registrations r ON r.user_id = u.user_id
LEFT JOIN Feedback f ON f.user_id = u.user_id
GROUP BY u.user_id, u.full_name;
