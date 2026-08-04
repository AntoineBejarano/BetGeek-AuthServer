# Asignación del Club Treecoma

Este documento explica cómo asignar el club "treecoma" al usuario con correo `treecoma11423@gmail.com` como administrador.

## Estructura Creada

Se han creado las siguientes entidades y servicios:

### Entidades
- **Club**: Representa un club en el sistema
  - `id`: Identificador único (UUID)
  - `name`: Nombre del club (único)
  - `description`: Descripción del club
  - `active`: Estado activo/inactivo
  - `create_date`: Fecha de creación
  - `modify_date`: Fecha de modificación

- **ClubUser**: Relación entre usuarios y clubs
  - `id`: Identificador único (autoincremental)
  - `id_club`: ID del club
  - `id_user`: ID del usuario
  - `is_admin`: Indica si el usuario es administrador del club
  - `active`: Estado activo/inactivo
  - `create_date`: Fecha de creación
  - `modify_date`: Fecha de modificación

### Repositorios
- **ClubRepository**: Gestión de clubs
- **ClubUserRepository**: Gestión de relaciones club-usuario

### Servicios
- **ClubService**: Lógica de negocio para clubs
  - `findClubByName(String name)`: Buscar club por nombre
  - `saveClub(Club club)`: Guardar o actualizar un club
  - `assignUserToClub(String clubId, String userId, Boolean isAdmin)`: Asignar usuario a club
  - `getUsersByClub(String clubId)`: Obtener usuarios de un club
  - `getClubsByUser(String userId)`: Obtener clubs de un usuario

### Controlador REST
- **ClubController**: API REST para gestionar clubs
  - `GET /clubs/name/{name}`: Obtener club por nombre
  - `POST /clubs`: Crear un nuevo club
  - `POST /clubs/{clubId}/users`: Asignar usuario a un club
  - `GET /clubs/{clubId}/users`: Obtener usuarios de un club
  - `GET /clubs/users/{userId}`: Obtener clubs de un usuario

## Instalación en Base de Datos

### Opción 1: Ejecutar el Script SQL

1. Conectarse a la base de datos MySQL:
```bash
mysql -h betgeek-database.cltysbwuh4vq.us-east-2.rds.amazonaws.com \
      -u admin \
      -p \
      bebetting_bet_server
```

2. Ejecutar el script:
```bash
mysql -h betgeek-database.cltysbwuh4vq.us-east-2.rds.amazonaws.com \
      -u admin \
      -p \
      bebetting_bet_server < src/main/resources/db/migration/assign-treecoma-club.sql
```

### Opción 2: Usar la API REST

Una vez que la aplicación esté ejecutándose, puedes usar los siguientes endpoints:

1. **Crear el club treecoma**:
```bash
curl -X POST http://localhost:9090/clubs \
  -H "Content-Type: application/json" \
  -d '{
    "name": "treecoma",
    "description": "Club Treecoma",
    "active": true
  }'
```

2. **Asignar el usuario como administrador**:
```bash
# Primero obtener el ID del club y el ID del usuario
CLUB_ID="<club-id>"
USER_ID="<user-id>"

curl -X POST "http://localhost:9090/clubs/${CLUB_ID}/users?userId=${USER_ID}&isAdmin=true"
```

## Verificación

Para verificar que la asignación se realizó correctamente:

```sql
SELECT 
  c.name as club_name,
  u.username as user_email,
  cu.is_admin as is_admin,
  cu.active as active
FROM club_users cu
JOIN clubs c ON c.id = cu.id_club
JOIN main_users u ON u.id = cu.id_user
WHERE c.name = 'treecoma' AND u.username = 'treecoma11423@gmail.com';
```

Esto debería mostrar:
- `club_name`: treecoma
- `user_email`: treecoma11423@gmail.com
- `is_admin`: 1 (true)
- `active`: 1 (true)

## Notas Importantes

1. **Usuario**: Si el usuario con correo `treecoma11423@gmail.com` no existe en la tabla `main_users`, el script SQL lo creará automáticamente con una contraseña temporal. Deberás cambiar la contraseña después.

2. **Contraseña**: El script usa un hash de contraseña dummy (`$2a$10$dummyPasswordHash`). Para establecer una contraseña real, deberás actualizarla usando BCrypt:
```java
String encodedPassword = new BCryptPasswordEncoder().encode("password");
```

3. **Rol**: El usuario se crea con `id_role = 1`. Verifica que este rol existe en tu tabla `roles` o ajusta el valor según corresponda.

4. **Tablas**: El script crea las tablas `clubs` y `club_users` si no existen. Si prefieres usar Hibernate para crear las tablas, asegúrate de configurar `spring.jpa.hibernate.ddl-auto` adecuadamente.
