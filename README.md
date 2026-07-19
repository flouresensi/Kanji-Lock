# Kanji Lock

App Android sederhana: tiap layar HP dinyalakan (mau buka lock screen), muncul kanji acak (level N5-N4) dulu di atas lock screen. Ketuk layar untuk lanjut ke lock screen asli seperti biasa (masih perlu PIN/pola/sidik jari seperti biasa, app ini cuma numpang tampil di depannya).

## Cara build TANPA laptop (lewat GitHub Actions, dari HP)

1. Extract zip ini di HP.
2. Buka **github.com** dari browser HP (atau app GitHub), login, buat repo baru — kosongan aja, publik atau privat sama-sama boleh.
3. Upload semua isi folder `KanjiLock` ke repo itu:
   - Cara paling gampang di HP: pakai app **GitHub** (bukan browser) → repo → "Add file" → "Upload files", lalu pilih semua file/folder hasil extract (termasuk folder `.github` yang isinya penting, folder tersembunyi jadi kadang perlu di-zip ulang lalu upload sebagai zip lalu extract di GitHub — kalau app GitHub gak bisa upload folder tersembunyi, kasih tau aku, aku bikinin alternatifnya).
4. Setelah semua file ke-upload ke branch `main`, buka tab **Actions** di repo itu → akan otomatis jalan workflow "Build Debug APK" (karena ada push ke `main`).
5. Tunggu ~3-5 menit sampai selesai (tanda centang hijau).
6. Klik run yang selesai itu → scroll ke bawah ke bagian **Artifacts** → download `KanjiLock-debug-apk` (isinya file `.apk`).
7. Buka file APK itu langsung di HP → install (nanti Android nanya izin "install dari sumber tidak dikenal", izinkan sekali aja untuk app Files/Chrome).
8. Buka app Kanji Lock → tekan Aktifkan seperti biasa.

Semua langkah di atas bisa dari HP doang, gak perlu laptop maupun Android Studio.

## Cara pakai (kalau nanti ada laptop lagi)

1. Buka project ini di **Android Studio** (File > Open > pilih folder `KanjiLock`).
2. Tunggu Gradle sync selesai.
3. Jalankan (Run) ke HP asli (bukan lock screen overlay tidak bisa dites penuh di emulator tanpa lock aktif).
4. Di app, tekan **Aktifkan**:
   - Akan diminta izin "Tampilkan di atas app lain" (Display over other apps) → aktifkan untuk app ini.
   - Di Android 13+ akan diminta izin notifikasi → izinkan (dipakai buat notifikasi permanen kecil, wajib karena ini foreground service).
5. Kunci HP lalu nyalakan layar lagi → kanji acak akan muncul sebelum lock screen biasa.

## Kenapa gak "ganti lock screen" beneran?

Android sejak versi 5 gak mengizinkan app pihak ketiga (tanpa root) mengganti total lock screen sistem (PIN/pola/sidik jari tetap dipegang sistem, demi keamanan). Cara yang dipakai di sini — overlay activity yang tampil pas layar nyala pakai `setShowWhenLocked` — adalah pendekatan yang sama dipakai app-app "lock screen flashcard/quiz" di Play Store.

## Struktur

- `MainActivity.kt` — tombol aktifkan/nonaktifkan.
- `LockDetectorService.kt` — foreground service, dengerin sinyal layar nyala.
- `KanjiOverlayActivity.kt` — layar full-screen nampilin kanji, ketuk buat lanjut.
- `KanjiData.kt` — daftar ~110 kanji N5-N4 (kanji, cara baca, arti Indonesia). Tinggal tambah/edit list ini kalau mau ganti sumber datanya.

## Yang masih bisa dikembangkan

- Setelah restart HP, `BootReceiver` otomatis start service lagi, tapi kalau izin overlay somehow dicabut sistem, perlu buka app & tekan Aktifkan lagi.
- Kalau nanti mau ambil kanji dari materi Irodori kamu sendiri (bukan random umum), tinggal ganti isi `KanjiData.daftar`.
- Bisa ditambah mode quiz (harus jawab dulu baru lanjut) — struktur `KanjiOverlayActivity` sudah siap dikembangin ke arah situ.
