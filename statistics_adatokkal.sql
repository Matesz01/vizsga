-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Gép: localhost:3306
-- Létrehozás ideje: 2026. Dec 14. 08:12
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
-- Tábla szerkezet ehhez a táblához `statistics`
--

CREATE TABLE `statistics` (
  `id` int(11) NOT NULL,
  `events_id` int(11) NOT NULL,
  `ticket_sells` int(11) NOT NULL,
  `income` int(11) NOT NULL,
  `visitors_number` int(11) NOT NULL,
  `cancelled_tickets` int(11) NOT NULL,
  `table_reservations_number` int(11) NOT NULL,
  `events_visitor` int(11) NOT NULL,
  `favorite_events` varchar(255) NOT NULL,
  `not_appeared` int(11) NOT NULL,
  `like` int(11) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `statistics`
--

INSERT INTO `statistics` (`id`, `events_id`, `ticket_sells`, `income`, `visitors_number`, `cancelled_tickets`, `table_reservations_number`, `events_visitor`, `favorite_events`, `not_appeared`, `like`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 1, 300, 900000, 290, 4, 25, 290, 'Nyitóparty', 6, 310, '2026-12-10 15:47:38', '2026-12-10 15:47:38', NULL, 0),
(2, 2, 210, 525000, 190, 12, 14, 190, 'Retro Night', 20, 120, '2026-12-10 15:48:36', '2026-12-10 15:48:36', NULL, 0),
(3, 3, 360, 1460000, 350, 15, 20, 350, 'DJ Night', 15, 210, '2026-12-10 15:49:42', '2026-12-10 15:49:42', NULL, 0),
(4, 4, 90, 720000, 85, 5, 30, 85, 'Szilveszter', 5, 130, '2026-12-10 15:54:46', '2026-12-10 15:54:46', NULL, 0),
(5, 5, 200, 0, 180, 20, 0, 180, 'Ladies Night', 20, 75, '2026-12-10 15:55:37', '2026-12-10 15:55:37', NULL, 0),
(6, 6, 30, 60000, 28, 2, 3, 28, 'Boys Night', 2, 9, '2026-12-10 15:56:28', '2026-12-10 15:56:28', NULL, 0),
(7, 7, 55, 154000, 54, 1, 8, 54, 'Latin Night', 1, 64, '2026-12-10 15:57:33', '2026-12-10 15:57:33', NULL, 0),
(8, 8, 5, 2500, 5, 0, 0, 5, 'Karaoke Night', 0, 0, '2026-12-10 15:58:21', '2026-12-10 15:58:21', NULL, 0),
(9, 9, 50, 600000, 48, 2, 15, 48, 'Pezsgős Este', 2, 42, '2026-12-10 15:59:18', '2026-12-10 15:59:18', NULL, 0),
(10, 10, 20, 20000, 18, 2, 0, 18, 'Törölt Esemény', 2, 5, '2026-12-10 16:00:37', '2026-12-10 16:00:51', '2026-12-02 09:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `statistics`
--
ALTER TABLE `statistics`
  ADD PRIMARY KEY (`id`),
  ADD KEY `events_id` (`events_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `statistics`
--
ALTER TABLE `statistics`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `statistics`
--
ALTER TABLE `statistics`
  ADD CONSTRAINT `statistics_ibfk_1` FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
