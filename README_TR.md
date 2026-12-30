# AutoDock — Android Auto APK Projesi

Bu proje **AutoDock Stüdyosu** ile oluşturulmuştur.

## 1. APK Nasıl Oluşturulur?

### Yöntem A — GitHub Actions (Bilgisayara Android Studio kurmadan)
1. Bu klasörü yeni bir GitHub deposuna yükleyin.
2. GitHub'da **Actions** sekmesine girin.
3. **"Build Android APK"** iş akışı otomatik çalışacaktır (yaklaşık 2-3 dakika).
4. İşlem bitince **Artifacts** bölümünden `.apk` dosyasını indirin.

### Yöntem B — Android Studio ile
1. Android Studio'da **"Open"** seçip bu klasörü açın.
2. Gradle senkronizasyonu tamamlandıktan sonra **Build > Build Bundle(s) / APK(s) > Build APK(s)** yolunu izleyin.
3. Çıktı: `app/build/outputs/apk/debug/app-debug.apk`

## 2. Android Auto İçinde Çalıştırma (Önemli Bilgiler)
- Android Auto **Geliştirici Ayarları**nı açın: Telefonda *Ayarlar > Android Auto > Sürüm* satırına 10 kez dokunun.
- Sağ üst menüden **Geliştirici ayarları > Bilinmeyen kaynaklar** seçeneğini etkinleştirin.
- **Önemli Kısıtlama:** Google, resmi Play Store kuralları gereği sürüş sırasında video/TV/YouTube yansıtılmasını **sınırlandırır**. Standart Android Auto üzerinde `AutoMediaService` (müzik/ses) ve `AutoCarAppService` (GridTemplate/Navigasyon) doğrudan çalışır. Tam ekran video/TV yansıtması genellikle park halinde veya üçüncü taraf araç ekran yansıtma yöntemleriyle (Fermata Auto, KingInstaller vb.) kişisel test amaçlı yapılır.

## 3. Paket Ayarları
- **Paket Adı:** `com.autodock.carhub`
- **Başlangıç Web URL:** `https://ais-dev-6eu4yovif3budbosppoxeu-419530868860.europe-west3.run.app`
- **Sürüm:** `1.0.0 (1)`
