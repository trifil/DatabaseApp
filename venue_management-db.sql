CREATE DATABASE IF NOT EXISTS venue_management;
USE venue_management;

CREATE TABLE IF NOT EXISTS Members (
    member_ID         INT(11)       NOT NULL,
    first_name        VARCHAR(20)   NOT NULL,
    last_name         VARCHAR(20)   NOT NULL,
    contact_num       VARCHAR(15)   NOT NULL,
    date_joined       DATE          NOT NULL,
    expiration_date   DATE          NOT NULL,
    membership_status ENUM('Active', 'Inactive') NOT NULL,
    PRIMARY KEY (member_ID)
);

CREATE TABLE IF NOT EXISTS Employees (
    employee_ID INT(11) NOT NULL,
    first_name VARCHAR(20) NOT NULL,
    last_name VARCHAR(20) NOT NULL,
    department VARCHAR(20) NOT NULL,
    contact_num VARCHAR(15) NOT NULL,
    date_hired DATE NOT NULL,
    employment_status ENUM('Active', 'Inactive') NOT NULL,
    PRIMARY KEY (employee_ID)
);

CREATE TABLE IF NOT EXISTS Venues (
    venue_ID INT(11) NOT NULL,
    venue_name VARCHAR(30) NOT NULL,
    sport_type VARCHAR(20) NOT NULL,
    hourly_rate DECIMAL(8,2) NOT NULL,
    capacity INT(4) NOT NULL,
    availability_status ENUM('Available', 'Not Available') NOT NULL,
    PRIMARY KEY (venue_ID)
);

CREATE TABLE IF NOT EXISTS Bookings (
    booking_ID INT(11) NOT NULL,
    member_ID INT(11) NOT NULL,
    venue_ID INT(11) NOT NULL,
    employee_ID INT(11) NOT NULL,
    booking_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    PRIMARY KEY (booking_ID),
    FOREIGN KEY (member_ID)   REFERENCES Members (member_ID),
    FOREIGN KEY (venue_ID)    REFERENCES Venues (venue_ID),
    FOREIGN KEY (employee_ID) REFERENCES Employees (employee_ID)
);

CREATE TABLE IF NOT EXISTS Rental (
    rental_ID INT(11) NOT NULL,
    member_ID INT(11) NOT NULL,
    equipment_ID INT(11) NOT NULL,
    equipment_type VARCHAR(20) NOT NULL,
    rental_fee DECIMAL(8,2) NOT NULL,
    quantity_rented INT(5) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    return_status ENUM('Returned', 'Pending', 'Lost') NOT NULL,
    PRIMARY KEY (rental_ID),
    FOREIGN KEY (member_ID) REFERENCES Members (member_ID)
);