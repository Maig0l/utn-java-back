-- Datos de prueba para demo y video.
--
-- Se corre a mano, una sola vez, sobre una base recién creada por Hibernate
-- (tablas vacías). No es automático: así no se duplica nada al reiniciar el
-- back ni al deployar.
--
--   mariadb -u <usuario> -p <base> < db/seed.sql
--
-- Usuarios de prueba (rol / nick / contraseña):
--   ADMIN  admin    Admin1234
--   USER   luciano  Demo1234
--   USER   miguel   Demo1234
--
-- Las contraseñas están guardadas con BCrypt, igual que las que crea la app.

START TRANSACTION;

-- Catálogos sin dependencias

INSERT INTO platform (id, name) VALUES
	(1, 'PC'),
	(2, 'PlayStation 4'),
	(3, 'PlayStation 5'),
	(4, 'Xbox One'),
	(5, 'Xbox Series X|S'),
	(6, 'Nintendo Switch');

INSERT INTO shop (id, name, site_url) VALUES
	(1, 'Steam', 'https://store.steampowered.com'),
	(2, 'GOG', 'https://www.gog.com'),
	(3, 'PlayStation Store', 'https://store.playstation.com'),
	(4, 'Epic Games Store', 'https://store.epicgames.com'),
	(5, 'Nintendo eShop', 'https://www.nintendo.com/store'),
	(6, 'Xbox Store', 'https://www.xbox.com/games');

INSERT INTO tag (id, name, description) VALUES
	(1, 'RPG', 'Role-playing games where you build and develop a character.'),
	(2, 'Narrative', 'Story-driven games with strong writing and choices.'),
	(3, 'Open World', 'Large worlds you can explore freely.'),
	(4, 'Action', 'Real-time combat and fast reflexes.'),
	(5, 'Turn-Based', 'Combat resolved in turns instead of real time.'),
	(6, 'Visual Novel', 'Mostly reading and dialogue, with investigation and choices.'),
	(7, 'Roguelike', 'Procedural runs where each attempt is different.'),
	(8, 'Mystery', 'Investigations, puzzles and whodunit plots.'),
	(9, 'JRPG', 'Japanese-style role-playing games.'),
	(10, 'Sci-Fi', 'Futuristic and science fiction settings.'),
	(11, 'Fantasy', 'Magic, monsters and mythical worlds.'),
	(12, 'Indie', 'Games made by small independent teams.');

INSERT INTO studio (id, name, type, site) VALUES
	(1, 'CD PROJEKT RED', 'Both', 'https://www.cdprojektred.com'),
	(2, 'Atlus', 'Both', 'https://www.atlus.com'),
	(3, 'Toby Fox', 'Both', 'https://tobyfox.net'),
	(4, 'Sandfall Interactive', 'Developer', 'https://www.sandfall.co'),
	(5, 'Kepler Interactive', 'Publisher', 'https://www.keplerinteractive.com'),
	(6, 'Spike Chunsoft', 'Both', 'https://www.spike-chunsoft.co.jp'),
	(7, 'Supergiant Games', 'Both', 'https://www.supergiantgames.com'),
	(8, 'ZA/UM', 'Both', 'https://zaumstudio.com'),
	(9, 'PlatinumGames', 'Developer', 'https://www.platinumgames.com'),
	(10, 'Square Enix', 'Publisher', 'https://square-enix-games.com');

INSERT INTO franchise (id, name) VALUES
	(1, 'The Witcher'),
	(2, 'Persona'),
	(3, 'Danganronpa'),
	(4, 'NieR'),
	(5, 'Cyberpunk');

-- Juegos

INSERT INTO game (id, title, synopsis, release_date, franchise_id) VALUES
	(1, 'Cyberpunk 2077',
		'An open-world action RPG set in Night City, a megalopolis obsessed with power, glamour and body modification. You play as V, a mercenary chasing a one-of-a-kind implant that holds the key to immortality.',
		'2020-12-10', 5),
	(2, 'Persona 5 Royal',
		'A student by day and a Phantom Thief by night. Join the Phantom Thieves of Hearts to change the corrupted hearts of adults, in an expanded version of the JRPG with new characters, a new semester and extra story.',
		'2019-10-31', 2),
	(3, 'Undertale',
		'A small human falls into the Underground, a world of monsters. In this RPG nobody has to die: every fight can be solved by fighting, sparing or talking, and your choices change the whole story.',
		'2015-09-15', NULL),
	(4, 'The Witcher 3: Wild Hunt',
		'Geralt of Rivia, a monster hunter for hire, searches for his adopted daughter Ciri while the Wild Hunt, a spectral army, chases her across a huge open world full of contracts, politics and hard moral choices.',
		'2015-05-19', 1),
	(5, 'Clair Obscur: Expedition 33',
		'Every year the Paintress wakes and paints a number on her monolith, and everyone of that age turns to smoke. Expedition 33 sets out on its last journey to stop her, in a turn-based RPG with real-time dodging and parrying.',
		'2025-04-24', NULL),
	(6, 'Danganronpa: Trigger Happy Havoc',
		'Fifteen students are locked inside Hope''s Peak Academy and the only way out is to murder a classmate and get away with it. Investigate each crime and defend the truth in the class trials.',
		'2010-11-25', 3),
	(7, 'Disco Elysium',
		'A detective RPG with no combat. You wake up with amnesia in a broken city and have to solve a murder, while the voices of your own skills argue with you and shape who you are.',
		'2019-10-15', NULL),
	(8, 'Hades',
		'Defy the god of the dead as you fight out of the Underworld. A fast action roguelike where every escape attempt gives you new boons, new weapons and more of the story of a dysfunctional family.',
		'2020-09-17', NULL),
	(9, 'NieR: Automata',
		'Androids 2B, 9S and A2 fight a proxy war against machines for the future of humanity. A stylish action RPG with several endings, each one changing what you thought you knew about the story.',
		'2017-02-23', 4);

INSERT INTO game_platform (game_id, platform_id) VALUES
	(1, 1), (1, 2), (1, 3), (1, 4), (1, 5),
	(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6),
	(3, 1), (3, 2), (3, 4), (3, 6),
	(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6),
	(5, 1), (5, 3), (5, 5),
	(6, 1), (6, 2), (6, 4), (6, 6),
	(7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6),
	(8, 1), (8, 2), (8, 3), (8, 4), (8, 5), (8, 6),
	(9, 1), (9, 2), (9, 4), (9, 6);

INSERT INTO game_shop (game_id, shop_id) VALUES
	(1, 1), (1, 2), (1, 3), (1, 4), (1, 6),
	(2, 1), (2, 3), (2, 5), (2, 6),
	(3, 1), (3, 2), (3, 3), (3, 5),
	(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6),
	(5, 1), (5, 3), (5, 4), (5, 6),
	(6, 1), (6, 3), (6, 5), (6, 6),
	(7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6),
	(8, 1), (8, 3), (8, 4), (8, 5), (8, 6),
	(9, 1), (9, 3), (9, 5), (9, 6);

INSERT INTO game_studio (game_id, studio_id) VALUES
	(1, 1),
	(2, 2),
	(3, 3),
	(4, 1),
	(5, 4), (5, 5),
	(6, 6),
	(7, 8),
	(8, 7),
	(9, 9), (9, 10);

INSERT INTO game_tag (game_id, tag_id) VALUES
	(1, 1), (1, 3), (1, 4), (1, 10),
	(2, 1), (2, 2), (2, 5), (2, 9),
	(3, 1), (3, 2), (3, 5), (3, 12),
	(4, 1), (4, 2), (4, 3), (4, 11),
	(5, 1), (5, 2), (5, 5), (5, 11),
	(6, 2), (6, 6), (6, 8),
	(7, 1), (7, 2), (7, 8),
	(8, 4), (8, 7), (8, 12),
	(9, 1), (9, 2), (9, 4), (9, 10);

-- Usuarios

INSERT INTO `user` (id, nick, email, hashed_password, biography_text, role) VALUES
	(1, 'admin', 'admin@example.com', '$2a$10$c0Q66BV039uqszbAyPKb.OEnoPuMy00l8t3h5TAhcRSzOpS01jhiW',
		'Administrator account for the demo.', 'ADMIN'),
	(2, 'luciano', 'luciano@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'I play anything with a good story. Currently stuck in the Backlog.', 'USER'),
	(3, 'miguel', 'miguel@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'Roguelikes, JRPGs and a lot of coffee.', 'USER');

INSERT INTO user_liked_tag (user_id, tag_id) VALUES
	(2, 2), (2, 1), (2, 8),
	(3, 7), (3, 9), (3, 12);

-- Reseñas (como máximo una por usuario y juego)

INSERT INTO review (id, created_at, score, title, body, game_id, author_id) VALUES
	(1, '2026-11-02 18:20:00', 4, 'Great after the patches',
		'Night City is stunning and the story hits hard. It needed time, but today it is a very good game.', 1, 1),
	(2, '2026-11-03 21:05:00', 5, 'A world that feels alive',
		'Hundreds of hours and I still find side quests that are better than the main story of other games.', 4, 1),
	(3, '2026-11-04 22:40:00', 5, 'Unlike anything else',
		'The writing is incredible. Your own thoughts become characters, and every choice feels like it matters.', 7, 1),
	(4, '2026-11-05 19:15:00', 3, 'Good, but uneven',
		'Beautiful city and strong ending, but some missions and systems feel unfinished.', 1, 2),
	(5, '2026-11-06 20:30:00', 5, 'Style in every menu',
		'The art, the music and the characters are perfect. Managing your time between school and the Palaces is addictive.', 2, 2),
	(6, '2026-11-07 17:50:00', 5, 'Spare everyone',
		'Funny, sad and surprising. The way it plays with your choices is something I will not forget.', 3, 2),
	(7, '2026-11-08 23:10:00', 5, 'The gold standard',
		'Geralt, Ciri and Velen. The contracts tell small stories that stay with you for a long time.', 4, 2),
	(8, '2026-11-09 21:45:00', 5, 'Instant favorite',
		'The turn-based combat with real-time dodging is amazing, and the soundtrack is a masterpiece.', 5, 2),
	(9, '2026-11-10 16:25:00', 4, 'Twists and class trials',
		'The trials are tense and the mystery works. Some characters are a bit over the top, but I loved it.', 6, 2),
	(10, '2026-11-11 22:00:00', 4, 'Just one more run',
		'The combat feels great and the story advances a little with every escape attempt.', 8, 2),
	(11, '2026-11-12 18:35:00', 4, 'Better than its launch',
		'I enjoyed the story and the characters. The missions repeat a bit, but the atmosphere makes up for it.', 1, 3),
	(12, '2026-11-13 20:10:00', 4, 'Very polished',
		'Great combat and a lot of content. The second half of the game is a bit long.', 2, 3),
	(13, '2026-11-14 19:00:00', 4, 'Short and special',
		'A small game with a huge personality. The music alone is worth it.', 3, 3),
	(14, '2026-11-15 21:30:00', 5, 'Instant classic',
		'Gorgeous, emotional and daring. It is hard to believe it is a first game from this studio.', 5, 3),
	(15, '2026-11-16 17:20:00', 3, 'Interesting but rough',
		'The idea is great and the plot twists are good, but it is mostly reading and clicking.', 6, 3),
	(16, '2026-11-17 22:15:00', 4, 'Words as combat',
		'Unique and very well written. It asks you to read a lot, and it pays off.', 7, 3),
	(17, '2026-11-18 20:45:00', 5, 'Better with every ending',
		'The first run is only the beginning. The story, the music and the action are fantastic.', 9, 3);

-- Playlists (públicas y privadas)

INSERT INTO playlist (id, name, description, is_private, author_id) VALUES
	(1, 'Staff picks', 'Games recommended by the WellPlayed team.', 0, 1),
	(2, 'Narrative favorites', 'Games I keep recommending for their story.', 0, 2),
	(3, 'Backlog', 'What I want to play next.', 1, 2),
	(4, 'Comfort games', 'For rainy days.', 0, 3),
	(5, 'Wishlist', 'Games I am waiting to buy.', 1, 3);

INSERT INTO game_playlist (playlist_id, game_id) VALUES
	(1, 2), (1, 4), (1, 5), (1, 7),
	(2, 3), (2, 6), (2, 7), (2, 2),
	(3, 8), (3, 9),
	(4, 3), (4, 8),
	(5, 1), (5, 5);

COMMIT;
