CREATE TABLE Paciente (
    pacienteID      INT AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(100) NOT NULL,
    cpf             VARCHAR(14) UNIQUE NOT NULL,
    telefone        VARCHAR(20),
    email           VARCHAR(100),
    planoDeSaude    VARCHAR(100),
    genero          VARCHAR(20),
    estadoCivil     VARCHAR(30),
    endereco        VARCHAR(200),
    nacionalidade   VARCHAR(50),
    dataNascimento  DATE
);


CREATE TABLE Clinica (
    clinicaID       INT AUTO_INCREMENT PRIMARY KEY,
    nome            VARCHAR(100) NOT NULL,
    token           VARCHAR(100) UNIQUE NOT NULL
);


CREATE TABLE Medico (
    medicoID        INT AUTO_INCREMENT PRIMARY KEY,
    clinicaID       INT,
    nome            VARCHAR(100) NOT NULL,
    crm             VARCHAR(20) UNIQUE NOT NULL,
    cpf             VARCHAR(14) UNIQUE NOT NULL,
    especialidade   VARCHAR(100),
    dataNascimento  DATE,
    email           VARCHAR(100),
    genero          VARCHAR(20),
    senha           VARCHAR(255) NOT NULL,
    FOREIGN KEY (clinicaID) REFERENCES Clinica(clinicaID)
);


CREATE TABLE Glicose (
    glicoseID       INT AUTO_INCREMENT PRIMARY KEY,
    pacienteID      INT NOT NULL,
    dataHora        DATETIME NOT NULL,
    valor           DECIMAL(5,1) NOT NULL,
    FOREIGN KEY (pacienteID) REFERENCES Paciente(pacienteID)
);


CREATE TABLE BatimentosCardiacos (
    batimentosID    INT AUTO_INCREMENT PRIMARY KEY,
    pacienteID      INT NOT NULL,
    dataHora        DATETIME NOT NULL,
    valor           INT NOT NULL,
    FOREIGN KEY (pacienteID) REFERENCES Paciente(pacienteID)
);


CREATE TABLE Pressao (
    pressaoID       INT AUTO_INCREMENT PRIMARY KEY,
    pacienteID      INT NOT NULL,
    dataHora        DATETIME NOT NULL,
    sistolica       INT NOT NULL,
    diastolica      INT NOT NULL,
    FOREIGN KEY (pacienteID) REFERENCES Paciente(pacienteID)
);


CREATE TABLE ContatoEmergencia (
    contatoID       INT AUTO_INCREMENT PRIMARY KEY,
    pacienteID      INT NOT NULL,
    nome            VARCHAR(100) NOT NULL,
    email           VARCHAR(100),
    telefone        VARCHAR(20),
    parentesco      VARCHAR(50),
    FOREIGN KEY (pacienteID) REFERENCES Paciente(pacienteID)
);
