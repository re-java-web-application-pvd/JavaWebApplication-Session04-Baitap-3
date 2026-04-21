//package com.restaurant.bai3;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//@Controller
//public class OrderController {
//
//    @GetMapping("/bai3/orders/{id}")
//    @ResponseBody
//    public String getOrderDetail(@PathVariable Long id) {
//        return "Chi tiet don hang so " + id;
//    }
//}

//Trả lời : Trong Cách A, số 5 nằm trong phần đường dẫn URL (URI Path), nên phù hợp với @PathVariable.
//Trong Cách B, số 5 nằm trong chuỗi truy vấn (Query String), nên phù hợp với @RequestParam.
//        Theo em, khi lấy ID của một đơn hàng cụ thể thì nên dùng Cách A vì URL rõ nghĩa hơn và phù hợp hơn với việc biểu diễn tài nguyên cụ thể.
//Vì vậy em chọn /bai3/orders/{id} kết hợp với @PathVariable.




package com.restaurant.bai03;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderController {

    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderDetail(@PathVariable Long id) {
        return "Chi tiet don hang so " + id;
    }
}
