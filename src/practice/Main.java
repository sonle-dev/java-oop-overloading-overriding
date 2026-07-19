package practice;

import java.util.Scanner;

abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;
    protected int usedYears;

    public Asset() {}

    public Asset(String assetCode, String name, double purchasePrice, int usedYears) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.usedYears = usedYears;
    }

    public String getAssetCode() { return assetCode; }
    public void setAssetCode(String assetCode) { this.assetCode = assetCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
    public int getUsedYears() { return usedYears; }
    public void setUsedYears(int usedYears) { this.usedYears = usedYears; }

    public abstract double getMarketValue();

    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        while (true) {
            System.out.print("Nhập mã tài sản (Duy nhất): ");
            String code = scanner.nextLine().trim();
            if (code.isEmpty()) {
                System.out.println("Lỗi: Mã tài sản không được bỏ trống.");
                continue;
            }
            boolean isExist = false;
            for (int i = 0; i < index; i++) {
                if (arrAsset[i].getAssetCode().equalsIgnoreCase(code)) {
                    isExist = true;
                    break;
                }
            }
            if (isExist) {
                System.out.println("Lỗi: Mã tài sản này đã tồn tại trên hệ thống!");
            } else {
                this.assetCode = code;
                break;
            }
        }

        while (true) {
            System.out.print("Nhập tên tài sản: ");
            this.name = scanner.nextLine().trim();
            if (!this.name.isEmpty()) break;
            System.out.println("Lỗi: Tên tài sản không được bỏ trống.");
        }

        while (true) {
            System.out.print("Nhập giá trị mua gốc (VND): ");
            try {
                this.purchasePrice = Double.parseDouble(scanner.nextLine());
                if (this.purchasePrice > 0) break;
                System.out.println("Lỗi: Giá mua phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Sai định dạng số.");
            }
        }

        while (true) {
            System.out.print("Nhập số năm đã khấu hao/sử dụng: ");
            try {
                this.usedYears = Integer.parseInt(scanner.nextLine());
                if (this.usedYears >= 0) break;
                System.out.println("Lỗi: Số năm sử dụng không được âm.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Sai định dạng số nguyên.");
            }
        }
    }

    public void displayData() {
        System.out.printf("| Mã: %-8s | Tên: %-18s | Giá gốc: %,14.2f VND | Năm SD: %-2d ",
                assetCode, name, purchasePrice, usedYears);
    }
}

class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer() { super(); }

    public Computer(String assetCode, String name, double purchasePrice, int usedYears, int ram, String cpu) {
        super(assetCode, name, purchasePrice, usedYears);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        super.inputData(scanner, arrAsset, index);
        while (true) {
            System.out.print("Nhập dung lượng RAM (GB): ");
            try {
                this.ram = Integer.parseInt(scanner.nextLine());
                if (this.ram > 0) break;
                System.out.println("Lỗi: RAM phải lớn hơn 0 GB.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên.");
            }
        }
        System.out.print("Nhập thông tin vi xử lý CPU: ");
        this.cpu = scanner.nextLine().trim();
    }


    @Override
    public double getMarketValue() {
        double value = this.purchasePrice - (this.purchasePrice * 0.20 * this.usedYears);
        return Math.max(value, 0);
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.printf("| Cấu hình: %s / %dGB RAM | Giá trị hiện tại: %,14.2f VND |\n", cpu, ram, getMarketValue());
    }
}

class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice() { super(); }

    public NetworkDevice(String assetCode, String name, double purchasePrice, int usedYears, int numberOfPorts) {
        super(assetCode, name, purchasePrice, usedYears);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public void inputData(Scanner scanner, Asset[] arrAsset, int index) {
        super.inputData(scanner, arrAsset, index);
        while (true) {
            System.out.print("Nhập số lượng cổng mạng (Ports): ");
            try {
                this.numberOfPorts = Integer.parseInt(scanner.nextLine());
                if (this.numberOfPorts > 0) break;
                System.out.println("Lỗi: Số cổng phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên.");
            }
        }
    }

    @Override
    public double getMarketValue() {
        double value = this.purchasePrice - (this.purchasePrice * 0.10 * this.usedYears);
        return Math.max(value, 0);
    }

    @Override
    public void displayData() {
        super.displayData();
        System.out.printf("| Số Port: %-3d                  | Giá trị hiện tại: %,14.2f VND |\n", numberOfPorts, getMarketValue());
    }
}


public class Main {
    private static Asset[] techAssets = new Asset[1000];
    private static int assetCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initMockData();

        while (true) {
            System.out.println("\n============= HỆ THỐNG QUẢN LÝ TÀI SẢN TECHASSET =============");
            System.out.println("1. Nhập và thêm mới tài sản (Computer / NetworkDevice)");
            System.out.println("2. Xuất báo cáo danh sách tài sản (Khấu hao tài sản)");
            System.out.println("3. Tìm kiếm tài sản theo mã CODE (String)");
            System.out.println("4. Tìm kiếm tài sản có giá mua LỚN HƠN mức chỉ định (double)");
            System.out.println("5. Tìm và sửa đổi giá gốc tài sản");
            System.out.println("6. Thoát chương trình");
            System.out.println("===============================================================");
            System.out.print("Lựa chọn của bạn (1-6): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addNewAsset(scanner);
                case "2" -> generateAssetReport();
                case "3" -> {
                    System.out.print("Nhập mã tài sản cần tìm: ");
                    String code = scanner.nextLine().trim();
                    searchAssets(code);
                }
                case "4" -> {
                    System.out.print("Nhập mức giá sàn muốn lọc (Tìm các tài sản lớn hơn giá này): ");
                    try {
                        double priceFloor = Double.parseDouble(scanner.nextLine());
                        searchAssets(priceFloor);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: Giá nhập vào phải là số thực hợp lệ.");
                    }
                }
                case "5" -> updateAssetPrice(scanner);
                case "6" -> {
                    System.out.println("Đang đóng TechAsset... Hệ thống dừng hoạt động!");
                    System.exit(0);
                }
                default -> System.out.println("Lỗi: Lựa chọn không hợp lệ, vui lòng nhập lại từ 1 đến 6.");
            }
        }
    }

    private static void addNewAsset(Scanner scanner) {
        if (assetCount >= techAssets.length) {
            System.out.println("Kho lưu trữ tài sản của công ty đã đầy.");
            return;
        }
        System.out.println("Chọn phân nhóm tài sản kỹ thuật:");
        System.out.println("1. Máy tính điện tử (Computer)");
        System.out.println("2. Thiết bị hạ tầng mạng (NetworkDevice)");
        System.out.print("Lựa chọn: ");
        String sub = scanner.nextLine().trim();

        if (sub.equals("1")) {
            Computer c = new Computer();
            c.inputData(scanner, techAssets, assetCount);
            techAssets[assetCount++] = c;
            System.out.println("Thêm máy tính mới thành công.");
        } else if (sub.equals("2")) {
            NetworkDevice nd = new NetworkDevice();
            nd.inputData(scanner, techAssets, assetCount);
            techAssets[assetCount++] = nd;
            System.out.println("Thêm thiết bị mạng mới thành công.");
        } else {
            System.out.println("Hủy thao tác do nhập sai tùy chọn.");
        }
    }

    private static void generateAssetReport() {
        if (assetCount == 0) {
            System.out.println("Hệ thống chưa quản lý tài sản nào.");
            return;
        }
        System.out.println("\n--- BÁO CÁO TOÀN BỘ GIÁ TRỊ TÀI SẢN ĐANG QUẢN LÝ (ĐA HÌNH OVERRIDING) ---");
        for (int i = 0; i < assetCount; i++) {
            showValue(techAssets[i]);
        }
    }

    private static void showValue(Asset a) {
        a.displayData();
    }

    private static void searchAssets(String assetCode) {
        boolean found = false;
        System.out.println("\n-> Kết quả tìm kiếm theo mã [" + assetCode + "]:");
        for (int i = 0; i < assetCount; i++) {
            if (techAssets[i].getAssetCode().equalsIgnoreCase(assetCode)) {
                techAssets[i].displayData();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Không tồn tại tài sản kỹ thuật nào trùng khớp mã trên.");
    }

    private static void searchAssets(double minPurchasePrice) {
        boolean found = false;
        System.out.printf("\n-> Kết quả lọc tài sản có giá mua > %,.2f VND:\n", minPurchasePrice);
        for (int i = 0; i < assetCount; i++) {
            if (techAssets[i].getPurchasePrice() > minPurchasePrice) {
                techAssets[i].displayData();
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy tài sản nào có giá mua cao hơn mức yêu cầu.");
    }


    private static void updateAssetPrice(Scanner scanner) {
        System.out.print("Nhập mã tài sản bạn cần cập nhật sửa đổi giá mua: ");
        String code = scanner.nextLine().trim();
        int foundIdx = -1;

        for (int i = 0; i < assetCount; i++) {
            if (techAssets[i].getAssetCode().equalsIgnoreCase(code)) {
                foundIdx = i;
                break;
            }
        }

        if (foundIdx == -1) {
            System.out.println("Không tìm thấy mã tài sản cần chỉnh sửa.");
            return;
        }

        Asset asset = techAssets[foundIdx];
        System.out.printf("Tài sản tìm thấy: %s (Giá hiện tại: %,.2f VND)\n", asset.getName(), asset.getPurchasePrice());
        while (true) {
            System.out.print("Nhập giá gốc mới cập nhật: ");
            try {
                double newPrice = Double.parseDouble(scanner.nextLine());
                if (newPrice > 0) {
                    asset.setPurchasePrice(newPrice);
                    System.out.println("Cập nhật lại giá mua gốc tài sản thành công!");
                    break;
                }
                System.out.println("Lỗi: Giá thành tiền phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Nhập số tiền hợp lệ.");
            }
        }
    }

    private static void initMockData() {
        techAssets[assetCount++] = new Computer("COM01", "PC Workstation IT", 25000000, 2, 32, "Intel Core i7");
        techAssets[assetCount++] = new NetworkDevice("NET02", "Cisco Switch Core", 45000000, 3, 48);
        techAssets[assetCount++] = new Computer("COM03", "Laptop Dell XPS", 35000000, 5, 16, "Intel Ultra 7");
    }
}