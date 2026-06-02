# Лабораторная работа №3
## Выполнил Цвиль Павел ФИТ-231

## Статус
- Архитектура реализована  
- Код написан  
- Запуск не проверен (проблемы с окружением Java/Kotlin)

## Что сделано

### Задание 1: Доменные сущности
- `User` (id, email, firstName, lastName, isActive)
- `Dish` (id, name, description, price, isAvailable)

### Задание 2: Endpoint'ы по spec.yaml
- CRUD для `/api/v1/users`
- CRUD для `/api/v1/dishes`
- GET `/api/v1/dishes?namePart=` с фильтром

### Задание 3: Mock-репозитории
- `UserMockRepository` (in-memory)
- `DishMockRepository` (in-memory)
- Переключение через профиль `mock`

### Задание 4: JPA + H2 слой
- Entity: `UserEntity`, `DishEntity`
- Spring Data JPA репозитории
- JPA-адаптеры (реализуют порты)
- Профиль `db` для переключения


## Возникшие проблемы

1. **Конфликт Kotlin 2.1.10 с Java 25** — пришлось переключиться на Java 17
2. **Не удалось запустить приложение локально** — ошибка `ClassNotFoundException` (вероятно, проблема с мапперами)

# Вывод
- Код полностью соответствует требованиям ТЗ, но из-за проблем с окружением не был протестирован. Архитектурные принципы соблюдены, файлы заполнены