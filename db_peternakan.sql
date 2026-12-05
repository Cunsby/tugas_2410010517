-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 09, 2026 at 06:04 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_peternakan`
--

-- --------------------------------------------------------

--
-- Table structure for table `data_ternak`
--

CREATE TABLE `data_ternak` (
  `id_ternak` int(11) NOT NULL,
  `id_kandang` int(11) NOT NULL,
  `jenis_ternak` varchar(50) NOT NULL,
  `jenis_kelamin` enum('Jantan','Betina') NOT NULL,
  `tanggal_masuk` date NOT NULL,
  `status_kesehatan` varchar(50) DEFAULT 'Sehat'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `data_ternak`
--

INSERT INTO `data_ternak` (`id_ternak`, `id_kandang`, `jenis_ternak`, `jenis_kelamin`, `tanggal_masuk`, `status_kesehatan`) VALUES
(1, 1, 'Sapi Limosin', 'Jantan', '2025-01-15', 'Sehat'),
(2, 1, 'Sapi Simental', 'Betina', '2025-02-01', 'Perlu Perawatan'),
(3, 2, 'Kambing Etawa', 'Jantan', '2025-02-10', 'Sehat');

-- --------------------------------------------------------

--
-- Table structure for table `kandang`
--

CREATE TABLE `kandang` (
  `id_kandang` int(11) NOT NULL,
  `nama_kandang` varchar(50) NOT NULL,
  `kapasitas` int(11) NOT NULL,
  `lokasi` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kandang`
--

INSERT INTO `kandang` (`id_kandang`, `nama_kandang`, `kapasitas`, `lokasi`) VALUES
(1, 'Kandang A (Sapi)', 20, 'Blok Utara'),
(2, 'Kandang B (Kambing)', 50, 'Blok Selatan');

-- --------------------------------------------------------

--
-- Table structure for table `laporan_kesehatan`
--

CREATE TABLE `laporan_kesehatan` (
  `id_laporan` int(11) NOT NULL,
  `id_ternak` int(11) NOT NULL,
  `id_pengguna` int(11) NOT NULL,
  `tanggal_periksa` date NOT NULL,
  `diagnosa` text NOT NULL,
  `penanganan` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `laporan_kesehatan`
--

INSERT INTO `laporan_kesehatan` (`id_laporan`, `id_ternak`, `id_pengguna`, `tanggal_periksa`, `diagnosa`, `penanganan`) VALUES
(1, 2, 2, '2025-02-18', 'Kembung ringan', 'Pemberian jamu herbal dan vitamin');

-- --------------------------------------------------------

--
-- Table structure for table `pencatatan_pakan`
--

CREATE TABLE `pencatatan_pakan` (
  `id_pakan` int(11) NOT NULL,
  `id_kandang` int(11) NOT NULL,
  `tanggal` date NOT NULL,
  `jenis_pakan` varchar(50) NOT NULL,
  `jumlah_kg` decimal(8,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pencatatan_pakan`
--

INSERT INTO `pencatatan_pakan` (`id_pakan`, `id_kandang`, `tanggal`, `jenis_pakan`, `jumlah_kg`) VALUES
(1, 1, '2025-02-20', 'Rumput Gajah', 120.50),
(2, 2, '2025-02-20', 'Konsentrat', 25.00);

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `id_pengguna` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `peran` enum('admin','petugas','pemilik') DEFAULT 'petugas'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`id_pengguna`, `nama`, `username`, `password`, `peran`) VALUES
(1, 'Admin Utama', 'admin', 'admin123', 'admin'),
(2, 'Budi Petugas', 'budi', 'petugas123', 'petugas');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `data_ternak`
--
ALTER TABLE `data_ternak`
  ADD PRIMARY KEY (`id_ternak`),
  ADD KEY `id_kandang` (`id_kandang`);

--
-- Indexes for table `kandang`
--
ALTER TABLE `kandang`
  ADD PRIMARY KEY (`id_kandang`);

--
-- Indexes for table `laporan_kesehatan`
--
ALTER TABLE `laporan_kesehatan`
  ADD PRIMARY KEY (`id_laporan`),
  ADD KEY `id_ternak` (`id_ternak`),
  ADD KEY `id_pengguna` (`id_pengguna`);

--
-- Indexes for table `pencatatan_pakan`
--
ALTER TABLE `pencatatan_pakan`
  ADD PRIMARY KEY (`id_pakan`),
  ADD KEY `id_kandang` (`id_kandang`);

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`id_pengguna`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `data_ternak`
--
ALTER TABLE `data_ternak`
  MODIFY `id_ternak` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `kandang`
--
ALTER TABLE `kandang`
  MODIFY `id_kandang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `laporan_kesehatan`
--
ALTER TABLE `laporan_kesehatan`
  MODIFY `id_laporan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `pencatatan_pakan`
--
ALTER TABLE `pencatatan_pakan`
  MODIFY `id_pakan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `pengguna`
--
ALTER TABLE `pengguna`
  MODIFY `id_pengguna` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `data_ternak`
--
ALTER TABLE `data_ternak`
  ADD CONSTRAINT `data_ternak_ibfk_1` FOREIGN KEY (`id_kandang`) REFERENCES `kandang` (`id_kandang`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `laporan_kesehatan`
--
ALTER TABLE `laporan_kesehatan`
  ADD CONSTRAINT `laporan_kesehatan_ibfk_1` FOREIGN KEY (`id_ternak`) REFERENCES `data_ternak` (`id_ternak`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `laporan_kesehatan_ibfk_2` FOREIGN KEY (`id_pengguna`) REFERENCES `pengguna` (`id_pengguna`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `pencatatan_pakan`
--
ALTER TABLE `pencatatan_pakan`
  ADD CONSTRAINT `pencatatan_pakan_ibfk_1` FOREIGN KEY (`id_kandang`) REFERENCES `kandang` (`id_kandang`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
