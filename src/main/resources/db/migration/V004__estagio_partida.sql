ALTER TABLE partida ALTER COLUMN estagio TYPE varchar(255) USING estagio::varchar(255);
DROP TYPE estagio_enum;
