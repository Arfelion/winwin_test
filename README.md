# WinWin Travel Test Task

- - -
## Як запустити:
- - -
### 1) Клонувати проект:
```
git clone https://github.com/Arfelion/winwin_test.git
```
### 2) Перейти в клонований репозиторій:
```
cd winwin_travel_test
```
### 3) Створити файл .env у корені та заповнити його.
### Структура файлу має бути наступною:
```
DB_NAME=winwin_db
POSTGRES_USER=postgres
POSTGRES_PASSWORD=password
INTERNAL_TOKEN=super_secret_token
JWT_SECRET=your_32_char_secret_key
```
### 4) Запуск проекту (необхідний Docker):
```
docker-compose up -d --build
```
####  Примітка: Збірка через Maven відбудеться автоматично всередині Docker (Multi-stage build).
- - -
## Як тестувати:
- - -
### Реєстрація:
```
curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{"email":"test@test.com","password":"pass"}'
```
- - -
### Логін (отримай JWT):
```
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"email":"test@test.com","password":"pass"}'
```
- - -
### Обробка тексту (використовуй JWT):
```
curl -X POST http://localhost:8080/api/process \
-H "Authorization: Bearer <TOKEN>" \
-H "Content-Type: application/json" -d '{"text":"hello"}'
```
- - -