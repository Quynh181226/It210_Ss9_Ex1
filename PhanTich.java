package com.Ss9.Ex1;

public class PhanTich {
//    Phần 1: Phân tích logic
//    Nguyên nhân đoạn code của bạn bị "mất trí nhớ" nằm ở hai yếu tố sau:
//    Cơ chế của HttpServletRequest:
//    Đối tượng request chỉ tồn tại trong vòng đời của duy nhất một yêu cầu từ trình duyệt gửi lên server.
//    Ngay sau khi server phản hồi (response) về cho trình duyệt, đối tượng request đó sẽ bị hủy bỏ hoàn toàn.
//    Các dữ liệu bạn lưu bằng request.setAttribute() sẽ "chết" ngay khi request đó kết thúc.
//    Lệnh redirect:
//    Khi bạn dùng return "redirect:/checkout", server sẽ gửi lệnh yêu cầu trình duyệt thực hiện một yêu cầu mới hoàn toàn (New Request) đến đường dẫn /checkout.
//    Vì đây là một yêu cầu mới, nó sẽ có một đối tượng HttpServletRequest mới, hoàn toàn không liên quan gì đến đối tượng request ở API /add-to-cart.
//    Đó là lý do tại sao sang đến trang thanh toán, giỏ hàng luôn là null.
}
