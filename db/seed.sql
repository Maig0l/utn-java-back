-- Datos de prueba para demo y video.
--
-- Se corre a mano, una sola vez, sobre una base recién creada por Hibernate
-- (tablas vacías). No es automático: así no se duplica nada al reiniciar el
-- back ni al deployar.
--
--   mariadb -u <usuario> -p <base> < db/seed.sql
--
-- Usuarios de prueba (rol / nick):
--   ADMIN  admin
--   USER   luciano
--   USER   miguel
--   USER   matias
--   USER   ricardo
--
-- Las contraseñas no están en texto plano: solo se guardan sus hashes BCrypt,
-- igual que las que crea la app.

START TRANSACTION;

-- Catálogos sin dependencias

INSERT INTO platform (id, name) VALUES
	(1, 'PC'),
	(2, 'PlayStation 4'),
	(3, 'PlayStation 5'),
	(4, 'Xbox One'),
	(5, 'Xbox Series X|S'),
	(6, 'Nintendo Switch'),
	(7, 'Steam Deck'),
	(8, 'Mobile'),
	(9, 'PlayStation 3');

INSERT INTO shop (id, name, site_url) VALUES
	(1, 'Steam', 'https://store.steampowered.com'),
	(2, 'GOG', 'https://www.gog.com'),
	(3, 'PlayStation Store', 'https://store.playstation.com'),
	(4, 'Epic Games Store', 'https://store.epicgames.com'),
	(5, 'Nintendo eShop', 'https://www.nintendo.com/store'),
	(6, 'Xbox Store', 'https://www.xbox.com/games'),
	(7, 'Humble Bundle', 'https://www.humblebundle.com');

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
	(12, 'Indie', 'Games made by small independent teams.'),
	(13, 'Metroidvania', 'Interconnected maps unlocked by gaining new abilities.'),
	(14, 'Souls-like', 'Challenging action games with deliberate combat and high stakes.'),
	(15, 'Platformer', 'Precision jumping and movement across obstacle courses.'),
	(16, 'Survival Horror', 'Tense exploration with scarce resources and dangerous enemies.'),
	(17, 'Puzzle', 'Logic challenges and spatial problem solving.'),
	(18, 'Co-op', 'Cooperative multiplayer modes to play alongside friends.');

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
	(10, 'Square Enix', 'Publisher', 'https://square-enix-games.com'),
	(11, 'Valve', 'Both', 'https://www.valvesoftware.com'),
	(12, 'Team Cherry', 'Both', 'https://www.teamcherry.com.au'),
	(13, 'Larian Studios', 'Both', 'https://larian.com'),
	(14, 'Capcom', 'Both', 'https://www.capcom.com'),
	(15, 'Maddy Makes Games', 'Both', 'https://www.maddymakesgames.com'),
	(16, 'FromSoftware', 'Developer', 'https://www.fromsoftware.jp'),
	(17, 'Activision', 'Publisher', 'https://www.activision.com'),
	(18, 'Mobius Digital', 'Developer', 'https://www.mobiusdigitalgames.com'),
	(19, 'Annapurna Interactive', 'Publisher', 'https://annapurnainteractive.com'),
	(20, 'Bandai Namco', 'Publisher', 'https://www.bandainamcoent.com');

INSERT INTO franchise (id, name) VALUES
	(1, 'The Witcher'),
	(2, 'Persona'),
	(3, 'Danganronpa'),
	(4, 'NieR'),
	(5, 'Cyberpunk'),
	(6, 'Portal'),
	(7, 'Resident Evil'),
	(8, 'Baldur''s Gate');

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
		'2017-02-23', 4),
	(10, 'Persona 4 Golden',
		'A coming-of-age JRPG set in the rural town of Inaba, where a chain of bizarre murders is linked to a mysterious television world that only appears on rainy midnights.',
		'2012-06-14', 2),
	(11, 'The Witcher 2: Assassins of Kings',
		'Wrongfully accused of regicide, Geralt of Rivia must uncover a conspiracy of kingslayers across warring northern kingdoms where every choice reshapes the story.',
		'2011-05-17', 1),
	(12, 'Portal',
		'Armed with an experimental portal gun, navigate a series of deadly physics test chambers inside Aperture Science while a darkly humorous AI watches your every move.',
		'2007-10-10', 6),
	(13, 'Portal 2',
		'Return to the overgrown ruins of Aperture Science for an expanded single-player story and a dedicated two-player co-op campaign built around clever portal mechanics.',
		'2011-04-19', 6),
	(14, 'Hollow Knight',
		'Descend into the ruined insect kingdom of Hallownest. A hand-drawn metroidvania full of secrets, tough boss fights and interconnected caverns to explore.',
		'2017-02-24', NULL),
	(15, 'Celeste',
		'Help Madeline survive her inner demons on her journey to the top of Celeste Mountain in a tight, challenging platformer with hundreds of handcrafted screens.',
		'2018-01-25', NULL),
	(16, 'Outer Wilds',
		'Explore a handcrafted solar system trapped in a 22-minute time loop. Piece together ancient alien clues across shifting planets to uncover the mystery of the universe.',
		'2019-05-28', NULL),
	(17, 'Baldur''s Gate 3',
		'Gather your party and return to the Forgotten Realms in a massive turn-based RPG built on Dungeons & Dragons rules, full of branching choices and co-op play.',
		'2023-08-03', 8),
	(18, 'Resident Evil 4',
		'Six years after Raccoon City, agent Leon S. Kennedy is sent to a remote European village to rescue the president''s daughter in a tense survival horror remake.',
		'2023-03-24', 7),
	(19, 'Sekiro: Shadows Die Twice',
		'Carve your own path to vengeance in Sengoku-era Japan as a shinobi armed with a katana and prosthetic tools in a demanding action adventure built around parrying.',
		'2019-03-22', NULL);

INSERT INTO game_platform (game_id, platform_id) VALUES
	(1, 1), (1, 2), (1, 3), (1, 4), (1, 5), (1, 7),
	(2, 1), (2, 2), (2, 3), (2, 4), (2, 5), (2, 6), (2, 7),
	(3, 1), (3, 2), (3, 4), (3, 6), (3, 7),
	(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6), (4, 7),
	(5, 1), (5, 3), (5, 5),
	(6, 1), (6, 2), (6, 4), (6, 6), (6, 8),
	(7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
	(8, 1), (8, 2), (8, 3), (8, 4), (8, 5), (8, 6), (8, 7), (8, 8),
	(9, 1), (9, 2), (9, 4), (9, 6), (9, 7),
	(10, 1), (10, 2), (10, 4), (10, 5), (10, 6), (10, 7),
	(11, 1), (11, 7),
	(12, 1), (12, 6), (12, 7), (12, 9),
	(13, 1), (13, 6), (13, 7), (13, 9),
	(14, 1), (14, 2), (14, 4), (14, 6), (14, 7),
	(15, 1), (15, 2), (15, 4), (15, 6), (15, 7),
	(16, 1), (16, 2), (16, 3), (16, 4), (16, 5), (16, 6), (16, 7),
	(17, 1), (17, 3), (17, 5), (17, 7),
	(18, 1), (18, 2), (18, 3), (18, 5), (18, 8),
	(19, 1), (19, 2), (19, 4), (19, 7);

INSERT INTO game_shop (game_id, shop_id) VALUES
	(1, 1), (1, 2), (1, 3), (1, 4), (1, 6),
	(2, 1), (2, 3), (2, 5), (2, 6), (2, 7),
	(3, 1), (3, 2), (3, 3), (3, 5), (3, 7),
	(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6),
	(5, 1), (5, 3), (5, 4), (5, 6),
	(6, 1), (6, 3), (6, 5), (6, 6),
	(7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
	(8, 1), (8, 3), (8, 4), (8, 5), (8, 6),
	(9, 1), (9, 3), (9, 5), (9, 6),
	(10, 1), (10, 3), (10, 5), (10, 6), (10, 7),
	(11, 1), (11, 2), (11, 6),
	(12, 1), (12, 5),
	(13, 1), (13, 5),
	(14, 1), (14, 2), (14, 3), (14, 5), (14, 6), (14, 7),
	(15, 1), (15, 3), (15, 4), (15, 5), (15, 6), (15, 7),
	(16, 1), (16, 3), (16, 4), (16, 5), (16, 6), (16, 7),
	(17, 1), (17, 2), (17, 3), (17, 6),
	(18, 1), (18, 3), (18, 6), (18, 7),
	(19, 1), (19, 3), (19, 6);

INSERT INTO game_studio (game_id, studio_id) VALUES
	(1, 1),
	(2, 2),
	(3, 3),
	(4, 1),
	(5, 4), (5, 5),
	(6, 6),
	(7, 8),
	(8, 7),
	(9, 9), (9, 10),
	(10, 2),
	(11, 1),
	(12, 11),
	(13, 11),
	(14, 12),
	(15, 15),
	(16, 18), (16, 19),
	(17, 13),
	(18, 14),
	(19, 16), (19, 17);

INSERT INTO game_tag (game_id, tag_id) VALUES
	(1, 1), (1, 3), (1, 4), (1, 10),
	(2, 1), (2, 2), (2, 5), (2, 9),
	(3, 1), (3, 2), (3, 5), (3, 12),
	(4, 1), (4, 2), (4, 3), (4, 11),
	(5, 1), (5, 2), (5, 5), (5, 11),
	(6, 2), (6, 6), (6, 8),
	(7, 1), (7, 2), (7, 8),
	(8, 4), (8, 7), (8, 12),
	(9, 1), (9, 2), (9, 4), (9, 10),
	(10, 1), (10, 2), (10, 5), (10, 8), (10, 9),
	(11, 1), (11, 2), (11, 4), (11, 11),
	(12, 10), (12, 17),
	(13, 2), (13, 10), (13, 17), (13, 18),
	(14, 4), (14, 11), (14, 12), (14, 13),
	(15, 2), (15, 12), (15, 15),
	(16, 2), (16, 8), (16, 10), (16, 12), (16, 17),
	(17, 1), (17, 2), (17, 5), (17, 11), (17, 18),
	(18, 4), (18, 16),
	(19, 4), (19, 14);

-- Usuarios

INSERT INTO `user` (id, nick, email, hashed_password, biography_text, role) VALUES
	(1, 'admin', 'admin@example.com', '$2a$10$c0Q66BV039uqszbAyPKb.OEnoPuMy00l8t3h5TAhcRSzOpS01jhiW',
		'Administrator account for the demo.', 'ADMIN'),
	(2, 'luciano', 'luciano@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'I play anything with a good story. Currently stuck in the Backlog.', 'USER'),
	(3, 'miguel', 'miguel@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'Roguelikes, JRPGs and a lot of coffee.', 'USER'),
	(4, 'matias', 'matias@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'Metroidvanias, souls-likes and classic puzzles.', 'USER'),
	(5, 'ricardo', 'ricardo@example.com', '$2a$10$66rxdE9G.5uerQdK0NYVQODKgTIYVYdm14eo5bJuuH/00uS/lw41W',
		'Co-op runs, survival horror and deep RPG systems.', 'USER');

INSERT INTO user_liked_tag (user_id, tag_id) VALUES
	(2, 2), (2, 1), (2, 8),
	(3, 7), (3, 9), (3, 12),
	(4, 13), (4, 14), (4, 17),
	(5, 1), (5, 16), (5, 18);

-- Reseñas (como máximo una por usuario y juego; Portal #12 y Sekiro #19 quedan sin reseñas para probar 0 estrellas)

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
		'The first run is only the beginning. The story, the music and the action are fantastic.', 9, 3),
	(18, '2026-11-19 19:10:00', 4, 'Cozy mystery',
		'The cast of Inaba feels like real friends and the small-town mystery keeps you hooked.', 10, 3),
	(19, '2026-11-19 21:30:00', 3, 'Great story, dated dungeons',
		'Loved the characters and music, though the randomly generated hallways show their age.', 10, 5),
	(20, '2026-11-20 18:00:00', 2, 'Clunky combat today',
		'Interesting political plot, but the controls and difficulty spikes make it hard to recommend now.', 11, 4),
	(21, '2026-11-20 22:15:00', 3, 'Ambitious sequel',
		'Having two completely different second acts is awesome, even if the combat feels stiff.', 11, 5),
	(22, '2026-11-21 17:40:00', 5, 'Peak puzzle writing',
		'Every single test chamber introduces a clever twist and the co-op campaign is unforgettable.', 13, 4),
	(23, '2026-11-21 20:05:00', 5, 'Hilarious and smart',
		'One of the best sequels ever made. Puzzles feel rewarding without getting frustrating.', 13, 5),
	(24, '2026-11-22 19:50:00', 5, 'Masterclass in exploration',
		'Getting lost in Hallownest is magical. Tight controls, memorable bosses and tons of value.', 14, 4),
	(25, '2026-11-22 23:00:00', 4, 'Tough but fair',
		'Incredible atmosphere and art direction. A couple of late bosses really tested my patience.', 14, 2),
	(26, '2026-11-23 18:20:00', 5, 'Tightest platformer ever',
		'Dying never feels unfair because restarts are instant, and the story hits surprisingly hard.', 15, 4),
	(27, '2026-11-24 21:10:00', 5, 'Go in blind',
		'A game you can only truly play once. Curiosity is your only progression system and it works brilliantly.', 16, 2),
	(28, '2026-11-24 22:45:00', 4, 'Unforgettable loop',
		'Flying the ship took a bit to click, but putting the whole mystery together gave me chills.', 16, 4),
	(29, '2026-11-25 20:30:00', 5, 'Unmatched freedom',
		'Every encounter has five different solutions and playing co-op with friends creates pure chaos.', 17, 5),
	(30, '2026-11-26 19:00:00', 5, 'A benchmark for RPGs',
		'The reactivity of the companions and quests sets a new bar for the genre.', 17, 1),
	(31, '2026-11-27 21:40:00', 4, 'Relentless pacing',
		'Modernizes the classic without losing its tension. Parrying with the knife feels great.', 18, 5),
	(32, '2026-11-28 20:15:00', 2, 'Not for me',
		'Great production values, but inventory juggling and constant ambushes stressed me out too much.', 18, 3);

-- Playlists (públicas y privadas)

INSERT INTO playlist (id, name, description, is_private, author_id) VALUES
	(1, 'Staff picks', 'Games recommended by the WellPlayed team.', 0, 1),
	(2, 'Narrative favorites', 'Games I keep recommending for their story.', 0, 2),
	(3, 'Backlog', 'What I want to play next.', 1, 2),
	(4, 'Comfort games', 'For rainy days.', 0, 3),
	(5, 'Wishlist', 'Games I am waiting to buy.', 1, 3),
	(6, 'Indie gems', 'Small teams, huge impact.', 0, 4),
	(7, 'Hard mode', 'Games that test your reflexes and patience.', 1, 4),
	(8, 'Must play classics', 'Essential co-op, horror and RPG picks.', 0, 5);

INSERT INTO game_playlist (playlist_id, game_id) VALUES
	(1, 2), (1, 4), (1, 5), (1, 7), (1, 17),
	(2, 3), (2, 6), (2, 7), (2, 2), (2, 16),
	(3, 8), (3, 9), (3, 19),
	(4, 3), (4, 8), (4, 15),
	(5, 1), (5, 5), (5, 17),
	(6, 14), (6, 15), (6, 16), (6, 3), (6, 8),
	(7, 19), (7, 14), (7, 15),
	(8, 12), (8, 13), (8, 11), (8, 18), (8, 17);

COMMIT;
