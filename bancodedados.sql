--1
SELECT COUNT(*) AS total_customers
FROM customers;

--2
SELECT COUNT(*) AS total_rooms
FROM rooms;

--3
SELECT COUNT(*) AS open_reservations
FROM reservations
WHERE status IN ('0', '1');

--4
SELECT COUNT(*) AS available_rooms
FROM rooms r
WHERE NOT EXISTS (
    SELECT 1
    FROM reservations res
    WHERE res.room_id = r.id
      AND res.status <> '1'
      AND CURRENT_DATE BETWEEN res.checkin AND res.checkout
);

--5
SELECT COUNT(*) AS occupied_rooms
FROM rooms r
WHERE EXISTS (
    SELECT 1
    FROM reservations res
    WHERE res.room_id = r.id
      AND res.status =  '1'
      AND CURRENT_DATE BETWEEN res.checkin AND res.checkout
);

--6
SELECT COUNT(*) AS future_reservations
FROM reservations
WHERE status = '0'
  AND checkin > CURRENT_DATE;

--7
SELECT *
FROM rooms
ORDER BY price DESC
    LIMIT 1;

--8
SELECT r.id, r.room_number, COUNT(*) AS total_cancellations
FROM rooms r JOIN reservations res ON res.room_id = r.id
WHERE res.status = '4'
GROUP BY r.id, r.room_number
ORDER BY total_cancellations DESC
    LIMIT 1;