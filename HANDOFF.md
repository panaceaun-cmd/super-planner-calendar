# Передача проекта «Super Planner Calendar» в новый чат

Это НОВОЕ приложение, созданное как копия «Súper Calendario Español» (s177): те же функции и то же оформление, другое имя и другие идентификаторы, поэтому оно ставится на телефон/компьютер РЯДОМ со старым и не мешает ему. Все праздники Испании сохранены. В дальнейшем добавляем праздники всех стран Евросоюза и Америки.

## City hint (4 Dec 2026)
New I18N key `city_near` (50 languages, machine-made except ru/en/es): 'If your village is not on the list, choose the nearest town or city'. Shown under the city search in Settings (`p.xhint.cityhint` after #citySug) and under the search field in both steps of the first-launch place picker (`.pp-hint`). Title image in the header replaced by the user's gold lettering (CSS background of `header h1`, transparent PNG 1440x206).

## Transferred features (PERENOS_izmeneniy.md, from festivos-android)
Applied 4 Dec 2026 from perenos.zip: patch_185..189 on index.html (built-in melodies Spanish/Sporty/Winning/A successful/Promising vibe with fade-in, alarm default Spanish vibe; closed-shops risk default 10:00; alarm permission notes 'Over other apps' and 'Full-screen notifications' in 50 languages; step counter fix, days over 60000 steps removed) and native_kotlin_manifest_windows.patch (ReminderSound, SoundService, ReminderReceiver, AlarmRingActivity, MainActivity bridges canDrawOverApps/openOverlaySettings/canFullScreenIntent/openFullScreenSettings/useBuiltinSound/setSoundFade, StepCounter, SYSTEM_ALERT_WINDOW and WAKE_LOCK permissions, windows-app.bundle bridge.js, build-windows.yml copies melodies). The 5 .ogg files are in app/src/main/res/raw/ and desktop/assets/melodies/ (about 9 MB more in APK and Windows installer). Package com.festivosespana.app is the same as the source app, patch applied cleanly. Checked in Playwright with the package tests t185-t190 (all passed; helper th.py needed longer load wait for the 19 MB page and the country preset). NOT checked: Kotlin not compiled (brackets balanced only), no sound / lock-screen alarm / step counter test on a phone, Windows build not run, translations of the new strings machine-made. iPhone: melodies not supported (nothing changed).

## United Kingdom (GB) pack
`PACK_DATA.GB` (built in /home/claude/gb: make_cities.py, make_source.py, build_pack.py, patch_gb.py, 48 translation files; en/ru hand-written, 48 other languages machine-translated). Regions = four nations (england, wales, scotland, northern-ireland); 43281 places (dr5hn towns of Great Britain, CC-BY, council centres of open-admin-data, plus villages and hamlets from github.com/kieranroneill/uk-towns-mongodb (MIT repo, origin of the data not verified; built by make_cities.py: 8 km same-name dedupe, duplicate names get ' (County)'); page load with all places measured at 1.5 s; its nation labels were wrong for many English councils, so Wales is a whitelist of the 22 principal areas, Cumberland/Northumberland are English).
Engine additions (patch_gb.py): rule `N:m:wd:n+k` (nth weekday plus k days, Glasgow Fair), `B:MM-DD:wd` (weekday before a date, Victoria Day), `S2` (Scottish 2 January substitute), `mv:2` (Saturday or Sunday date moves to the following Monday: St Andrew's Day, St Patrick's Day, The Twelfth). National days use `shift:true` (packShiftList, next free working day, gives the Christmas/Boxing Day/New Year substitutes). Observances use `obs`.
Holidays: national 1 Jan, Good Friday, Early May, Spring, 25 Dec, 26 Dec; England/Wales/NI Easter Monday and last Monday of August; Scotland 2 Jan, first Monday of August, 30 Nov; NI 17 Mar and 12 Jul; plus 33 observances (13 added: Valentine's Day, Ash Wednesday, Palm Sunday, Ascension, Whit Sunday, Eid al-Fitr and Eid al-Adha (calculated), Armed Forces Day, Trooping the Colour, Eleventh Night, Tartan Day, Twelfth Night, Epiphany; earlier: Pancake Day, Mothering Sunday, St George/David/Burns Night, Remembrance, Hogmanay etc.).
Scottish local holidays: from the SJIB circular 2026 (sjib.org.uk) for Aberdeen, Aberdeenshire towns, Moray towns, Angus, Argyll and Bute, Clackmannanshire, Dundee, Edinburgh, Falkirk, Glasgow, Highland, Inverclyde, South Ayrshire, Stirling, West Dunbartonshire, Orkney. Rules are inferred from the 2026 dates (nth Monday of a month), so other years are approximate and marked as calculated. Not included: one-off bank holidays (Scotland World Cup 15 June 2026), Orkney TBC days, councils absent from the circular, Tomintoul/Craigellachie/Knockando (not in the place list), Trades Fortnight ends, North Ayrshire 5 May and West Dunbartonshire Sunday 27 Sep (looked like source quirks). Crown dependencies and overseas territories are not part of the pack.

Review pass (UK and Vatican): all 48 machine translations were re-read against the English text by language agents (about 330 UK and 150 Vatican corrections, e.g. mistranslated terms such as half-term, stripping of the altar, Assumption vs Ascension); English Wikipedia titles checked by search, several changed (e.g. early-may and spring-bank now point to Public_holidays_in_the_United_Kingdom, Scottish holidays to Public_and_bank_holidays_in_Scotland, owain-glyndwr-day to Owain_Glyndŵr_Day); Vatican it.wikipedia titles checked the same way (elezione-papa Papa_Leone_XIV could not be fetched). Not verified: Vatican 17 Sep and 14 Aug days off (only officeholidays.com, no official source); en/ru source texts were not independently reviewed. Glasgow Fair: Glasgow council states it is the Saturday before the third Monday in July (18 Jul 2026).

## Vatican City (VA) pack
`PACK_DATA.VA` (built in /home/claude/va: make_source.py, build_pack.py, patch_va.py, 47 translation files). Native language Italian (en/it/ru written by hand, 47 other languages machine-translated). One region `vaticano`; places: Città del Vaticano, Piazza San Pietro, Castel Gandolfo (papal palace, extraterritorial). 16 days off, source officeholidays.com for 2026: 1 Jan, 6 Jan, 11 Feb (Lateran Treaty), 19 Mar, Easter and Easter Monday (E+0, E+1), 1 May, 8 May (election anniversary of Leo XIV; changes with each pope, 13 Mar for Francis), 29 Jun, 14 and 15 Aug, 17 Sep (St Robert Bellarmine), 1 Nov, 8 Dec, 25 and 26 Dec. Not verified against the official Governatorato calendar; Ascension, Corpus Christi and Holy Thursday are not included. Wikipedia titles (it.wikipedia.org) not all verified. Sundays are shown (keepSunday).

## Extended place lists (all packs)
Place lists of AZ, AM, BG, BA were extended from open-admin-data (CC-BY-4.0) and yurukov/Bulgaria-geocoding via `update_cities.py`: AZ 171, AM 332 (all level-2 communities), BG 325 (all towns + municipality seats; 58 coordinates corrected to settlement centres), BA 255 (all municipalities). AT (2095), BE (565), AL (98), AD (21) were already complete at municipality level.
Villages were added afterwards with `add_villages.py` (open-admin-data + yurukov): BG 5218 places in total, AZ 4625, AL 142 (administrative units; most share the municipality centre name and were skipped as the same place). AM: 758 places (71 communities + settlements from all-settlement.json; 341 settlements skipped as the same place). Duplicate names get " (Region)" or a number suffix.
BA: region `kanton-8` (West Herzegovina: Grude, Ljubuški, Posušje, Široki Brijeg) added; it copies the Federation rules without 25 Nov (per en.wikipedia Public holidays in BiH; not checked against canton law). Other cantons are not separate.
Limitations: BA cantons are not separate regions (4 regions only); data from third-party open datasets, not verified against official registers.

## Первое сообщение для нового чата (скопируйте целиком)
Продолжаем проект «Super Planner Calendar» (новый репозиторий panaceaun-cmd/super-planner-calendar, приватный; старый проект «Súper Calendario Español» живёт отдельно в panaceaun-cmd/festivos-android). Это один самодостаточный index.html, который используют Android (WebView), iPhone (WKWebView) и Windows (Tauri). Я прикладываю актуальный super-planner-calendar.zip и этот файл. Сначала распакуй архив, прочитай файл HANDOFF_новый_чат.md и работай по правилам из него.

## Правила работы (обязательные)
1. Отвечать по-русски, комментарии в коде писать по-английски.
2. Каждую правку проверять в Playwright; что проверить не удалось (Kotlin не компилируется, Android/Windows на устройстве) — говорить прямо.
3. Менять ТОЛЬКО то, что просят.
4. Новые тексты интерфейса — сразу на все 50 языков (переводы делать субагентами).
5. После каждой правки сразу присылать обновлённые файлы и архив проекта super-planner-calendar.zip.
6. В каждом ответе присылать ВСЕ файлы, которые нужно заменить на GitHub (никаких «из прошлого сообщения» и «есть в архиве»).
7. Для GitHub давать только прямые кликабельные ссылки (ветка main, не проверены), без путей со стрелками:
   - index.html: https://github.com/panaceaun-cmd/super-planner-calendar/upload/main/app/src/main/assets
   - Kotlin: https://github.com/panaceaun-cmd/super-planner-calendar/upload/main/app/src/main/java/com/festivosespana/app
   - манифест: https://github.com/panaceaun-cmd/super-planner-calendar/upload/main/app/src/main
   - workflows: https://github.com/panaceaun-cmd/super-planner-calendar/upload/main/.github/workflows
8. В самом конце каждого ответа, под файлами, писать дату и время написания ответа (Мадрид).

## Устройство проекта
- Страница: app/src/main/assets/index.html (копия лежит в корне архива как index.html). База = s177 старого приложения + переименование (новая надпись-картинка в шапке, новые идентификаторы).
- Android: app/src/main/java/com/festivosespana/app/ — MainActivity.kt (мост AndroidBridge), NotificationScheduler.kt, ReminderReceiver.kt, NotifActionReceiver.kt, HolidayWidget.kt, InstallResultReceiver.kt и др.
- Windows: Tauri, workflow build-windows.yml. Android: build-aab.yml (qa-APK и AAB для Google Play), tests.yml (20 проверок, tests/run_tests.py).
- Переводы: таблица I18N на 50 языков внутри index.html + дополнения вида X_TR; файлы для носителей — translations-review/*.csv.
- Версия приложения: 1.<номер сборки GitHub>.

## Что сделано в последних правках
- Фон по умолчанию (пляж, светлость 80%), тёмная тема с автозатемнением, подложки под текстом и заголовками, подложка вокруг каждого месяца в «Год».
- Предупреждение «Это прошедшее время»; повтор «Ещё один раз» (цепочка), повтор «каждые N дней».
- Шаблоны напоминаний, возраст именинника, заметки к данным, резервная копия, диагностика, виджет, «Мосты и рабочие дни» внутри «Планирование».
- «Отложить 10 мин» и «Готово» в уведомлении на 50 языках.
- Кнопка «🔄 Обновить приложение» (Android: проверка + автопроверка при запуске + PackageInstaller; Windows: скачивание Setup.exe; браузер: перезагрузка).
- Кнопка «➕ Добавить дополнительное время срабатывания» (напоминания, разделы праздников, один праздник, планирование; до 12 доп. времён).

## Выбор страны (сделано)
- При первом запуске после выбора языка показывается окно «Выберите страну» (51 страна: вся Европа, Украина, США; поиск, флаги, названия на языке приложения через Intl.DisplayNames). Выбор можно менять в «Настройках» (под выбором языка). Сохраняется в prefs.__country (по умолчанию ES), prefs.__countryAsked.
- Для Испании дальше открывается прежнее окно выбора города; для остальных стран оно пропускается.
- Пока ДАННЫЕ есть только по Испании: для других стран показывается пометка «праздники и города для погоды добавляются постепенно, пока показаны данные Испании». Строки ctry_* лежат в CTRY_I18N (50 языков, автоперевод субагентом, носителями не проверены; сомнения: eu, hy, ka, sw, pa, tl).
- Страны: код ISO в массиве COUNTRIES, английские названия-запасные в CTRY_EN.
- (Австрия уже сделана, см. ниже «Пакеты стран»; остальные страны пока без данных.) Следующий этап: праздники (национальные и региональные, без местных) и список городов для прогноза погоды по каждой стране по очереди. Погода берёт координаты через геокодер OpenStreetMap во время работы, поэтому для городов достаточно названий.

## Перенос функций из festivos-android (2 декабря)
- Из новой версии Súper Calendario Español перенесено: будильник с кнопками «Отложить 5/10/15/30» и красной «Выключить» (index.html, 50 языков), повтор будильника каждые 10 минут, диагностика обновления («[404, ...]» после сообщения об ошибке, поиск релиза с .apk/.exe, если тега нет), Kotlin: AlarmRingActivity.kt (новый экран будильника), NotifActionReceiver.kt, ReminderReceiver.kt, ReminderSound.kt, AndroidManifest.xml (USE_FULL_SCREEN_INTENT + AlarmRingActivity), build-ios.yml (только ручной запуск).
- НЕ перенесено: папка мелодий sounds_tools (эксперименты со звуками, пользователь их не принял), старые файлы Electron в desktop/ (main.js, core.js и др. — в сборке не используются), публикация в отдельный репозиторий обновлений убрана из build-aab.yml/build-windows.yml, основной репозиторий публичный.
- Kotlin не компилировался, на устройствах не проверялся.

## Азербайджан (AZ) — сделан
- `PACK_DATA.AZ` (рядом с AT, перед `let PACK`). Особенности движка (общие для будущих стран): `nativeLang:'az'` (язык исходных названий/текстов), многодневные праздники = отдельные записи с общим `d` (ключ текста), `shift:true` — праздник на субботу/воскресенье переносится на следующий свободный рабочий день (`packShiftList`, `packNatItems`, считается вместе с соседними годами), `sunClosed:false` — воскресенье не «риск закрытых магазинов», правила 'I:f' / 'I:a' (Рамазан, Курбан) принимают смещение дней ('I:f+1'), `capKey` — регион, чья столица даёт погоду по умолчанию, `ralias` — поисковые синонимы регионов.
- Праздники: Yeni il (1–2 янв), Şəhidlər günü (20 янв), Qadınlar günü (8 мар), Novruz (20–24 мар), Faşizm üzərində Qələbə günü (9 мая), Respublika günü (28 мая), Milli Qurtuluş günü (15 июня), Silahlı Qüvvələr günü (26 июня), Anım günü (27 сент), Zəfər günü (8 нояб), Həmrəylik günü (31 дек), Ramazan bayramı и Qurban bayramı (по 2 дня, табличный исламский календарь, ±1 день от решения Управления мусульман Кавказа). Региональных и местных праздников нет.
- Города: 74 района и города республиканского подчинения (названия по-азербайджански, координаты из dr5hn/countries-states-cities-database) + 90 посёлков из той же базы; поиск по английским/русским названиям через синонимы. Неполно: в базе только ~180 населённых пунктов.
- Википедия: az.wikipedia.org; статьи проверены поиском для Yeni il, Novruz, Qurban, Ramazan, Qadınlar günü, Milli Qurtuluş, Silahlı Qüvvələr, Anım, Zəfər; для Şəhidlər, 9 мая, Respublika, Həmrəylik ссылка на обзорную статью о праздниках Азербайджана.
- Тексты на 50 языках — машинный перевод, носителями не проверены (az-тексты написаны мной).

## Албания (AL) — сделана
- `PACK_DATA.AL` (рядом с AT и AZ, перед `let PACK`), `nativeLang:'sq'`, `shift:true` (праздник в субботу или воскресенье переносится на ближайший свободный рабочий день: суббота → понедельник, воскресенье → понедельник или вторник, как в сводках официальных календарей), `sunClosed:false`, `capKey:'tirane'`.
- Праздники (15 дней в год): Viti i Ri (1–2 янв), Dita e Verës (14 мар), Sulltan Novruzi (22 мар), Pashkët Katolike (E+0), Pashkët Ortodokse (правило 'O+0' — новое в движке: православная Пасха по юлианскому календарю, функция `orthodoxEaster`), 1 мая, Fitër Bajrami ('I:f'), Kurban Bajrami ('I:a'), Dita e Shenjtërimit të Shenjt Terezës (5 сен), Dita e Alfabetit (22 ноя), Dita e Pavarësisë (28 ноя), Dita e Çlirimit (29 ноя), Dita Kombëtare e Rinisë (8 дек), Krishtlindjet (25 дек). 8 марта и 19 октября в официальных сводках как выходные не значатся и не добавлены.
- Исламские праздники: табличный календарь; в 2026 году совпал с официальными датами (20 марта и 27 мая), в другие годы возможен сдвиг на ±1 день относительно решения Мусульманской общины.
- Места: 12 округов (qark) как «регионы», 61 муниципалитет (реформа 2015) + ещё 37 городов и посёлков, 98 мест с координатами. Источник посёлков: dr5hn/countries-states-cities-database; муниципалитеты и координаты центров сверены по списку; Belsh, Cërrik и Prrenjas — координаты вписаны вручную.
- Местных праздников нет: официальных городских выходных в Албании не нашёл, не выдумывал. Дополнительных дней закрытых магазинов тоже нет (`shop:[]`): воскресенье не выходной, остальное покрывают праздники.
- Википедия: sq.wikipedia.org. Статьи найдены поиском для Dita e Verës, Nevruzi në Shqipëri, Dita e Çlirimit, Dita e Alfabetit të Gjuhës Shqipe, Dita e Pavarësisë (Shqipëri), Dita Ndërkombëtare e Punëtorëve, Bajramet; для остальных праздников ссылка ведёт на обзор «Lista e festave në Shqipëri».
- Тексты на 50 языках — машинный перевод, носителями не проверены (sq-тексты написаны мной).
- Работа лежала в `/home/claude/al/` (make_source.py, make_cities.py, build_pack.py, patch_al.py, validate.py): при новом сборе повторить `build_pack.py`, затем `patch_al.py`.

## Андорра (AD) — сделана
- `PACK_DATA.AD` (после AL, перед `let PACK`), `nativeLang:'ca'` (каталанский), `shift:false` (праздник в выходной НЕ переносится — так в официальных календарях Андорры), `sunClosed:false`, `capKey:'andorra-vella'`, новый флаг пакета `keepSunday:true` (приходской праздник в воскресенье остаётся в списке; в других пакетах такие дни по-прежнему отбрасываются).
- 14 национальных дней: Cap d'Any, Reis, Carnaval (понедельник, 'E-48'), Dia de la Constitució (14 мар), Divendres Sant, Dilluns de Pasqua, Festa del Treball, Dilluns de Pentecosta ('E+50'), Assumpció, Mare de Déu de Meritxell (8 сен), Tots Sants, Immaculada, Nadal, Sant Esteve. Сверено по сводке правительственного указа на 2026 год, календарю Генерального совета и сайтам-справочникам.
- 7 приходов = «регионы»: Andorra la Vella, Canillo, Encamp, Escaldes-Engordany, La Massana, Ordino, Sant Julià de Lòria; 21 населённый пункт (первые 9 из базы dr5hn, остальные деревни с приблизительными координатами ±1–2 км, вписаны вручную).
- Приходские праздники (`tier:'regional'`, `st` = список приходов, правила в `regRules`): взяты только даты, подтверждённые минимум двумя источниками, у Escaldes-Engordany — по официальному решению коммуны на 2026 год. ИСТОЧНИКИ РАСХОДЯТСЯ (особенно Encamp, Canillo, La Massana, Ordino): даты фиест в других годах приняты теми же числами; Canòlich принят как последняя суббота мая (N:5:5:5), Festa Major Andorra la Vella — первый понедельник августа (N:8:0:1). Нужна сверка с декретами коммун, когда они выйдут (e-e.ad и сайты коммун).
- Для Encamp сознательно оставлен только Sant Roc (16 авг): даты его Festa Major в источниках не совпали. Деревенских праздников (Sispony, Pal и др.) нет.
- Википедия: ca.wikipedia.org; подтверждены поиском Diada de Meritxell, Aplec de la Mare de Déu de Canòlich, Cavalcada de Reis, Les Escaldes i Engordany; Carnaval/Divendres Sant/Pasqua/Pentecosta/Nadal — стандартные названия, не открывались; остальные ссылки ведут на «Festes laborals als Països Catalans».
- Тексты на 50 языках — машинный перевод, носителями не проверены (ca-тексты написал я).
- Работа лежала в `/home/claude/ad/` (make_source.py, build_pack.py, patch_ad.py, validate.py).

## Армения (AM) — сделана
- `PACK_DATA.AM` (после AD, перед `let PACK`), `nativeLang:'hy'`, `shift:false` (праздники в выходной не переносятся; правительство переносит рабочие дни отдельными решениями, они не учтены), `sunClosed:false`, `keepSunday:true`, `capKey:'yerevan'`.
- 11 нерабочих дней по официальному календарю правительства (hartak.am): 1 и 2 янв, 6 янв (Рождество), 28 янв (День армии), 24 апр, 1 мая, 9 мая, 28 мая, 5 июля, 21 сент, 31 дек. 8 марта, 7 апреля и 27 января (новый День памяти, закон 2026 года) — памятные дни, не выходные: в пакет не вошли. Источники расходятся (часть сайтов считает 8 марта и 27 января выходными), я взял официальный список правительства.
- 11 областей (марзов), 319 населённых пунктов из базы dr5hn (латиница, апострофы убраны; повторяющиеся названия получили приписку области, известный город оставлен без неё). Армянские названия и русские — только в алиасах для крупных городов.
- «Дни областей» (марзов): 11 праздников-суббот осенью (`tier:'regional'`, `obs:true`). Новое в движке: флаг `obs` — это памятная дата, не выходной, поэтому она не создаёт риск закрытых магазинов (`closedRisk` учитывает только праздники без `obs`). Даты 2026 подтверждены (12.09 Гегаркуник, 19.09 Ширак, 26.09 Армавир, 3.10 Арарат, 10.10 Ереван, 17.10 Арагацотн, 24.10 Лори, 31.10 Тавуш, 7.11 Сюник, 14.11 Котайк, 21.11 Вайоцдзор); правило для других лет ВЫВЕДЕНО из 2026 (n-я суббота месяца, `N:м:5:n`). В годы, где в октябре 4 субботы, Тавуш совпадёт с Лори. Нужна сверка с правительственным решением.
- Википедия: hy.wikipedia.org; подтверждены поиском обзор «Հայաստանի տոների և հիշատակի օրերի ցանկ», «Հայոց ցեղասպանություն», «Հայաստանի անկախության տոն»; остальные праздники ведут на обзор.
- Армянские тексты (hy) — машинный перевод, названия праздников на армянском написал я; носителем не проверены.
- Работа лежала в `/home/claude/am/` (make_source.py, make_cities.py, build_pack.py, patch_am.py, validate.py).

## Босния и Герцеговина (BA) — пакет страны

- Пакет `PACK_DATA.BA`: 4 региона — `fbih` (Федерация БиГ), `kanton-10` (Герцегбосанский кантон: Ливно, Томиславград, Гламоч, Дрвар, Босанско-Грахово, Купрес), `rs` (Республика Сербская), `brcko` (округ Брчко); 237 населённых пунктов (база dr5hn + Купрес, Посушье, Крешево, Калесия вручную). Родной язык `hr` (боснийского среди 50 языков нет), названия праздников — на боснийском (латиница). Праздники по образованиям: `tier:'regional'`, всё в пределах `regRules`.
- Для всех: Новый год 1–2 января и Праздник труда 1–2 мая (выходные), но перенос с воскресенья на понедельник разный: Федерация — нет; РС — только второй день; Брчко — любой день. Флаг `mv:1` у правила (4-й элемент `regRules`) = «воскресенье → понедельник» (в 2026 — также через `packMvDate`); работает и при `keepSunday:true`.
- Федерация и Кантон 10: 1 марта (День независимости; в 2026 воскресенье → 2 марта по решению правительства Федерации, в другие годы перенос не подтверждён, но заложен `mv:1`), 25 ноября. РС: 9 января (День Республики), 9 мая, 21 ноября. Брчко: 8 марта (воскресенье → следующий рабочий день, 9 марта 2026).
- Религиозные дни — только для верующих (`obs:true`, не «закрытые магазины»): православные (Бадний дан, Рождество, Страстная пятница, Пасха Вс+Пн), католики (Бадний дан, Рождество, Страстная пятница, Пасха Вс+Пн), мусульмане (Рамазански и Курбан-байрам, 2 дня). В округе Брчко по списку Paragraf — по одному дню (Рождество, Пасхальный понедельник, первый день байрама).
- Кантон 10, 26 марта (День Герцегбосанского кантона): нерабочий день для администрации и учреждений кантона по решению скупщины на 2025 год; на другие годы решение принимается заново — показан как `obs:true`.
- Даты байрамов — табличные (`islamicFeast`), могут отличаться на 1 день от объявления Исламской общины.
- Движок: `packMvDate()` и ветка `r[3]===1` при `keepSunday` в genYear.
- Источники: Paragraf (neradni dani FBiH 2026, закон о праздниках РС и Брчко, Brčko 2026), BosnaInfo/Hercegovina.info (сводки 2026), N1 (закон о Дне РС 2016), opcinakupres.ba (кантон 10), bs.wikipedia («Praznici i blagdani u Bosni i Hercegovini»).
- Ограничения: переводы на 48 языков машинные; других кантональных и муниципальных выходных (Dan općine, Dan grada) подтвердить не удалось, поэтому не добавлены (6 апреля в Сараеве — памятная дата, выходным не подтверждён); база городов неполная (237 мест, часть — сёла); другие кантоны не выделены, так как их общих отличий от Федерации не найдено; Википедия — только общая статья.
- Тест 15 в `tests/run_tests.py`.

## Болгария (BG) — пакет страны

- Пакет `PACK_DATA.BG`: родной язык `bg`, 28 областей (27 + София-град), 297 населённых пунктов (названия латиницей, кириллица и русские названия — в алиасах для крупных городов), 15 праздников.
- Выходные (с переносом `shift:true`): Нова година 01-01, 3 марта, Велики петък/Велика събота/Великден/Великденски понеделник (правила `O-2`, `O-1`, `O+0`, `O+1`, флаг `fix:true` — пасхальные дни не переносятся), 1 мая, 6 мая (Гергьовден), 24 мая, 6 сентября, 22 сентября, 24 декабря, 25–26 декабря.
- Перенос по Кодексу труда (чл. 154): если праздник (кроме пасхальных) выпал на субботу/воскресенье, выходным становится первый следующий рабочий день; цепочка переносов считается по порядку. Проверено: 2026 — 24 мая → 25 мая, 6 сентября → 7 сентября, Рождество 26 декабря → 28 декабря; 2027 — 1 мая (суббота, совпало с Великой субботой) → 4 мая.
- 1 ноября (Ден на народните будители) — официальный, но не выходной: `obs:true`, не переносится.
- Движок: добавлены флаги `fix` (дата не переносится и занимает день) и `obs` для национальных дней в `packNatItems`/`packShiftList`; необязательный 5-й элемент правила региона (и поле `cities` у праздника) — список городов региона, которые отмечают день.
- Варна: 15 августа (Успение) — решение общинного совета, нерабочий день для города Варна (подтверждено на 2025 год; решение принимается заново). Добавлен как `obs:true` только для города Varna (не для всей области). Остальных подтверждённых местных выходных в Болгарии не найдено; «дни общин» (напр. 17 сентября в Софии) выходными не являются и не добавлены.
- В 2027 году сайт officeholidays показывает «замещающие» дни 26 мая и 8 сентября и 2 января — законом это не подтверждено, поэтому не использовано.
- Источники: Кодекс труда (цитаты через kik-info.com, trudipravo.bg), gov.bg, bg.wikipedia («Официални празници в България»), varnacouncil.bg; города — база dr5hn (названия «Obshtina X» объединены с городами; Шумен-область дополнена вручную: Veliki Preslav, Novi Pazar, Kaspichan).
- Ограничения: переводы на 48 языков машинные, не проверены носителями; точные годы введения Страстной пятницы/Бъдни вечер как выходных в текстах не указаны; список населённых пунктов — то, что есть в базе dr5hn (не все сёла).
- Тест 14 в `tests/run_tests.py`.

## Бельгия (BE) — пакет страны

- Пакет `PACK_DATA.BE`: 10 общенациональных выходных (Nieuwjaar, Paasmaandag, Dag van de Arbeid, O.L.H. Hemelvaart E+39, Pinkstermaandag E+50, Nationale feestdag 21.07, O.L.V. Hemelvaart 15.08, Allerheiligen, Wapenstilstand 11.11, Kerstmis), 12 регионов (10 провинций + Брюссель + Остбельгия), 565 муниципалитетов с координатами.
- Праздники сообществ и регионов добавлены как наблюдаемые даты (`obs:true`, не выходной и не «закрытые магазины»): 8 мая — Брюссель; 11 июля — Фламандское сообщество (5 фламандских провинций); 3-е воскресенье сентября (`N:9:6:3`) — Валлония и Остбельгия; 27 сентября — Французское сообщество (5 провинций Валлонии + Брюссель); 15 ноября — Германоязычное сообщество (Остбельгия). Это выходные только для служащих соответствующих администраций и школ.
- `shift:false` (в Бельгии праздники на выходные не переносятся законом), `sunClosed:true`, `keepSunday:true` (праздник в воскресенье остаётся виден).
- Официальных местных (муниципальных) праздников в Бельгии нет — кермессы и т. п. не добавлены.
- Источники: границы/координаты/названия муниципалитетов — BeST (FPS BOSA, CC BY 4.0) через репозиторий lekoala; даты — официальные списки и nl.wikipedia («Feestdagen in België»).
- Ограничения: переводы на 47 языков машинные, носителями не проверены; названия статей Википедии проверены частично; замена выходных (когда праздник выпал на субботу/воскресенье) определяется работодателем — в приложении не отражается.
- Тест 13 в `tests/run_tests.py`.

## Пакеты стран (Австрия сделана)
- Данные страны лежат в index.html в `PACK_DATA` (перед `const HOLIDAYS`). Для страны с пакетом при старте ЗАМЕНЯЮТСЯ испанские массивы: HOLIDAYS, REGIONAL_HOLIDAYS, REGIONS, CITY_HOLIDAYS, REG_RULES, CITY_GEO, WX_CAPITALS, BIG_LIST (этапы A, B, C и D в коде, ищи `country pack`). Выбор страны хранится в `prefs.__country`; при смене Испания ⇄ пакет страница перезагружается (`ctrySave`).
- Австрия (AT): 13 государственных праздников + 6 земельных (Josefstag, Florianitag, Rupertitag, Kärntner Volksabstimmung, Martinstag, Leopolditag) по 9 землям, все 2095 общин (Statistik Austria, GKZ) с координатами для погоды: координата = центр площади общины (посчитан по границам из GitHub ginseng666/GeoJSON-TopoJSON-Austria, список общин из bresu/oe_gemeinden), у больших горных общин (напр. Sölden) она может быть в стороне от посёлка. Одноимённые общины подписаны землёй, «St.» ищется и как «Sankt». Без местных (муниципальных) праздников (в Австрии их по закону нет: Feiertagsruhegesetz федеральный, земельные дни только для земли), раздел «Местные» для пакетов скрыт.
- Дни «Риск закрытых магазинов» для пакета: воскресенья + все праздники + дни из `PACK.shop` (правила года: 'MM-DD' или 'N:месяц:день_недели:номер', напр. 'N:5:0:1' — первое воскресенье мая; для AT это 24.12 и 31.12). Только в календаре (круг), напоминания раздела «Риск» эти дни пока не знают (нужны тексты на 50 языках).
- Правила дат: 'MM-DD', 'E±n' (от католической Пасхи) или 'O±n' (от православной). Земельный праздник в воскресенье не переносится и не показывается. Страстная пятница, Heiligabend и Silvester намеренно не включены (в Австрии не выходные для всех).
- Тексты: названия и описания (short/history/celebrate) на 50 языках, машинный перевод, носителями не проверены. «Австрийская Википедия» = de.wikipedia.org (отдельной австрийской нет).
- Чтобы добавить страну: добавь объект в PACK_DATA (структура как у AT: states, caps, hols, names, desc, wiki, regRules, cities, big, wikiHost/wikiLabel/wikiLang). Тесты: пункт 8 в tests/run_tests.py.

## Вид «День»
- Нажатие на строку времени (и на событие) в сетке дня открывает «Новое напоминание» с этим часом даже когда есть прогноз погоды (раньше при наличии прогноза нажатие уходило в окно погоды). Погода открывается с полоски прогноза, с даты и со строки «весь день». Проверка есть в tests/run_tests.py (п. 6).

## Идентификаторы нового приложения (отличия от старого)
- Название: Super Planner Calendar. Android applicationId: com.superplanner.calendar (Kotlin-пакет com.festivosespana.app оставлен как namespace — так безопаснее, код не менялся).
- Windows: identifier com.superplanner.windows, SuperPlannerCalendar.exe, установщик Super-Planner-Calendar-Windows-Setup.exe, новый AppId Inno Setup. iPhone: com.superplanner.calendar.
- Автообновление читает релизы прямо из panaceaun-cmd/super-planner-calendar (репозиторий ПУБЛИЧНЫЙ, отдельный репозиторий обновлений не нужен).
- Имена файлов сборки: Super-Planner-Calendar-Android.apk / -GooglePlay.aab / -Windows-Setup.exe / -iPhone.ipa.
- Хранилище данных у приложения своё (отдельное от старого): напоминания и настройки старого приложения сюда сами не переходят (переносить через «Резервная копия» / «Поделиться»).

## Первые шаги на GitHub (один раз)
1. Создать репозиторий super-planner-calendar (публичный, так работает автообновление): https://github.com/new
2. Загрузить в него все файлы из архива.
3. Секрет UPDATES_TOKEN и репозиторий super-planner-updates больше НЕ нужны.
4. Для Google Play — 4 секрета подписи (KEYSTORE_BASE64, KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD), НОВЫЙ ключ именно для этого приложения.

## Открытые вопросы
0. Новый этап: добавлять праздники стран Евросоюза и Америки (по странам, по официальным источникам, по правилам для любых лет). Сейчас в приложении только Испания; выбор страны в интерфейсе ещё не сделан.
1. Автообновление работает только пока super-planner-calendar публичный (Settings → Change visibility).
2. Kotlin (PackageInstaller, виджет, диагностика, резервная копия, «Отложить») не компилировался и не проверялся на телефоне. Результат последней сборки Android неизвестен — нужно посмотреть вкладку Actions: https://github.com/panaceaun-cmd/super-planner-calendar/actions
3. Установка без вопроса возможна только на Android 12+ и если приложение уже ставилось этим способом; иначе система один раз просит подтвердить. Windows-программа сама себя обновить не может.
4. Дополнительные времена напоминаний не входят в резервную копию.
5. Автоперевод не проверен носителями языков.
6. Местные праздники 2027 для части городов не опубликованы; Rust-код сохранения окна Windows не компилировался.

## Hungary (HU) — 4 Dec 2026
- `PACK_DATA.HU` (after GB, before `let PACK`): `nativeLang:'hu'`, `shift:false` (weekend holidays are not moved; bridge days / working Saturdays are fixed by yearly decree and are NOT included), `sunClosed:false`, `keepSunday:true`, `capKey:'budapest'`, `wikiHost:'hu.wikipedia.org'`.
- 20 regions (19 vármegye + Budapest), 3155 places: all 3154 settlements of the KSH gazetteer (Helységnévtár 2026, `IrszHnk`) with coordinates from the open `hungarian-settlements` list; Budapest is one place (its 23 districts are search aliases). Six places had no coordinates (Halastó, Kápolna, Kék, Korlát, Köröm, Terem) and sit at the centre of their district (approximate).
- 63 holiday entries in 60 groups: 14 days off by law (1 Jan, 15 Mar, Good Friday, Easter Sun/Mon, 1 May, Pentecost Sun/Mon, 20 Aug, 23 Oct, 1 Nov, 24/25/26 Dec), 27 national observances (`obs`), 19 local observances (`cities`, e.g. Debrecen city day, Busójárás in Mohács on Carnival Sunday = Easter−49, Hollókő Easter, Sopron Day of Loyalty). Hungary has no municipal public holidays: local days are observances only. Local dates come from city sites; Pécs, Szolnok, Székesfehérvár, Mohács battle, Győr St Ladislaus are only medium confidence.
- Advent = four rules `B:12-04:0`, `B:12-11:0`, `B:12-18:0`, `B:12-25:0` (Sunday strictly before the date).
- Texts in 50 languages, machine-made and then reviewed by language by independent passes. Wikipedia titles checked only as search results (the proxy blocks hu.wikipedia.org); several holidays use the list page `Magyarországi_ünnepek_és_emléknapok_listája` or a related article.
- Tests: section 18 in `tests/run_tests.py`.
- iPhone workflow `build-ios.yml` is now manual only (`workflow_dispatch`).

## Germany (DE) — 7 Dec 2026
- `PACK_DATA.DE` (after HU, before `let PACK`): `nativeLang:'de'`, `shift:false`, `sunClosed:true`, `keepSunday:true`, `capKey:'berlin'`, `wikiHost:'de.wikipedia.org'`. Tests: section 19 in `tests/run_tests.py`. IMPORTANT: the page that tests and the app read is `app/src/main/assets/index.html` (the root `index.html` is an identical copy; keep both equal).
- 16 states, 12074 places: 10759 official municipalities (Gemeinden, with population, AGS key and coordinates from zauberware matched by AGS5+name) plus about 1315 extra places (former municipalities and villages from an unofficial dataset). 84 places have only an approximate position (Kreis centroid). Berlin districts are not separate places.
- 70 holiday entries in 56 groups: 9 federal days off (New Year, Good Friday, Easter Monday, 1 May, Ascension E+39, Whit Monday E+50, 3 Oct, 25/26 Dec), state days off by state (Epiphany BW/BY/ST, Women's Day BE/MV, Corpus Christi BW/BY/HE/NW/RP/SL plus 11 Saxon and (observance) Thuringian places, Assumption SL/BY, World Children's Day TH, Reformation Day BB/HB/HH/MV/NI/SN/ST/SH/TH, All Saints BW/BY/NW/RP/SL, Repentance Day SN = `B:11-23:3`, Easter/Whit Sunday BB), 49 observances (Rosenmontag, Mother's Day, Advent x4 as `B:12-04/11/18/25:0`, Volkstrauertag, Totensonntag, daylight-saving days, etc.), 8 local entries (Augsburger Friedensfest 8 Aug in Augsburg as day off, Oktoberfest `B:09-23:6` in München, Christkindlesmarkt in Nürnberg, Kieler Woche, Wäldchestag in Frankfurt, Leipzig 9 Oct, Dresden 13 Feb).
- Texts in 50 languages: machine-made, then reviewed by independent passes (about 240 corrected entries in the main texts plus about 35 in the local-festival texts; mostly terms and naturalness, a few wrong holiday names, no wrong dates found); en/ru written by hand. Not checked by native speakers.
- Known gaps (not guessed): the Thuringia Corpus Christi list was not found (shown as an observance only); Saxony Corpus Christi only for the 11 municipalities of the 1993/95 ordinance, mapped by name; Bavarian Assumption is shown Bavaria-wide (Protestant-majority municipalities are an exception, no official list found); Good Friday / "stille Feiertage" restrictions are only described; local city festivals are observances of medium confidence (Kieler Woche rule from the 2026 dates only) and many cities have none.
- Wikipedia titles on de.wikipedia.org were checked only through search results; some fall back to `Gesetzliche_Feiertage_in_Deutschland`; Oktoberfest and Nürnberger_Christkindlesmarkt are unverified.

## Timer pop-up (Android) — 7 Dec 2026
- A timer of the clock panel (id `tmr_…`) now rings like an alarm clock: `ReminderReceiver` treats `tmr_` ids as alarms (full-screen pop-up over the lock screen, screen wake-up, same notification category) and `AlarmRingActivity` shows the same window (snooze 5 / 10 / 15 / 30 minutes or switch off) with the word "Timer" on top (`AlarmRingActivity.timerLabel()`, 50 languages = the page's `clk_timer`) and the icon ⏲. A snoozed timer keeps the `tmr_` prefix (`~snz`), so the next ring is again the pop-up. The timer's own melody is unchanged (only alarms default to Spanish vibe).
- Needs the same permissions as the alarm ("Display over other apps" / "Full-screen notifications"); the hint with the "Allow" button is only shown in the alarm list.
- Windows is unchanged (no full-screen window there). Kotlin was not compiled; checked by tests/run_tests.py section 20 (tmr_ handling, 50 languages equal to the page, brackets balanced).

## Reminder pop-up (Android) and bigger pop-up (Windows) — 7 Dec 2026
- Android: EVERY reminder (own reminders, plans, sections, holiday reminders, snoozed and repeated ones) now opens the full-screen window `AlarmRingActivity` (also over the lock screen, screen wakes for 60 s): the whole text of the title (and note) on top in a ScrollView, buttons snooze 5/10/15/30, "Open" (opens the reminder in the app like a tap on its notification; only for reminders, not for alarms/timers) and "Switch off". `ReminderReceiver` passes `body`, `openId`, `openDate`; a tap on the notification of a reminder still opens the app, a tap on an alarm/timer notification opens the window. The window is a single instance with `onNewIntent`: a second reminder that rings while it is open replaces the text (the first stays in the notification shade). Word "Open" in 49 languages (`AlarmRingActivity.openLabel()`, plain UI words written by me, not checked by native speakers). Needs the same permissions as the alarm window (Display over other apps / Full-screen notifications).
- Windows: reminder pop-ups (`alert.html` in `windows-app.bundle`) are bigger (width max(480, screen/3.6), height max(300, screen/3.2)) and show the whole text: line limits removed, larger fonts, the card scrolls for a very long text. Checked only as a page in Playwright (Chromium), not in the Windows program.
- Tests: sections 20 and 21 of `tests/run_tests.py` read the Kotlin sources.

## Vibration switch, silent mode in alarms/timers, "Paradise vibes" — 7 Dec 2026
- The built-in melody `spanish_vibe` is shown as **Paradise vibes** (only the label: `SND_BUILTIN`, the alarm default name and the label of already saved melodies; the file name `spanish_vibe.ogg` and the Kotlin/Windows keys stay). It is still the default melody of an alarm.
- New switch "Vibration" (key `sec_vib`, 50 languages, `VIB_TR`) directly under the "Reminders of this section" switch in: section settings, own reminder form, plan form, cycle settings, single-reminder edit of a section; in the alarm and timer forms it stands above the melody menu together with the "🔇 Silent mode" box (new in alarms and timers).
- Data: `vib` (undefined / true / false) next to `silent` in reminders, plans, sections (`prefs.__sec[id].vib`), item overrides (`prefs.__itemSet[...].vib`), alarms (`CLK.alarms[].silent/vib`) and timers (`CLK.timers[].silent/vib`). Default = vibrates; an OLD silent reminder (vib undefined) keeps not vibrating (`vibOn()`).
- The Android app reads it from the END of the id (`idSfx()`): `""` = vibrates (normal), `~nv` = no vibration, `~q` = silent without vibration (the old rule), `~v~q` = silent but vibrates. `ReminderReceiver` picks the notification channel by this (`festivos_reminders_v2` vibrates, `festivos_reminders_silent` does not; the app plays the sound itself unless the id ends with `~q`). Snoozed ids keep the markers (`NotifActionReceiver`). Every cancel loops over `ID_SFXS = ['', '~q', '~nv', '~v~q']`. Windows ignores `~v`/`~nv` (no vibration) and still reads `~q` at the end.
- On a PC/Windows the switch is shown but has no effect; a silent alarm/timer also rings without sound in the page.
- Tests: section 22 of `tests/run_tests.py`.

## Permission "Display over other apps" asked at the first start — 7 Dec 2026
- Android cannot grant "Display over other apps" (`SYSTEM_ALERT_WINDOW`) or, on Android 14+, "Full-screen notifications" to an app at install time (only the user can switch them on; an app installed from a file or updated through the in-app "Обновить" button gets neither automatically). So the page asks ONCE (`prefs.__overAsked`) 4 s after the first start, after the country and place are chosen (`overAskTick` / `overAskNow` in index.html): a dialog with one "Разрешить" button per missing permission that opens that very settings page of the app. Texts reuse `alm_over_note`, `alm_fsi_note`, `alm_over_btn` (50 languages; they speak about the alarm). Existing users see the dialog once after the update. The notes with the button in the alarm list stay.
- Tests: section 23 of `tests/run_tests.py`.

## Greece (GR) — 7 Dec 2026
- Pack `PACK_DATA.GR` (about 3.6 MB) before `let PACK = null;` in index.html (both copies: root and `app/src/main/assets`). 13 regions (periferies), 13,584 places (ELSTAT settlements), 96 holidays (13 national days off, the observances, 64 regional/local), names and texts in 50 languages, links to el.wikipedia.org.
- New rule `T:MM-DD` in `ruleDate`: the fixed date, but if it falls on or before Orthodox Easter, it moves to Easter Monday (St George on 23 April). Used for St George.
- Orthodox Easter rule `O±n` was already there; Clean Monday (O-48), Good Friday (O-2), Easter Monday (O+1), Holy Spirit Monday (O+50) are days off. Greece does not move holidays off weekends.
- Local patron-saint days: the list of places is in `regRules`; 7 March (Dodecanese), 21 May (Ionian Islands), 20 May (Battle of Crete) are observances, not days off.
- Disclosures (not verified): coordinates of about 4,300 settlements are approximate (median of the municipality / OSM prefix); names were modernised by rules plus a manual list (aliases keep the ELSTAT forms); local holidays come mostly from eortologio.gr/Wikipedia and only some were checked against a second source; Tilos is missing from the city data; the el.wikipedia titles were checked only through search results (several broad fallbacks, e.g. Δωδεκάνησα); the translations are machine-made and reviewed by agents, not by native speakers; Kotlin/phone not tested.
- Tests: section 24 of `tests/run_tests.py`.

## Ignored reminders ring again like an alarm — 7 Dec 2026
- Default of the settings melody is now "again every 10 minutes, up to 100 times" (before: once). A reminder that is not snoozed, not opened in the app and not switched off rings again (sound + full-screen window / pop-up) until the user reacts. Snooze, "Switch off" / "Done" and opening the app stop the repeats (Android `ReminderRepeat.cancelAll`; Windows `cancelRepeats`; the ✕ of the Windows pop-up now stops them too).
- Changed: `ReminderSound.kt` (`DEF_REP`, `DEF_GAP`), page `SND_G`, `windows-app.bundle` (`soundSettings`, `alert.js`). A user who saved other values in the sound settings, or a reminder with its own melody setup, keeps them (set "Repeat" to 1 to get the old behaviour). Android/Windows behaviour is not tested on a device; the tests (section 25) read the sources.

## Default volumes — 7 Dec 2026
- Reminder beep (settings melody): 20 % (before 80 %). Alarm clock without its own melody: "Paradise vibes", 50 %, fade-in 30 s (before: volume of the settings, no fade). Changed in `ReminderSound.kt`, page (`SND_G`, `sndNorm`, `sndMount`), `windows-app.bundle`.
- A user who already saved a volume keeps it; alarms already saved with their own melody setup keep it. Only new installs / unset values / new alarms get the new defaults. Tests: section 26.

## Ukraine (UA) — 7 Dec 2026
- Pack `PACK_DATA.UA` (about 4.9 MB; index.html grew to about 34 MB) before `let PACK = null;`. 27 regions (24 oblasts, AR Crimea, Kyiv, Sevastopol), 29,732 places (cities, towns, villages, hamlets from the public dataset `vanyabrovary/ua-places`, OSM-based), 53 national entries (11 public holidays of Article 73 incl. Easter/Trinity, the Monday after Easter and Trinity, memorial days, church feasts), 70 local entries; names and texts in 50 languages; links to uk.wikipedia.org.
- `shift: true` (Saturday/Sunday holiday moves to the next working day as in Article 73); Easter and Trinity are `fix` (stay on Sunday) and the Mondays after them are separate days off. Fixed church feasts follow the Revised Julian dates (OCU since 2023); Julian dates only for Epiphany, Christmas.
- Martial law: Article 73 is suspended since 24 Feb 2022, so the holidays are holidays by law but not mandatory days off; each of the 13 day-off texts says so. The days are kept as days off in the app (`obs` false). If the user prefers them as observances, set `obs` for those ids in the pack.
- Place-specific holidays (city day, town day, village day, oblast day) share one text per kind: a holiday id may map to another desc key (string alias); `descFor` follows the alias (new in this version). Names are "<kind>: <place>" (Latin transliteration in non-Cyrillic languages).
- Disclosures: only 70 local days were found (mostly oblast centres and big cities; web search budget ran out; thousands of towns and villages have no entry); several dates have a single source (note in loc_*.json); occupied Crimea dates come from a Russian source; names of Crimean villages stay in Russian (dataset); places missing from the dataset were added by hand (Sievierodonetsk, Novomoskovsk); coordinates are the dataset's; Wikipedia titles confirmed through search results, a few holidays link to a related article; translations machine-made and agent-reviewed, not native.
- Tests: section 27.

## Name days per country — 7 Dec 2026
- Before: the Spanish santoral (`SANTORAL`) was shown in every country. Now `NAMEDAYS[cc]` (`lang`, `fixed` {MM-DD: [names]}, GR also `easter` {offset from Orthodox Easter: [names]}) is used; Spain keeps `SANTORAL`. `namesOfDay(iso)` / `ndLang()` / `ndTable()`; the paragraph is hidden when a country has no table.
- Data: AT, DE, HU and IT (used for the Vatican City) from nameday.abalin.net (MIT, xnekv03/nameday-api, `json/namedays.json`); Greece from alexstyl/Greek-namedays (public domain), the first spelling of each name plus 7 Easter-relative days (names only, truncated stems dropped). Build script was in the working folder (build_nd.py): Abalin ',' split, German/Italian feast names removed or lower-cased.
- No table (block hidden): AZ, AL, AM, BE, BA, GB (no common name-day calendar). Added later (collected from web pages, month by month): BG (143 dates, kik-info.com name-day pages, Cyrillic; Bulgarian name days are naturally sparse), UA (307 of 366 dates, new-style ПЦУ lists from novyny.live, tsn.ua, vikna.tv, obozrevatel, glavred; missing: all January, December except 04/06/25/27/31, 06-26, 02-29 because no page labelled its list as new style). AD: only 13 dates found (not enough), so Andorra has no table (block hidden).
- Caveats: datasets are community-maintained; Greece mixes spellings; Vatican uses the Italian calendar; Easter-relative Greek days only for 7 feasts.
- Tests: section 28.

## Why "ring again" did not fire — 7 Dec 2026 (night)
- Cause: the 100 x 10 min default only applies when no value is stored. Every melody setup saved by an earlier version stored "repeat 1" (Windows `__win_sound` stores the whole object on any volume/fade change; Android `rep` after the timing fields were touched; own melodies of reminders/plans/sections kept `rep:1`), and a stored value beats the default.
- Fix (one-time, then the user's own choice, also 1, is kept): Android `ReminderSound.migrateRepeat` (flag `rep_mig2`, global + own melodies, missing rep in a melody = 100/10); Windows bundle `__win_rep_mig2` (+ defaults 100/10 for missing values); page `sndLegacy` (own melodies without flag `r2` with rep<=1 become 100/10; `sndNorm` stamps `r2:1`).
- Not verifiable here: real phone / Windows PC. Tests: section 29 (code level).

## Georgia (GE) — 8 Dec 2026
- Pack `PACK_DATA.GE` (about 1.1 MB, before `let PACK = null;`), `nativeLang:'ka'`, `shift:false` (Georgian law does not move weekend holidays), `keepSunday:true`, `capKey:'tbilisi'`, wiki host ka.wikipedia.org. Working folder was `/home/claude/ge` (make_cities.py, build_pack.py, patch_ge.py, add_tests.py, source.json, 49 tr_*.json; en/ka sources + 48 machine translations reviewed by agents).
- 13 regions (Tbilisi, Abkhazia AR, Adjara AR, Guria, Imereti, Kakheti, Mtskheta-Mtianeti, Racha-Lechkhumi and Kvemo Svaneti, Samegrelo-Zemo Svaneti, Samtskhe-Javakheti, Kvemo Kartli, Shida Kartli, Tskhinvali region/South Ossetia) and 4,394 settlements (cities, towns, villages) in Georgian script from the ka.wikipedia-based list of the `Samsiani/codeon-georgian-locations` plugin (GPL); names repeated in several municipalities get "(municipality)"; Latin transliteration and Russian forms are in the search aliases. Only 65 places (district centres) have coordinates (dr5hn); the others have `null` and `PACK.cities.forEach` skips them in `CITY_GEO`, the weather then asks Nominatim on demand (needs internet).
- 18 days off (Labour Code art. 30): 1, 2, 7, 19 Jan, 3 Mar, 8 Mar, 9 Apr, Orthodox Good Friday, Holy Saturday, Easter, Easter Monday (Day of Remembrance of the Dead), 9, 12, 17 May, 26 May, 28 Aug, 14 Oct, 23 Nov. 20 observances (`obs`), 13 regional/local observances (Kutaisoba, Phazisoba, Shuamtoba, Dushetoba, Alaverdoba, Lasharoba, Berikaoba, Atengenoba, Kvirikoba, Lelo Burti, Bakhmaro horse race, Epiphany at Paravani, Ekvtimeoba). Places that the list does not contain (mountain festivals) are shown for the whole region.
- Disclosures: government decrees that add days off (e.g. 5–6 Jan 2026) and 2027 transfers are not included; Tbilisoba, Batumoba, Lamproba, Rtveli etc. were skipped (dates conflict or no rule); Georgian names of several observances were written by the research agent (flagged in the research notes); ka.wikipedia titles: 47 of 51 confirmed by search, 11 of them are the closest article, 4 use a Wikipedia search link (bedoba, easter-monday, family-purity, phazisoba); no Georgian name-day calendar exists in open sources, so name days stay hidden; translations are machine-made and agent-reviewed, not native.
- Tests: section 30. Engine change: places without coordinates are not put into `CITY_GEO`.

## Ireland (IE) — 8 Dec 2026
- Pack `PACK_DATA.IE` (about 1.6 MB, before `let PACK = null;`), `nativeLang:'en'`, `shift:false` (Irish law does not move weekend holidays), `keepSunday:true`, `capKey:'dublin'`, wiki host en.wikipedia.org (label «Wikipedia · English»). Working folder was `/home/claude/ie` (make_cities.py, make_source.py, build_pack.py, patch_ie.py, add_tests.py, wiki_ie.json, 49 tr_*.json reviewed by agents).
- 26 counties (Dublin = four Dublin councils merged; Cork and Galway cities inside their counties; Tipperary one county) and 9,662 places with coordinates from Who's On First admin-ie (localities and Dublin neighbourhoods, deprecated ones dropped; 97 places without a county got the county of the nearest place). Same names in one county get "(County, near Town)"; Irish names (1,700+) are search aliases. Glendalough was missing in the data and added by hand. Leitrim and Meath centres are the mean of their places.
- 10 public holidays (Organisation of Working Time Act 1997 + St Brigid's Day since 2023): 1 Jan, St Brigid (new rule `BR` in ruleDate: first Monday of February, 1 Feb when it is a Friday), 17 Mar, Easter Monday, first Monday of May/June/August, last Monday of October, 25 and 26 Dec. No weekend transfer (Christmas/St Stephen on weekends are not moved; employees get a compensating day by law).
- 17 national observances (Nollaig na mBan, Shrove Tuesday, Ash Wednesday, Mothering Sunday E-21, Palm Sunday, Good Friday (not a public holiday), Easter, Easter Rising 24 Apr, Bloomsday, Father's Day, St John's Eve, National Day of Commemoration (second Sunday of July), Lúnasa, Halloween, Christmas Eve, New Year's Eve) and 27 county/local ones: Puck Fair (Killorglin 10–12 Aug), Galway Races (7 days from last Monday of July), Reek Sunday, Knock apparition, Cahirmee Horse Fair, Dublin Marathon, Yeats Day and 18 saints' days of counties/dioceses (Declan, Kevin, Colmcille, Brendan, Finbarr, Colman, Canice, Mel, Ciarán, Mogue, Ita, Munchin, Eunan, Felim, Macartan, Laserian, Ailbe, Fintan, Flannan, Nicholas).
- Disclosures: St Patrick's Day on a weekend is not moved (the Government moved it to Monday 18 Mar 2024 by order); one-off holidays are not modelled; Irish names of holidays were written by the research agent from own knowledge except those confirmed by Wikipedia (Lá Caille, Lá Fhéile Bríde/Pádraig/Stiofáin, Luan Cásca, Lá Bealtaine, the three Lá Saoire names, Lá Nollag, Aoine an Chéasta, Lá Cuimhneacháin Náisiúnta, Rásaí na Gaillimhe); wiki: 36 titles confirmed, 17 closest-article (two, nollaig-na-mban = Little_Christmas and st-flannan = Flannán, unopened); no Irish name-day tradition, so name days stay hidden; county/diocese saint days are church feast days, not days off; translations machine-made and agent-reviewed.
- Tests: section 31.

## App icon — 8 Dec 2026
- New icon (alarm clock, calendar, calculator, microphone on green) made from the picture sent by the user. Android: adaptive icon = artwork (66/108 of the canvas, rounded) on the green background `#2BCF03` (`values/colors.xml`), legacy `mipmap-*/ic_launcher.png` rounded square, `ic_launcher_round.png` circle. Windows: `desktop/assets/icon.png` (256), `tray.png` (32), `desktop/build/icon.ico` (16–256). iOS icon was not changed.

## Denmark (DK) — 8 Dec 2026
- Pack `PACK_DATA.DK` (about 1.5 MB, before `let PACK = null;`), `nativeLang:'da'`, `shift:false` (Danish law does not move weekend holidays), `keepSunday:true`, `capKey:'capital'`, wiki host da.wikipedia.org (label «Wikipedia · Dansk»). Working folder was `/home/claude/dk` (make_cities.py, make_source.py, build_pack.py, patch_dk.py, add_tests.py, wiki_dk.json, nd_final.json, 49 tr_*.json reviewed by agents).
- 7 regions: the five Danish regions (Hovedstaden incl. Bornholm, Sjælland, Syddanmark, Midtjylland, Nordjylland), Faroe Islands and Greenland; 8,025 places (Who's On First admin-dk, admin-fo, admin-gl; deprecated ones dropped; places without a region got the region of the nearest place). Danish, Faroese and Greenlandic names are used as labels, other spellings (Århus/Aarhus, ø→oe, å→aa, Russian forms of the main towns) are search aliases. Eight Faroese towns missing in the data (Klaksvík, Fuglafjørður, Vestmanna, Tvøroyri, Eiði, Sørvágur, Hvalba; Sandavágur was present) were added by hand with approximate coordinates; city-centre coordinates of København, Aarhus, Aalborg, Tórshavn, Nuuk were set by hand (the data centroid was 2–5 km off).
- 10 public holidays (helligdage, same in Denmark, Faroe Islands and Greenland): 1 Jan, Maundy Thursday, Good Friday, Easter Sunday and Monday, Ascension, Whit Sunday and Monday, 25 and 26 Dec. Store Bededag was abolished in Denmark from 2024, so it is NOT a holiday in the Danish regions; it is kept (E+26) as a day off only in the Faroe Islands. No weekend transfer.
- National observances (not days off): Palm Sunday, Ash Wednesday, Fastelavn, Kyndelmisse, 1 May, Constitution Day / Father's Day (5 Jun), Mother's Day, 9 Apr, 4 and 5 May, Valdemarsdag/Genforeningsdag, Sankt Hans, 5 Sep (deployed personnel), J-dag, Allehelgensdag, Mortensaften, Luciadag, Christmas Eve, New Year's Eve, and the royal-family flag days (Frederik X 26 May, Queen Mary 5 Feb, Princess Marie 6 Feb, Margrethe 16 Apr, Isabella 21 Apr, Benedikte 29 Apr, Joachim 7 Jun, Crown Prince Christian 15 Oct).
- Faroe Islands (region faroe): Great Prayer Day (day off), Flaggdagur 25 Apr, Ólavsøkuaftan 28 Jul (observance), Ólavsøka 29 Jul (day off). Greenland (region greenland): Ullortuneq 21 Jun (day off), Solhvervsdag 21 Dec (observance). Local (shown only for the place): H. C. Andersen's birthday 2 Apr (Odense), Roskilde Festival (8 days from the last Saturday of June, Roskilde).
- Name days: `NAMEDAYS.DK` (lang da, 347 of 366 dates) is the traditional almanac list (mostly saints' names) from the name-day calendar of behindthename.com, spellings checked against «Nøgle til Almanakken» (slaegtsbibliotek.dk): 20 misspellings corrected, 286 dates identical to that source, 41 dates still differ in variant spellings or content (e.g. 02-24, 07-16, 10-11, 12-04); 19 dates (holidays and feast days) are empty; 05-31 is unverified. Denmark has no widely used modern name-day tradition, so the list is shown as the almanac list.
- Disclosures: Store Bededag in Greenland is not included (sources conflict whether it is still a holiday); Ullortuneq and Ólavsøka days off are medium-confidence (norden.org summaries differ); Faroese regional festivals (stevna, Jóansøka), Aalborg Karneval, Genforeningen 10 July, Hans Egede day and Greenland 1 May were left out (no stable date rule or single source); no regional or local holidays exist in Danish law, so the local entries are festivals only (three); royal birthdays depend on the current royal family; da.wikipedia titles: 25 confirmed, 14 corrected, 6 use a Wikipedia search link (valdemarsdag, j-dag, store-bededag-faroe, olavsokuaftan, olavsoka, roskilde-festival), lys-i-vinduerne also a search link (no article); Faroese and Greenlandic Wikipedia are not linked; translations machine-made and agent-reviewed, not native (Armenian and Japanese Ólavsøka reading noted by reviewers as least certain).
- Tests: section 32 (301 checks pass).

## Local days, second search wave — 8 Dec 2026
- Request: "not all days of all cities are present, fix in all countries". Inventory of local entries before: UA 70 (of 29,732 places), DK 15, GB 46, GR 64, HU 19, DE 28, IE 35, GE 13, AZ/AL/VA 0.
- Ukraine: 12 research agents were given 1,307 cities/urban-type settlements without a day (targets in /home/claude/ua/tg2_*.json). The shared WebSearch budget (200 calls per turn for all agents together) ran out after the first ~20 searches of each agent; search returns titles only and uk.wikipedia pages cannot be opened by WebFetch. Result: 13 candidates, 6 kept after a source check (Dubrovytsia, Luhansk oblast day, Simferopol, Kamianske, Boryspil, Ananiv; 3 were new, the rest were already present), 7 dropped (single Russian-language or Bulgarian source, low confidence, or no exact rule: Bakhmut, Yalta, Nova Kakhovka, Hlukhiv, Zelenodolsk, Enerhodar, Bolhrad). Pack now has 73 local entries.
- Other countries: not started (same limit). Needs repeated rounds of about 100 searches each; the remaining targets are listed in tg2_*.json for Ukraine.

## Будильник и калькулятор (14 дек 2026)
- Одноразовый будильник (без дней повтора): после срабатывания ползунок сам выключается (`almExpire`, вызывается при старте, каждую минуту и при возврате в приложение), следующим днём больше не звонит. `almSchedule` не переносит прошедший одноразовый будильник на завтра. Включение ползунка заново назначает ближайшую дату. Ползунок остаётся включённым только при выбранных днях недели/повторе.
- Калькулятор: кнопки срабатывают на `pointerdown` (первое касание), последующий `click` игнорируется (защита от двойного нажатия), `touch-action:manipulation`.
- В ruleDate добавлены правила `W:` и `SJ` (подготовка к Исландии).

## Перенос «Планирования» и кнопки календарей (14 дек 2026)
- «Планирование» (галочка `planShow` + кнопка `planBtn`, обёртка `#planRow`) убрано с главной страницы: хранится в скрытом `#planHold` и при открытии меню «Ваши календари» вставляется первой строкой над «Шагомером» (`calMenuRender`). Текст кнопки — новый ключ `pl_long` («Планирование продолжительных событий», 50 языков в `PLAN_I18N`; переводы сделаны мной, не проверены носителями). Нажатие на кнопку включает режим рисования и закрывает меню; панель `#plBar` осталась на главной.
- В меню порядок строк: Планирование → Шагомер → График работы → остальные (меняется только порядок показа, данные не тронуты).
- Кнопка «Ваши календари – …» стоит слева от «Калькулятор» (один ряд с галочкой `calcShow`), текст переносится на 2–3 строки; подпись «Калькулятор» сжимается по ширине (`calcBtnFit`).

## Iceland (IS) — 14 дек 2026
- Пакет `PACK_DATA.IS`: 8 регионов, 304 места, 49 записей (38 национальных, из них 14 нерабочих дней; 7 местных фестивалей), 50 языков (49 + en), `nativeLang:'en'`, wiki `is.wikipedia.org`. Тесты — раздел 33 в tests/run_tests.py (все проходят).
- Новые правила дат в `ruleDate`: `W:MM-DD:wd` (первый день недели в/после даты) и `SJ` (День моряков: первое воскресенье июня, +7 дней, если это Троица).
- Именины: надёжного исландского списка нет → блок именин скрыт (как для GE, IE).
- Википедия: подтверждён только `Skírdagur`; остальные ссылки — `Special:Search/<название>` на is.wikipedia.org (точное совпадение открывает статью).
- 9 мест добавлены вручную с примерными координатами (Húsavík, Garður, Hveragerði, Súðavík, Skógar, Hvanneyri, Grenivík, Árskógssandur, Borgarfjörður eystri); центры Reykjavík и Kópavogur заданы вручную.
- Konudagur: источники расходятся по диапазону дат, взят 18–24 февраля. Menningarnótt/Reykjavíkurmaraþon — правило выведено из дат 2023–27, Ljósanótt — только из 2026. Многие фестивали пропущены из-за отсутствия устойчивого правила.
- Переводы сделаны ИИ и проверены ИИ-рецензентами (7 групп); носителями не проверялись.

## Быстрые касания, «Планирование» как шаблон (14 дек 2026)
- `fastTap` (после `calSelBtn.onclick`): на всех кнопках, подписях, чекбоксах, переключателях и пунктах часов/будильника/таймера/секундомера потерянный «клик» (палец сдвинулся до 24 px, касание до 0,9 с) восстанавливается через 120 мс одним `click()`; настоящий запоздавший клик гасится, двойных срабатываний нет. Колёса выбора (`.wheel`) и `[data-nofast]` исключены. Глобально `touch-action:manipulation` для кнопок.
- Шаблон «Планирование…» (`#planBtn`) в меню «Ваши календари»: нет включённого/выключенного состояния (класс `on` убран). Нажатие закрывает меню, переключает на вкладку «Календарь», включает режим рисования (панель выбора цвета/линии `#plBar`) и меняет надпись кнопки на главной на «Ваши календари – Планирование» (`calSelLabel`). Выбор любого календаря в меню выключает режим планирования. Галочка `#planShow` по-прежнему включает показ событий цветными полосками.
- `pl_long` обновлён на 50 языках: «Планирование продолжительных событий выбрать дни на календаре» (остальные языки — «… – <выбрать дни на календаре>»; переводы мои, носителями не проверены).

## Погода с городом; Испания в других странах (15 дек 2026)
- Погода: `wxPlaceLabel()` (выбранный город → столица региона → регион → страна). Название показывается в легенде под кнопками (`📍 Город · ↗ день …`, обновляется при смене города/региона), над строкой погоды в листе дня и в листе «Почасовой прогноз» (`.wx-place`).
- Испания в описаниях/подписях других стран — что найдено и исправлено:
  1. Список «Все праздники»: подпись национальных праздников «Вся Испания» (кэш `holidayDB` строился до подмены текста) → теперь название страны; также `where_spain`, `q_spain` (с флагом страны), заголовок группировки по городу (флаг страны вместо 🇪🇸).
  2. Испанские местные праздники 2027 (`Y27_LOCAL`, `Y27_REG`) подмешивались в одноимённые города/регионы других стран (например, Laza в Азербайджане получал «Miércoles de Ceniza») → отключено при `PACK`.
  3. Международные дни (`INTL_*`): для стран из пакетов убраны испанские дни (`nochebuena`, `inocentes`, `nochevieja`, `father_es`, `mother_es`, `san_juan`), поля текста, где упоминается Испания (`SPAIN_RE`), не показываются, примечание «…отмечают в Испании и во многих странах» заменено на `note_intl_x` («…во многих странах», 50 языков, перевод мой), ссылки Wikipedia из этих дней (они вели на es.wikipedia) скрыты.
  4. Проверено сканом всех 18 пакетов (названия, описания во всех языках): остались только законные упоминания — Piazza di Spagna (Ватикан, «Immacolata»), Glasgow Fair (жители едут в Испанию), посёлок Spain в Ирландии.
- Исправлена ошибка запуска для Боснии и Герцеговины без выбранного региона (`renderSubtitle`: нет общенациональных праздников → пустой подзаголовок; раньше скрипт падал и часть интерфейса не инициализировалась).
- Тесты: раздел 34.

## Calculator: unlimited digits, exact fractions, marked period, scientific mode
- Simple (tape) mode now computes with exact fractions (BigInt, `CX` object in index.html): no 15-digit limit (cap 20000 typed digits), numbers wrap onto several lines in the tape and in the display. Tape rows store numbers as text (old numeric rows are migrated on load). `calcFmt`/`calcRound` (doubles) stay for the calendar sums and reports.
- A repeating decimal is shown as `0,(3)` with the period overlined/blue and a caption under the display (`↻ period: 3 · length 1`). Period search is capped at 2000 digits (then `… length > 2000`).
- Mode switch «Простой / Инженерный» sits right after the title (`#cMode`), stored in `prefs.__calcMode`. Scientific mode (`engKey`, `engEval`, state `CENG`, localStorage `calcEng1`) is an expression calculator: brackets, ^, x², 1/x, n!, %, √, ∛, |x|, sin/cos/tan and inverses, ln, log, log₂, π, e, eˣ, Rad/Deg, ⇆ = inverse functions. Exact for + − × ÷, integer powers, factorial, perfect-square roots; trig/log/non-integer powers/π/e go through doubles (15 digits) or a 36-digit constant and are marked «≈ approximate».
- Memory (M+/M-/MR/MC) and the calendar picker exist only in simple mode.
- New i18n keys (50 languages, `CALCM_I18N`): calc_m_simple, calc_m_eng, calc_period, calc_approx, calc_err, calc_len — translations by Claude, not native-checked.
- Tests: section 35.

## Dictation (every microphone button)
- JS (index.html, block "CONTINUOUS DICTATION"): `dictToggle(field, btn, hook, opts)`; one tap starts a session, second tap stops; phrases are inserted at the caret kept in `field._dc` (tap in the middle/end of the text → continues there; the written text is never replaced; search fields still replace). Partial results are shown live and replaced by the final phrase. Spoken punctuation words for ru/uk/en/es/ca/fr/de/it/pt/pl (`DICT_PUNCT`); capital letter after a sentence end; a period is added at the end of a phrase only in multi-line fields when dictating at the end of the text.
- Copy button `.vcopy` (📋) next to every microphone (not in search fields) copies the whole field text (`dictAddCopy`, called from `micScan`).
- «Recordatorio en un clic» opens a sheet with a text field (`openVoiceSheet`): dictate, edit, copy, then «Create reminder» (old parser `onVoiceResult`). Without a continuous engine the old one-phrase dialog is used.
- Kotlin: `dictBegin/dictListen/dictEnd` with `SpeechRecognizer` (EXTRA_PREFER_OFFLINE, partial results, 2 s silence lengths, automatic restart after every phrase, stops after 15 s without words or on `onStop`); bridge methods `dictAvailable/dictStart/dictStop`; events come back via `window.onDictEvent(type,text)`. Manifest: RECORD_AUDIO + `<queries>` for RecognitionService.
- Offline works only when the phone has the offline speech pack of the language (Google app → Settings → Voice → Offline speech recognition); otherwise the engine falls back to the online service. Not testable in the workspace (no device).
- i18n: 6 keys in 50 languages (`DICT_I18N`), translations by Claude.
- Tests: section 36 (mocked AndroidBridge).

## Calculator: header icons, scientific notation, repeated "="
- Header: share button (📤) removed (it only duplicated copy); icons 1.5× (1.6rem), the cross 2× (2.2rem).
- `cxFmt` writes answers with many zeros as `m × 10ⁿ`: 9+ zeros at the end of a whole number, 6+ zeros right after the decimal mark (periodic fractions and typed tape numbers are left as they are; option `sci:false`).
- Repeated `=`: `5 × =` → 25, each next `=` repeats the last operation with the same operand (125, 625…); `5 × 3 =` then `=` → 45; `5 + 3 =` then `=` → 11; a single number + `=` repeats nothing. Same in scientific mode (`E.rep`, simple forms `a op b` and `a op`).
- Tests: section 37.

## One-click reminder = the manual form with dictation
- «Recordatorio en un clic» (`#voiceBtn`) opens the same form as «add by hand» (`openReminderForm(null)`) and starts dictation into the title (clicks the title's microphone after 250 ms). The old text sheet (`openVoiceSheet`) is removed.
- The whole dictated phrase stays in the title (date, time, type words included; spoken punctuation applied). From each phrase the form takes the date, time, repeat and advance notice (`voiceParse`) and the entry type (`voiceType`: «Recordatorio / Cumpleaños / Nota / Festivo local» in the app language via the labels `t_rem/t_bday/t_note/t_local`, plus word lists `VOICE_TYPE_WORDS` for ru, uk, en, es, ca, gl, fr, de, it, pt, pl, nl, cs, sk, tr). A birthday gets the fixed start «Cumpleaños: » in the title and the dictated words go after it.
- Tests: section 36 rewritten for this flow.
- One-click button also scrolls the form to the kind row (Reminder / Birthday / Note / Local holiday) so text, date and time are visible at once (test in section 36).

## Black captions
- `#calSelBtn` and `#planBtn` (not active) texts: `color:#000 !important`, weight 800, no shadow/opacity in every light theme (white only in the non-aero dark theme). Test section 38.

## One-click reminder: listen first
- `voiceListen()` (panel `#vlisten`): the button now only listens; silence for N seconds after the last spoken words (default 2, `prefs.__voiceSecs`, 1…100) ends it, or — with the checkbox `prefs.__voiceManual` — only a second tap on the microphone / «Done». Then `voiceOpenForm(text)` opens the usual add form: whole text in the title, date/time/repeat/kind from the speech, scrolled to the kind row.
- The two settings sit in the form above «Название» (only in a new reminder). The engine itself stops after 2 min of silence (Kotlin) — the page decides earlier.
- If no continuous engine exists the old one-phrase dialog is used and opens the same form (`onVoiceResult` → `voiceOpenForm`).
- 3 new i18n keys (dict_secs, dict_manual, dict_done), 50 languages, translations by Claude.
- Real cause of the grey captions: the white gloss `::after` of the aero buttons lay over the text (top 46 %, 75 % white). Gloss removed on `#calSelBtn #planBtn #wxBtn #allHolBtn #calcBtn`.

## Dictation settings everywhere
- `dictSetHTML()/dictSetWire()`: one shared row (seconds 1–100, «until I tap again») shown in the reminder form, the planning form and the Settings page (`#dictSetHost`); all copies stay in sync; `prefs.__voiceSecs/__voiceManual` govern every dictation: `dictToggle` now stops by itself after N s of silence (monitor `DICT.mon`), unless the checkbox is on.
- Repeated `=` now also works after an explicit `+` (`CALC.opSet`): `5 + =` → 10, 15, 20…; `5 − =` → 0; `8 ÷ =` → 1; same rule for every operator.

## Countries batch 2026-12 (part 1): Liechtenstein, Kosovo, Lithuania, Latvia
- Packs `PACK_DATA.LI/XK/LT/LV` inserted before `let PACK = null;` (flags shift=false, sunClosed=false, keepSunday=true). Data built by `ctry/` pipeline (cfg → cities → source → 49 translations + English → reviewed per language group → `build_pack.py` → `patch_pack.py`).
- LI: 71 places (oberland/unterland), 40 entries (15 legal, 6 local patron days), de.wikipedia, name days = Austria table.
- XK: 7 districts, 2478 places, 47 entries (Bajram via I:f/I:a, Catholic + Orthodox Easter), sq.wikipedia, no name days. NOT modelled: extra rest day when a holiday falls on a weekend.
- LT: 10 apskritys, 18050 places, 50 entries, lt.wikipedia, name days (364 days; some diacritics missing in the source).
- LV: 5 regions, 3801 places, 60 entries, lv.wikipedia, name days 365 days. NOT modelled: Song Festival final day, weekend day-off transfer.
- Translations and reviews were made by AI agents, no native speaker; many Wikipedia titles are not individually verified.
- Tests: sections 39 (LI), 40 (XK), 41 (LT), 42 (LV); full run "All checks passed".

## Countries batch 2026-12 (part 2): Luxembourg, Cyprus, Malta
- Packs `PACK_DATA.LU/CY/MT` (flags shift=false, sunClosed=false, keepSunday=true).
- LU: 12 cantons, 667 places, 46 entries (11 national in 2026), lb.wikipedia (mostly Special:Search), no name days. NOT included: Schueberfouer and other fairs (need a new rule).
- CY: 8 regions incl. north-nicosia/kyrenia/famagusta, 691 places, 73 entries (Orthodox + TRNC holidays with I:f/I:a rules), el.wikipedia, name days = Greek table. The north/south border for places is approximated by coordinates.
- MT: 6 regions, 193 places, 50 entries (13 national in 2026), nativeLang en, mt.wikipedia (all links are Special:Search), no name days. NOT included: parish festas (rule «Sunday nearest the saint's day» does not exist yet).
- Translations/reviews by AI agents, no native speaker (flagged concerns: Urdu/Punjabi/Georgian/Armenian transliterations of Maltese names, gorse terms in several languages).
- Tests: sections 43 (LU), 44 (CY), 45 (MT); full run "All checks passed".

## Countries batch 2026-12 (part 3): Italy
- Pack `PACK_DATA.IT` (shift=false, sunClosed=false, keepSunday=true): 20 regions, 63321 places, 222 entries (46 national incl. 4 Oct San Francesco from 2026, ~125 patron-saint days, 51 local), it.wikipedia, name days 352 days (Vatican table).
- Caveats: 48 merged comunes added by hand, ~3281 places' region assigned by nearest neighbour, some patron days omitted for lack of an exact rule (see ctry/it/notes.txt). Patron-feast short/celebrate texts are templated per language. Translations/reviews by AI agents, no native speaker.
- index.html is now about 60 MB; first load of the page is slower on weak phones.
- Tests: section 46; full run "All checks passed".

## Rules batch 2026-12 (part 4): weekend transfer, Schueberfouer, Malta parish feasts
- Engine: new rules `U:MM-DD` (Sunday nearest to the date) and `SF` (Schueberfouer opening: 23 Aug if Wed/Thu/Fri, else the Friday before; matches published openings 2018-2027). New pack flag `PACK.hasComp` and hol flag `comp`: a national holiday on Sat/Sun gives an extra item `<id>-comp[-YYYY]` (next free working day, `compFrom`). `genYear` uses `packNatItems` when `PACK.hasComp`. i18n `COMP_I18N` (50 languages, written by Claude) merged right after `SND_I18N` because `baseHolidays()` is cached early.
- XK (Law 03/L-064): comp for 10 fixed/Eid holidays; Easter Sundays excluded (Easter Monday entries already cover it). LV: comp for 4 May and 18 Nov. NOT modelled: Latvian Song Festival final day, annual Cabinet bridge-day transfers.
- LU: `schueberfouer` (opening day only, Lëtzebuerg). MT: 44 parish feasts (festas) with verified rules (of ~116); many left out where sources conflicted or gave no rule. Maltese feast names are pattern-based, not verified; Xewkija `U:06-24` is an inference.
- Translations by AI agents, no native speaker review of the new texts.
- Tests: section 47; full run "All checks passed".

## Countries batch 2026-12 (part 5): Moldova, Monaco, Netherlands, Norway
- Packs `PACK_DATA.MD/MC/NL/NO` (shift=false, sunClosed=false, keepSunday=true); built by the `ctry/` pipeline from Who's On First + hand-written data; translations (49 languages) by AI agents, no native speaker review.
- New rules in `ruleDate`: `M:MM-DD` (Sunday -> next Monday; Monaco: 1 Jan, 1 May, 15 Aug, 1 Nov, 19 Nov, 8 Dec, 25 Dec) and `P:MM-DD` (Sunday -> Saturday before; Netherlands Koningsdag 27 Apr).
- MD: 37 regions (32 raions, Chisinau, Balti, Bender, UTA Gagauzia, Transnistria), 1776 places, 61 entries (Orthodox Easter based, both Christmases, Pastele Blajinilor O+8), ro.wikipedia (mostly Special:Search), no name days. NOT modelled: yearly Government working-day transfers. Several city days left out as unverified.
- MC: one region, 16 places (quartiers, coordinates approximate, quartier list not verified), 28 entries, fr.wikipedia, no name days. Sainte-Devote fixed (no Sunday shift).
- NL: 13 regions (12 provinces + Caribisch Nederland), 6038 places (342 municipalities of 2026 written from memory + WOF woonplaatsen), 49 entries, nl.wikipedia, no name days (no tradition). Bevrijdingsdag is an observance (day off only every 5 years). Not included: Koningsnacht, Sail, Oerol, etc.
- NO: 17 regions (15 fylker, Svalbard, Jan Mayen), 12631 places (357 kommuner), 53 entries, no.wikipedia, no name days (complete Norwegian calendar not available). NOT included: Storting opening, election day (no rule), Bergen/Olavs festivals.
- Tests: sections 48-51 (packs) and 52 (M/P rules).

## Countries batch 2026-12 (part 6): Poland, Portugal, Romania, San Marino
- Packs `PACK_DATA.PL/PT/RO/SM`; AI translations (49 languages), not reviewed by native speakers.
- PL: 16 voivodeships, 6645 places (all 2477 gminas plus localities with population/status; ~35k hamlets dropped), 96 entries (14 days off incl. 24 Dec which is a day off only since 2025 but shown for all years), name days `nd_pl.json` (366 days, built from the abalin table, not compared with a printed calendar). 
- PT: 20 regions (18 districts + Azores + Madeira), 18 136 places (all 308 concelhos, freguesias), 167 entries; municipal holidays for 296 of 308 concelhos (grouped by rule; dates mainly from zavo.pt, cross-checked with two other sites, primary sources not checked); 12 concelhos omitted (rule not derivable from two years): Albergaria-a-Velha, Gouveia, Vieira do Minho, Lousada, Oleiros, Vila Velha de Rodao, Peniche, Carregal do Sal, Lajes das Flores, Santa Cruz da Graciosa, Moita, Alcoutim. No name days (no tradition).
- RO: 42 regions, 15 736 places, 85 entries; Orthodox-based days off per Codul muncii art. 139; no name days (no verified table); city days only where a stable rule exists (Oradea, Timisoara, Iasi, Brasov, Merciurea-Ciuc...).
- SM: 9 castelli, 36 places (about 17 curazie not included), 29 entries (17 public holidays per law of 1991), no local holidays (no verified rules); name days via ALIAS SM -> VA (Vatican/Italian table).
- Tests: sections 53-56.

## Countries batch 2026-12 (part 7): North Macedonia, Serbia, Slovakia, Slovenia, Turkey, Finland, France
- Packs `PACK_DATA.MK/RS/SK/SI/TR/FI/FR`; built by the `ctry/` pipeline (Who's On First + hand-written data); AI translations (49 languages), no native-speaker review. Wikipedia titles are mostly `Special:Search` fallbacks (mk/ro/fr wikipedia was unreachable from the sandbox).
- Engine: `comp` can now be `'S'` (cfg `compSun`): day off in lieu only when the holiday falls on a Sunday (Serbia). Plain `comp` still compensates Saturday and Sunday.
- MK: 71 regions, 2532 places, 62 entries (nativeLang bg, no Macedonian UI), no name days; many municipal days omitted (unverified).
- RS: 25 okruzi incl. Beograd (Kosovo excluded), 9585 places, 85 entries; Sunday-only comp for 1-2 Jan, 15-16 Feb, 1-2 May, 11 Nov; no name days; only ~10 city days verified.
- SK: 8 kraje, 4996 places (completeness of obce unverified), 68 entries, name days. KNOWN ERROR: 8 May and 15 Sep were working days in 2026 only (days off again from 2027); app has no per-year switch.
- SI: 12 regions, 6657 places (all 212 obcine), 50 entries, no name days; municipal days of big cities left out (unverified).
- TR: 81 provinces, 24990 places (cap 25k, ~37k villages dropped), 250 rules; 28 Oct and Eid eves as half days; 147 district liberation days from one site (not individually verified). KNOWN ERROR: Eid dates exact for 2026, but the tabular `I:f` rule gives 2027 one day late; Regaip Kandili omitted.
- FI: 19 regions (incl. Aland, sparse), 14111 places (308 municipalities), 66 entries, name days (Finnish only).
- FR: 104 regions (96 departements, 5 DROM, SPM, Saint-Barthelemy, Saint-Martin; no Polynesie/Nouvelle-Caledonie/Wallis), 29009 places (communes >=150 inhabitants, communes nouvelles missing), 133 rules incl. Alsace-Moselle days; name days (hand-written). Fete des meres not included (needs new rule).
- index.html is now about 104 MB.
- Tests: sections 57-63.

## Calculators 2026-12-28: expression editor, microphone, memory row
- Both calculators (simple / engineering) now share one engine (`engKey`, state `CSIM` / `CENG`, saved in `calcSim1` / `calcEng1`): the whole expression is written in the field `#cExpr` (textarea, `inputmode=none`, `data-nomic` so the app's automatic mic wrapper skips it) with `= answer` on the right (`#cDisp`); the answer is recalculated after every change. The old tape logic of the simple calculator (`calcKey`, rows) was removed; `CALC.rows` is only kept in storage.
- Caret / selection: keys act at the caret (`E.s0/E.s1`, kept from the textarea events and from `selectionchange`); native typing / paste goes through `calcNorm` (x * / : - , -> × ÷ − .). A tap on the expression leaves the "fresh" state (answer thin again).
- "=": first press = answer bold (`.cdisp.eq`), next presses repeat the last operation (`E.rep`: trailing `op number` or `op (group)`; `5×=` -> `5×5`).
- Simple keypad is now 26 keys (adds `(` `)`); engineering keypad unchanged (36) plus a memory row `#cMemRow` (MC MR M+ M−) right under the answer. Memory (`CALC.mem`) is shared; MR inserts the value at the caret.
- Quick taps: same key within 70 ms ignored; the click after a touch (pointerdown) is always dropped (3 s window).
- Voice: mic button `#cMic` uses the app's dictation (`dictToggle`, Android `AndroidBridge.dictStart` or the web engine) with the hook `calcSpeech(raw, LANG_EFF)`; `dictPut` calls the hook for partial phrases too (`DICT.field.id==='cExpr'`) so the expression and answer appear while speaking. Words -> symbols for ru uk en es ca de fr it pt pl cs nl (`SPEECH`), number words only for ru uk en es; other languages rely on the recogniser writing digits. Commands: equals-word presses "=", clear / delete words run AC / BS. Not verified on a real phone (only in desktop Chromium with a simulated dictation).
- Tests: section 64 (and the old tape tests of sections 35 / 37 were rewritten for the expression view).
- 2026-12-28 (voice fixes): Android `dictStartCalc(tag)` = online model first (offline only when the network fails), `LANGUAGE_MODEL_WEB_SEARCH`, 5 readings per phrase joined by U+0001; the page (`calcSpeechBest`) takes the reading that evaluates as a sum. The recognised phrase and the expression are shown in a toast (🎤 «heard» → expr). ё→е, `√16`, genitive number words (двухсот…), "five six" = 56. Memory value written as `MR …` (`#cMrBar`) under the title; a tap inserts it.
- 2026-12-28 (ghost digits): keys are counted only by `pointerdown`; every `click` with detail>0 is dropped (late / repeated clicks used to add a digit: 125 -> 1252); keyboard activation (detail 0) still counts; same key within 90 ms is ignored.

## Calculator layout, editable history, Windows voice (2026-12-28)
- Layout (both modes, one index.html = Android + Windows): header line 1 = title, 📋 copy, 🗑️ clear, ✕ (top right corner; the ✉️ envelope is removed); line 2 = `MR value` (left) and the Простой/Инженерный switch. White tape = whole history + the current expression (`#cExpr` is now inside `#cTape`, sticky at the bottom). Under it a full-width strip `= answer` (`.cdisp`, no "M" letter). Then (engineering only) memory row MC MR M+ M−, then the row with the microphone `#cMic` and «Выбрать на календаре» `#cPickBtn` (the PICK key is gone from the simple keypad, which now has 25 keys with a full-width "=").
- Engineering keypad: the 4 rows of function keys are half height (`grid-template-rows:repeat(4,.5fr) repeat(5,1fr)`), the tape is taller.
- History: cap `HIST_MAX = 3000` (was 200), the whole list scrolls. Every row is `<input class="hx">` (inputmode none): tap = edit it; keys of the keypad act on that row (`CALC.row`, `calcRowKey` → `engApply` on a temporary state), the answer of the row is recalculated and saved at once (`calcRowRecalc`). `=` / AC / tapping the main expression ends row editing; MC/MR/M+/M−/INV/DEG still act on the main expression. Tap on a row's answer = copy to clipboard + insert into the main expression at the caret (`calcTapResult`, `calcInsertText`). The history DOM is rebuilt only when it changes (signature in `calcPaint`).
- Windows voice: `dictAvail()` is false when `window.__festivosPlatform === 'windows'`, so the calculator mic uses the same path as every other field there: the whisper.cpp recorder of `desktop/windows-app.bundle` (bridge.js `startVoiceInputLang`), one phrase per recording, result → `calcSpeechBest` → expression + answer. `calcSpeech` now drops sentence punctuation (whisper writes "Пять плюс шесть."), accepts `)` x 2, and knows genitive teens (шестнадцати …). Not testable in the sandbox: real whisper recognition on Windows (only the page side was simulated); the Windows Actions build is the compile check.
- Dictation after "=" (the answer is bold) starts a NEW expression; a tap in the expression leaves that state, so the next dictation continues at the caret (mic.onclick in calcInit). Windows: each recording is one phrase, now appended correctly (the lost last number was the trailing "." of whisper text, fixed in calcSpeech).

## Calculator: new-equation dictation, carried numbers, green "=", prompt (2026-12-28)
- Engineering: microphone row (`.cmicrow`) is right under the answer strip, the memory row MC/MR/M+/M− is under it (same order as simple).
- Dictation rule (`mic.onclick`, flag `CALC.cont`): every dictation is a NEW equation without "=" (the old expression is saved to the history with `engApply(E,'=')`). It continues the current expression only when `CALC.cont` is true: a history answer was tapped (`calcTapResult` → `calcInsertText`), the answer was copied with 📋 (`calcCarryAnswer`), a number was pasted into the answer field (`calcPasteText`; field `#cDisp` is `contenteditable`, only paste is allowed, plus the 📥 button reading the clipboard), a place in the expression was tapped, or a history row was chosen (then the dictation goes into that row's input). "=" and AC clear the flag.
- "=" key is green (`.ckeys button[data-k="="]`, #00c853) in both calculators.
- Prompt of the recorder/toast for the calculator: key `calc_say` ("Диктуйте уравнение…" and 49 other languages, AI-made) used by `startVoice(target, promptOv)` (Windows overlay / Android intent) and the `start` toast.

## Windows: one-click update (2026-12-28)
- `desktop/windows-app.bundle`: new Tauri command `install_update(url)` in main.rs (only https://github.com/panaceaun-cmd/… .exe links): PowerShell downloads Setup.exe to %TEMP% (waits, error → page falls back to opening the link), then a detached PowerShell runs it `/VERYSILENT /SUPPRESSMSGBOXES /NORESTART` (the installer closes the running program itself and keeps the downloaded voice model) and starts the program again. bridge.js exposes `window.__festivosInstallUpdate(url)`; `checkWindows()` in index.html uses it. Not testable in the sandbox beyond the page side (stubbed bridge) and rustfmt syntax; the Windows Actions build is the compile check.
- Speech numbers with separators (`calcSpeechNum`): 150 000 / 150,000 / 1.234.567 / 1.234,56 / 3,14 → plain numbers; `%` followed by a number gets ×; "divided by" / "factorial 5" fixed; 80 phrase tests (12 languages, number words only for ru uk en es).

## Calculator hint mode "?" (2026-12-28)
- Button `#cBtnHelp` (first icon in the header). While it is on (`CALC.help`, class `.cw.help`), a tap on any key / button (`HELP_SEL`: keys, memory row, mic, 📅 pick, answer copy/paste, header copy/trash) is caught in the capture phase of `#calcOv` and only fills the card `#cHelp`: key label + description (`h_*` texts, 40 keys × 50 languages in CALC_I18N, AI-made), language-neutral example (table `HK` in calcInit), and the voice command of the app language: `calcVoicePhrase(token, lang)` takes the first clean phrase from `SPEECH[lang].o` (overrides in `CALC_VOICE_OV`), digits from the number lexicon (`calcVoiceDigit`); languages without their own dictionary show the English phrase (the parser falls back to English there). Keys without a voice command say so. Added missing phrases to ca (ln, log, abs, !) and cs (^).
- Tests: every key shows a hint and has no side effect; every shown phrase parses back to its key in all 12 dictionary languages; 40 texts × 50 languages exist.
- Voice dictionaries for ALL 50 languages (2026-12-28): the 38 languages that had none now have `SPEECH[lang].o` (operators, brackets, %, ^, ², √, sin/cos/tan, ln/log, abs, π, decimal point, !, =, AC, delete; AI-made phrases, native speakers have not checked them). zh/ja/th are `ns: 1` (no spaces between words: the regex has no word boundary). Number WORDS exist only for ru uk en es (recognisers write digits for the other languages). Token order inside `o` matters (longer / more specific first: AC, !, brackets, ln, log, √, abs, cos, tan, sin, ², ^, π, %, ÷, ×, −, +, ., =). Test: every phrase shown in the hint card parses back to its key in all 50 languages.
- Dictation languages / numbers (2026-12-28): Windows whisper now ALWAYS recognises in the app-menu language (`transcribe_blocking` runs once with `-l <app lang>`; auto-detection removed — it mixed close languages). Android already used VOICE_TAG of the app language for the calculator, reminders and every microphone. New `calcSpeechScale` (+ `SPEECH_SCALE` for 45 languages incl. 万/만/หมื่น): "150 тысяч" -> 150000, "1,5 миллиона" -> 1500000, "150 thousand 245" -> 150245, "сто пятьдесят тысяч 245" -> 150245 (before: "150 тысяч" gave 1501000). The Android case "150245 -> 150,4" could not be reproduced with any text form of the recogniser (150 245 / 150,245 / 150.245 / nbsp / words): needs the exact text from the toast "🎤 «…» →".
- Whisper (Windows) now runs with beam search `-bs 5` and a digits-style `--prompt` (better digit groups); the calculator toast shows ALL readings of the recogniser (« … » / « … ») for 7 s, so a wrong number can be traced to the recogniser text. In the parser every text form of 130 000 / 150 253 gives the right number (checked), so wrong results come from what the recogniser wrote.
- Dictation rule (2026-12-28): everything dictated is ONE number until an action word is said ("150 253" -> 150253, "150,253" / "150,4" -> 150253 / 1504). A decimal sign is kept only if the decimal word (запятая / точка / comma / virgule …) was said, or the number is followed by a million/billion word ("1,5 миллиона"). Consequence: if a recogniser writes "3,5" for a spoken "три запятая пять", the comma is dropped (35) — the user asked for this rule explicitly. Test updated: `1.234,56 plus 1` -> 123456+1, `3,14 умножить на 2` -> 314×2.
- Whisper prompt removed (2026-12-28 night): "сто пятьдесят тысяч сто десять минус сто десять" was written as 150000110000−110000 — the digits-style `--prompt "130 000, 150 253 …"` made whisper add "000" groups. The parser gives 150110−110 for the spoken words and for "150 тысяч 110 минус 110"; only `-bs 5` stays.
