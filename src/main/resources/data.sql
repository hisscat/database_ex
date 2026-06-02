INSERT IGNORE INTO users (id, username, password, name, role) VALUES
(1, 'admin', 'admin123', '系统管理员', 'admin'),
(2, 't001',  '123456',   '张教授',   'teacher'),
(3, 't002',  '123456',   '李教授',   'teacher'),
(4, 's001',  '123456',   '王同学',   'student'),
(5, 's002',  '123456',   '赵同学',   'student');

INSERT IGNORE INTO labs (id, name, capacity) VALUES
(1, '实验楼A101', 40),
(2, '实验楼A102', 30),
(3, '实验楼B201', 25);

INSERT IGNORE INTO courses (id, name, hours, teacher_id, lab_id, time, capacity) VALUES
(1, '数据库实验',   36, 2, 1, '周一 8:00-10:00',  30),
(2, '操作系统实验', 36, 3, 2, '周二 8:00-10:00',  25),
(3, '计算机网络实验', 18, 2, 3, '周三 14:00-16:00', 20);

INSERT IGNORE INTO enrollments (id, student_id, course_id, attendance, grade) VALUES
(1, 4, 1, '正常', 85),
(2, 5, 1, '正常', NULL);

ALTER TABLE users AUTO_INCREMENT = 100;
ALTER TABLE labs AUTO_INCREMENT = 10;
ALTER TABLE courses AUTO_INCREMENT = 10;
ALTER TABLE enrollments AUTO_INCREMENT = 10;
