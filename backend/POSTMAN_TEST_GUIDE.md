# 🧪 Hướng dẫn Test Backend API bằng Postman

## Chuẩn bị

- ✅ Backend đang chạy tại: `http://localhost:8080/api`
- ✅ Cài đặt Postman: [Download tại đây](https://www.postman.com/downloads/)

---

## 📝 Test 1: Đăng ký tài khoản (Register)

### Thông tin Request:

```
Method: POST
URL: http://localhost:8080/api/auth/register
```

### Headers:

| Key          | Value            |
| ------------ | ---------------- |
| Content-Type | application/json |

### Body (chọn tab "raw" và "JSON"):

```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123"
}
```

### Kết quả mong đợi:

**Status: 200 OK**

```json
{
  "status": "success",
  "message": "User registered successfully",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "testuser",
    "email": "test@example.com"
  }
}
```

> ⚠️ **Lưu ý:** Lưu lại giá trị `token` để dùng cho các request sau.

---

## 🔐 Test 2: Đăng nhập (Login)

### Thông tin Request:

```
Method: POST
URL: http://localhost:8080/api/auth/login
```

### Headers:

| Key          | Value            |
| ------------ | ---------------- |
| Content-Type | application/json |

### Body (raw JSON):

```json
{
  "username": "testuser",
  "password": "password123"
}
```

### Kết quả mong đợi:

**Status: 200 OK**

```json
{
  "status": "success",
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "testuser"
  }
}
```

---

## 🎯 Test 3: Lấy số flashcard cần ôn (Protected Endpoint)

### Thông tin Request:

```
Method: GET
URL: http://localhost:8080/api/learning/stats/due-count
```

### Headers:

| Key           | Value                    |
| ------------- | ------------------------ |
| Authorization | Bearer {your_token_here} |
| Content-Type  | application/json         |

> 🔑 **Quan trọng:** Thay `{your_token_here}` bằng token nhận được từ bước đăng nhập.

### Kết quả mong đợi:

**Status: 200 OK**

```json
{
  "status": "success",
  "data": 0
}
```

---

## 📊 Test 4: Xem dashboard (Protected)

### Thông tin Request:

```
Method: GET
URL: http://localhost:8080/api/progress/dashboard
```

### Headers:

| Key           | Value                    |
| ------------- | ------------------------ |
| Authorization | Bearer {your_token_here} |
| Content-Type  | application/json         |

### Kết quả mong đợi:

**Status: 200 OK**

```json
{
  "success": true,
  "message": "Success",
  "data": {
    "username": "testuser",
    "currentStreak": 0,
    "lastStudyDate": "Never"
  }
}
```

---

## ❌ Các lỗi thường gặp

### Lỗi 403 Forbidden

**Nguyên nhân:** Thiếu hoặc sai JWT token
**Giải pháp:** Kiểm tra lại header `Authorization: Bearer {token}`

### Lỗi 401 Unauthorized

**Nguyên nhân:** Token hết hạn hoặc không hợp lệ
**Giải pháp:** Đăng nhập lại để lấy token mới

### Lỗi 400 Bad Request

**Nguyên nhân:** Dữ liệu gửi lên không đúng format
**Giải pháp:** Kiểm tra lại Body JSON và Headers

### Lỗi 500 Internal Server Error

**Nguyên nhân:** Lỗi server (thường là database)
**Giải pháp:** Kiểm tra console log của backend

---

## 💡 Tips Postman

### 1. Tạo Environment Variable cho Token

- Click vào **Environments** > New Environment
- Tạo biến `jwt_token`
- Sau khi đăng nhập, vào tab **Tests** và thêm:

```javascript
var jsonData = pm.response.json();
pm.environment.set("jwt_token", jsonData.data.token);
```

- Dùng `{{jwt_token}}` trong header thay vì copy-paste

### 2. Tạo Collection

- Tạo folder "Japanese Learning API"
- Nhóm các request theo chức năng:
  - 📁 Authentication (register, login)
  - 📁 Learning (flashcards, review)
  - 📁 Progress (dashboard, streak)

### 3. Pre-request Scripts

Tự động thêm timestamp hoặc random data:

```javascript
pm.environment.set("timestamp", new Date().getTime());
pm.environment.set("random_email", "user" + Math.random() + "@test.com");
```

---

## ✅ Checklist Kiểm tra

- [X] Backend đang chạy (check console log)
- [X] Postman đã cài đặt
- [ ] Đã test POST `/auth/register` - nhận được token
- [ ] Đã test POST `/auth/login` - đăng nhập thành công
- [ ] Đã test GET `/learning/stats/due-count` với JWT token
- [ ] Đã test GET `/progress/dashboard` với JWT token

---

**🎉 Nếu tất cả đều pass → Backend hoạt động hoàn hảo!**
