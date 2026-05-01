DROP DATABASE IF EXISTS bookjournal;
CREATE DATABASE bookjournal
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE `bookjournal`;
-- MariaDB dump 10.19  Distrib 10.4.32-MariaDB, for Win64 (AMD64)
--
-- Host: 127.0.0.1    Database: bookjournal
-- ------------------------------------------------------
-- Server version	10.4.32-MariaDB

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;

CREATE TABLE `book` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(255) NOT NULL,
  `author` varchar(255) NOT NULL,
  `genre` varchar(100) DEFAULT NULL,
  `pages` int(11) DEFAULT NULL,
  `synopsis` varchar(255) DEFAULT NULL,
  `isbn` varchar(20) DEFAULT NULL,
  `cover` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;


--
-- Table structure for table `reading`
--

DROP TABLE IF EXISTS `reading`;

CREATE TABLE `reading` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `book_id` int(11) NOT NULL,
  `start_date` date NOT NULL,
  `end_date` date DEFAULT NULL,
  `rating` int(11) DEFAULT NULL,
  `comments` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_reading_book` (`book_id`),
  CONSTRAINT `fk_reading_book` FOREIGN KEY (`book_id`) REFERENCES `book` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO book (title, author, genre, pages, synopsis, isbn, cover) VALUES
(
  '1984',
  'George Orwell',
  'Distopía',
  328,
  'Una sociedad totalitaria controlada mediante vigilancia constante.',
  '9780451524935',
  '1984.jpg'
),
(
  'Fahrenheit 451',
  'Ray Bradbury',
  'Ciencia ficción',
  256,
  'Un mundo donde los libros están prohibidos y quemados.',
  '9781451673319',
  'fahrenheit451.jpg'
),
(
  'El nombre del viento',
  'Patrick Rothfuss',
  'Fantasía',
  662,
  'La historia de Kvothe, un mago y músico legendario.',
  '9788401352836',
  'nombre_viento.jpg'
),
(
  'Ensayo sobre la ceguera',
  'José Saramago',
  'Ficción',
  352,
  'Una extraña epidemia de ceguera sacude una ciudad.',
  '9788432221451',
  'ceguera.jpg'
);

INSERT INTO reading (book_id, start_date, end_date, rating, comments) VALUES
(
  1,
  '2024-01-10',
  '2024-01-25',
  5,
  'Lectura muy impactante y actual.'
),
(
  1,
  '2024-02-01',
  '2024-02-15',
  4,
  'Relectura con nuevos matices.'
),
(
  2,
  '2024-03-05',
  '2024-03-18',
  4,
  'Entretenido y muy reflexivo.'
),
(
  3,
  '2024-04-01',
  '2024-04-30',
  5,
  'Una historia fantástica muy bien construida.'
);
