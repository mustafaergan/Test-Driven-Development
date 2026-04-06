# TDD Havacilik Senaryosu

Bu proje, bir Aircraft sinifi icin Test-Driven Development (TDD) yaklasimini gosteren basit bir ornektir. Amac, kalkis kurallarini once testlerle tanimlayip daha sonra minimum kod ile bu kurallari hayata gecirmektir.

## Senaryo
Aircraft sinifi icin kalkis kurallari:
- Yakit seviyesi minimum 50 olmali
- Kapilar kapali olmali
- Hava durumu uygun olmali
- Bu sartlardan biri saglanmazsa kalkisa izin verilmemeli

## TDD Akisi
1. Testler yazilir ve ilk etapta basarisiz olur.
2. Testleri gececek minimum kod yazilir.
3. Kod okunabilirligi icin refactor yapilir.

## Proje Yapisi
- Uretim kodu: [src/main/java/com/example/tdd](src/main/java/com/example/tdd)
- Test kodu: [src/test/java/com/example/tdd](src/test/java/com/example/tdd)

## Testleri Calistirma
Maven kurulu ise asagidaki komut ile testler calistirilabilir:

```bash
mvn test
```

## Icerik
- JUnit 5 ile yazilmis unit testler
- Minimum kod ile kalkis kurallarinin uygulanmasi
- Temiz ve okunabilir sinif yapisi
