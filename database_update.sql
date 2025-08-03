-- 数据库表结构更新脚本
-- 为user表添加avatar_url字段

-- 如果avatar_url字段不存在，则添加
ALTER TABLE user ADD COLUMN IF NOT EXISTS avatar_url VARCHAR(500) COMMENT '用户头像URL';

-- 查看表结构
DESCRIBE user;

-- 示例数据插入（可选）
-- INSERT INTO user (email, username, password, avatar_url) 
-- VALUES ('test@example.com', 'testuser', '123456', 'http://localhost:8080/upload/avatar.jpg'); 