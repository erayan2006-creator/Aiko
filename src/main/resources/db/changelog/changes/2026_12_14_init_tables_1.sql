create table if not exists cities (
    id serial primary key,
    name varchar(255),
    code varchar(255));
create table if not exists cars(
    id serial primary key,
    model varchar(255),
    year int,
    engine numeric,
    akpp varchar(255),
    car_owner_id int,
    city_id int,
    color varchar(255)
);
create table if not exists cars_cities(
    car_id int,
    cities_id int
);
create table if not exists car_owners(
    id serial primary key,
    name varchar(255)
);