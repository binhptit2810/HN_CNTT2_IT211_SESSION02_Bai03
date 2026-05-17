package com.attraction.session02_bai03;

public class PhanTichLogic {
    /*
    Phần 1 - Phân tích logic
        HTTP Status Code giúp client biết request thành công hay thất bại.
        Ví dụ:
        200 OK => thành công
        201 Created => tạo mới thành công
        404 Not Found => không tìm thấy dữ liệu
        204 No Content => xóa thành công
        Nếu API trả về null thay vì 404 Not Found thì client khó xử lý lỗi và không biết dữ liệu có tồn tại hay không.
        ResponseEntity giúp trả về dữ liệu kèm mã trạng thái HTTP chính xác.
        Jackson Dataformat XML giúp Spring Boot hỗ trợ chuyển object Java sang XML.
        Nếu không có dependency này thì API chỉ trả về JSON và không hỗ trợ
     */
}
