-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Gép: localhost:3306
-- Létrehozás ideje: 2026. Dec 12. 21:19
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
-- Tábla szerkezet ehhez a táblához `favorite_events`
--

CREATE TABLE `favorite_events` (
  `id` int(11) NOT NULL,
  `users_id` int(11) NOT NULL,
  `events_id` int(11) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `favorite_events`
--

INSERT INTO `favorite_events` (`id`, `users_id`, `events_id`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 2, 1, '2026-12-10 16:01:18', '2026-12-10 16:01:18', NULL, 0),
(2, 2, 3, '2026-12-10 16:01:27', '2026-12-10 16:01:27', NULL, 0),
(3, 2, 4, '2026-12-10 16:01:42', '2026-12-10 16:01:42', NULL, 0),
(4, 2, 7, '2026-12-10 16:01:53', '2026-12-10 16:01:53', NULL, 0),
(5, 3, 3, '2026-12-10 16:02:04', '2026-12-10 16:02:04', NULL, 0),
(6, 3, 5, '2026-12-10 16:02:14', '2026-12-10 16:02:14', NULL, 0),
(7, 9, 3, '2026-12-10 16:02:25', '2026-12-10 16:02:25', NULL, 0),
(8, 9, 4, '2026-12-10 16:02:34', '2026-12-10 16:02:34', NULL, 0),
(9, 9, 9, '2026-12-10 16:02:39', '2026-12-10 16:02:39', NULL, 0),
(10, 5, 5, '2026-12-10 16:02:50', '2026-12-10 16:03:07', '2026-12-03 14:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `favorite_events`
--
ALTER TABLE `favorite_events`
  ADD PRIMARY KEY (`id`),
  ADD KEY `users_id` (`users_id`),
  ADD KEY `events_id` (`events_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `favorite_events`
--
ALTER TABLE `favorite_events`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `favorite_events`
--
ALTER TABLE `favorite_events`
  ADD CONSTRAINT `favorite_events_ibfk_1` FOREIGN KEY (`users_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `favorite_events_ibfk_2` FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
