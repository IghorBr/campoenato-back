create table CAMPEONATO (
    ID              bigserial not null,
    DESCRICAO       varchar(255) not null,
    DATA_INICIO     timestamp not null,
    OBSERVACOES     varchar(500),
    primary key (ID)
);