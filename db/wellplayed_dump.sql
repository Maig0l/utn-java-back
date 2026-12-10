-- MariaDB dump 10.20-12.3.4-MariaDB, for Linux (x86_64)
--
-- Host: localhost    Database: wellplayed
-- ------------------------------------------------------
-- Server version	12.3.4-MariaDB

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*M!100616 SET @OLD_NOTE_VERBOSITY=@@NOTE_VERBOSITY, NOTE_VERBOSITY=0 */;

--
-- Table structure for table `franchise`
--

DROP TABLE IF EXISTS `franchise`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `franchise` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `franchise`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `franchise` WRITE;
/*!40000 ALTER TABLE `franchise` DISABLE KEYS */;
INSERT INTO `franchise` VALUES
(1,'The Witcher'),
(2,'Persona'),
(3,'Danganronpa'),
(4,'NieR'),
(5,'Cyberpunk'),
(6,'Portal'),
(7,'Resident Evil'),
(8,'Baldur\'s Gate');
/*!40000 ALTER TABLE `franchise` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game`
--

DROP TABLE IF EXISTS `game`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game` (
  `release_date` date DEFAULT NULL,
  `franchise_id` bigint(20) DEFAULT NULL,
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `banner` varchar(255) DEFAULT NULL,
  `pictures` varchar(255) DEFAULT NULL,
  `portrait` varchar(255) DEFAULT NULL,
  `synopsis` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9q3ct4vyv3awsv8d2h9miycnw` (`franchise_id`),
  CONSTRAINT `FK9q3ct4vyv3awsv8d2h9miycnw` FOREIGN KEY (`franchise_id`) REFERENCES `franchise` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game` WRITE;
/*!40000 ALTER TABLE `game` DISABLE KEYS */;
INSERT INTO `game` VALUES
('2020-12-10',5,1,NULL,NULL,NULL,'An open-world action RPG set in Night City, a megalopolis obsessed with power, glamour and body modification. You play as V, a mercenary chasing a one-of-a-kind implant that holds the key to immortality.','Cyberpunk 2077'),
('2019-10-31',2,2,NULL,NULL,NULL,'A student by day and a Phantom Thief by night. Join the Phantom Thieves of Hearts to change the corrupted hearts of adults, in an expanded version of the JRPG with new characters, a new semester and extra story.','Persona 5 Royal'),
('2015-09-15',NULL,3,NULL,NULL,NULL,'A small human falls into the Underground, a world of monsters. In this RPG nobody has to die: every fight can be solved by fighting, sparing or talking, and your choices change the whole story.','Undertale'),
('2015-05-19',1,4,NULL,NULL,NULL,'Geralt of Rivia, a monster hunter for hire, searches for his adopted daughter Ciri while the Wild Hunt, a spectral army, chases her across a huge open world full of contracts, politics and hard moral choices.','The Witcher 3: Wild Hunt'),
('2025-04-24',NULL,5,NULL,NULL,NULL,'Every year the Paintress wakes and paints a number on her monolith, and everyone of that age turns to smoke. Expedition 33 sets out on its last journey to stop her, in a turn-based RPG with real-time dodging and parrying.','Clair Obscur: Expedition 33'),
('2010-11-25',3,6,NULL,NULL,NULL,'Fifteen students are locked inside Hope\'s Peak Academy and the only way out is to murder a classmate and get away with it. Investigate each crime and defend the truth in the class trials.','Danganronpa: Trigger Happy Havoc'),
('2019-10-15',NULL,7,NULL,NULL,NULL,'A detective RPG with no combat. You wake up with amnesia in a broken city and have to solve a murder, while the voices of your own skills argue with you and shape who you are.','Disco Elysium'),
('2020-09-17',NULL,8,NULL,NULL,NULL,'Defy the god of the dead as you fight out of the Underworld. A fast action roguelike where every escape attempt gives you new boons, new weapons and more of the story of a dysfunctional family.','Hades'),
('2017-02-23',4,9,NULL,NULL,NULL,'Androids 2B, 9S and A2 fight a proxy war against machines for the future of humanity. A stylish action RPG with several endings, each one changing what you thought you knew about the story.','NieR: Automata'),
('2012-06-14',2,10,NULL,NULL,NULL,'A coming-of-age JRPG set in the rural town of Inaba, where a chain of bizarre murders is linked to a mysterious television world that only appears on rainy midnights.','Persona 4 Golden'),
('2011-05-17',1,11,NULL,NULL,NULL,'Wrongfully accused of regicide, Geralt of Rivia must uncover a conspiracy of kingslayers across warring northern kingdoms where every choice reshapes the story.','The Witcher 2: Assassins of Kings'),
('2007-10-10',6,12,NULL,NULL,NULL,'Armed with an experimental portal gun, navigate a series of deadly physics test chambers inside Aperture Science while a darkly humorous AI watches your every move.','Portal'),
('2011-04-19',6,13,NULL,NULL,NULL,'Return to the overgrown ruins of Aperture Science for an expanded single-player story and a dedicated two-player co-op campaign built around clever portal mechanics.','Portal 2'),
('2017-02-24',NULL,14,NULL,NULL,NULL,'Descend into the ruined insect kingdom of Hallownest. A hand-drawn metroidvania full of secrets, tough boss fights and interconnected caverns to explore.','Hollow Knight'),
('2018-01-25',NULL,15,NULL,NULL,NULL,'Help Madeline survive her inner demons on her journey to the top of Celeste Mountain in a tight, challenging platformer with hundreds of handcrafted screens.','Celeste'),
('2019-05-28',NULL,16,NULL,NULL,NULL,'Explore a handcrafted solar system trapped in a 22-minute time loop. Piece together ancient alien clues across shifting planets to uncover the mystery of the universe.','Outer Wilds'),
('2023-08-03',8,17,NULL,NULL,NULL,'Gather your party and return to the Forgotten Realms in a massive turn-based RPG built on Dungeons & Dragons rules, full of branching choices and co-op play.','Baldur\'s Gate 3'),
('2023-03-24',7,18,NULL,NULL,NULL,'Six years after Raccoon City, agent Leon S. Kennedy is sent to a remote European village to rescue the president\'s daughter in a tense survival horror remake.','Resident Evil 4'),
('2019-03-22',NULL,19,NULL,NULL,NULL,'Carve your own path to vengeance in Sengoku-era Japan as a shinobi armed with a katana and prosthetic tools in a demanding action adventure built around parrying.','Sekiro: Shadows Die Twice');
/*!40000 ALTER TABLE `game` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game_platform`
--

DROP TABLE IF EXISTS `game_platform`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_platform` (
  `game_id` bigint(20) NOT NULL,
  `platform_id` bigint(20) NOT NULL,
  KEY `FK8ac70j8dic3po6vpmytx17bjl` (`platform_id`),
  KEY `FK41jgum716ebufujj784qyop5r` (`game_id`),
  CONSTRAINT `FK41jgum716ebufujj784qyop5r` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`),
  CONSTRAINT `FK8ac70j8dic3po6vpmytx17bjl` FOREIGN KEY (`platform_id`) REFERENCES `platform` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_platform`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game_platform` WRITE;
/*!40000 ALTER TABLE `game_platform` DISABLE KEYS */;
INSERT INTO `game_platform` VALUES
(1,1),
(1,2),
(1,3),
(1,4),
(1,5),
(1,7),
(2,1),
(2,2),
(2,3),
(2,4),
(2,5),
(2,6),
(2,7),
(3,1),
(3,2),
(3,4),
(3,6),
(3,7),
(4,1),
(4,2),
(4,3),
(4,4),
(4,5),
(4,6),
(4,7),
(5,1),
(5,3),
(5,5),
(6,1),
(6,2),
(6,4),
(6,6),
(6,8),
(7,1),
(7,2),
(7,3),
(7,4),
(7,5),
(7,6),
(7,7),
(8,1),
(8,2),
(8,3),
(8,4),
(8,5),
(8,6),
(8,7),
(8,8),
(9,1),
(9,2),
(9,4),
(9,6),
(9,7),
(10,1),
(10,2),
(10,4),
(10,5),
(10,6),
(10,7),
(11,1),
(11,7),
(12,1),
(12,6),
(12,7),
(12,9),
(13,1),
(13,6),
(13,7),
(13,9),
(14,1),
(14,2),
(14,4),
(14,6),
(14,7),
(15,1),
(15,2),
(15,4),
(15,6),
(15,7),
(16,1),
(16,2),
(16,3),
(16,4),
(16,5),
(16,6),
(16,7),
(17,1),
(17,3),
(17,5),
(17,7),
(18,1),
(18,2),
(18,3),
(18,5),
(18,8),
(19,1),
(19,2),
(19,4),
(19,7);
/*!40000 ALTER TABLE `game_platform` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game_playlist`
--

DROP TABLE IF EXISTS `game_playlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_playlist` (
  `game_id` bigint(20) NOT NULL,
  `playlist_id` bigint(20) NOT NULL,
  KEY `FKdn3dssax9g70u908t8cmiqnx6` (`game_id`),
  KEY `FKe7w1xr90xaykl4v91cvxfl8s5` (`playlist_id`),
  CONSTRAINT `FKdn3dssax9g70u908t8cmiqnx6` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`),
  CONSTRAINT `FKe7w1xr90xaykl4v91cvxfl8s5` FOREIGN KEY (`playlist_id`) REFERENCES `playlist` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_playlist`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game_playlist` WRITE;
/*!40000 ALTER TABLE `game_playlist` DISABLE KEYS */;
INSERT INTO `game_playlist` VALUES
(2,1),
(4,1),
(5,1),
(7,1),
(17,1),
(3,2),
(6,2),
(7,2),
(2,2),
(16,2),
(8,3),
(9,3),
(19,3),
(3,4),
(8,4),
(15,4),
(1,5),
(5,5),
(17,5),
(14,6),
(15,6),
(16,6),
(3,6),
(8,6),
(19,7),
(14,7),
(15,7),
(12,8),
(13,8),
(11,8),
(18,8),
(17,8);
/*!40000 ALTER TABLE `game_playlist` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game_shop`
--

DROP TABLE IF EXISTS `game_shop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_shop` (
  `game_id` bigint(20) NOT NULL,
  `shop_id` bigint(20) NOT NULL,
  KEY `FKr2en8mjxorhw46wpfpelao06c` (`shop_id`),
  KEY `FKioc6sm8l8sp5vngoj8y1dghiu` (`game_id`),
  CONSTRAINT `FKioc6sm8l8sp5vngoj8y1dghiu` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`),
  CONSTRAINT `FKr2en8mjxorhw46wpfpelao06c` FOREIGN KEY (`shop_id`) REFERENCES `shop` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_shop`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game_shop` WRITE;
/*!40000 ALTER TABLE `game_shop` DISABLE KEYS */;
INSERT INTO `game_shop` VALUES
(1,1),
(1,2),
(1,3),
(1,4),
(1,6),
(2,1),
(2,3),
(2,5),
(2,6),
(2,7),
(3,1),
(3,2),
(3,3),
(3,5),
(3,7),
(4,1),
(4,2),
(4,3),
(4,4),
(4,5),
(4,6),
(5,1),
(5,3),
(5,4),
(5,6),
(6,1),
(6,3),
(6,5),
(6,6),
(7,1),
(7,2),
(7,3),
(7,4),
(7,5),
(7,6),
(7,7),
(8,1),
(8,3),
(8,4),
(8,5),
(8,6),
(9,1),
(9,3),
(9,5),
(9,6),
(10,1),
(10,3),
(10,5),
(10,6),
(10,7),
(11,1),
(11,2),
(11,6),
(12,1),
(12,5),
(13,1),
(13,5),
(14,1),
(14,2),
(14,3),
(14,5),
(14,6),
(14,7),
(15,1),
(15,3),
(15,4),
(15,5),
(15,6),
(15,7),
(16,1),
(16,3),
(16,4),
(16,5),
(16,6),
(16,7),
(17,1),
(17,2),
(17,3),
(17,6),
(18,1),
(18,3),
(18,6),
(18,7),
(19,1),
(19,3),
(19,6);
/*!40000 ALTER TABLE `game_shop` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game_studio`
--

DROP TABLE IF EXISTS `game_studio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_studio` (
  `game_id` bigint(20) NOT NULL,
  `studio_id` bigint(20) NOT NULL,
  KEY `FKkr89cjvysq7ji96buu089vg3c` (`studio_id`),
  KEY `FK64mn7jrugc1xmwswm97to5v1f` (`game_id`),
  CONSTRAINT `FK64mn7jrugc1xmwswm97to5v1f` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`),
  CONSTRAINT `FKkr89cjvysq7ji96buu089vg3c` FOREIGN KEY (`studio_id`) REFERENCES `studio` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_studio`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game_studio` WRITE;
/*!40000 ALTER TABLE `game_studio` DISABLE KEYS */;
INSERT INTO `game_studio` VALUES
(1,1),
(2,2),
(3,3),
(4,1),
(5,4),
(5,5),
(6,6),
(7,8),
(8,7),
(9,9),
(9,10),
(10,2),
(11,1),
(12,11),
(13,11),
(14,12),
(15,15),
(16,18),
(16,19),
(17,13),
(18,14),
(19,16),
(19,17);
/*!40000 ALTER TABLE `game_studio` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `game_tag`
--

DROP TABLE IF EXISTS `game_tag`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `game_tag` (
  `game_id` bigint(20) NOT NULL,
  `tag_id` bigint(20) NOT NULL,
  KEY `FKnuf1gcibyvg209b2lc93bjg23` (`tag_id`),
  KEY `FKl00go74mo6stc7gj7s5u8yelp` (`game_id`),
  CONSTRAINT `FKl00go74mo6stc7gj7s5u8yelp` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`),
  CONSTRAINT `FKnuf1gcibyvg209b2lc93bjg23` FOREIGN KEY (`tag_id`) REFERENCES `tag` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `game_tag`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `game_tag` WRITE;
/*!40000 ALTER TABLE `game_tag` DISABLE KEYS */;
INSERT INTO `game_tag` VALUES
(1,1),
(1,3),
(1,4),
(1,10),
(2,1),
(2,2),
(2,5),
(2,9),
(3,1),
(3,2),
(3,5),
(3,12),
(4,1),
(4,2),
(4,3),
(4,11),
(5,1),
(5,2),
(5,5),
(5,11),
(6,2),
(6,6),
(6,8),
(7,1),
(7,2),
(7,8),
(8,4),
(8,7),
(8,12),
(9,1),
(9,2),
(9,4),
(9,10),
(10,1),
(10,2),
(10,5),
(10,8),
(10,9),
(11,1),
(11,2),
(11,4),
(11,11),
(12,10),
(12,17),
(13,2),
(13,10),
(13,17),
(13,18),
(14,4),
(14,11),
(14,12),
(14,13),
(15,2),
(15,12),
(15,15),
(16,2),
(16,8),
(16,10),
(16,12),
(16,17),
(17,1),
(17,2),
(17,5),
(17,11),
(17,18),
(18,4),
(18,16),
(19,4),
(19,14);
/*!40000 ALTER TABLE `game_tag` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `platform`
--

DROP TABLE IF EXISTS `platform`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `platform` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `img` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `platform`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `platform` WRITE;
/*!40000 ALTER TABLE `platform` DISABLE KEYS */;
INSERT INTO `platform` VALUES
(1,NULL,'PC'),
(2,NULL,'PlayStation 4'),
(3,NULL,'PlayStation 5'),
(4,NULL,'Xbox One'),
(5,NULL,'Xbox Series X|S'),
(6,NULL,'Nintendo Switch'),
(7,NULL,'Steam Deck'),
(8,NULL,'Mobile'),
(9,NULL,'PlayStation 3');
/*!40000 ALTER TABLE `platform` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `playlist`
--

DROP TABLE IF EXISTS `playlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `playlist` (
  `is_private` bit(1) DEFAULT NULL,
  `author_id` bigint(20) NOT NULL,
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKqd7qdetpytgcx5yu044qfq08r` (`author_id`),
  CONSTRAINT `FKqd7qdetpytgcx5yu044qfq08r` FOREIGN KEY (`author_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `playlist`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `playlist` WRITE;
/*!40000 ALTER TABLE `playlist` DISABLE KEYS */;
INSERT INTO `playlist` VALUES
(0x00,1,1,'Games recommended by the WellPlayed team.','Staff picks'),
(0x00,2,2,'Games I keep recommending for their story.','Narrative favorites'),
(0x01,2,3,'What I want to play next.','Backlog'),
(0x00,3,4,'For rainy days.','Comfort games'),
(0x01,3,5,'Games I am waiting to buy.','Wishlist'),
(0x00,4,6,'Small teams, huge impact.','Indie gems'),
(0x01,4,7,'Games that test your reflexes and patience.','Hard mode'),
(0x00,5,8,'Essential co-op, horror and RPG picks.','Must play classics');
/*!40000 ALTER TABLE `playlist` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `review`
--

DROP TABLE IF EXISTS `review`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `review` (
  `score` int(11) NOT NULL CHECK (`score` <= 5 and `score` >= 1),
  `author_id` bigint(20) NOT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  `game_id` bigint(20) NOT NULL,
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `body` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_review_author_game` (`author_id`,`game_id`),
  KEY `FKqqxxwdsxhhxc7t2ho2acg2m4p` (`game_id`),
  CONSTRAINT `FKhaxvalsvi9mqlu2kq5ev0wgys` FOREIGN KEY (`author_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKqqxxwdsxhhxc7t2ho2acg2m4p` FOREIGN KEY (`game_id`) REFERENCES `game` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `review`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `review` WRITE;
/*!40000 ALTER TABLE `review` DISABLE KEYS */;
INSERT INTO `review` VALUES
(4,1,'2026-11-02 18:20:00.000000',1,1,'Night City is stunning and the story hits hard. It needed time, but today it is a very good game.','Great after the patches'),
(5,1,'2026-11-03 21:05:00.000000',4,2,'Hundreds of hours and I still find side quests that are better than the main story of other games.','A world that feels alive'),
(5,1,'2026-11-04 22:40:00.000000',7,3,'The writing is incredible. Your own thoughts become characters, and every choice feels like it matters.','Unlike anything else'),
(3,2,'2026-11-05 19:15:00.000000',1,4,'Beautiful city and strong ending, but some missions and systems feel unfinished.','Good, but uneven'),
(5,2,'2026-11-06 20:30:00.000000',2,5,'The art, the music and the characters are perfect. Managing your time between school and the Palaces is addictive.','Style in every menu'),
(5,2,'2026-11-07 17:50:00.000000',3,6,'Funny, sad and surprising. The way it plays with your choices is something I will not forget.','Spare everyone'),
(5,2,'2026-11-08 23:10:00.000000',4,7,'Geralt, Ciri and Velen. The contracts tell small stories that stay with you for a long time.','The gold standard'),
(5,2,'2026-11-09 21:45:00.000000',5,8,'The turn-based combat with real-time dodging is amazing, and the soundtrack is a masterpiece.','Instant favorite'),
(4,2,'2026-11-10 16:25:00.000000',6,9,'The trials are tense and the mystery works. Some characters are a bit over the top, but I loved it.','Twists and class trials'),
(4,2,'2026-11-11 22:00:00.000000',8,10,'The combat feels great and the story advances a little with every escape attempt.','Just one more run'),
(4,3,'2026-11-12 18:35:00.000000',1,11,'I enjoyed the story and the characters. The missions repeat a bit, but the atmosphere makes up for it.','Better than its launch'),
(4,3,'2026-11-13 20:10:00.000000',2,12,'Great combat and a lot of content. The second half of the game is a bit long.','Very polished'),
(4,3,'2026-11-14 19:00:00.000000',3,13,'A small game with a huge personality. The music alone is worth it.','Short and special'),
(5,3,'2026-11-15 21:30:00.000000',5,14,'Gorgeous, emotional and daring. It is hard to believe it is a first game from this studio.','Instant classic'),
(3,3,'2026-11-16 17:20:00.000000',6,15,'The idea is great and the plot twists are good, but it is mostly reading and clicking.','Interesting but rough'),
(4,3,'2026-11-17 22:15:00.000000',7,16,'Unique and very well written. It asks you to read a lot, and it pays off.','Words as combat'),
(5,3,'2026-11-18 20:45:00.000000',9,17,'The first run is only the beginning. The story, the music and the action are fantastic.','Better with every ending'),
(4,3,'2026-11-19 19:10:00.000000',10,18,'The cast of Inaba feels like real friends and the small-town mystery keeps you hooked.','Cozy mystery'),
(3,5,'2026-11-19 21:30:00.000000',10,19,'Loved the characters and music, though the randomly generated hallways show their age.','Great story, dated dungeons'),
(2,4,'2026-11-20 18:00:00.000000',11,20,'Interesting political plot, but the controls and difficulty spikes make it hard to recommend now.','Clunky combat today'),
(3,5,'2026-11-20 22:15:00.000000',11,21,'Having two completely different second acts is awesome, even if the combat feels stiff.','Ambitious sequel'),
(5,4,'2026-11-21 17:40:00.000000',13,22,'Every single test chamber introduces a clever twist and the co-op campaign is unforgettable.','Peak puzzle writing'),
(5,5,'2026-11-21 20:05:00.000000',13,23,'One of the best sequels ever made. Puzzles feel rewarding without getting frustrating.','Hilarious and smart'),
(5,4,'2026-11-22 19:50:00.000000',14,24,'Getting lost in Hallownest is magical. Tight controls, memorable bosses and tons of value.','Masterclass in exploration'),
(4,2,'2026-11-22 23:00:00.000000',14,25,'Incredible atmosphere and art direction. A couple of late bosses really tested my patience.','Tough but fair'),
(5,4,'2026-11-23 18:20:00.000000',15,26,'Dying never feels unfair because restarts are instant, and the story hits surprisingly hard.','Tightest platformer ever'),
(5,2,'2026-11-24 21:10:00.000000',16,27,'A game you can only truly play once. Curiosity is your only progression system and it works brilliantly.','Go in blind'),
(4,4,'2026-11-24 22:45:00.000000',16,28,'Flying the ship took a bit to click, but putting the whole mystery together gave me chills.','Unforgettable loop'),
(5,5,'2026-11-25 20:30:00.000000',17,29,'Every encounter has five different solutions and playing co-op with friends creates pure chaos.','Unmatched freedom'),
(5,1,'2026-11-26 19:00:00.000000',17,30,'The reactivity of the companions and quests sets a new bar for the genre.','A benchmark for RPGs'),
(4,5,'2026-11-27 21:40:00.000000',18,31,'Modernizes the classic without losing its tension. Parrying with the knife feels great.','Relentless pacing'),
(2,3,'2026-11-28 20:15:00.000000',18,32,'Great production values, but inventory juggling and constant ambushes stressed me out too much.','Not for me');
/*!40000 ALTER TABLE `review` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `shop`
--

DROP TABLE IF EXISTS `shop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `shop` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `icon` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `site_url` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shop`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `shop` WRITE;
/*!40000 ALTER TABLE `shop` DISABLE KEYS */;
INSERT INTO `shop` VALUES
(1,NULL,'Steam','https://store.steampowered.com'),
(2,NULL,'GOG','https://www.gog.com'),
(3,NULL,'PlayStation Store','https://store.playstation.com'),
(4,NULL,'Epic Games Store','https://store.epicgames.com'),
(5,NULL,'Nintendo eShop','https://www.nintendo.com/store'),
(6,NULL,'Xbox Store','https://www.xbox.com/games'),
(7,NULL,'Humble Bundle','https://www.humblebundle.com');
/*!40000 ALTER TABLE `shop` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `studio`
--

DROP TABLE IF EXISTS `studio`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `studio` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) DEFAULT NULL,
  `site` varchar(255) DEFAULT NULL,
  `type` enum('Both','Developer','Publisher') DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `studio`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `studio` WRITE;
/*!40000 ALTER TABLE `studio` DISABLE KEYS */;
INSERT INTO `studio` VALUES
(1,'CD PROJEKT RED','https://www.cdprojektred.com','Both'),
(2,'Atlus','https://www.atlus.com','Both'),
(3,'Toby Fox','https://tobyfox.net','Both'),
(4,'Sandfall Interactive','https://www.sandfall.co','Developer'),
(5,'Kepler Interactive','https://www.keplerinteractive.com','Publisher'),
(6,'Spike Chunsoft','https://www.spike-chunsoft.co.jp','Both'),
(7,'Supergiant Games','https://www.supergiantgames.com','Both'),
(8,'ZA/UM','https://zaumstudio.com','Both'),
(9,'PlatinumGames','https://www.platinumgames.com','Developer'),
(10,'Square Enix','https://square-enix-games.com','Publisher'),
(11,'Valve','https://www.valvesoftware.com','Both'),
(12,'Team Cherry','https://www.teamcherry.com.au','Both'),
(13,'Larian Studios','https://larian.com','Both'),
(14,'Capcom','https://www.capcom.com','Both'),
(15,'Maddy Makes Games','https://www.maddymakesgames.com','Both'),
(16,'FromSoftware','https://www.fromsoftware.jp','Developer'),
(17,'Activision','https://www.activision.com','Publisher'),
(18,'Mobius Digital','https://www.mobiusdigitalgames.com','Developer'),
(19,'Annapurna Interactive','https://annapurnainteractive.com','Publisher'),
(20,'Bandai Namco','https://www.bandainamcoent.com','Publisher');
/*!40000 ALTER TABLE `studio` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `tag`
--

DROP TABLE IF EXISTS `tag`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `tag` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tag`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `tag` WRITE;
/*!40000 ALTER TABLE `tag` DISABLE KEYS */;
INSERT INTO `tag` VALUES
(1,'Role-playing games where you build and develop a character.','RPG'),
(2,'Story-driven games with strong writing and choices.','Narrative'),
(3,'Large worlds you can explore freely.','Open World'),
(4,'Real-time combat and fast reflexes.','Action'),
(5,'Combat resolved in turns instead of real time.','Turn-Based'),
(6,'Mostly reading and dialogue, with investigation and choices.','Visual Novel'),
(7,'Procedural runs where each attempt is different.','Roguelike'),
(8,'Investigations, puzzles and whodunit plots.','Mystery'),
(9,'Japanese-style role-playing games.','JRPG'),
(10,'Futuristic and science fiction settings.','Sci-Fi'),
(11,'Magic, monsters and mythical worlds.','Fantasy'),
(12,'Games made by small independent teams.','Indie'),
(13,'Interconnected maps unlocked by gaining new abilities.','Metroidvania'),
(14,'Challenging action games with deliberate combat and high stakes.','Souls-like'),
(15,'Precision jumping and movement across obstacle courses.','Platformer'),
(16,'Tense exploration with scarce resources and dangerous enemies.','Survival Horror'),
(17,'Logic challenges and spatial problem solving.','Puzzle'),
(18,'Cooperative multiplayer modes to play alongside friends.','Co-op');
/*!40000 ALTER TABLE `tag` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `biography_text` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `hashed_password` varchar(255) DEFAULT NULL,
  `nick` varchar(255) DEFAULT NULL,
  `profile_img` varchar(255) DEFAULT NULL,
  `role` enum('ADMIN','USER') DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKpvnbxcfihb58o5n2n1fnc7fh1` (`nick`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES
(1,'Administrator account for the demo.','admin@example.com','$2a$10$c0Q66BV039uqszbAyPKb.OEnoPuMy00l8t3h5TAhcRSzOpS01jhiW','admin',NULL,'ADMIN'),
(2,'I play anything with a good story. Currently stuck in the Backlog.','luciano@example.com','$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W','luciano',NULL,'USER'),
(3,'Roguelikes, JRPGs and a lot of coffee.','miguel@example.com','$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W','miguel',NULL,'USER'),
(4,'Metroidvanias, souls-likes and classic puzzles.','matias@example.com','$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W','matias',NULL,'USER'),
(5,'Co-op runs, survival horror and deep RPG systems.','ricardo@example.com','$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W','ricardo',NULL,'USER');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `user_liked_tag`
--

DROP TABLE IF EXISTS `user_liked_tag`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_liked_tag` (
  `tag_id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL,
  KEY `FKok0wjmt20urann0yydl0gjv32` (`tag_id`),
  KEY `FKavyj456uu2t0bi0a6s3p1lp4r` (`user_id`),
  CONSTRAINT `FKavyj456uu2t0bi0a6s3p1lp4r` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`),
  CONSTRAINT `FKok0wjmt20urann0yydl0gjv32` FOREIGN KEY (`tag_id`) REFERENCES `tag` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_liked_tag`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `user_liked_tag` WRITE;
/*!40000 ALTER TABLE `user_liked_tag` DISABLE KEYS */;
INSERT INTO `user_liked_tag` VALUES
(2,2),
(1,2),
(8,2),
(7,3),
(9,3),
(12,3),
(13,4),
(14,4),
(17,4),
(1,5),
(16,5),
(18,5);
/*!40000 ALTER TABLE `user_liked_tag` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;

--
-- Table structure for table `user_linked_account`
--

DROP TABLE IF EXISTS `user_linked_account`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_linked_account` (
  `user_id` bigint(20) NOT NULL,
  `account` varchar(255) DEFAULT NULL,
  KEY `FKd41y8ijk4tuif2c5wp4n51wew` (`user_id`),
  CONSTRAINT `FKd41y8ijk4tuif2c5wp4n51wew` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_uca1400_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_linked_account`
--

SET @OLD_AUTOCOMMIT=@@AUTOCOMMIT, @@AUTOCOMMIT=0;
LOCK TABLES `user_linked_account` WRITE;
/*!40000 ALTER TABLE `user_linked_account` DISABLE KEYS */;
/*!40000 ALTER TABLE `user_linked_account` ENABLE KEYS */;
UNLOCK TABLES;
COMMIT;
SET AUTOCOMMIT=@OLD_AUTOCOMMIT;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*M!100616 SET NOTE_VERBOSITY=@OLD_NOTE_VERBOSITY */;

-- Dump completed
