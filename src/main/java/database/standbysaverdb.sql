-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: standbysaverdb
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `device`
--

DROP TABLE IF EXISTS `device`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `device` (
  `DeviceId` int NOT NULL AUTO_INCREMENT,
  `Naam` varchar(100) NOT NULL,
  `Locatie` varchar(100) DEFAULT NULL,
  `Vermogen` decimal(10,2) DEFAULT NULL,
  `Status` varchar(50) DEFAULT NULL,
  `HuishoudenId` int DEFAULT NULL,
  `GebruikersId` int NOT NULL,
  PRIMARY KEY (`DeviceId`),
  KEY `Gebruikersid_idx` (`GebruikersId`),
  CONSTRAINT `Gebruikersid` FOREIGN KEY (`GebruikersId`) REFERENCES `gebruiker` (`GebruikersId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `energiedata`
--

DROP TABLE IF EXISTS `energiedata`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `energiedata` (
  `Id` int NOT NULL AUTO_INCREMENT,
  `DeviceId` int NOT NULL,
  `Verspild` decimal(10,2) DEFAULT NULL,
  `Tijdsduur` decimal(10,2) DEFAULT NULL,
  `TijdAan` datetime DEFAULT NULL,
  `TijdUit` datetime DEFAULT NULL,
  `Prijs` decimal(10,2) DEFAULT NULL,
  `GebruikersId` int DEFAULT NULL,
  PRIMARY KEY (`Id`),
  KEY `DeviceId` (`DeviceId`),
  CONSTRAINT `energiedata_ibfk_1` FOREIGN KEY (`DeviceId`) REFERENCES `device` (`DeviceId`),
  CONSTRAINT `energiedata_ibfk_2` FOREIGN KEY (`Id`) REFERENCES `gebruiker` (`GebruikersId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `gebruiker`
--

DROP TABLE IF EXISTS `gebruiker`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `gebruiker` (
  `GebruikersId` int NOT NULL AUTO_INCREMENT,
  `Gebruikersnaam` varchar(100) NOT NULL,
  `HuishoudenId` int DEFAULT NULL,
  `Wachtwoord` varchar(255) NOT NULL,
  `Voornaam` varchar(100) DEFAULT NULL,
  `Achternaam` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`GebruikersId`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-26 14:22:27
