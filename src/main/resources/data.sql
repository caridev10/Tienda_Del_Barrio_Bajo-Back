INSERT INTO users (id, name, email, password, role, created_at, updated_at)
VALUES 
  (1, 'Admin', 'admin@tiendadelbarriobajo.cl', 'password', 'ADMIN', NOW(), NOW()),
  (2, 'Vendedor', 'vendedor@tiendadelbarriobajo.cl', 'password', 'VENDEDOR', NOW(), NOW()),
  (3, 'Cliente', 'cliente@example.cl', 'password', 'CLIENTE', NOW(), NOW())
ON DUPLICATE KEY UPDATE email=email;

