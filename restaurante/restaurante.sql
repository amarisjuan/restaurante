-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Versión del servidor:         10.4.32-MariaDB - mariadb.org binary distribution
-- SO del servidor:              Win64
-- HeidiSQL Versión:             12.10.0.7000
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Volcando estructura de base de datos para restaurante
CREATE DATABASE IF NOT EXISTS `restaurante` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */;
USE `restaurante`;

-- Volcando estructura para tabla restaurante.pedidos
CREATE TABLE IF NOT EXISTS `pedidos` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `fecha` date NOT NULL,
  `mesa` int(11) NOT NULL,
  `plato_id` bigint(20) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK_pedidos_platos` (`plato_id`),
  CONSTRAINT `FK_pedidos_platos` FOREIGN KEY (`plato_id`) REFERENCES `platos` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla restaurante.pedidos: ~6 rows (aproximadamente)
REPLACE INTO `pedidos` (`id`, `fecha`, `mesa`, `plato_id`) VALUES
	(13, '2025-09-17', 1, 1),
	(14, '2025-09-17', 2, 2),
	(15, '2025-09-17', 3, 9),
	(16, '2025-09-17', 4, 6),
	(17, '2025-09-16', 1, 5),
	(18, '2025-09-15', 2, 3);

-- Volcando estructura para tabla restaurante.platos
CREATE TABLE IF NOT EXISTS `platos` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `precio` double NOT NULL,
  `disponible` bit(1) NOT NULL DEFAULT b'1',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Volcando datos para la tabla restaurante.platos: ~9 rows (aproximadamente)
REPLACE INTO `platos` (`id`, `nombre`, `precio`, `disponible`) VALUES
	(1, 'Arroz con pollo', 18000, b'1'),
	(2, 'Bandeja paisa', 27000, b'1'),
	(3, 'Sopa de verduras', 12000, b'1'),
	(4, 'Pizza Margarita', 22500, b'0'),
	(5, 'Lasaña de carne', 30000, b'1'),
	(6, 'Hamburguesa doble', 24000, b'1'),
	(7, 'Ensalada César', 15000, b'1'),
	(8, 'Filete de pescado', 33000, b'0'),
	(9, 'Lechona tolimense', 23500, b'1');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
