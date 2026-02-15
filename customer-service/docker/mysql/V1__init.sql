CREATE DATABASE IF NOT EXISTS customer_service;
USE customer_service;
CREATE TABLE IF NOT EXISTS `customer` (`id` VARCHAR(36) ,`name` VARCHAR(255),`address` VARCHAR(255) ,`email` VARCHAR(255) ,`telephone` VARCHAR(255),PRIMARY KEY (id));