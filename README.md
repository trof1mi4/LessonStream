# Практика Java Stream API

В каждом пакете есть небольшая задача из разработки. Открой указанный метод, прочитай условия и замени строку с `throw` своей реализацией. Модели и входные данные уже подготовлены. Используй Stream API для обработки коллекций. При необходимости выделяй вспомогательные методы.

| Пакет | Метод | Что понадобится |
| --- | --- | --- |
| `mentors` | `MentorSearch.findMentors` | `filter`, `anyMatch`, `toList` |
| `pickup` | `PickupQueue.findPickupTasks` | `sorted`, `limit`, `map` |
| `restock` | `RestockNotifications.findRecipients` | `flatMap`, `distinct` |
| `support` | `SupportReport.countOpenTicketsByQueue` | `collect`, `groupingBy`, `counting` |
| `billing` | `PaymentSummary.calculateNetPayment` | `mapToLong`, `sum` |

## Запуск проверок

В IntelliJ IDEA открой `src/Main.java` и запусти `Main.main`. Проект использует JDK 21. Все 26 проверок запускаются за один раз. Пока методы содержат заглушки, проверки сообщают об `UnsupportedOperationException`. Можно решать по одной задаче и следить за результатами в её разделе. Если фактический результат отличается от ожидаемого или метод бросает исключение, рядом с названием проверки появятся обе строки.

Из PowerShell в корне проекта можно запустить те же проверки без IntelliJ IDEA:

```powershell
$sources = (Get-ChildItem -Path .\src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out $sources
if ($LASTEXITCODE -eq 0) { java -cp out Main }
```
