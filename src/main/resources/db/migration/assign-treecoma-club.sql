-- Script para asignar el club treecoma al usuario treecoma11423@gmail.com como admin

-- 1. Crear las tablas si no existen
CREATE TABLE IF NOT EXISTS `clubs` (
  `id` VARCHAR(255) NOT NULL,
  `name` VARCHAR(255) NOT NULL UNIQUE,
  `description` VARCHAR(500),
  `active` TINYINT(1) NOT NULL DEFAULT 1,
  `create_date` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `modify_date` DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_club_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `club_users` (
  `id` BIGINT NOT NULL AUTO_INCREMENT,
  `id_club` VARCHAR(255) NOT NULL,
  `id_user` VARCHAR(255) NOT NULL,
  `is_admin` TINYINT(1) NOT NULL DEFAULT 0,
  `active` TINYINT(1) NOT NULL DEFAULT 1,
  `create_date` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `modify_date` DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  INDEX `idx_club_users_club` (`id_club`),
  INDEX `idx_club_users_user` (`id_user`),
  UNIQUE KEY `unique_club_user` (`id_club`, `id_user`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. Insertar el club treecoma si no existe
INSERT INTO `clubs` (`id`, `name`, `description`, `active`, `create_date`)
SELECT 
  UUID() as id,
  'treecoma' as name,
  'Club Treecoma' as description,
  1 as active,
  NOW() as create_date
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM `clubs` WHERE `name` = 'treecoma'
);

-- 3. Obtener o crear el usuario con el correo treecoma11423@gmail.com
-- Primero verificamos si el usuario existe
SET @user_id = (SELECT `id` FROM `main_users` WHERE `username` = 'treecoma11423@gmail.com' LIMIT 1);

-- Si no existe, creamos el usuario
INSERT INTO `main_users` (`id`, `username`, `password`, `id_role`, `active`, `first_name`, `last_name`, `create_date`)
SELECT 
  UUID() as id,
  'treecoma11423@gmail.com' as username,
  '$2a$10$dummyPasswordHash' as password,
  1 as id_role,
  1 as active,
  'Treecoma' as first_name,
  'Admin' as last_name,
  NOW() as create_date
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM `main_users` WHERE `username` = 'treecoma11423@gmail.com'
);

-- Obtenemos el ID del usuario (ya sea que existiera o lo acabamos de crear)
SET @user_id = (SELECT `id` FROM `main_users` WHERE `username` = 'treecoma11423@gmail.com' LIMIT 1);

-- 4. Asignar el usuario al club treecoma como administrador
SET @club_id = (SELECT `id` FROM `clubs` WHERE `name` = 'treecoma' LIMIT 1);

-- Insertar o actualizar la relación club-usuario
INSERT INTO `club_users` (`id_club`, `id_user`, `is_admin`, `active`, `create_date`)
VALUES (@club_id, @user_id, 1, 1, NOW())
ON DUPLICATE KEY UPDATE 
  `is_admin` = 1,
  `active` = 1,
  `modify_date` = NOW();

-- 5. Verificar la asignación
SELECT 
  c.name as club_name,
  u.username as user_email,
  cu.is_admin as is_admin,
  cu.active as active
FROM `club_users` cu
JOIN `clubs` c ON c.id = cu.id_club
JOIN `main_users` u ON u.id = cu.id_user
WHERE c.name = 'treecoma' AND u.username = 'treecoma11423@gmail.com';
