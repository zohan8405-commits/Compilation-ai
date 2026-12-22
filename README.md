# CatPilot AI — Android starter project

This is a starter Android Studio project for a user-controlled game assistant.
It is **not a finished or tested APK** and does not yet recognise cat levels or merge cats.

## Included
- Accessibility-service scaffold.
- Stops interacting unless `com.silentgujranwala.mergecats` is the foreground app.
- Basic visible UI-node logging for later game-specific detection.
- No contacts, photos, gallery, WhatsApp, or file access.
- No automatic rewarded-ad viewing, ad retries, or ad reward farming.

## Important privacy note
Android Accessibility and screen-capture permissions can expose visible screen content while enabled.
Keep the service disabled except during the game session. This starter does not request MediaProjection
screen capture and does not upload data anywhere.

## Build
1. Install Android Studio on a computer.
2. Open this folder as a project.
3. Let Gradle sync, then build the `app` debug APK.
4. On the phone, install the APK and enable CatPilot under Settings → Accessibility.
5. Open Merge Cats: Road Trip before testing.

A computer/Android build environment is required to compile and sign an APK. The source is provided
so it can be built and tested; this chat cannot install it on your phone.

## Next development stage
Add game-specific visual recognition from labelled screenshots, then implement cautious merge/purchase
actions with a visible pause/stop control and user confirmation. Do not automate ad engagement.
