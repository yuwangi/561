CREATE DATABASE IF NOT EXISTS hr_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hr_db;

-- Users table is managed by JPA, but we can seed admin via application or here.
-- For this project, we'll let JPA create tables and use DataInitializer for demo data.
-- This script ensures the DB exists with correct encoding.
