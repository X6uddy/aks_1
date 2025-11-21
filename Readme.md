# Проект: Jakarta EE + GlassFish 7 + PostgreSQL

---

# 🗄️ 1. Настройка PostgreSQL

## 1) Сохранить пользователя и пароль перед установкой

## 2) Открыть pgAdmin

## 3) PostgreSQL → Databases → Create

## 4) Schemas → Create → work

## 5) ПКМ по work → Query Tool

## 6) Выполнить SQL:

```sql
CREATE TABLE work.artist (
    id          BIGSERIAL PRIMARY KEY,
    full_name   VARCHAR(200) NOT NULL
);

CREATE TABLE work.picture (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(200) NOT NULL,
    year        INTEGER,
    author_id   BIGINT NOT NULL REFERENCES work.artist(id) ON DELETE RESTRICT
);

INSERT INTO work.artist(full_name) VALUES
('Aivazovskii'), ('Repin');

INSERT INTO work.picture(title, year, author_id) VALUES
('Ninth wave', 1850, 1),
('Burlaki na Volge', 1873, 2);

Win + R → SystemPropertiesAdvanced

3. Настройка GlassFish 7
Скачать GlassFish
https://glassfish.org/download_gf7.html

Скачать PostgreSQL JDBC (42.7.3)
https://jdbc.postgresql.org/download/

asadmin start-database || true
asadmin start-domain
asadmin create-jdbc-connection-pool --restype javax.sql.DataSource --datasourceclassname org.postgresql.ds.PGSimpleDataSource --property user=postgres:password=postgres:DatabaseName=aks:ServerName=localhost:PortNumber=5432 postgresPool
asadmin ping-connection-pool postgresPool
asadmin deploy "<...>/jakartaee-library.war"

C:\glassfish7\glassfish\config\asenv.bat
set AS_JAVA="C:\.jdks\openjdk-21.0.2"
http://localhost:8080/jakartaee-library/index.xhtml
