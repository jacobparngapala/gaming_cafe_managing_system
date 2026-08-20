-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 18, 2026 at 05:29 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `gaming_cafe`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id` int(11) NOT NULL,
  `admin_name` varchar(20) NOT NULL,
  `admin_password` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `admin_name`, `admin_password`) VALUES
(9999, 'ADMIN', '1234');

-- --------------------------------------------------------

--
-- Table structure for table `inventory`
--

CREATE TABLE `inventory` (
  `inventory_id` int(11) NOT NULL,
  `item_id` int(11) NOT NULL,
  `stock_quantity` int(11) NOT NULL DEFAULT 100,
  `last_updated` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `inventory`
--

INSERT INTO `inventory` (`inventory_id`, `item_id`, `stock_quantity`, `last_updated`) VALUES
(1, 1, 99, '2026-04-18 12:52:45'),
(2, 2, 81, '2026-04-18 15:20:07'),
(3, 3, 100, '2026-04-08 08:25:25'),
(4, 4, 99, '2026-04-17 13:04:29'),
(5, 5, 88, '2026-04-18 15:20:07'),
(6, 6, 100, '2026-04-08 08:25:25'),
(7, 7, 98, '2026-04-17 13:04:29'),
(8, 8, 99, '2026-04-13 13:33:01');

-- --------------------------------------------------------

--
-- Table structure for table `membership`
--

CREATE TABLE `membership` (
  `membership_id` int(11) NOT NULL,
  `ign` varchar(30) NOT NULL,
  `full_name` varchar(100) NOT NULL,
  `points` int(11) DEFAULT 0,
  `hours` int(10) NOT NULL DEFAULT 0,
  `password` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `membership`
--

INSERT INTO `membership` (`membership_id`, `ign`, `full_name`, `points`, `hours`, `password`) VALUES
(1, 'jacobpar', 'Jaska Estilo', 4, 2, 'anggaling'),
(2, 'Shobun', 'Avril Jhiniel V. Zelda', 3, 1, 'PerpektoAko_09'),
(3, 'naijeru', 'Nigel Marcus Discaya', 2, 1, 'floodcontrolproject'),
(4, 'thxshopee', 'Stefani Abenir', 1, 5, 'its4girlgroupan4K'),
(5, 'conrad', 'John Carl Dulce', 0, 0, 'cupal'),
(6, 'hopiangdimabili', 'Karl Nepomuceno', 2, 2, 'hahaha');

-- --------------------------------------------------------

--
-- Table structure for table `menu_items`
--

CREATE TABLE `menu_items` (
  `item_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `category` varchar(50) NOT NULL,
  `price` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `menu_items`
--

INSERT INTO `menu_items` (`item_id`, `name`, `category`, `price`) VALUES
(1, 'Pizza', 'Food', 60.00),
(2, 'Cup Noodles', 'Food', 50.00),
(3, 'Instant Ramen', 'Food', 65.00),
(4, 'Instant Ramen Spicy', 'Food', 75.00),
(5, 'Soda', 'Beverages', 30.00),
(6, 'Milk Tea', 'Beverages', 40.00),
(7, 'Iced Coffee', 'Beverages', 40.00),
(8, 'Energy Drink', 'Beverages', 65.00);

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `order_id` int(11) NOT NULL,
  `customer_name` varchar(100) NOT NULL,
  `order_date` timestamp NOT NULL DEFAULT current_timestamp(),
  `order_total` decimal(10,2) DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`order_id`, `customer_name`, `order_date`, `order_total`) VALUES
(1, 'jacobpar', '2026-04-13 13:14:33', 92.00),
(2, 'jacobpar', '2026-04-13 13:20:22', 92.00),
(3, 'jacobpar', '2026-04-13 13:22:31', 92.00),
(4, 'jacobpar', '2026-04-13 13:33:01', 92.00),
(5, 'hopiangdimabili', '2026-04-17 13:04:29', 124.00),
(6, 'REG04', '2026-04-18 12:52:37', 140.00),
(7, 'REG04', '2026-04-18 12:52:45', 160.00),
(8, 'jacobpar', '2026-04-18 15:12:27', 144.00),
(9, 'jacobpar', '2026-04-18 15:13:48', 104.00),
(10, 'jacobpar', '2026-04-18 15:14:35', 64.00),
(11, 'jacobpar', '2026-04-18 15:15:37', 120.00),
(12, 'jacobpar', '2026-04-18 15:16:57', 64.00),
(13, 'jacobpar', '2026-04-18 15:17:46', 40.00),
(14, 'REG01', '2026-04-18 15:18:28', 80.00),
(15, 'jacobpar', '2026-04-18 15:18:56', 88.00),
(16, 'jacobpar', '2026-04-18 15:19:31', 64.00),
(17, 'jacobpar', '2026-04-18 15:20:07', 64.00);

-- --------------------------------------------------------

--
-- Table structure for table `order_items`
--

CREATE TABLE `order_items` (
  `order_item_id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `item_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL,
  `subtotal` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `order_items`
--

INSERT INTO `order_items` (`order_item_id`, `order_id`, `item_id`, `quantity`, `subtotal`) VALUES
(1, 1, 8, 1, 65.00),
(2, 1, 2, 1, 50.00),
(3, 2, 8, 1, 65.00),
(4, 2, 2, 1, 50.00),
(5, 3, 8, 1, 65.00),
(6, 3, 2, 1, 50.00),
(7, 4, 8, 1, 65.00),
(8, 4, 2, 1, 50.00),
(9, 5, 7, 2, 80.00),
(10, 5, 4, 1, 75.00),
(11, 6, 5, 3, 90.00),
(12, 6, 2, 1, 50.00),
(13, 7, 2, 2, 100.00),
(14, 7, 1, 1, 60.00),
(15, 8, 5, 1, 30.00),
(16, 8, 2, 3, 150.00),
(17, 9, 5, 1, 30.00),
(18, 9, 2, 2, 100.00),
(19, 10, 5, 1, 30.00),
(20, 10, 2, 1, 50.00),
(21, 11, 2, 3, 150.00),
(22, 12, 5, 1, 30.00),
(23, 12, 2, 1, 50.00),
(24, 13, 2, 1, 50.00),
(25, 14, 5, 1, 30.00),
(26, 14, 2, 1, 50.00),
(27, 15, 5, 2, 60.00),
(28, 15, 2, 1, 50.00),
(29, 16, 5, 1, 30.00),
(30, 16, 2, 1, 50.00),
(31, 17, 5, 1, 30.00),
(32, 17, 2, 1, 50.00);

-- --------------------------------------------------------

--
-- Table structure for table `units`
--

CREATE TABLE `units` (
  `unit_id` int(11) NOT NULL,
  `unit_name` varchar(10) NOT NULL,
  `unit_type` varchar(10) NOT NULL,
  `status` varchar(10) NOT NULL DEFAULT 'Available'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `units`
--

INSERT INTO `units` (`unit_id`, `unit_name`, `unit_type`, `status`) VALUES
(1, 'REG01', 'Regular', 'Available'),
(2, 'REG02', 'Regular', 'Available'),
(3, 'REG03', 'Regular', 'Occupied'),
(4, 'REG04', 'Regular', 'Available'),
(5, 'REG05', 'Regular', 'Occupied'),
(6, 'VIP01', 'VIP', 'Available'),
(7, 'VIP02', 'VIP', 'Available'),
(8, 'VIP03', 'VIP', 'Occupied'),
(9, 'VIP04', 'VIP', 'Occupied'),
(10, 'VIP05', 'VIP', 'Occupied');

-- --------------------------------------------------------

--
-- Table structure for table `unit_logs`
--

CREATE TABLE `unit_logs` (
  `log_id` int(11) NOT NULL,
  `unit_id` int(11) NOT NULL,
  `unit_name` varchar(10) NOT NULL,
  `unit_type` varchar(10) NOT NULL,
  `hours` int(11) NOT NULL,
  `total_price` int(11) NOT NULL,
  `log_date` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `unit_logs`
--

INSERT INTO `unit_logs` (`log_id`, `unit_id`, `unit_name`, `unit_type`, `hours`, `total_price`, `log_date`) VALUES
(1, 8, 'VIP03', 'VIP', 2, 70, '2026-04-08 14:10:59'),
(2, 2, 'REG02', 'Regular', 3, 60, '2026-04-09 12:47:08'),
(3, 7, 'VIP02', 'VIP', 2, 70, '2026-04-09 14:02:00'),
(4, 1, 'REG01', 'Regular', 2, 40, '2026-04-11 10:20:13'),
(5, 2, 'REG02', 'Regular', 1, 20, '2026-04-11 10:25:53'),
(6, 3, 'REG03', 'Regular', 2, 30, '2026-04-11 10:27:09'),
(7, 6, 'VIP01', 'VIP', 2, 53, '2026-04-11 10:32:06'),
(8, 7, 'VIP02', 'VIP', 2, 70, '2026-04-11 10:32:42'),
(9, 1, 'REG01', 'Regular', 2, 30, '2026-04-11 12:39:14'),
(10, 2, 'REG02', 'Regular', 2, 30, '2026-04-11 12:44:41'),
(11, 3, 'REG03', 'Regular', 3, 60, '2026-04-11 12:46:15'),
(13, 2, 'REG02', 'Regular', 1, 15, '2026-04-12 09:33:24'),
(14, 3, 'REG03', 'Regular', 2, 40, '2026-04-12 09:39:32'),
(15, 3, 'REG03', 'Regular', 2, 40, '2026-04-12 09:39:43'),
(16, 6, 'VIP01', 'VIP', 1, 27, '2026-04-12 09:41:47'),
(17, 1, 'REG01', 'Regular', 2, 40, '2026-04-13 09:14:03'),
(18, 1, 'REG01', 'Regular', 1, 20, '2026-04-13 09:14:09'),
(19, 8, 'VIP03', 'VIP', 3, 105, '2026-04-13 09:32:47'),
(20, 10, 'VIP05', 'VIP', 5, 132, '2026-04-13 09:34:25'),
(22, 5, 'REG05', 'Regular', 4, 80, '2026-04-17 13:02:48'),
(23, 5, 'REG05', 'Regular', 5, 75, '2026-04-17 13:03:49'),
(24, 5, 'REG05', 'Regular', 2, 30, '2026-04-17 13:03:52'),
(25, 4, 'REG04', 'Regular', 2, 40, '2026-04-18 12:38:26'),
(26, 4, 'REG04', 'Regular', 2, 40, '2026-04-18 12:52:30'),
(27, 4, 'REG04', 'Regular', 5, 100, '2026-04-18 12:52:33'),
(28, 1, 'REG01', 'Regular', 3, 60, '2026-04-18 15:18:10');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `inventory`
--
ALTER TABLE `inventory`
  ADD PRIMARY KEY (`inventory_id`),
  ADD UNIQUE KEY `item_id` (`item_id`);

--
-- Indexes for table `membership`
--
ALTER TABLE `membership`
  ADD PRIMARY KEY (`membership_id`),
  ADD UNIQUE KEY `ign` (`ign`);

--
-- Indexes for table `menu_items`
--
ALTER TABLE `menu_items`
  ADD PRIMARY KEY (`item_id`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`order_id`);

--
-- Indexes for table `order_items`
--
ALTER TABLE `order_items`
  ADD PRIMARY KEY (`order_item_id`),
  ADD KEY `order_items_ibfk_1` (`order_id`),
  ADD KEY `order_items_ibfk_2` (`item_id`);

--
-- Indexes for table `units`
--
ALTER TABLE `units`
  ADD PRIMARY KEY (`unit_id`),
  ADD UNIQUE KEY `unit_name` (`unit_name`);

--
-- Indexes for table `unit_logs`
--
ALTER TABLE `unit_logs`
  ADD PRIMARY KEY (`log_id`),
  ADD KEY `unit_logs_ibfk_1` (`unit_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `inventory`
--
ALTER TABLE `inventory`
  MODIFY `inventory_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `membership`
--
ALTER TABLE `membership`
  MODIFY `membership_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `menu_items`
--
ALTER TABLE `menu_items`
  MODIFY `item_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `order_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT for table `order_items`
--
ALTER TABLE `order_items`
  MODIFY `order_item_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=33;

--
-- AUTO_INCREMENT for table `units`
--
ALTER TABLE `units`
  MODIFY `unit_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `unit_logs`
--
ALTER TABLE `unit_logs`
  MODIFY `log_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `inventory`
--
ALTER TABLE `inventory`
  ADD CONSTRAINT `inventory_ibfk_1` FOREIGN KEY (`item_id`) REFERENCES `menu_items` (`item_id`);

--
-- Constraints for table `order_items`
--
ALTER TABLE `order_items`
  ADD CONSTRAINT `order_items_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`order_id`),
  ADD CONSTRAINT `order_items_ibfk_2` FOREIGN KEY (`item_id`) REFERENCES `menu_items` (`item_id`);

--
-- Constraints for table `unit_logs`
--
ALTER TABLE `unit_logs`
  ADD CONSTRAINT `unit_logs_ibfk_1` FOREIGN KEY (`unit_id`) REFERENCES `units` (`unit_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
