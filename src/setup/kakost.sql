-- Buat database jika belum ada
CREATE DATABASE IF NOT EXISTS kakost;

-- Gunakan database kakost
USE kakost;

-- Buat tabel user
CREATE TABLE IF NOT EXISTS user (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    level INT,
    email VARCHAR(255),
    phone VARCHAR(20),
    username VARCHAR(100),
    password VARCHAR(255)
);

-- Sisipkan data user awal
INSERT INTO user (level, email, phone, username, password) VALUES
(1, 'admin@example.com', '08000000000', 'admin', 'admin'),
(1, 'ghalib@example.com', '081234567890', 'ghalib', 'ghalib123'),
(1, 'nikita@example.com', '081234567891', 'nikita', 'nikita123'),
(1, 'stenly@example.com', '081234567892', 'stenly', 'stenly123'),
(1, 'nurfiyati@example.com', '081234567893', 'nurfiyati', 'nurfiyati123');

