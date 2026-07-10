CREATE TABLE clientes (
                          id SERIAL PRIMARY KEY,
                          cedula VARCHAR(255) NOT NULL UNIQUE,
                          email VARCHAR(255) NOT NULL
);

-- Inserta el cliente de prueba con ID 1 (el mismo asociado en préstamos)
INSERT INTO clientes (cedula, email) VALUES ('1755555556', 'michael.barrionuevo@uce.edu.ec');