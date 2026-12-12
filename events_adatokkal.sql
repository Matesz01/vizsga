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
-- Tábla szerkezet ehhez a táblához `events`
--

CREATE TABLE `events` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `description` text NOT NULL,
  `date` datetime NOT NULL,
  `start` datetime NOT NULL,
  `end` datetime NOT NULL,
  `location` varchar(255) NOT NULL,
  `category` varchar(255) NOT NULL,
  `price` int(11) NOT NULL,
  `table` tinyint(4) NOT NULL DEFAULT '0',
  `max_capacity` int(11) NOT NULL,
  `capacity_left` int(11) NOT NULL,
  `img_url` varchar(255) NOT NULL,
  `age` datetime NOT NULL,
  `gender` enum('MALE','FEMALE','MIXED') NOT NULL,
  `extra` text NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `events`
--

INSERT INTO `events` (`id`, `name`, `description`, `date`, `start`, `end`, `location`, `category`, `price`, `table`, `max_capacity`, `capacity_left`, `img_url`, `age`, `gender`, `extra`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 'Nyitóparty', 'A Lumi hivatalos nyitó estje (már lezajlott)', '2026-11-20 00:00:00', '2026-11-20 21:00:00', '2026-11-21 04:00:00', 'Pécs, Fő utca 1.', 'Party', 3000, 1, 300, 0, 'nyitoparty.jpg', '2008-01-01 00:00:00', 'MIXED', 'Teljesen betelt', '2026-12-10 09:48:09', '2026-12-10 09:48:09', NULL, 0),
(2, 'Retro Night', '80-as és 90-es évek slágerei (már lezajlott)', '2026-12-05 00:00:00', '2026-12-05 20:00:00', '2026-12-06 03:00:00', 'Pécs, Fő utca 1.', 'Retro', 2500, 1, 250, 40, 'retro.jpg', '2008-01-01 00:00:00', 'MIXED', 'Jelmezes ruházat javasolt', '2026-12-10 09:51:19', '2026-12-10 09:51:19', NULL, 0),
(3, 'DJ Night', 'Vendég DJ-k a nagyteremben', '2026-12-26 00:00:00', '2026-12-26 22:00:00', '2026-12-27 05:00:00', 'Pécs, Fő utca 1.', 'Elektro', 4000, 1, 400, 35, 'djnight.jpg', '2005-01-01 00:00:00', 'MIXED', 'Csak 18 év felettieknek', '2026-12-10 10:36:18', '2026-12-10 10:36:18', NULL, 0),
(4, 'Szilveszter', 'Szilveszteri nagy buli tüzijátekkal', '2026-12-31 00:00:00', '2026-12-31 21:00:00', '2027-01-01 06:00:00', 'Pécs, Fő utca 1.', 'Party', 8000, 1, 500, 410, 'szilveszter.jpg', '2005-01-01 00:00:00', 'MIXED', 'Asztalfoglalás ajánlott', '2026-12-10 10:38:36', '2026-12-10 10:38:36', NULL, 0),
(5, 'Ladies Night', 'Női est, ingyenes belépéssel', '2027-01-08 00:00:00', '2027-01-08 21:00:00', '2027-01-09 03:00:00', 'Pécs, Teraszos kert', 'Party', 0, 0, 200, 200, 'ladies.jpg', '2005-01-01 00:00:00', 'FEMALE', 'Ingyenes belépő, nincs asztal', '2026-12-10 10:41:06', '2026-12-10 10:41:06', NULL, 0),
(6, 'Boys Night', 'Férfi est sörkóstoló versennyel', '2027-01-15 00:00:00', '2027-01-15 20:00:00', '2027-01-16 02:00:00', 'Pécs, Fő utca 1.', 'Party', 2000, 1, 180, 150, 'boys.jpg', '2005-01-01 00:00:00', 'MALE', 'Sörkóstoló 21:00-kor', '2026-12-10 10:44:00', '2026-12-10 10:44:00', NULL, 0),
(7, 'Latin Night', 'Salsa, bachata és reggaeton', '2027-01-22 00:00:00', '2027-01-22 20:00:00', '2027-01-23 03:00:00', 'Pécs, VIP terem', 'Latin', 2800, 1, 60, 5, 'latin.jpg', '2005-01-01 00:00:00', 'MIXED', 'Majdnem betelt, táncoktatás 20:00', '2026-12-10 10:46:59', '2026-12-10 10:46:59', NULL, 0),
(8, 'Karaoke Night', 'Énekelj a kedvenc számaidra', '2027-01-29 00:00:00', '2027-01-29 19:00:00', '2027-01-30 01:00:00', 'Pécs, Teraszos kert', 'Karaoke', 500, 0, 200, 65, 'karaoke.jpg', '2010-01-01 00:00:00', 'MIXED', 'Családbarat, jelentkezés a helyszínen', '2026-12-10 10:49:50', '2026-12-10 10:49:50', NULL, 0),
(9, 'Pezsgős Este', 'Elegáns este pezsgő-kínálattal', '2027-02-05 00:00:00', '2027-02-05 20:00:00', '2027-02-06 02:00:00', 'Pécs, VIP terem', 'Elegáns', 12000, 1, 80, 30, 'pezsgo.jpg', '2003-01-01 00:00:00', 'MIXED', 'Elegáns öltözet kotelező', '2026-12-10 10:56:15', '2026-12-10 10:56:15', NULL, 0),
(10, 'Törölt Esemény', 'Ez az esemény törölve lett (soft delete)', '2026-11-01 00:00:00', '2026-11-01 21:00:00', '2026-11-02 03:00:00', 'Pécs, Fő utca 1.', 'Teszt', 1000, 0, 50, 50, 'teszt.jpg', '2005-01-01 00:00:00', 'MIXED', 'Nem jelenhet meg a listában', '2026-12-10 10:59:55', '2026-12-10 11:00:30', '2026-12-01 11:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `events`
--
ALTER TABLE `events`
  ADD PRIMARY KEY (`id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `events`
--
ALTER TABLE `events`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
