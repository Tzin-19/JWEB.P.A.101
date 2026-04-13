-- Tạo database
CREATE DATABASE IF NOT EXISTS cms_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cms_db;

-- Bảng member (người dùng)
CREATE TABLE IF NOT EXISTS member (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    fullname    VARCHAR(100),
    email       VARCHAR(100),
    phone       VARCHAR(20),
    create_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Bảng content (bài viết)
CREATE TABLE IF NOT EXISTS content (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    author_id   INT          NOT NULL,
    title       VARCHAR(200) NOT NULL,
    brief       TEXT         NOT NULL,
    content     TEXT         NOT NULL,
    sort        INT          DEFAULT 0,
    create_date DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (author_id) REFERENCES member(id) ON DELETE CASCADE
);

-- Dữ liệu mẫu (password: "123456" đã hash bằng BCrypt)
INSERT INTO member (username, password, fullname, email, phone) VALUES
('admin', 'huy', 'Quản trị viên', 'admin@cms.com', '0901234567');
