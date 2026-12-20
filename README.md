# Калькулятор на Java

Для ДЗ №1 по технологическому конвейеру взят готовый [калькулятор из первого ДЗ по Java](https://github.com/timggggggg/java-hw1-calculator). Исходный `Calculator.java` перенесён без изменений. Здесь добавлены сборка Maven, автоматические проверки и публикация исполняемого JAR как артефакта GitHub Actions.

## Сборка и запуск

Для сборки нужны JDK 17 и Maven. Выполните в корне проекта:

```sh
mvn --batch-mode --no-transfer-progress clean verify
java -jar target/calculator.jar
```

Введите первое число, оператор (`+`, `-`, `*` или `/`) и второе число. Следующий оператор применяется к предыдущему результату. Команда `C` сбрасывает расчёт, `S` завершает программу. Например, ввод `12`, `+`, `3`, `*`, `2`, `S` даёт итог `30.0`.

## GitHub Actions

[Workflow](.github/workflows/ci-cd.yml) запускает задание `build` при каждом `push`, а также при открытии, обновлении коммитами или повторном открытии pull request. Оно устанавливает Temurin 17, восстанавливает Maven-кэш по `pom.xml`, выполняет `clean verify` с тестами и проверяет результат `30.0` на собранном JAR.

Архив `calculator` содержит исполняемый `calculator.jar`. После успешного прогона откройте нужный запуск на вкладке [Actions](https://github.com/timggggggg/pipeline-hw1-calculator/actions) и скачайте архив в разделе **Artifacts**.

[Отчёт по заданию](docs/hw1-report.pdf)
