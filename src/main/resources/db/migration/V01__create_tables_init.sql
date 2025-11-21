DO $$
BEGIN
   IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'tipo_armazenamento') THEN
       CREATE TYPE tipo_armazenamento AS ENUM ('LOCAL', 'SFTP', 'CLOUD');
   END IF;
END$$;

DO $$
BEGIN
   IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'tipo_bd') THEN
       CREATE TYPE tipo_bd AS ENUM ('postgres', 'mysql', 'oracle', 'sqlserver');
   END IF;
END$$;


CREATE TABLE IF NOT EXISTS credenciais_armazenamento (
    id serial PRIMARY KEY,
    host varchar(100) NOT NULL,
    porta int NOT NULL,
    usuario varchar(80) NOT NULL,
    senha varchar(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS servidor (
    id serial PRIMARY KEY,
    nome varchar(80),
    host varchar(100) NOT NULL,
    porta smallint NOT NULL,
    usuario varchar(80) NOT NULL,
    senha varchar(255) NOT NULL,
    tipo_bd tipo_bd NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

DO $$
BEGIN
   IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'tipo_backup') THEN
       CREATE TYPE tipo_backup AS ENUM ('sql', 'dump', 'full');
   END IF;
END$$;

CREATE TABLE IF NOT EXISTS banco (
    id serial PRIMARY KEY,
    servidor_id int NOT NULL,
    nome varchar(80) NOT NULL,
    tipo_backup tipo_backup NOT NULL,
    horario_backup time NOT NULL,
    dias_backup varchar(16) NOT NULL,
    configuracao_id integer not null,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_servidor
        FOREIGN KEY(servidor_id)
        REFERENCES servidor(id)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS configuracao_armazenamento (
    id serial PRIMARY KEY,
    credencial_id int,
    banco_id int,
    tipo tipo_armazenamento NOT NULL,
    caminho_local varchar(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_credencial
        FOREIGN KEY(credencial_id)
        REFERENCES credenciais_armazenamento(id)
        ON DELETE SET NULL,
    CONSTRAINT fk_banco
        FOREIGN KEY(banco_id)
        REFERENCES banco(id)
        ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS usuario (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

