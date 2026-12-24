-- Skema database PetCare.
-- Jalankan sekali: mysql -u root < sql/petcare.sql

CREATE DATABASE IF NOT EXISTS petcare_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE petcare_db;

CREATE TABLE IF NOT EXISTS tb_user (
    username     VARCHAR(50)  NOT NULL PRIMARY KEY,
    password     VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL
) ENGINE = InnoDB;

INSERT IGNORE INTO tb_user (username, password, nama_lengkap)
VALUES ('admin', 'admin123', 'Administrator');

CREATE TABLE IF NOT EXISTS pet_owner (
    id_owner     VARCHAR(12)  NOT NULL PRIMARY KEY,
    nama         VARCHAR(100) NOT NULL,
    no_tlp       VARCHAR(20),
    alamat       VARCHAR(255),
    nama_hewan   VARCHAR(100),
    jenis_hewan  VARCHAR(50),
    durasi_titip INT NOT NULL DEFAULT 0,
    dicatat_oleh VARCHAR(50) NOT NULL,
    CONSTRAINT fk_owner_user FOREIGN KEY (dicatat_oleh) REFERENCES tb_user (username)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS veterinarian (
    no_sip           VARCHAR(20)  NOT NULL PRIMARY KEY,
    nama             VARCHAR(100) NOT NULL,
    no_tlp           VARCHAR(20),
    alamat           VARCHAR(255),
    spesialisasi     VARCHAR(100),
    jadwal_klinik    VARCHAR(50),
    tarif_konsultasi DECIMAL(12, 2) NOT NULL DEFAULT 0,
    dicatat_oleh     VARCHAR(50) NOT NULL,
    CONSTRAINT fk_vet_user FOREIGN KEY (dicatat_oleh) REFERENCES tb_user (username)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS volunteer (
    id_volunteer   VARCHAR(12)  NOT NULL PRIMARY KEY,
    nama           VARCHAR(100) NOT NULL,
    no_tlp         VARCHAR(20),
    alamat         VARCHAR(255),
    area_tugas     VARCHAR(50),
    shift_hari     VARCHAR(50),
    jam_kontribusi INT NOT NULL DEFAULT 0,
    dicatat_oleh   VARCHAR(50) NOT NULL,
    CONSTRAINT fk_vol_user FOREIGN KEY (dicatat_oleh) REFERENCES tb_user (username)
) ENGINE = InnoDB;
