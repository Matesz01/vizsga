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
-- Tábla szerkezet ehhez a táblához `two_factor_codes`
--

CREATE TABLE `two_factor_codes` (
  `id` int(11) NOT NULL,
  `users_id` int(11) NOT NULL,
  `code_hash` varchar(255) NOT NULL,
  `expires_at` datetime NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `two_factor_codes`
--

INSERT INTO `two_factor_codes` (`id`, `users_id`, `code_hash`, `expires_at`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 1, '$2a$10$kodhash01aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa', '2026-11-30 12:00:00', '2026-12-10 11:52:13', '2026-12-10 11:52:13', NULL, 0),
(2, 1, '$2a$10$kodhash02bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb', '2027-06-30 23:59:59', '2026-12-10 11:52:39', '2026-12-10 11:52:39', NULL, 0),
(3, 2, '$2a$10$kodhash03cccccccccccccccccccccccccccccccccccccccccccccccccc', '2026-12-09 08:00:00', '2026-12-10 11:53:14', '2026-12-10 11:53:14', NULL, 0),
(4, 2, '$2a$10$kodhash04dddddddddddddddddddddddddddddddddddddddddddddddddd', '2026-12-10 23:59:59', '2026-12-10 11:53:50', '2026-12-10 11:53:50', NULL, 0),
(5, 2, '$2a$10$kodhash05eeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee', '2026-12-20 18:00:00', '2026-12-10 11:54:12', '2026-12-10 11:54:12', NULL, 0),
(6, 3, '$2a$10$kodhash06ffffffffffffffffffffffffffffffffffffffffffffffffff', '2026-12-11 10:15:00', '2026-12-10 11:54:38', '2026-12-10 11:54:38', NULL, 0),
(7, 7, '$2a$10$kodhash08hhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhh', '2026-10-15 20:45:00', '2026-12-10 11:54:59', '2026-12-10 11:54:59', NULL, 0),
(8, 9, '$2a$10$kodhash09iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii', '2027-03-01 11:30:00', '2026-12-10 11:55:15', '2026-12-10 11:55:15', NULL, 0),
(9, 5, '$2a$10$kodhash10jjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjjj', '2026-11-01 12:00:00', '2026-12-10 11:55:31', '2026-12-10 11:56:11', '2026-12-01 11:00:00', 1),
(10, 8, '$2a$10$kodhash11kkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkk', '2026-12-15 11:20:00', '2026-12-10 16:11:28', '2026-12-10 16:11:28', NULL, 0);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `two_factor_codes`
--
ALTER TABLE `two_factor_codes`
  ADD PRIMARY KEY (`id`),
  ADD KEY `users_id` (`users_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `two_factor_codes`
--
ALTER TABLE `two_factor_codes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `two_factor_codes`
--
ALTER TABLE `two_factor_codes`
  ADD CONSTRAINT `two_factor_codes_ibfk_1` FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
