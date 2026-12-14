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
-- Tábla szerkezet ehhez a táblához `drinks`
--

CREATE TABLE `drinks` (
  `id` int(11) NOT NULL,
  `name` varchar(50) NOT NULL,
  `price` int(11) NOT NULL,
  `category` varchar(255) NOT NULL,
  `img_url` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted_at` timestamp NULL DEFAULT NULL,
  `is_deleted` tinyint(4) NOT NULL DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- A tábla adatainak kiíratása `drinks`
--

INSERT INTO `drinks` (`id`, `name`, `price`, `category`, `img_url`, `created_at`, `updated_at`, `deleted_at`, `is_deleted`) VALUES
(1, 'Cola', 800, 'Üdítő', 'cola.jpg', '2026-12-10 11:21:42', '2026-12-10 11:21:42', NULL, 0),
(2, 'Ásványvíz', 500, 'Üdítő', 'asvanyviz.jpg', '2026-12-10 11:22:19', '2026-12-10 11:22:19', NULL, 0),
(3, 'Espresso', 700, 'Kávé', 'espresso.jpg', '2026-12-10 11:23:03', '2026-12-10 11:23:03', NULL, 0),
(4, 'Csapolt sör', 1200, 'Sör', 'csapolt.jpg', '2026-12-10 11:23:53', '2026-12-10 11:23:53', NULL, 0),
(5, 'Dobozos sör', 1500, 'Sör', 'palackos.jpg', '2026-12-10 11:24:48', '2026-12-10 11:24:48', NULL, 0),
(6, 'Házi bor', 1400, 'Bor', 'nor.jpg', '2026-12-10 11:25:17', '2026-12-10 11:25:17', NULL, 0),
(7, 'Mojito', 2500, 'Koktél', 'mojito.jpg', '2026-12-10 11:25:50', '2026-12-10 11:25:50', NULL, 0),
(8, 'Jägermeister', 1800, 'Rövid', 'jager.jpg', '2026-12-10 11:26:43', '2026-12-10 11:26:43', NULL, 0),
(9, 'Üveg Pezsgő', 9000, 'Pezsgő', 'pezsgo.jpg', '2026-12-10 11:27:22', '2026-12-10 11:27:22', NULL, 0),
(10, 'Törölt ital', 1000, 'Teszt', 'teszt.jpg', '2026-12-10 11:27:57', '2026-12-10 11:28:21', '2026-12-01 11:00:00', 1);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `drinks`
--
ALTER TABLE `drinks`
  ADD PRIMARY KEY (`id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `drinks`
--
ALTER TABLE `drinks`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
