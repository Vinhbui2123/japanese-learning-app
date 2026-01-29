-- Sample Data for Japanese Learning App
-- Run this after the database is created
-- Đã sửa để khớp với cấu trúc database thực tế (không có bảng levels)

USE japanese_learning;

-- Clear existing data (optional - comment out if you want to keep existing data)
-- Xóa theo thứ tự: bảng con trước, bảng cha sau
SET FOREIGN_KEY_CHECKS = 0;
DELETE FROM quiz_questions;
DELETE FROM quiz_attempts;
DELETE FROM learning_progress;
DELETE FROM vocabulary;
DELETE FROM users;
SET FOREIGN_KEY_CHECKS = 1;

-- Reset AUTO_INCREMENT
ALTER TABLE quiz_questions AUTO_INCREMENT = 1;
ALTER TABLE quiz_attempts AUTO_INCREMENT = 1;
ALTER TABLE learning_progress AUTO_INCREMENT = 1;
ALTER TABLE vocabulary AUTO_INCREMENT = 1;
ALTER TABLE users AUTO_INCREMENT = 1;

-- Insert Sample Users
-- Password for all users: password123 (BCrypt hashed with cost 10)
-- Hash generated and verified for "password123"
INSERT INTO users (username, email, password, role, current_streak, last_study_date, created_at) VALUES
('admin', 'admin@japanese-app.com', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', 'ADMIN', 0, NULL, NOW()),
('testuser', 'test@example.com', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', 'USER', 5, CURDATE(), NOW()),
('student1', 'student1@example.com', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', 'USER', 3, CURDATE(), NOW());

-- Insert N5 Vocabulary (Beginner) - level_id là varchar, dùng 'N5', 'N4', etc.
INSERT INTO vocabulary (kanji, furigana, meaning, example_sentence, audio_url, level_id, topic, created_at) VALUES
('こんにちは', 'こんにちは', 'Hello, Good afternoon', 'こんにちは、元気ですか？', '/audio/n5/konnichiwa.mp3', 'N5', 'Greetings', NOW()),
('ありがとう', 'ありがとう', 'Thank you', 'ありがとうございます。', '/audio/n5/arigatou.mp3', 'N5', 'Greetings', NOW()),
('さようなら', 'さようなら', 'Goodbye', 'さようなら、また明日。', '/audio/n5/sayounara.mp3', 'N5', 'Greetings', NOW()),
('はい', 'はい', 'Yes', 'はい、分かりました。', '/audio/n5/hai.mp3', 'N5', 'Basic', NOW()),
('いいえ', 'いいえ', 'No', 'いいえ、違います。', '/audio/n5/iie.mp3', 'N5', 'Basic', NOW()),
('水', 'みず', 'Water', '水をください。', '/audio/n5/mizu.mp3', 'N5', 'Food', NOW()),
('本', 'ほん', 'Book', 'これは日本語の本です。', '/audio/n5/hon.mp3', 'N5', 'Objects', NOW()),
('学校', 'がっこう', 'School', '学校に行きます。', '/audio/n5/gakkou.mp3', 'N5', 'Places', NOW()),
('先生', 'せんせい', 'Teacher', '田中先生は親切です。', '/audio/n5/sensei.mp3', 'N5', 'People', NOW()),
('学生', 'がくせい', 'Student', '私は学生です。', '/audio/n5/gakusei.mp3', 'N5', 'People', NOW()),
('友達', 'ともだち', 'Friend', '友達と遊びます。', '/audio/n5/tomodachi.mp3', 'N5', 'People', NOW()),
('食べる', 'たべる', 'To eat', '朝ご飯を食べます。', '/audio/n5/taberu.mp3', 'N5', 'Verbs', NOW()),
('飲む', 'のむ', 'To drink', 'コーヒーを飲みます。', '/audio/n5/nomu.mp3', 'N5', 'Verbs', NOW()),
('行く', 'いく', 'To go', '明日、東京に行きます。', '/audio/n5/iku.mp3', 'N5', 'Verbs', NOW()),
('見る', 'みる', 'To see, to watch', 'テレビを見ます。', '/audio/n5/miru.mp3', 'N5', 'Verbs', NOW()),
('聞く', 'きく', 'To listen, to hear', '音楽を聞きます。', '/audio/n5/kiku.mp3', 'N5', 'Verbs', NOW()),
('話す', 'はなす', 'To speak, to talk', '日本語を話します。', '/audio/n5/hanasu.mp3', 'N5', 'Verbs', NOW()),
('読む', 'よむ', 'To read', '新聞を読みます。', '/audio/n5/yomu.mp3', 'N5', 'Verbs', NOW()),
('書く', 'かく', 'To write', '手紙を書きます。', '/audio/n5/kaku.mp3', 'N5', 'Verbs', NOW()),
('赤い', 'あかい', 'Red', '赤いリンゴ。', '/audio/n5/akai.mp3', 'N5', 'Colors', NOW()),
('青い', 'あおい', 'Blue', '青い空。', '/audio/n5/aoi.mp3', 'N5', 'Colors', NOW()),
('白い', 'しろい', 'White', '白い雪。', '/audio/n5/shiroi.mp3', 'N5', 'Colors', NOW()),
('黒い', 'くろい', 'Black', '黒い猫。', '/audio/n5/kuroi.mp3', 'N5', 'Colors', NOW()),
('大きい', 'おおきい', 'Big, Large', '大きい犬。', '/audio/n5/ookii.mp3', 'N5', 'Adjectives', NOW()),
('小さい', 'ちいさい', 'Small', '小さい箱。', '/audio/n5/chiisai.mp3', 'N5', 'Adjectives', NOW());

-- Insert N4 Vocabulary (Elementary)
INSERT INTO vocabulary (kanji, furigana, meaning, example_sentence, audio_url, level_id, topic, created_at) VALUES
('天気', 'てんき', 'Weather', '今日は天気がいいです。', '/audio/n4/tenki.mp3', 'N4', 'Nature', NOW()),
('季節', 'きせつ', 'Season', '春は好きな季節です。', '/audio/n4/kisetsu.mp3', 'N4', 'Nature', NOW()),
('仕事', 'しごと', 'Work, Job', '仕事が忙しいです。', '/audio/n4/shigoto.mp3', 'N4', 'Daily Life', NOW()),
('会社', 'かいしゃ', 'Company', '会社で働いています。', '/audio/n4/kaisha.mp3', 'N4', 'Work', NOW()),
('趣味', 'しゅみ', 'Hobby', '趣味は読書です。', '/audio/n4/shumi.mp3', 'N4', 'Hobbies', NOW()),
('運動', 'うんどう', 'Exercise', '毎日運動します。', '/audio/n4/undou.mp3', 'N4', 'Sports', NOW()),
('料理', 'りょうり', 'Cooking, Cuisine', '母の料理は美味しいです。', '/audio/n4/ryouri.mp3', 'N4', 'Food', NOW()),
('旅行', 'りょこう', 'Travel', '夏休みに旅行します。', '/audio/n4/ryokou.mp3', 'N4', 'Travel', NOW()),
('予定', 'よてい', 'Schedule, Plan', '明日の予定は？', '/audio/n4/yotei.mp3', 'N4', 'Time', NOW()),
('約束', 'やくそく', 'Promise, Appointment', '友達と約束があります。', '/audio/n4/yakusoku.mp3', 'N4', 'Social', NOW()),
('経験', 'けいけん', 'Experience', '留学の経験があります。', '/audio/n4/keiken.mp3', 'N4', 'Life', NOW()),
('習慣', 'しゅうかん', 'Habit, Custom', '朝ごはんを食べる習慣。', '/audio/n4/shuukan.mp3', 'N4', 'Life', NOW()),
('意見', 'いけん', 'Opinion', 'あなたの意見を聞きたい。', '/audio/n4/iken.mp3', 'N4', 'Communication', NOW()),
('説明', 'せつめい', 'Explanation', '説明してください。', '/audio/n4/setsumei.mp3', 'N4', 'Communication', NOW()),
('質問', 'しつもん', 'Question', '質問があります。', '/audio/n4/shitsumon.mp3', 'N4', 'Communication', NOW());

-- Insert N3 Vocabulary (Intermediate)
INSERT INTO vocabulary (kanji, furigana, meaning, example_sentence, audio_url, level_id, topic, created_at) VALUES
('環境', 'かんきょう', 'Environment', '環境問題について考える。', '/audio/n3/kankyou.mp3', 'N3', 'Society', NOW()),
('文化', 'ぶんか', 'Culture', '日本の文化を学ぶ。', '/audio/n3/bunka.mp3', 'N3', 'Culture', NOW()),
('目標', 'もくひょう', 'Goal, Target', '今年の目標を決める。', '/audio/n3/mokuhyou.mp3', 'N3', 'Life', NOW()),
('努力', 'どりょく', 'Effort', '努力すれば成功する。', '/audio/n3/doryoku.mp3', 'N3', 'Abstract', NOW()),
('成功', 'せいこう', 'Success', 'プロジェクトが成功した。', '/audio/n3/seikou.mp3', 'N3', 'Abstract', NOW()),
('失敗', 'しっぱい', 'Failure', '失敗から学ぶ。', '/audio/n3/shippai.mp3', 'N3', 'Abstract', NOW()),
('影響', 'えいきょう', 'Influence, Effect', '環境に影響を与える。', '/audio/n3/eikyou.mp3', 'N3', 'Abstract', NOW()),
('原因', 'げんいん', 'Cause, Reason', '問題の原因を探す。', '/audio/n3/genin.mp3', 'N3', 'Abstract', NOW()),
('結果', 'けっか', 'Result', 'テストの結果が出た。', '/audio/n3/kekka.mp3', 'N3', 'Abstract', NOW()),
('態度', 'たいど', 'Attitude', '前向きな態度が大切。', '/audio/n3/taido.mp3', 'N3', 'Personality', NOW());

-- Insert N2 Vocabulary (Pre-Advanced)
INSERT INTO vocabulary (kanji, furigana, meaning, example_sentence, audio_url, level_id, topic, created_at) VALUES
('傾向', 'けいこう', 'Tendency, Trend', '最近の傾向として。', '/audio/n2/keikou.mp3', 'N2', 'Abstract', NOW()),
('背景', 'はいけい', 'Background', '歴史的背景を理解する。', '/audio/n2/haikei.mp3', 'N2', 'Abstract', NOW()),
('観点', 'かんてん', 'Viewpoint', '別の観点から見る。', '/audio/n2/kanten.mp3', 'N2', 'Abstract', NOW()),
('課題', 'かだい', 'Task, Issue', '解決すべき課題。', '/audio/n2/kadai.mp3', 'N2', 'Work', NOW()),
('対策', 'たいさく', 'Countermeasure', '問題への対策を考える。', '/audio/n2/taisaku.mp3', 'N2', 'Abstract', NOW()),
('方針', 'ほうしん', 'Policy, Principle', '会社の方針に従う。', '/audio/n2/houshin.mp3', 'N2', 'Business', NOW()),
('基準', 'きじゅん', 'Standard, Criterion', '評価の基準を決める。', '/audio/n2/kijun.mp3', 'N2', 'Abstract', NOW()),
('傾斜', 'けいしゃ', 'Slope, Inclination', '急な傾斜の道。', '/audio/n2/keisha.mp3', 'N2', 'Nature', NOW());

-- Insert N1 Vocabulary (Advanced)
INSERT INTO vocabulary (kanji, furigana, meaning, example_sentence, audio_url, level_id, topic, created_at) VALUES
('抽象的', 'ちゅうしょうてき', 'Abstract', '抽象的な概念。', '/audio/n1/chuushouteki.mp3', 'N1', 'Abstract', NOW()),
('具体的', 'ぐたいてき', 'Concrete, Specific', '具体的な例を挙げる。', '/audio/n1/gutaiteki.mp3', 'N1', 'Abstract', NOW()),
('本質', 'ほんしつ', 'Essence, Nature', '問題の本質を見抜く。', '/audio/n1/honshitsu.mp3', 'N1', 'Philosophy', NOW()),
('論理', 'ろんり', 'Logic', '論理的に考える。', '/audio/n1/ronri.mp3', 'N1', 'Philosophy', NOW()),
('概念', 'がいねん', 'Concept', '新しい概念を提案する。', '/audio/n1/gainen.mp3', 'N1', 'Abstract', NOW());

-- Insert Learning Progress for testuser (user_id = 2)
-- Lưu ý: cột là vocab_id, không phải vocabulary_id
-- Some mastered words
INSERT INTO learning_progress (user_id, vocab_id, status, repetitions, interval_days, ease_factor, next_review_date, last_reviewed_at, created_at) VALUES
(2, 1, 'MASTERED', 8, 90, 2.80, DATE_ADD(NOW(), INTERVAL 90 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 30 DAY)),
(2, 2, 'MASTERED', 7, 60, 2.60, DATE_ADD(NOW(), INTERVAL 60 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 25 DAY)),
(2, 3, 'MASTERED', 9, 120, 2.99, DATE_ADD(NOW(), INTERVAL 120 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 20 DAY)),
(2, 6, 'MASTERED', 6, 45, 2.50, DATE_ADD(NOW(), INTERVAL 45 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 15 DAY)),
(2, 7, 'MASTERED', 7, 60, 2.70, DATE_ADD(NOW(), INTERVAL 60 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 10 DAY)),

-- Some learning words
(2, 4, 'LEARNING', 3, 7, 2.20, DATE_ADD(NOW(), INTERVAL 7 DAY), DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 8 DAY)),
(2, 5, 'LEARNING', 4, 14, 2.40, DATE_ADD(NOW(), INTERVAL 14 DAY), DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 12 DAY)),
(2, 8, 'LEARNING', 2, 3, 2.00, DATE_ADD(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 5 DAY)),

-- Some new/due words
(2, 9, 'NEW', 0, 0, 2.50, NOW(), NULL, DATE_SUB(NOW(), INTERVAL 1 DAY)),
(2, 10, 'LEARNING', 1, 1, 2.50, DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 3 DAY)),
(2, 11, 'LEARNING', 2, 3, 2.20, NOW(), DATE_SUB(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 6 DAY)),
(2, 12, 'NEW', 0, 0, 2.50, NOW(), NULL, NOW());

-- Insert some progress for student1 (user_id = 3)
INSERT INTO learning_progress (user_id, vocab_id, status, repetitions, interval_days, ease_factor, next_review_date, last_reviewed_at, created_at) VALUES
(3, 1, 'LEARNING', 2, 3, 2.10, DATE_ADD(NOW(), INTERVAL 3 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 5 DAY)),
(3, 2, 'LEARNING', 3, 7, 2.30, DATE_ADD(NOW(), INTERVAL 7 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 3 DAY)),
(3, 6, 'MASTERED', 5, 30, 2.50, DATE_ADD(NOW(), INTERVAL 30 DAY), NOW(), DATE_SUB(NOW(), INTERVAL 10 DAY)),
(3, 26, 'NEW', 0, 0, 2.50, NOW(), NULL, NOW()),
(3, 27, 'NEW', 0, 0, 2.50, NOW(), NULL, NOW());

-- Verification queries
SELECT 'Users' as TableName, COUNT(*) as Count FROM users
UNION ALL
SELECT 'Vocabulary', COUNT(*) FROM vocabulary
UNION ALL
SELECT 'Learning Progress', COUNT(*) FROM learning_progress;

SELECT level_id, COUNT(*) as VocabCount
FROM vocabulary
GROUP BY level_id
ORDER BY level_id;

SELECT 
    u.username,
    COUNT(CASE WHEN lp.status = 'MASTERED' THEN 1 END) as mastered,
    COUNT(CASE WHEN lp.status = 'LEARNING' THEN 1 END) as learning,
    COUNT(CASE WHEN lp.status = 'NEW' THEN 1 END) as new_words,
    u.current_streak as streak
FROM users u
LEFT JOIN learning_progress lp ON u.id = lp.user_id
WHERE u.role = 'USER'
GROUP BY u.id, u.username, u.current_streak;
