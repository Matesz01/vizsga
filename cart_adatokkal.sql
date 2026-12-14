-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Gép: localhost:3306
-- Létrehozás ideje: 2026. Dec 14. 08:11
-- Kiszolgáló verziója: 5.7.24
-- PHP verzió: 8.3.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Adatbázis: `lumi_database`
--

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `cart`
--

CREATE TABLE `cart` (
  `id` int(11) NOT NULL,
  `users_id` int(11) NOT NULL,
  `events_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL DEFAULT '1',
  `tables` tinyint(4) NOT NULL DEFAULT '0',
  `table_reservations` enum('NONE','SMALL','MEDIUM','LARGE') NOT NULL,
  `is_reserved` tinyint(4) NOT NULL DEFAULT '0',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `cart`
--

INSERT INTO `cart` (`id`, `users_id`, `events_id`, `quantity`, `tables`, `table_reservations`, `is_reserved`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 2, 3, 2, 0, 'NONE', 0, '2026-12-10 16:05:29', '2026-12-10 16:05:29', NULL, 0),
(2, 2, 4, 4, 2, 'MEDIUM', 1, '2026-12-10 16:05:56', '2026-12-10 16:05:56', NULL, 0),
(3, 3, 3, 1, 1, 'SMALL', 1, '2026-12-10 16:06:13', '2026-12-10 16:06:13', NULL, 0),
(4, 5, 5, 6, 0, 'NONE', 0, '2026-12-10 16:06:40', '2026-12-10 16:06:40', NULL, 0),
(5, 7, 4, 10, 3, 'LARGE', 1, '2026-12-10 16:07:00', '2026-12-10 16:07:00', NULL, 0),
(6, 9, 9, 2, 1, 'LARGE', 0, '2026-12-10 16:07:19', '2026-12-10 16:07:19', NULL, 0),
(7, 9, 7, 1, 0, 'NONE', 0, '2026-12-10 16:07:35', '2026-12-10 16:07:35', NULL, 0),
(8, 10, 8, 3, 0, 'NONE', 0, '2026-12-10 16:07:52', '2026-12-10 16:07:52', NULL, 0),
(9, 1, 6, 5, 2, 'MEDIUM', 1, '2026-12-10 16:08:15', '2026-12-10 16:08:15', NULL, 0),
(10, 4, 2, 1, 0, 'NONE', 0, '2026-12-10 16:08:30', '2026-12-10 16:08:47', '2026-12-04 17:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `cart`
--
ALTER TABLE `cart`
  ADD PRIMARY KEY (`id`),
  ADD KEY `users_id` (`users_id`),
  ADD KEY `events_id` (`events_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `cart`
--
ALTER TABLE `cart`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `cart`
--
ALTER TABLE `cart`
  ADD CONSTRAINT `cart_ibfk_1` FOREIGN KEY (`users_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `cart_ibfk_2` FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
