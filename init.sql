SET NAMES utf8mb4;

USE rescate_fauna;

CREATE TABLE IF NOT EXISTS paciente (
    codigo VARCHAR(12) PRIMARY KEY,
    especie VARCHAR(80) NOT NULL,
    motivo_ingreso VARCHAR(160) NOT NULL
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS veterinario (
    codigo VARCHAR(12) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL
) DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS tratamiento (
    codigo VARCHAR(12) PRIMARY KEY,
    paciente_codigo VARCHAR(12) NOT NULL,
    veterinario_codigo VARCHAR(12) NOT NULL,
    descripcion VARCHAR(160) NOT NULL,
    estado VARCHAR(40) NOT NULL,
    FOREIGN KEY (paciente_codigo) REFERENCES paciente(codigo),
    FOREIGN KEY (veterinario_codigo) REFERENCES veterinario(codigo)
) DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO paciente VALUES
    ('FS-001', 'Tucán', 'Lesión en un ala'),
    ('FS-002', 'Perezoso', 'Hallazgo en zona urbana'),
    ('FS-003', 'Iguana', 'Rescate de un incendio');

INSERT IGNORE INTO veterinario VALUES
    ('V-001', 'Ana Torres', 'Aves'),
    ('V-002', 'Luis Vera', 'Fauna silvestre');

INSERT IGNORE INTO tratamiento VALUES
    ('T-001', 'FS-001', 'V-001', 'Rehabilitación del ala', 'En proceso'),
    ('T-002', 'FS-002', 'V-002', 'Evaluación general', 'Finalizado'),
    ('T-003', 'FS-003', 'V-002', 'Observación clínica', 'En proceso');
