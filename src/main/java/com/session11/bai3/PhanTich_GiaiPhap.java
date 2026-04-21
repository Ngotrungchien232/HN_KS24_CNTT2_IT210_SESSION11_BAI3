package com.session11.bai3;

public class PhanTich_GiaiPhap {
}


// phân tích giải pháp
//Đưa các thông số cấu hình ra file application.properties mang lại 3 lợi ích cốt lõi sau:
//
//Không phải biên dịch (re-build) lại code: Tưởng tượng khi xây dựng một hệ thống phần mềm nghiệp vụ thực tế
//        (như quản lý phòng máy Cyber, quản lý nông sản,...),
//nếu bạn hard-code đơn giá hay tên hiển thị vào code Java, mỗi lần muốn thay đổi bạn sẽ phải sửa code, build lại ra file .jar và deploy lại từ đầu.
//Nếu để ở file cấu hình, bạn chỉ cần sửa nội dung file text và khởi động lại ứng dụng là xong.
//
//Quản lý tập trung: Thay vì phải lục lọi hàng chục class
//khác nhau để tìm xem địa chỉ IP của Database hay Hotline đang nằm ở đâu để sửa, bạn chỉ cần mở một file duy nhất để quản lý tất cả.
//
//Dễ dàng thay đổi theo môi trường: Bạn có thể tạo nhiều file cấu hình khác nhau cho từng môi trường
//        (ví dụ: application-dev.properties cho máy cá nhân lúc code, và application-prod.properties cho server thật)
//mà không làm ảnh hưởng đến logic của code Java.