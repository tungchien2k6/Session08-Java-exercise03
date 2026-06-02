public class CurrencyConverter {
    private static double exchangeRate = 0.0;

    public static void setRate(double rate) {
        if (rate <= 0) {
            System.out.println("Lỗi: Tỉ giá phải lớn hơn 0!");
            return;
        }
        exchangeRate = rate;
        System.out.println("Đã cập nhật tỉ giá: 1 USD = " + (1 / rate) + " VND");
    }

    public static double getRate() {
        return exchangeRate;
    }

    public static double toUSD(int vnd) {
        if (exchangeRate <= 0) {
            System.out.println("Lỗi: Chưa thiết lập tỉ giá hối đoái!");
            return 0.0;
        }

        if (vnd < 0) {
            System.out.println("Lỗi: Số tiền VND không được âm!");
            return 0.0;
        }

        return vnd * exchangeRate;
    }

    public static String formatUSD(double usd) {
        return String.format("%,.2f USD", usd);
    }

    public static void main(String[] args) {
        System.out.println("=== CURRENCY CONVERTER ===\n");
        setRate(1.0 / 25300);
        int vnd1 = 1000000;
        double usd1 = toUSD(vnd1);

        System.out.println("Số tiền VND: " + vnd1 + " đ");
        System.out.println("Tương đương: " + formatUSD(usd1));

        System.out.println("\n--- Test khác ---");
        int vnd2 = 5000000;
        System.out.println(vnd2 + " VND = " + formatUSD(toUSD(vnd2)));
    }
}