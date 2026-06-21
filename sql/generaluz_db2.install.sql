-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 20, 2026 at 02:22 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `generaluz_db2`
--

-- --------------------------------------------------------

--
-- Table structure for table `detalle_cliente`
--

CREATE TABLE `detalle_cliente` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `detalle_cliente`
--

INSERT INTO `detalle_cliente` (`id`, `nombre`, `email`, `telefono`, `created_at`) VALUES
(1, 'Daniel Perales', 'test@demo.com', '23455', '2026-04-19 23:47:00'),
(2, 'Mario Zevallos', 'mario@gmail.com', '2342345', '2026-04-20 00:20:44');

-- --------------------------------------------------------

--
-- Table structure for table `estado_ventas`
--

CREATE TABLE `estado_ventas` (
  `id` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `estado_ventas`
--

INSERT INTO `estado_ventas` (`id`, `nombre`) VALUES
(1, 'En evaluación'),
(2, 'Pendiente de pago'),
(3, 'Finalizado'),
(4, 'Cancelado');

-- --------------------------------------------------------

--
-- Table structure for table `mensajes`
--

CREATE TABLE `mensajes` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `mensaje` text NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `mensajes`
--

INSERT INTO `mensajes` (`id`, `nombre`, `email`, `telefono`, `mensaje`, `created_at`) VALUES
(1, 'Daniel Perales', 'insanet@gmail.com', '323222', 'as asdasd ', '2026-04-16 08:08:38'),
(2, 'Rocio Mendez', 'micorreo@gmail.com', '435345345', 'Consultas sobre productos', '2026-04-20 00:20:03');

-- --------------------------------------------------------

--
-- Table structure for table `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `titulo` varchar(150) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `precio` decimal(10,2) NOT NULL,
  `stock` int(11) DEFAULT 0,
  `imagen_url` text DEFAULT NULL,
  `potencia` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `productos`
--

INSERT INTO `productos` (`id`, `titulo`, `descripcion`, `precio`, `stock`, `imagen_url`, `potencia`, `created_at`) VALUES
(1, 'Generador Electrógeno 2kW Portátil', 'Generador compacto ideal para uso doméstico y emergencias.\r\nCuenta con bajo consumo de combustible y fácil transporte.', 1200.00, 10, '/imagenes/productos/generador1.jpg', 500, '2026-04-16 08:02:17'),
(2, 'Generador Electrógeno 5kW Gasolina', 'Equipo de mayor potencia adecuado para pequeños negocios y talleres.\r\nIncluye arranque manual y eléctrico para mayor comodidad.', 3200.00, 10, '/imagenes/productos/generador2.jpg', 1000, '2026-04-16 08:02:17'),
(3, 'Generador Electrógeno 8kW Diésel', 'Generador eficiente diseñado para uso continuo en entornos exigentes.\r\nDispone de tanque de gran capacidad y menor consumo por hora.', 5800.00, 10, '/imagenes/productos/generador3.jpg', 2000, '2026-04-16 08:02:17'),
(4, 'Generador Inverter 3kW Silencioso', 'Tecnología inverter ideal para equipos electrónicos sensibles.\r\nOfrece bajo nivel de ruido y energía estable.', 2100.00, 10, '/imagenes/productos/generador4.jpg', 2500, '2026-04-16 08:02:17'),
(5, 'Generador Electrógeno 10kW Industrial', 'Equipo robusto pensado para obras y aplicaciones industriales.\r\nPreparado para largas jornadas de trabajo continuo.', 8500.00, 10, '/imagenes/productos/generador5.jpg', 3000, '2026-04-16 08:02:17'),
(6, 'Generador Electrógeno 15kW Trifásico', 'Generador de alta potencia con salida trifásica para maquinaria pesada.\r\nIdeal para industrias que requieren suministro constante.', 12000.00, 10, '/imagenes/productos/generador6.jpg', 8000, '2026-04-16 08:02:17');

-- --------------------------------------------------------

--
-- Table structure for table `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `email` varchar(150) NOT NULL,
  `password` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `usuarios`
--

INSERT INTO `usuarios` (`id`, `nombre`, `email`, `password`, `created_at`) VALUES
(1, 'Daniel Admin', 'admin@demo.com', '1234', '2026-04-17 05:13:39'),
(2, 'Ernesto Ruiz', 'ernesto@demo.com', '1234', '2026-04-17 05:13:39'),
(3, 'Lucía Gómez', 'lucia@demo.com', '$2a$10$s5pgunr/IZYOf.PvbFqekuIc00fPLZYM14I3.svmoEXQMShjdLAFe', '2026-04-17 05:13:39');

-- --------------------------------------------------------

--
-- Table structure for table `ventas`
--

CREATE TABLE `ventas` (
  `id` int(11) NOT NULL,
  `detalle_cliente_id` int(11) NOT NULL,
  `fecha` timestamp NOT NULL DEFAULT current_timestamp(),
  `total` decimal(10,2) DEFAULT NULL,
  `precio_total` decimal(10,2) NOT NULL,
  `producto_id` int(11) NOT NULL,
  `estado_venta_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ventas`
--

INSERT INTO `ventas` (`id`, `detalle_cliente_id`, `fecha`, `total`, `precio_total`, `producto_id`, `estado_venta_id`) VALUES
(1, 1, '2026-04-19 23:47:00', 3200.00, 3200.00, 2, 2),
(2, 2, '2026-04-20 00:20:44', 3200.00, 3200.00, 2, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `detalle_cliente`
--
ALTER TABLE `detalle_cliente`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `estado_ventas`
--
ALTER TABLE `estado_ventas`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `mensajes`
--
ALTER TABLE `mensajes`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- Indexes for table `ventas`
--
ALTER TABLE `ventas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `detalle_cliente_id` (`detalle_cliente_id`),
  ADD KEY `producto_id` (`producto_id`),
  ADD KEY `fk_ventas_estado` (`estado_venta_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `detalle_cliente`
--
ALTER TABLE `detalle_cliente`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `estado_ventas`
--
ALTER TABLE `estado_ventas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `mensajes`
--
ALTER TABLE `mensajes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `ventas`
--
ALTER TABLE `ventas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `ventas`
--
ALTER TABLE `ventas`
  ADD CONSTRAINT `fk_ventas_estado` FOREIGN KEY (`estado_venta_id`) REFERENCES `estado_ventas` (`id`),
  ADD CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`detalle_cliente_id`) REFERENCES `detalle_cliente` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `ventas_ibfk_2` FOREIGN KEY (`producto_id`) REFERENCES `productos` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;


CREATE TABLE devolucion (
    id INT AUTO_INCREMENT PRIMARY KEY,
    venta_id INT NOT NULL,
    fecha TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    motivo TEXT,
    monto DECIMAL(10,2)  NULL,
    estado ENUM('Solicitada', 'Aprobada', 'Rechazada', 'Completada') DEFAULT 'Solicitada',

    CONSTRAINT fk_devolucion_venta
        FOREIGN KEY (venta_id)
        REFERENCES ventas(id)
        ON DELETE CASCADE
);