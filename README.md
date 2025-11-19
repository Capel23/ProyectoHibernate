# 🐾 Refugio de Animales - Hibernate + MySQL

Aplicación de consola para gestión de un refugio de animales usando Java, Hibernate y MySQL.

## 📋 Funcionalidades
- Registrar nuevos animales (nombre, especie, edad, descripción)
- Buscar animales por especie
- Actualizar estado: `RECIEN_ABANDONADO`, `TIEMPO_EN_REFUGIO`, `PROXIMAMENTE_EN_ACOGIDA`
- Listar y eliminar animales

## 🛠️ Requisitos
- JDK 21+
- Maven
- MySQL (XAMPP con MySQL)

## 🚀 Configuración

### 1. Base de datos
Ejecuta en MySQL:
```sql
CREATE DATABASE IF NOT EXISTS refugio 
  CHARACTER SET utf8mb4 
  COLLATE utf8mb4_unicode_ci;
