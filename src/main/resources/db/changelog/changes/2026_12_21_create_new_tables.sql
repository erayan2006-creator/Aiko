ALTER TABLE car_owners
    ADD COLUMN email VARCHAR(255),
    ADD COLUMN password VARCHAR;
create table if not exists permissions (
    id serial primary key,
    role varchar(255));
create table if not exists car_owners_permissions (
    car_owner_id int,
    permission_id int);