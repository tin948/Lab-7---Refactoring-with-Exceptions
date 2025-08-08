package Lib.Discount;
import Lib.*;
public interface DiscountStrategy {
    /**
      * คำนวณราคาสุทธิสำหรับสินค้า 1 รายการ
      * 
      * @param item รายการสินค้าในตะกร้า
      * @return ราคาสุทธิหลังใช้โปรโมชัน
      */
      double calculatePrice(CartItem item);
}
