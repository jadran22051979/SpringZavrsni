CREATE TABLE Polaznik
(
    id      BIGINT IDENTITY PRIMARY KEY,
    ime     NVARCHAR(100),
    prezime NVARCHAR(100)
);

CREATE TABLE ProgramObrazovanja
(
    id    BIGINT IDENTITY PRIMARY KEY,
    naziv NVARCHAR(100),
    csvet BIGINT
);

CREATE TABLE Upis
(
    id          BIGINT IDENTITY PRIMARY KEY,
    polaznik_id BIGINT,
    program_id  BIGINT,
    FOREIGN KEY (polaznik_id) REFERENCES Polaznik (id),
    FOREIGN KEY (program_id) REFERENCES ProgramObrazovanja (id)
);