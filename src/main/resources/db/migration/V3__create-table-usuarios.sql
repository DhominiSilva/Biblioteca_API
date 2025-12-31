create table usuario(
    id bigint not null auto_increment,
    login varchar(50) not null unique,
    password varchar(100) not null,
    role varchar(5) not null,

    primary key(id)
);