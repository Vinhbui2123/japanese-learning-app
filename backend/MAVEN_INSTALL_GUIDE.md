# Hướng Dẫn Cài Maven Thủ Công (Windows)

## Bước 1: Tải Maven
1. Truy cập: https://maven.apache.org/download.cgi
2. Tải file: **apache-maven-3.9.6-bin.zip** (Binary zip archive)

## Bước 2: Giải Nén
1. Giải nén file ZIP vào `C:\Program Files\`
2. Đổi tên folder thành `Maven` (rút gọn)
3. Đường dẫn cuối cùng: `C:\Program Files\Maven`

## Bước 3: Thêm Vào PATH
1. Nhấn **Windows + R** → gõ `sysdm.cpl` → Enter
2. Tab **Advanced** → **Environment Variables**
3. Trong **System variables** → Tìm **Path** → **Edit**
4. **New** → Thêm: `C:\Program Files\Maven\bin`
5. **OK** → **OK** → **OK**

## Bước 4: Kiểm Tra
Mở PowerShell MỚI (đóng cái cũ):
```powershell
mvn -version
```

Nếu hiện phiên bản Maven → Thành công!

## Bước 5: Chạy Backend
```powershell
cd d:\Projects\Testkit\japanese-learning-app\backend
mvn spring-boot:run
```

---

**Lưu ý:** Phải mở terminal MỚI sau khi thêm PATH!
