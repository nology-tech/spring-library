CREATE USER IF NOT EXISTS 'spring_app'@'localhost' IDENTIFIED BY 'password123';
GRANT ALL PRIVILEGES ON dublin_library.* TO 'spring_app'@'localhost';