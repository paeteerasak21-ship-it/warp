# Bed Warp (Fabric, Minecraft 26.2)

พิมพ์ `/bed` ในแชตเพื่อวาปไปยังเตียงที่เซฟจุดเกิดไว้ (ข้ามมิติได้ ใช้กับ Respawn Anchor ได้โดยไม่เสียพลัง)

## สร้างไฟล์ .jar
1. ติดตั้ง JDK 25
2. แตกไฟล์ zip แล้วเปิดเทอร์มินัลในโฟลเดอร์ bedwarp
3. Windows: `gradlew.bat build` / Mac, Linux: `./gradlew build`
4. ไฟล์มอดอยู่ที่ `build/libs/bedwarp-1.0.0.jar`

หรืออัปโหลดโฟลเดอร์นี้ (รวม .github) ขึ้น GitHub แล้วดาวน์โหลด jar จากแท็บ Actions

## ติดตั้ง
1. ติดตั้ง Fabric Loader สำหรับ 26.2 จาก fabricmc.net
2. ใส่ Fabric API (รุ่น 26.2) และ bedwarp-1.0.0.jar ในโฟลเดอร์ `mods`
