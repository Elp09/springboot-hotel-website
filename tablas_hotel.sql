drop database hotel;

-- select * from habitacion;
CREATE USER IF NOT EXISTS 'usuario_hotel'@'localhost' IDENTIFIED BY 'Usuar1o_Contra';
GRANT ALL PRIVILEGES ON hotel.* TO 'usuario_hotel'@'localhost';

create database hotel;
use hotel;

CREATE TABLE habitacion (
    id_habitacion INT PRIMARY KEY,
    max_personas INT NOT NULL,
    numero_camas INT NOT NULL,
    tiene_terraza BOOLEAN DEFAULT FALSE,
    tiene_cocina BOOLEAN DEFAULT FALSE,
    tiene_hamaca BOOLEAN DEFAULT FALSE,
    tiene_ventilador BOOLEAN DEFAULT FALSE,
    tiene_aire_acondicionado BOOLEAN DEFAULT FALSE,
    tiene_refrigerador BOOLEAN DEFAULT FALSE,
    tiene_agua_caliente BOOLEAN DEFAULT FALSE,
    ruta_imagen1 VARCHAR(255),
    ruta_imagen2 VARCHAR(255),
    ruta_imagen3 VARCHAR(255),
    ruta_imagen4 VARCHAR(255),
    ruta_imagen5 VARCHAR(255),
    ruta_imagen6 VARCHAR(255),
    ruta_imagen7 VARCHAR(255),
    disponible BOOLEAN,
    precio_bajo DECIMAL(10, 2) NOT NULL,
    precio_medio DECIMAL(10, 2) NOT NULL,
    precio_alto DECIMAL(10, 2) NOT NULL
);

CREATE TABLE usuario (
  id_usuario INT NOT NULL AUTO_INCREMENT,
  username VARCHAR(20) NOT NULL,
  password VARCHAR(512) NOT NULL,
  nombre VARCHAR(20) NOT NULL,
  apellidos VARCHAR(20) NOT NULL,
  pais VARCHAR(20) NULL,
  correo VARCHAR(75) NOT NULL,
  telefono VARCHAR(15) NULL,
  ruta_imagen VARCHAR(1024) NULL,
  activo BOOLEAN,
  PRIMARY KEY (id_usuario)
) ENGINE = InnoDB
  DEFAULT CHARACTER SET = utf8mb4;

CREATE TABLE reserva (
    id_reserva INT AUTO_INCREMENT PRIMARY KEY,
    id_habitacion INT NOT NULL,
    id_usuario INT,
    fecha_inicial DATE NOT NULL,
    fecha_final DATE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL,
    telefono VARCHAR(15) NOT NULL,
    nombre_tarjeta VARCHAR(100) NOT NULL,
    numero_tarjeta VARCHAR(16) NOT NULL,
    fecha_vencimiento CHAR(5) NOT NULL,
    cvv CHAR(3) NOT NULL,
    FOREIGN KEY (id_habitacion) REFERENCES habitacion(id_habitacion)
);



INSERT INTO habitacion (
    id_habitacion,
    max_personas,
    numero_camas,
    tiene_terraza,
    tiene_cocina,
    tiene_hamaca,
    tiene_ventilador,
    tiene_aire_acondicionado,
    tiene_refrigerador,
    tiene_agua_caliente,
    ruta_imagen1,
    ruta_imagen2,
    ruta_imagen3,
    disponible,
    precio_bajo,
    precio_medio,
    precio_alto
) VALUES
(1, 2, 1, TRUE, FALSE, TRUE, TRUE, FALSE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F1%201.jpeg?alt=media&token=064a4a71-2178-4dd9-bc37-6c51a5e9f1d1','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F1%202.webp?alt=media&token=5fa9c472-b986-4089-b410-d998cd062789','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F1%203.webp?alt=media&token=5f726074-feee-4ee2-9c8c-4e31e9e4a1d1' ,TRUE, 70.00, 100.00, 130.00),
(2, 3, 2, TRUE, FALSE, TRUE, TRUE, FALSE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F2%201.webp?alt=media&token=cc594021-7ca5-4e4a-8dad-2259abf4d713', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F2%202.webp?alt=media&token=60e5fa09-b415-4437-803d-7af4efb05b5d','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F2%203.webp?alt=media&token=ba3058e2-d220-4be4-bf66-c2b4e221900e', TRUE, 70.00, 100.00, 130.00),
(3, 2, 1, TRUE, FALSE, TRUE, TRUE, TRUE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F3%201.webp?alt=media&token=74ce3612-5db3-4594-b2ff-8d957c2dc5a7', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F3%202.webp?alt=media&token=83c9fc6b-c827-44ff-94b7-d595cf9c8ad8','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F3%203.webp?alt=media&token=ef95fbaa-c652-4d19-bb39-c2b655390297',TRUE, 70.00, 100.00, 130.00),
(4, 5, 4, TRUE, TRUE, TRUE, TRUE, FALSE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F4%201.webp?alt=media&token=b02b2409-05c3-4266-8b21-a2664e4f7d2e', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F4%202.webp?alt=media&token=71b8edf9-98c0-40a6-a556-05460da19597','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F4%203.webp?alt=media&token=6b55b5ec-d9ab-4fe4-92cf-88d23eb70978',TRUE, 70.00, 100.00, 130.00),
(5, 2, 1, TRUE, TRUE, TRUE, TRUE, TRUE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F5%201.jpg?alt=media&token=a6d5d8bd-9bc8-46bb-8867-8885020c995b', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F5%202.jpg?alt=media&token=8c22d2a9-5a00-498b-b0fd-c489047c4cd9','https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F5%203.jpg?alt=media&token=2c7f72e4-772a-4d62-8076-995a187853a0',TRUE, 70.00, 100.00, 130.00),
(6, 4, 3, TRUE, TRUE, TRUE, TRUE, FALSE, TRUE, TRUE, 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F6%201.jpg?alt=media&token=0eba07fc-05b0-4d26-a2fd-6e5661d74c19', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F6%202.jpg?alt=media&token=d42807dc-572c-4663-b669-e53db25bc367', 'https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Fhabitacion%2F6%203.jpg?alt=media&token=c7dd26bd-d979-41ff-93fb-7600e96b71e5' ,TRUE, 70.00, 100.00, 130.00);

INSERT INTO usuario (username, password, nombre, apellidos, pais, correo, telefono, ruta_imagen, activo) VALUES 
('juan', '$2a$10$P1.w58XvnaYQUQgZUCk4aO/RTRl8EValluCqB3S2VMLTbRt.tlre.', 'Juan', 'Castro Mora', 'Costa Rica', 'jcastro@gmail.com', '4556-8978', 'https://img2.rtve.es/i/?w=1600&i=1677587980597.jpg', true),
('rebeca', '$2a$10$GkEj.ZzmQa/aEfDmtLIh3udIH5fMphx/35d0EYeqZL5uzgCJ0lQRi', 'Rebeca', 'Contreras Mora', 'España', 'acontreras@gmail.com', '5456-8789', 'https://media.licdn.com/dms/image/v2/C5603AQGwjJ5ht4bWXQ/profile-displayphoto-shrink_200_200/profile-displayphoto-shrink_200_200/0/1661476259292?e=2147483647&v=beta&t=9_i5zTdqHRMSXlb9H4TuWkWeRGQXmaZLjxkBlWsg2lg', true),
('pedro', '$2a$10$koGR7eS22Pv5KdaVJKDcge04ZB53iMiw76.UjHPY.XyVYlYqXnPbO', 'Pedro', 'Mena Loria', 'Argentina', 'lmena@gmail.com', '7898-8936', 'https://upload.wikimedia.org/wikipedia/commons/thumb/f/fd/Eduardo_de_Pedro_2019.jpg/480px-Eduardo_de_Pedro_2019.jpg?20200109230854', true);

create table role (  
  rol varchar(20),
  PRIMARY KEY (rol)  
);

insert into role (rol) values ('ADMIN'), ('USER');

create table rol (
  id_rol INT NOT NULL AUTO_INCREMENT,
  nombre varchar(20),
  id_usuario int,
  PRIMARY KEY (id_rol)
)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4;

insert into rol (id_rol, nombre, id_usuario) values
 (1,'ADMIN',1), (2,'USER',1), (3,'USER',1),
 (4,'ADMIN',2), (5,'USER',2),
 (6,'USER',3);

CREATE TABLE ruta (
    id_ruta INT AUTO_INCREMENT NOT NULL,
    patron VARCHAR(255) NOT NULL,
    rol_name VARCHAR(50) NOT NULL,
	PRIMARY KEY (id_ruta))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4;

INSERT INTO ruta (patron, rol_name) VALUES ('/habitacion/nuevo', 'ADMIN'),
('/**', 'ADMIN'),

('/facturar/carrito', 'USER'),
('/payment/**', 'USER');

CREATE TABLE ruta_permit (
    id_ruta INT AUTO_INCREMENT NOT NULL,
    patron VARCHAR(255) NOT NULL,
	PRIMARY KEY (id_ruta))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4;

INSERT INTO ruta_permit (patron) VALUES 
('/error/**'),
('/reserva/consultarDisponibilidad'),
('/reserva/agregar'),
('/reserva/guardar'),
('/reserva/reservar'),
('/informacion/**'),
('/'),
('/index'),
('/css/**'),
('/errores/**'),
('/carrito/**'),
('/registro/**'),
('/js/**'),
('/webjars/**');

CREATE TABLE informacion (
    id_informacion INT AUTO_INCREMENT PRIMARY KEY, -- Correspondiente a @Id con el nombre mapeado en la BD
    ruta_imagen VARCHAR(1000) NOT NULL,        -- Para almacenar la ruta de la imagen
    subpagina VARCHAR(255) NOT NULL           -- Para almacenar el nombre de la subpágina
);

INSERT INTO informacion (ruta_imagen, subpagina) 
VALUES 
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000001Ueshen-Anthony-Fillingim-Sunset-Mora-Surfography-1024x660-1.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048789783&Signature=MK9VA2GRlo%2Fe6m4DUA381KtJxrQt%2FT45uUMitcrA8J2wcSUNlhsRTj5%2F3LZl59IZh%2FtAn%2FN0ESdai5nXWHgChqrNiXMfG7oPZVqCwjmlU3Rk446OordG0AlN9%2F9K6MYywekS5UVXpmXLhKRO5fdyzjg0MoCj0loTVfJvYipxbWdZa7grNLXKzb7FOoeTP5MwlGnPr%2FBgWRtBXq2I8R7XIys%2FJ2pv2A7RdW1wkehG%2BVQAMelYajZSj6t22iXrL0AuSufwDyRVFckLrHiQjXwmj4oXIQCffvTzSoc1O2ZxU7vWf9axycptmOEhmOmGdcdn3Cu5ONKqhYD7nqhoOCxEcA%3D%3D', 'actividades'),
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000002yoga.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048789906&Signature=YU09atQWKH%2Bu80vd%2FrFK3R5oAqp9noeLtwHBPN7a3bsies2W9Z1BYM%2FqlBZK%2F1aPAqBDrfbg1xw4o6bIJGjObupMeHEfePRrym25PORiDXt3LByf3GUn3fMM7kPTyDRvnnLl3IMj%2F3IIb3ofXWQy%2FefT1zLahjaVveYlyP8uy9Jnvcce2LYWNr%2F9q0XHwYPAs0UnPia9TXHPO1Q5nLbx5dfX6mAITJjEFA%2FrZJfEL9erbx7RxrTgsOXwN6MVMCPawNBWfzM1%2BEhS86uX%2BzIagPWtpbXHnHWKlSaxWr3mMcylAfpXBAm1jk1pfu7QGXSRAA0YqFUCs%2B8%2B9Rckad7xIg%3D%3D', 'actividades'),
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000003snorkeling1.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048789925&Signature=gcwZYsOg6XXnTpAFe27uA6%2F8Q%2BLa5TiD1wRzjbsOQyaqU8SGNrWy0jhWrZMTmNqAIe4JbPbFAWg5XlGMlYvFjD17jhvZE5La9YoB0frTi30q%2BMsw54QsQROmXKinWH030GcvTmuTkslwGGlIBn2nw8gltGA9oJDTpNo2CENnDjHcDXYARGdo2LO1bbL410z1VUl91rNvf3gs4VZPRYXE0GuGq2%2B5jBiaQeN8lRNhUZqVI8IJta7tnPue9xAhop75ARPy0HDVz%2FQ4dBiZqyu%2BrgQW4EqKnVI8cNfe5tq%2BUA82cvAepWyKP91H4DwyEb7VWpfcBeLPdhKgTFvPyfEsMg%3D%3D', 'actividades'),
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000004cabo%20blanco.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048789940&Signature=SrufzxL%2BBZCXWnGvY8Hxnfh7rpy5WxxEdUWNjl9RSlBlFhcF0tqCdTw%2BpvJhOKuTjutrUZnF8N%2BSY0YUgbMYsjHnUxIboXQgHUmk2lMLiL3bPpyQJZrhhQ31SipCqIC1HO0FroKbvcAml0cNdjbNBr0KsaWRXzuIk0kAvqbuy42i%2FfuH8FrIOiCln9NulUtqs7Cay4VEIENTPoLrQS80EsvoSn4xpQnjwVsuvw8ig8%2BMoZ8GPEBTKSTom0jzaJOBeVzfGTi9R2t2cjZWjKKUStAAJi6A8So440R1agey0vdFS7Sesmu6%2F2X9QH9cFVeKkhBebZvbehBoqg5BJbqWcA%3D%3D', 'actividades'),
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000005comida.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048789954&Signature=xLZ30ecl0rqf9TQ%2FRVyZTIN%2BzwwCWDoP9MWC2qU7xWEaR97brt3IMSCsxJqZmgxkSNDGRelYN8k9ivazMW%2B5y9oJJ3LfNarTMX%2F6FzReCqTd5wrw1rH%2Fx9VCov7%2BNkvPwLnEVk9m751FXQyYb%2BstD9xzdScaepJiVbzvT7u6swvzk5ZteN0TQhhTNHWNC1QTir7rhAm5sjN0aslGn4nno3xbybtHqr%2Fs3n06Yl8Hb6UimN5ffmIstxcLBS%2FY325ir4Urbtn1hQ%2BgDH7ETFxmwolTCZEniZmVP3qotUY3dP6QwyNKhA6lAGkyfDY09rUD8sl530Vh1TaidFCa%2FvjbfQ%3D%3D', 'actividades'),
('https://storage.googleapis.com/hotel-5beae.firebasestorage.app/hotel/informacion/img0000000000000000006cascada.jpg?GoogleAccessId=firebase-adminsdk-1xypj@hotel-5beae.iam.gserviceaccount.com&Expires=2048795121&Signature=ZVEIbZKrkAaWHlsmQ3q6zL%2B0DOzwIegJM8wPbzdheL%2Fq1TaklVZNAW%2BPUM1DSSbUjFD21T1zDIbShqV9nXF3VYwTDQeT0TwjUa%2Bki%2BH86h%2F6AhjW%2B7JSs8pgyWhnkve7TZUCe590KH8b%2BB149%2Fyvv8ub4O7PAXsDw3OrUaC%2FXgQK%2BrvqhKJlR51TGix%2FHN%2BDAbiV2HO0Gh3w%2BT%2BzKjcYgcIbCfuY3DwPXKEU80nAGv6ujVBs5w5T6eQR6jVPSBGT1dFW2xpUq3M1x2H%2FapjjlGdhmdFRx6SRZg4HXsOn41skUM8LnDdt%2FvF%2F7ZfDcojmPvaXlQ79hN2cVWnMbL020w%3D%3D', 'actividades');

INSERT INTO informacion (ruta_imagen, subpagina) 
VALUES 
('https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Finformacion%2Favion.jpg?alt=media&token=93d091df-2d04-4cd6-b748-35c8edeb96a7', 'ubicacion'), -- Airplane
('https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Finformacion%2Fcarro.jpg?alt=media&token=336db050-66d0-4a40-bb54-44fb9c562197', 'ubicacion'), -- Car
('https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Finformacion%2Fbus.jpg?alt=media&token=d1bc7994-b0a1-46e3-83f1-977d752bdb0d', 'ubicacion'), -- Bus
('https://firebasestorage.googleapis.com/v0/b/hotel-5beae.firebasestorage.app/o/hotel%2Finformacion%2Fminibus.jpg?alt=media&token=23d2c126-87e7-441a-84ee-08b221360660', 'ubicacion'); -- Minibus


