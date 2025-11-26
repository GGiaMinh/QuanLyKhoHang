package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.ThongKeDAO;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Model.ThongKe_MayTinh;
import chezis.sof203.Model.ThongKe_Phieu;
import java.sql.Date;
import java.util.List;

public class ThongKeService implements ThongKeDAO {

    public List getAllMayTinh() {
        return get_MayTinh_LN_LX_DAO();
    }

    public List getAllPhieu() {
        return getAllPhieuDAO();
    }

    public List getMayTinh(String s) {
        if (s.isBlank()) {
            AnnounceLib.announceWar("Bạn chưa nhập gì vào thanh tìm kiếm!");
            return null;
        }

        List<ThongKe_MayTinh> mtList = getMayTinhDAO(s);

        if (mtList == null || mtList.isEmpty()) {
            AnnounceLib.announceInfo("Không tìm thấy bất kì sản phẩm nào với mã " + s + "!");
            return null;
        } else {
            return mtList;
        }
    }

    public List<ThongKe_Phieu> getPhieuByDateRange(Date fromDate, Date toDate) {
        return ThongKeDAO.filterByDate(fromDate, toDate);
    }

    public List<ThongKe_Phieu> getPhieuByPriceRange(double priceFrom, double priceTo) {
        return ThongKeDAO.filterByPrice(priceFrom, priceTo);
    }

    public List<ThongKe_Phieu> getReloadAllPhieu() {
        return ThongKeDAO.getAllPhieu();  // Gọi phương thức getAllPhieu từ DAO
    }
//
//    public void processChiTietPhieu() {
//        // Lấy danh sách chi tiết phiếu
//        List<Object> chiTietPhieuList = ThongKeDAO.getChiTietPhieuByMaPhieu("PN12345");
//
//        // Xử lý kết quả
//        for (Object obj : chiTietPhieuList) {
//            if (obj instanceof ChiTietPhieuNhap) {
//                ChiTietPhieuNhap chiTiet = (ChiTietPhieuNhap) obj;
//                // Xử lý chi tiết phiếu nhập
//                System.out.println("Phiếu nhập: " + chiTiet.getMaPhieu());
//            } else if (obj instanceof ChiTietPhieuXuat) {
//                ChiTietPhieuXuat chiTiet = (ChiTietPhieuXuat) obj;
//                // Xử lý chi tiết phiếu xuất
//                System.out.println("Phiếu xuất: " + chiTiet.getMaPhieu());
//            }
//        }
//    }
}
