# Súng Lục Đá Lửa Liên Thanh (Repeating Flintlock Pistol) — Fabric 1.20.1

Mod Minecraft **Java 1.20.1 (Fabric + GeckoLib 4)** cho khẩu **Repeating Flintlock Pistol (Lorenzoni 6 viên)** phong cách 64×64 đồng bộ với **Súng Hoả Mai**, hỗ trợ đầy đủ cả chế độ **cầm 1 tay** và **cầm 2 tay (Dual-Wield)**.

## Tính năng chính
- **Băng đạn 6 viên / khẩu** (tối đa 12 viên khi cầm cả 2 tay).
- **Dùng chung đạn với Súng Hoả Mai** thông qua Item Tag `data/sung_hoa_mai/tags/items/musket_ammo.json` (mặc định có sẵn `sung_hoa_mai:blackpowder_cartridge`).
- **Vô hiệu hoá chuột trái & chuột phải mặc định** khi đang cầm súng (không đánh tay, không đào/phá block, không đặt block, không mở rương/cửa).
- **8 Animation đầy đủ** (nhúng sẵn trong `src/main/resources/` và kèm file dự án gốc trong thư mục `blockbench/`):

| Chế độ | Bắn (Chuột trái) | Xịt thuốc mưa / dưới nước | Thay đạn (`R`) | Inspect (`I`) |
| :--- | :---: | :---: | :---: | :---: |
| **1 tay (Tay chính)** | `0.4s` (bật nhẹ) | `0.3s` | `3.0s` | `3.0s` |
| **2 tay (Chính + Phụ)** | `0.3s` (luân phiên 2 tay) | `0.1s` | `5.0s` | `3.0s` |

## Cách upload & build tự động trên GitHub Actions (Quan trọng)
Lỗi `Directory '...' does not contain a Gradle build` xảy ra khi thiếu `settings.gradle` / `build.gradle` / `gradle.properties` / `src/` ở thư mục gốc của repo (hoặc bị upload sót / nằm sai thư mục).

1. Giải nén toàn bộ file ZIP này.
2. Đẩy **tất cả file và thư mục bên trong** lên nhánh `main` của repository sao cho ở thư mục gốc repo có đủ:
   - `settings.gradle`, `build.gradle`, `gradle.properties`, `LICENSE`, `README.md`
   - `src/`, `gradle/`, `blockbench/`, `.github/workflows/build.yml`
   *(Workflow bản mới cũng tự động dò tìm `settings.gradle` nếu bạn lỡ upload cả thư mục con bọc ngoài, và sẽ in danh sách file nếu bị thiếu.)*
3. Khuyến nghị dùng **GitHub Desktop** hoặc lệnh **Git CLI** thay vì kéo-thả trên web (kéo-thả trên web dễ sót file ẩn `.github` hoặc giới hạn số file trong `src/`):
   ```bash
   git init
   git add .
   git commit -m "Upload repeating flintlock pistol Fabric 1.20.1 mod"
   git branch -M main
   git remote add origin https://github.com/<tai-khoan>/<ten-repo>.git
   git push -u origin main --force
   ```
4. Vào tab **Actions** trên GitHub → chọn workflow **Build Fabric Mod (1.20.1)** → tải gói artifact `repeating-flintlock-pistol-fabric-1.20.1` và lấy file **`repeating_flintlock_pistol-1.1.0.jar`** (không lấy file `-sources.jar`) bỏ vào thư mục `mods/`.

## Yêu cầu khi cài vào Minecraft 1.20.1
- **Fabric Loader** `>= 0.15.0`
- **Fabric API** `0.92.2+1.20.1`
- **GeckoLib 4** `>= 4.4.0` (khuyến nghị `4.4.9` cho Fabric 1.20.1)
