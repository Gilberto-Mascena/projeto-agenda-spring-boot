CREATE
EXTENSION IF NOT EXISTS "pgcrypto";
CREATE TABLE tb_usuario
(

    uuid             UUID         NOT NULL DEFAULT gen_random_uuid(),
    nome             VARCHAR(150) NOT NULL,
    email            VARCHAR(150) NOT NULL,
    telefone         VARCHAR(20)  NOT NULL,
    senha            VARCHAR(255) NOT NULL,
    genero           VARCHAR(20)  NOT NULL,
    data_criacao     TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (uuid),
    CONSTRAINT uk_usuario_email UNIQUE (email)
);

CREATE TABLE tb_contato
(

    uuid             UUID         NOT NULL DEFAULT gen_random_uuid(),
    nome             VARCHAR(150) NOT NULL,
    email            VARCHAR(150) NOT NULL,
    telefone         VARCHAR(20)  NOT NULL,
    genero           VARCHAR(20)  NOT NULL,
    data_criacao     TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    usuario_uuid     UUID         NOT NULL,
    PRIMARY KEY (uuid),
    CONSTRAINT fk_contato_usuario FOREIGN KEY (usuario_uuid) REFERENCES tb_usuario (uuid),
    CONSTRAINT uk_contato_usuario_email UNIQUE (usuario_uuid, email)
);