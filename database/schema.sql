-- TechnoBru Help Desk
-- Versão 1.2.0
-- Estrutura inicial do banco de dados

CREATE DATABASE IF NOT EXISTS technobru_helpdesk
CHARACTER SET utf8mb4
COLLATE utf8mb4_0900_ai_ci;

USE technobru_helpdesk;

CREATE TABLE IF NOT EXISTS chamados (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,
    solicitante VARCHAR(100) NOT NULL,
    prioridade ENUM('ALTA', 'MEDIA', 'BAIXA') NOT NULL,
    status ENUM(
        'ABERTO',
        'EM_ATENDIMENTO',
        'RESOLVIDO',
        'ENCERRADO'
    ) NOT NULL DEFAULT 'ABERTO'
);