import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		final int DIVISOR = 5;
		/*
		 * Bước 1: Tạo biến sum, averageNumber, biến hằng số SO_CHIA
		 * Bước 2: Thông báo nhập số nguyên thứ 1
		 * Bước 3: Lấy dữ liệu nhập và gán bằng toán tử +=  vào biến sum
		 * Bước 4: Thông báo nhập số nguyên thứ 2
		 * Bước 5: Lấy dữ liệu nhập và gán bằng toán tử += vào biến sum
		 * Bước 6: Thông báo nhập số nguyên thứ 3
		 * Bước 7: Lấy dữ liệu nhập và gán bằng toán tử +=  vào biến sum
		 * Bước 8: Thông báo nhập số nguyên thứ 4
		 * Bước 9: Lấy dữ liệu nhập và gán bằng toán tử +=  vào biến sum
		 * Bước 10: Thông báo nhập số nguyên thứ 5
		 * Bước 11: Lấy dữ liệu nhập và gán bằng toán tử +=   vào biến sum
		 * Bước 12: Tính averageNumber theo công thức
		 * averageNumber = (1.0f)*sum/ SO_CHIA
		 * Bước 13: In kết quả ra giá trị trung bình
		 */
		int sum = 0;
		float averageNumber;
		Scanner scan = new Scanner(System.in);
		System.out.print("Vui lòng nhập số thứ 1: ");
        sum += Integer.parseInt(scan.nextLine());
        System.out.print("Vui lòng nhập số thứ 2: ");
        sum += Integer.parseInt(scan.nextLine());
        System.out.print("Vui lòng nhập số thứ 3: ");
        sum += Integer.parseInt(scan.nextLine());
        System.out.print("Vui lòng nhập số thứ 4: ");
        sum += Integer.parseInt(scan.nextLine());
        System.out.print("Vui lòng nhập số thứ 5: ");
        sum += Integer.parseInt(scan.nextLine());
		
        averageNumber = (1.0f) * sum / DIVISOR;
        System.out.println("Trung bình của 5 số nhập là : " + averageNumber);
	}

}
