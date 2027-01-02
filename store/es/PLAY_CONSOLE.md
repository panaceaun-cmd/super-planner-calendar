# Súper Calendario Español — first publication in Google Play (checklist)

Package: `com.supercalendar.espanol` · Name: Súper Calendario Español · Privacy policy: https://panaceaun-cmd.github.io/super-calendar-privacy.html

Files (this folder): `icon-512.png`, `feature-1024x500.png`, `screenshot-1..4.png` (1080x1920), texts in `listing-es.txt`.
Signed bundle (after the upload key exists): https://github.com/panaceaun-cmd/super-planner-calendar/releases/download/android-latest/Super-Calendar-Espanol-GooglePlay.aab

## Answers for the forms of Play Console
- Category: Productivity (Productividad). Free. Contact e-mail: panaceaun@gmail.com.
- Ads: no. Government app: no. News app: no. Health app: no. Financial features: none.
- Target audience: 13+ (the app is not made for children).
- Content rating questionnaire: no violence, no sexual content, no gambling, no user-generated content shared between users -> expect "Everyone / PEGI 3".
- Data safety (conservative answers; the weather and city search send the chosen city to public services):
  - Collected and shared: Approximate location (the coordinates of the city chosen by the user, not the phone location) -> shared with weather services, optional, purpose "App functionality", not used for ads.
  - Audio: dictation uses the speech recognizer of Android (usually Google); declare "Voice or sound recordings" as optional, processed by the system recognizer, purpose "App functionality".
  - Contacts (birthdays), steps, reminders, settings: processed only on the phone, not collected.
  - Data is encrypted in transit (HTTPS). The developer has no server and stores no user data -> there is nothing to delete on a server.
- Permissions that Play asks to explain (texts in English):
  - Exact alarms (USE_EXACT_ALARM): "Calendar and reminder app: the user's reminders must ring at the exact minute."
  - Full-screen intent (USE_FULL_SCREEN_INTENT): "A reminder that rings like an alarm shows its card over the lock screen."
  - Foreground service, type media playback: "Plays the long reminder melody (up to 5 minutes) chosen by the user while the reminder rings." A short screen recording of a ringing reminder is required.
  - Display over other apps (SYSTEM_ALERT_WINDOW): "Opens the reminder card at once while the phone is in use." (risk: Play can ask to remove it; tell Claude and it is removed in one commit).
  - Contacts: "Optional: shows birthdays of contacts in the calendar; read on the phone, never sent."
  - Microphone: "Optional dictation of reminders and calculator expressions."
  - Physical activity: "Optional pedometer with the step sensor of the phone."
