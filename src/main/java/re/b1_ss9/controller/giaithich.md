1. Hiện tượng giỏ hàng luôn trống (size = 0) khi sang trang /checkout xuất phát từ hai lý do chính liên quan đến vòng đời của Request:
    - Cơ chế của HttpServletRequest: Đối tượng HttpServletRequest chỉ có vòng đời trong duy nhất một yêu cầu từ client gửi lên server. 
    - Ngay sau khi server phản hồi (response) về cho trình duyệt, đối tượng request đó sẽ bị hủy bỏ hoàn toàn. 
    - Các dữ liệu lưu bằng request.setAttribute() sẽ biến mất.
2. Ảnh hưởng của lệnh redirect:
   - Khi dùng return "redirect:/checkout"; 
     - server sẽ gửi một mã phản hồi (thường là 302) yêu cầu trình duyệt thực hiện một yêu cầu hoàn toàn mới đến địa chỉ /checkout.
        - Request 1: /add-to-cart thực hiện xong, dữ liệu được set vào request cũ bị xóa.
          - Request 2: Trình duyệt gọi /checkout. Đây là một đối tượng HttpServletRequest mới tinh, không hề chứa thuộc tính "myCart" từ request trước đó.
Kết luận: Lỗi do bạn đang dùng sai công cụ lưu trữ. HttpServletRequest dùng để truyền dữ liệu từ Controller ra View 
          trong cùng một lượt phản hồi, không dùng để duy trì trạng thái qua nhiều trang khác nhau.