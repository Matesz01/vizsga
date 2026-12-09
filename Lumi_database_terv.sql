CREATE TABLE `users` (
  `id` int PRIMARY KEY NOT NULL,
  `first_name` varchar(255) NOT NULL,
  `last_name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `username` varchar(255) NOT NULL,
  `phone_number` varchar(255) NOT NULL,
  `born_date` datetime NOT NULL,
  `role` enum(USER,ADMIN) NOT NULL DEFAULT 'USER',
  `password_hash` varchar(255) NOT NULL,
  `email_verified` tinyint NOT NULL DEFAULT 0,
  `gender` enum(MALE,FEMALE) NOT NULL,
  `profile_picture` varchar(255),
  `is_banned` tinyint NOT NULL DEFAULT 0,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `events` (
  `id` int PRIMARY KEY NOT NULL,
  `name` varchar(255) NOT NULL,
  `description` text NOT NULL,
  `date` datetime NOT NULL,
  `start` datetime NOT NULL,
  `end` datetime NOT NULL,
  `location` varchar(255) NOT NULL,
  `category` varchar(255) NOT NULL,
  `price` int NOT NULL,
  `tables` tinyint NOT NULL DEFAULT 0,
  `max_capacity` int NOT NULL,
  `capacity_left` int NOT NULL,
  `img_url` varchar(255) NOT NULL,
  `age` datetime NOT NULL,
  `gender` enum(MALE,FEMALE,MIXED) NOT NULL,
  `extra` text NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `favorite_events` (
  `id` int PRIMARY KEY NOT NULL,
  `users_id` int NOT NULL,
  `events_id` int NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `drinks` (
  `id` int PRIMARY KEY NOT NULL,
  `name` varchar(255) NOT NULL,
  `price` int NOT NULL,
  `category` varchar(255) NOT NULL,
  `img_url` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `contact` (
  `id` int PRIMARY KEY NOT NULL,
  `phone_number` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `opening_hours` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `statistics` (
  `id` int PRIMARY KEY NOT NULL,
  `events_id` int NOT NULL,
  `ticket_sells` int NOT NULL,
  `income` int NOT NULL,
  `visitors_number` int NOT NULL,
  `cancelled_tickets` int NOT NULL,
  `table_reservations_number` int NOT NULL,
  `events_visitor` int NOT NULL,
  `favorite_events` varchar(255) NOT NULL,
  `not_apperied` int NOT NULL,
  `like` int NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `cart` (
  `id` int PRIMARY KEY NOT NULL,
  `users_id` int NOT NULL,
  `events_id` int NOT NULL,
  `quantity` int NOT NULL DEFAULT 1,
  `tables` tinyint NOT NULL DEFAULT 0,
  `table_reservations` enum(NONE,SMALL,MEDIUM,LARGE) NOT NULL,
  `is_reserved` tinyint NOT NULL DEFAULT 0,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `table_reservations` (
  `id` int PRIMARY KEY NOT NULL,
  `users_id` int NOT NULL,
  `events_id` int NOT NULL,
  `reservation_date` datetime NOT NULL,
  `status` tinyint NOT NULL DEFAULT 0,
  `size` enum(NONE,SMALL,MEDIUM,LARGE) NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

CREATE TABLE `two_factor_codes` (
  `id` int PRIMARY KEY NOT NULL,
  `users_id` int NOT NULL,
  `code_hash` varchar(255) NOT NULL,
  `expires_at` datetime NOT NULL,
  `created_at` timestamp NOT NULL,
  `updated_at` timestamp NOT NULL,
  `deleted_at` timestamp,
  `is_deleted` tinyint NOT NULL DEFAULT 0
);

ALTER TABLE `two_factor_codes` ADD FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);

ALTER TABLE `table_reservations` ADD FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);

ALTER TABLE `table_reservations` ADD FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);

ALTER TABLE `cart` ADD FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);

ALTER TABLE `cart` ADD FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);

ALTER TABLE `statistics` ADD FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);

ALTER TABLE `favorite_events` ADD FOREIGN KEY (`users_id`) REFERENCES `users` (`id`);

ALTER TABLE `favorite_events` ADD FOREIGN KEY (`events_id`) REFERENCES `events` (`id`);
