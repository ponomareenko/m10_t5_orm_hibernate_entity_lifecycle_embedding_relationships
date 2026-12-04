CREATE TABLE sh_m10_t6.persons (
                                   name VARCHAR(15),
                                   surname VARCHAR(30),
                                   age INTEGER CHECK (age BETWEEN 0 AND 100),
                                   phone_number VARCHAR(11) NOT NULL UNIQUE,
                                   city_of_living VARCHAR(90),
                                   PRIMARY KEY (name, surname, age)
);