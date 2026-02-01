# DICOGRAM 🚀

DICOGRAM — bu Android uchun rasmiy Telegram manbalari asosida yaratilgan, kuchli va maxfiylikka yo'naltirilgan Telegram mijozidir. Unda Ghost Mode (Yashirin rejim), Anti-Delete (O'chirilgan xabarlarni saqlash) va boshqa ko'plab qulayliklar mavjud.

## ✨ Xususiyatlari

- **👻 Ghost Mode (Yashirin rejim)**: Xabarlarni o'qiganingizni bildirmaslik ("Seen" - ikki ptiçka bo'lmaydi) va onlayn holatingizni yashirish.
- **🛡️ Anti-Delete**: Boshqalar o'chirib yuborgan xabarlarni saqlab qolish va ularni ko'rish imkoniyati.
- **🖼️ Shaxsiy dizayn**: Zamonaviy adaptiv ikonka (logo) va to'liq yangilangan DICOGRAM brendi.
- **🚀 Tezkorlik**: Ma'lumot iste'moli kamaytirilgan va ishlash tezligi oshirilgan.
- **🔐 Maxfiylik**: Qo'shimcha xavfsizlik sozlamalari va admin xususiyatlari.

## 🛠️ Qanday yig'ish (Build qilish)

1. Repozitoriyani klon qiling:
   ```bash
   git clone https://github.com/diyorrr000/DICOGRAM.git
   ```
2. Loyihani **Android Studio**-da oching.
3. Asosiy papkada `API_KEYS` faylini yarating va Telegram API kalitlaringizni kiriting:
   ```env
   APP_ID=sizning_app_id
   APP_HASH=sizning_app_hash
   ```
4. Gradle orqali loyihani yig'ing:
   ```bash
   ./gradlew assembleAfatDebug
   ```

## 👨‍💻 Muallif

Yaratuvchi va asosiy tuzatuvchi: **SHONAZAROV DIYORBEK** (@SECUREXXX).

## 📄 Litsenziya

Rasmiy Telegram manba kodiga asoslangan. GNU GPL v2 yoki undan keyingi litsenziyalar asosida tarqatiladi.
