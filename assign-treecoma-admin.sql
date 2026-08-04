-- Script para asignar el club "treecoma" al usuario treecoma11423@gmail.com como admin

-- 1. Buscar si existe el usuario con ese email
SELECT @user_id := id FROM main_users WHERE username = 'treecoma11423@gmail.com' LIMIT 1;

-- 2. Buscar si existe el club treecoma
SELECT @club_id := id FROM clubs WHERE name = 'treecoma' LIMIT 1;

-- 3. Si existe el club y el usuario, asignar como admin
INSERT INTO club_users (id_club, id_user, is_admin, active, create_date)
VALUES (@club_id, @user_id, 1, 1, NOW())
ON DUPLICATE KEY UPDATE 
  is_admin = 1,
  active = 1,
  modify_date = NOW();

-- 4. Verificar la asignación
SELECT 
  c.name as club_name,
  u.username as user_email,
  cu.is_admin as is_admin,
  cu.active as active
FROM club_users cu
JOIN clubs c ON c.id = cu.id_club
JOIN main_users u ON u.id = cu.id_user
WHERE c.name = 'treecoma' AND u.username = 'treecoma11423@gmail.com';
