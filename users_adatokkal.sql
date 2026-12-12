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
-- Tábla szerkezet ehhez a táblához `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `first_name` varchar(50) NOT NULL,
  `last_name` varchar(50) NOT NULL,
  `email` varchar(254) NOT NULL,
  `username` varchar(50) NOT NULL,
  `phone_number` varchar(12) NOT NULL,
  `born_date` datetime NOT NULL,
  `role` enum('USER','ADMIN') NOT NULL DEFAULT 'USER',
  `password_hash` varchar(255) NOT NULL,
  `email_verified` tinyint(4) NOT NULL DEFAULT '0',
  `gender` enum('MALE','FEMALE') NOT NULL,
  `profile_picture` varchar(255) DEFAULT NULL,
  `is_banned` tinyint(4) NOT NULL DEFAULT '0',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `users`
--

INSERT INTO `users` (`id`, `first_name`, `last_name`, `email`, `username`, `phone_number`, `born_date`, `role`, `password_hash`, `email_verified`, `gender`, `profile_picture`, `is_banned`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 'Anna', 'Kovács', 'kovacs.anna@example.com', 'kovacsanna', '+36301234567', '2001-03-14 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1a', 1, 'FEMALE', 'anna.jpg', 0, '2026-12-10 09:09:40', '2026-12-10 09:22:36', NULL, 0),
(2, 'Bence', 'Szabo', 'szabo.bence@example.com', 'szabobence', '+36201112233', '2007-07-02 00:00:00', 'ADMIN', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1b', 1, 'MALE', 'bence.jpg', 0, '2026-12-10 09:11:58', '2026-12-10 09:23:15', NULL, 0),
(3, 'Dóra', 'Nagy', 'nagy.dora@example.com', 'nagydora', '+36701234567', '1999-11-23 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1c', 1, 'FEMALE', 'dora.jpg', 0, '2026-12-10 09:13:50', '2026-12-10 09:23:24', NULL, 0),
(4, 'Máté', 'Tóth', 'toth.mate@example.com', 'tothmate', '+36309876543', '2000-01-30 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1d', 0, 'MALE', NULL, 0, '2026-12-10 09:15:24', '2026-12-10 09:16:09', NULL, 0),
(5, 'Eszter', 'Horváth', 'horvath.eszter@example.com', 'horvatheszter', '+36205554433', '2002-05-18 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1e', 1, 'FEMALE', 'eszter.jpg', 0, '2026-12-10 09:18:22', '2026-12-10 09:23:40', NULL, 0),
(6, 'Gergő', 'Varga', 'varga.gergo@example.com', 'vargagergo', '+36301112244', '1998-09-09 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1f', 1, 'MALE', NULL, 1, '2026-12-10 09:19:27', '2026-12-10 09:24:35', NULL, 0),
(7, 'Luca', 'Kiss', 'kiss.luca@example.com', 'kissluca', '+36704445566', '2003-12-05 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1g', 0, 'FEMALE', 'luca.jpg', 0, '2026-12-10 09:20:47', '2026-12-10 09:20:47', NULL, 0),
(8, 'Péter', 'Molnár', 'molnar.peter@example.com', 'molnarpeter', '+36307778899', '1997-04-27 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1h', 1, 'MALE', 'peter-jpg', 0, '2026-12-10 09:26:30', '2026-12-10 09:38:24', '2026-12-01 11:00:00', 1),
(9, 'Zsófia', 'Farkas', 'farkas.zsofia@example.com', 'farkaszsofia', '+36202223344', '2000-08-11 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1i', 1, 'FEMALE', 'zsofia.jpg', 0, '2026-12-10 09:29:28', '2026-12-10 09:38:18', NULL, 0),
(10, 'Tamás', 'Papp', 'papp.tamas@example.com', 'papptamas', '+36703334455', '1996-02-19 00:00:00', 'USER', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5BUKkvXKeGJ1lX4rQ8dN0yZ5tqV1j', 1, 'MALE', 'tamas.jpg', 0, '2026-12-10 09:37:39', '2026-12-10 09:38:13', NULL, 0);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `phone_number` (`phone_number`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
