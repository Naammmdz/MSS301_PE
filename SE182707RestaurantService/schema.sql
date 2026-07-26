-- Reference schema (Spring JPA with ddl-auto=update will also create/update these
-- automatically on startup, but this script is kept for manual setup / grading reference)

CREATE DATABASE MSS301_2026_PE;
GO
USE MSS301_2026_PE;
GO

CREATE TABLE Category (
    category_id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Restaurants (
    restaurant_id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(50) NOT NULL,
    address NVARCHAR(100),
    open_date DATE,
    category_id INT NOT NULL,
    price_from INT,
    price_to INT,
    phone NVARCHAR(11),
    owner_name NVARCHAR(100),
    status NVARCHAR(10),
    CONSTRAINT FK_Restaurants_Category FOREIGN KEY (category_id) REFERENCES Category(category_id)
);
