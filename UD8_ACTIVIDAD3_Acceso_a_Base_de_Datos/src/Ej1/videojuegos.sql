-- Crear base de datos, cambiar las iniciales en el nombre de la base de datos
CREATE DATABASE AE3_tusIniciales;

-- Usar base de datos
USE AE3_tusIniciales;

-- Crear tabla Videojuego
CREATE TABLE Videojuego (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    plataforma VARCHAR(50) NOT NULL,
    stock INT NOT NULL,
    precio DOUBLE NOT NULL
);

-- =========================
-- DATOS DE PRUEBA
-- =========================
INSERT INTO Videojuego (titulo, plataforma, stock, precio) VALUES
('The Legend of Zelda: Tears of the Kingdom', 'Switch', 12, 59.99),
('Super Mario Odyssey', 'Switch', 18, 49.99),
('FIFA 24', 'PS5', 25, 69.99),
('God of War Ragnarök', 'PS5', 10, 69.99),
('Hogwarts Legacy', 'PC', 15, 59.99),
('Minecraft', 'PC', 30, 29.99),
('Red Dead Redemption 2', 'PS4', 8, 39.99),
('GTA V', 'PS5', 20, 39.99),
('Cyberpunk 2077', 'PC', 6, 44.99),
('Animal Crossing: New Horizons', 'Switch', 22, 54.99),
('Elden Ring', 'PS5', 14, 59.99),
('Call of Duty: Modern Warfare III', 'PS5', 16, 74.99);