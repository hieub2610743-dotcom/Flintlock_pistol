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

## Cách build tự động trên GitHub Actions
1. Tạo một repository mới trên GitHub.
2. Giải nén toàn bộ file ZIP này và đẩy (push/upload) lên nhánh `main` của repository (giữ nguyên thư mục ẩn `.github/workflows/build.yml`).
3. Vào tab **Actions** trên GitHub → chọn workflow **Build Fabric Mod (1.20.1)** (tự chạy khi push, hoặc bấm **Run workflow**).
4. Sau khi build xong (~1–2 phút), tải file `.jar` ở mục **Artifacts** → `repeating-flintlock-pistol-fabric-1.20.1`.

## Yêu cầu khi cài vào Minecraft 1.20.1
- **Fabric Loader** `>= 0.15.0`
- **Fabric API** `0.92.2+1.20.1`
- **GeckoLib 4** `>= 4.4.0` (khuyến nghị `4.4.9` cho Fabric 1.20.1)
