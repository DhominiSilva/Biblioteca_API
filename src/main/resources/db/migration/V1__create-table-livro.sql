create table livro(
    id bigint not null auto_increment,
    titulo varchar(60) not null,
    autor varchar(100) not null,
    isbn varchar(17) not null unique,
    ano_publicacao smallint(4) not null,
    editora varchar(30) not null,
    categoria varchar(40) not null,
    disponivel tinyint(1) not null,
    data_cadastro date not null,

    primary key(id)
);