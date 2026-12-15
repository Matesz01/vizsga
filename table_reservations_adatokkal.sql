-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Gép: localhost:3306
-- Létrehozás ideje: 2026. Dec 15. 11:26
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
-- Tábla szerkezet ehhez a táblához `table_reservations`
--

CREATE TABLE `table_reservations` (
  `id` int(11) NOT NULL,
  `users_id` int(11) NOT NULL,
  `events_id` int(11) NOT NULL,
  `reservation_date` datetime NOT NULL,
  `status` tinyint(4) NOT NULL DEFAULT '0',
  `size` enum('NONE','SMALL','MEDIUM','LARGE') NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `table_reservations`
--

INSERT INTO `table_reservations` (`id`, `users_id`, `events_id`, `reservation_date`, `status`, `size`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 2, 1, '2026-11-20 21:00:00', 1, 'SMALL', '2026-12-10 11:58:48', '2026-12-10 11:59:18', NULL, 0),
(2, 2, 3, '2026-12-26 22:00:00', 0, 'MEDIUM', '2026-12-10 11:59:37', '2026-12-10 11:59:37', NULL, 0),
(3, 2, 4, '2026-12-31 21:30:00', 1, 'LARGE', '2026-12-10 11:59:54', '2026-12-10 12:03:19', NULL, 0),
(4, 3, 3, '2026-12-26 22:30:00', 1, 'SMALL', '2026-12-10 12:00:30', '2026-12-10 12:03:19', NULL, 0),
(5, 9, 3, '2026-12-26 23:00:00', 1, 'LARGE', '2026-12-10 12:01:05', '2026-12-10 12:03:19', NULL, 0),
(6, 5, 2, '2026-12-05 20:30:00', 0, 'MEDIUM', '2026-12-10 12:01:18', '2026-12-10 12:01:18', NULL, 0),
(7, 7, 7, '2027-01-22 20:00:00', 0, 'NONE', '2026-12-10 12:01:30', '2026-12-10 12:01:30', NULL, 0),
(8, 1, 9, '2027-02-05 20:00:00', 1, 'LARGE', '2026-12-10 12:01:47', '2026-12-10 12:03:19', NULL, 0),
(9, 10, 6, '2027-01-15 20:30:00', 0, 'SMALL', '2026-12-10 12:02:05', '2026-12-10 12:02:05', NULL, 0),
(10, 4, 4, '2026-12-31 22:00:00', 0, 'MEDIUM', '2026-12-10 12:02:23', '2026-12-10 12:03:47', '2026-12-05 08:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `table_reservations`
--
ALTER TABLE `table_reservations`
  ADD PRIMARY KEY (`id`),
  ADD KEY `events_id` (`events_id`),
  ADD KEY `users_id` (`users_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `table_reservations`
--
ALTER TABLE `table_reservations`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `table_reservations`
--
ALTER TABLE `table_reservations`
  ADD CONSTRAINT `table_reservations_ibfk_1` FOREIGN KEY (`events_id`) REFERENCES `events` (`id`),
  ADD CONSTRAINT `table_reservations_ibfk_2` FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
