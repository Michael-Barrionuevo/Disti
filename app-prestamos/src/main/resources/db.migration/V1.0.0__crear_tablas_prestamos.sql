CREATE TABLE prestamos (
                           id SERIAL PRIMARY KEY,
                           monto_total NUMERIC(12,2) NOT NULL,
                           tasa_interes NUMERIC(5,2) NOT NULL,
                           cliente_id INTEGER NOT NULL
);

CREATE TABLE pagos (
                       id SERIAL PRIMARY KEY,
                       fecha_pago DATE NOT NULL,
                       monto_pago NUMERIC(12,2) NOT NULL,
                       prestamo_id INTEGER REFERENCES prestamos(id) ON DELETE CASCADE
);

-- Insertamos datos de prueba vinculados al cliente con ID 1
INSERT INTO prestamos (monto_total, tasa_interes, cliente_id) VALUES (5000.00, 12.5, 1);
INSERT INTO prestamos (monto_total, tasa_interes, cliente_id) VALUES (1200.00, 10.0, 1);

INSERT INTO pagos (fecha_pago, monto_pago, prestamo_id) VALUES ('2026-07-01', 250.00, 1);
INSERT INTO pagos (fecha_pago, monto_pago, prestamo_id) VALUES ('2026-07-05', 100.00, 2);