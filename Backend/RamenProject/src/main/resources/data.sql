-- ============================================
--   RAMEN BASE (10 tipos)
-- ============================================

INSERT INTO ramen_base (id, nombre, marca, picante, casero, foto_base, fecha_creacion) VALUES
(1, 'Tonkotsu Instant', 'Nissin', false, false, 'uploads/defaults/base_no_casero.jpg', '2025-01-10'),
(2, 'Sapporo Ichiban', 'Sapporo', false, false, 'uploads/defaults/base_no_casero.jpg', '2025-01-12'),
(3, 'Shin Ramyun', 'Nongshim', true, false, 'uploads/defaults/base_no_casero.jpg', '2025-02-03'),
(4, 'Buldak 2X Spicy', 'Samyang', true, false, 'uploads/defaults/base_no_casero.jpg', '2025-02-14'),
(5, 'Yatekomo Pollo', 'Gallina Blanca', false, false, 'uploads/defaults/base_no_casero.jpg', '2025-03-01'),
(6, 'Ramen Casero de Miso', 'Casero', true, true, 'uploads/defaults/base_casero.jpg', '2025-03-15'),
(7, 'Ramen Casero Shoyu', 'Casero', false, true, 'uploads/defaults/base_casero.jpg', '2025-04-02'),
(8, 'Soba Classic', 'Nissin', false, false, 'uploads/defaults/base_no_casero.jpg', '2025-05-09'),
(9, 'Ramen de Curry', 'Nissin', true, false, 'uploads/defaults/base_no_casero.jpg', '2025-06-11'),
(10, 'Ichiban Tonkotsu', 'Sapporo', false, false, 'uploads/defaults/base_no_casero.jpg', '2025-07-04');



-- ============================================
--   RAMEN CONSUMIDO (2025 y 2026)
--   Datos realistas, variados y ordenados
-- ============================================

INSERT INTO ramen_consumido (id, ramen_base_id, fecha, nota_calificacion, anotaciones, foto_consumo) VALUES
-- ==== 2025 ====

-- Enero 2025
(1, 1, '2025-01-05', 7, 'Bueno pero un poco salado.', NULL),
(2, 2, '2025-01-14', 8, 'Muy equilibrado de sabor.', NULL),
(3, 3, '2025-01-28', 9, 'Picante muy agradable.', NULL),

-- Febrero 2025
(4, 3, '2025-02-03', 8, 'Perfecto para el frío.', NULL),
(5, 4, '2025-02-11', 9, 'Brutal el picante.', NULL),
(6, 1, '2025-02-22', 6, 'Normalito.', NULL),

-- Marzo 2025
(7, 5, '2025-03-03', 7, 'Clásico y rápido.', NULL),
(8, 6, '2025-03-12', 9, 'Casero y delicioso.', NULL),
(9, 3, '2025-03-25', 8, 'Siempre cumple.', NULL),

-- Abril 2025
(10, 7, '2025-04-02', 9, 'Shoyu casero espectacular.', NULL),
(11, 1, '2025-04-14', 7, 'Correcto.', NULL),
(12, 2, '2025-04-27', 8, 'Buen equilibrio.', NULL),

-- Mayo 2025
(13, 8, '2025-05-10', 7, 'Soba diferente.', NULL),
(14, 3, '2025-05-19', 8, 'Muy bueno.', NULL),

-- Junio 2025
(15, 9, '2025-06-05', 8, 'El de curry está top.', NULL),
(16, 1, '2025-06-17', 6, 'Un poco plano.', NULL),
(17, 3, '2025-06-28', 9, 'Muy picante y bueno.', NULL),

-- Julio 2025
(18, 10, '2025-07-04', 8, 'Tonkotsu suave.', NULL),
(19, 3, '2025-07-16', 9, 'Mi favorito.', NULL),

-- Agosto 2025
(20, 5, '2025-08-02', 7, 'Rápido y simple.', NULL),
(21, 4, '2025-08-19', 8, 'Potente.', NULL),

-- Septiembre 2025
(22, 3, '2025-09-07', 9, 'Lo mejor del mes.', NULL),
(23, 7, '2025-09-21', 8, 'Casero bien conseguido.', NULL),

-- Octubre 2025
(24, 1, '2025-10-04', 7, 'Correcto.', NULL),
(25, 3, '2025-10-17', 9, '🔥🔥', NULL),

-- Noviembre 2025
(26, 9, '2025-11-02', 8, 'Me encanta el curry.', NULL),
(27, 8, '2025-11-15', 7, 'Un poco soso.', NULL),

-- Diciembre 2025
(28, 3, '2025-12-05', 9, 'Perfecto como siempre.', NULL),
(29, 6, '2025-12-20', 10, 'El mejor del año.', NULL),


-- ==== 2026 ====

-- Enero 2026
(30, 10, '2026-01-03', 8, 'Muy suave.', NULL),
(31, 4, '2026-01-16', 9, 'Potentísimo.', NULL),

-- Febrero 2026
(32, 3, '2026-02-02', 9, 'Mi elección habitual.', NULL),
(33, 1, '2026-02-14', 7, 'Rico.', NULL),
(34, 7, '2026-02-28', 8, 'Casero y sano.', NULL),

-- Marzo 2026
(35, 8, '2026-03-06', 7, 'Suave.', NULL),
(36, 5, '2026-03-18', 6, 'Simple sin más.', NULL),
(37, 9, '2026-03-29', 8, 'El curry nunca falla.', NULL),

-- Abril 2026
(38, 3, '2026-04-03', 9, '🔥🔥🔥 brutal', NULL),
(39, 6, '2026-04-10', 9, 'Casero delicioso.', NULL);