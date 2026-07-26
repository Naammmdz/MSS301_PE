-- Reference schema (Spring JPA with ddl-auto=update will also create/update these
-- automatically on startup, but this script is kept for manual setup / grading reference)
-- Run against the same database as Restaurant Service: MSS301_2026_PE

CREATE TABLE Foods (
    food_id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    price INT NOT NULL,
    ingredients NVARCHAR(500) NOT NULL,
    restaurant_id INT NOT NULL,
    status NVARCHAR(10) NOT NULL,
    CONSTRAINT FK_Foods_Restaurants FOREIGN KEY (restaurant_id) REFERENCES Restaurants(restaurant_id)
);
