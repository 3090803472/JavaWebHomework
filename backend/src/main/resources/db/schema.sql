-- 创建数据库
CREATE DATABASE IF NOT EXISTS electronic_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE electronic_db;

-- 用户表
CREATE TABLE IF NOT EXISTS user (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'USER',
  phone VARCHAR(20),
  email VARCHAR(50),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 供应商表
CREATE TABLE IF NOT EXISTS supplier (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  address VARCHAR(255),
  phone VARCHAR(20),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 元器件类型表
CREATE TABLE IF NOT EXISTS component_type (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  model VARCHAR(100) NOT NULL UNIQUE,
  supplier_id BIGINT,
  unit_price DECIMAL(10,2),
  image VARCHAR(255),
  parameters TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  FOREIGN KEY (supplier_id) REFERENCES supplier(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 入库记录表
CREATE TABLE IF NOT EXISTS stock_in_record (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  component_type_id BIGINT NOT NULL,
  quantity INT NOT NULL,
  purchase_date DATE NOT NULL,
  purchaser VARCHAR(50) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (component_type_id) REFERENCES component_type(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 取用记录表
CREATE TABLE IF NOT EXISTS stock_out_record (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  component_type_id BIGINT NOT NULL,
  quantity INT NOT NULL,
  take_date DATE NOT NULL,
  taker VARCHAR(50) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (component_type_id) REFERENCES component_type(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 插入初始管理员用户
INSERT INTO user (username, password, role, phone, email) VALUES
('admin', 'admin123', 'ADMIN', '13800138000', 'admin@example.com'),
('user1', 'user123', 'USER', '13900139000', 'user1@example.com');

-- 插入示例供应商
INSERT INTO supplier (name, address, phone) VALUES
('深圳电子元件有限公司', '深圳市南山区科技园', '0755-12345678'),
('北京电子器件厂', '北京市海淀区中关村', '010-87654321');

-- 插入示例元器件类型
INSERT INTO component_type (name, model, supplier_id, unit_price, parameters) VALUES
('电阻', 'RES-10K-1/4W', 1, 0.05, '{"阻值":"10KΩ","功率":"1/4W","精度":"5%"}'),
('电容', 'CAP-100UF-25V', 1, 0.15, '{"容量":"100μF","电压":"25V","类型":"电解电容"}'),
('传感器', 'SENSOR-DHT22', 2, 12.50, '{"类型":"温湿度传感器","精度":"±2%RH"}');

