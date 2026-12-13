AUTHGRAM ANDROID — версия 1.2

- Приложение открывает https://authgram.apps.bot-hosting.cloud
- Полноэкранный WebView, без адресной строки браузера.
- Красно-чёрная иконка AuthGram добавлена в mipmap и adaptive icon.
- Внешние ссылки (включая Telegram deep link для входа) открываются отдельным приложением.

Сборка APK:
1. Откройте папку AuthGramAndroid в Android Studio.
2. Дождитесь синхронизации Gradle.
3. Build → Build Bundle(s) / APK(s) → Build APK(s).
4. APK будет в app/build/outputs/apk/debug/app-debug.apk.

Перед сборкой проверьте, что сайт AuthGram доступен по HTTPS.
