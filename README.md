# Тестовое задание на позицию стажёра-QA Avito

## Задание 1

Анализ багов на карьерной странице Avito.

 [Баги из задания 1](Task1.md)

## Задание 2

Автоматизация тестирования сайта.

 [Тест-кейсы](TESTCASES.md)

 [Баги](BUGS.md)

## Инструкция по запуску тестов

### Требования

- **Java 17** или выше ([скачать](https://www.oracle.com/java/technologies/downloads/))
- **Maven** ([скачать](https://maven.apache.org/download.cgi))

### Установка и запуск

1. **Установить зависимости**
   ```bash
   mvn clean install -DskipTests
   ```

2. **Установить браузеры Playwright**
   ```bash
   mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
   ```

3. **Запустить все тесты**
   ```bash
   mvn test
   ```

### Запуск отдельных тестов

Запустить тесты конкретного класса:
```bash
mvn test -Dtest=TaskTest
mvn test -Dtest=BoardTest
mvn test -Dtest=ProjectTest
```

Запустить конкретный тест:
```bash
mvn test -Dtest=TaskTest#testCreateTaskWithMandatoryFields
```
