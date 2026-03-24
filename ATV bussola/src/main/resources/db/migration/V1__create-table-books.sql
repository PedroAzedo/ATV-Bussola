create table book(
    id bigint not null auto_increment,
    nome varchar(100) not null,
    autor varchar(100) not null,
    preco double not null,
    isbn varchar(20) not null,
    primary key (id)
);