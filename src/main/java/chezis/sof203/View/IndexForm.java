/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package chezis.sof203.View;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.ExtendsLibrary.Auth;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Model.MayTinh;
import chezis.sof203.Model.NhaCungCap;
import chezis.sof203.Model.PhieuNhap;
import chezis.sof203.Model.PhieuXuat;
import chezis.sof203.Model.ThongKe_MayTinh;
import chezis.sof203.Model.ThongKe_Phieu;
import chezis.sof203.Services.ChiTietPhieuNhapService;
import chezis.sof203.Services.KhoHangService;
import chezis.sof203.Services.NhaCungCapService;
import chezis.sof203.Services.NhapHangService;
import chezis.sof203.Services.PhieuNhapService;
import chezis.sof203.Services.PhieuXuatService;
import chezis.sof203.Services.ThongKeService;
import chezis.sof203.Services.UserSettingService;
import chezis.sof203.Services.XuatHangService;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.awt.Point;
import java.awt.event.*;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.geom.RoundRectangle2D;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author Chezis P
 */
public class IndexForm extends javax.swing.JFrame {

    public static String userName = null;
    private static String userRole = null;

    private DefaultTableModel modelKhoHang;
    private DefaultTableModel modelSetting;
    private DefaultTableModel modelNCC;
    private DefaultTableModel modelNhapHang_ListMaytinh;
    private DefaultTableModel modelNhapHang_ItemList;
    private DefaultTableModel modelPhieuNhap;
    private DefaultTableModel modelXuatHang_ListMaytinh;
    private DefaultTableModel modelXuatHang_ItemList;
    private DefaultTableModel modelPhieuXuat;
    private DefaultTableModel modelTK_MayTinh;
    private DefaultTableModel modelTK_Phieu;

    private KhoHangService serviceKhoHang;
    private UserSettingService serviceSetting;
    private NhaCungCapService serviceNCC;
    private NhapHangService serviceNhapHang;
    private PhieuNhapService servicePhieuNhap;
    private PhieuXuatService servicePhieuXuat;
    private XuatHangService serviceXuatHang;
    private ThongKeService serviceThongKe;
    private ChiTietPhieuNhapService serviceCTPN;

    private boolean Setting_isViewCurrPass = false;
    private boolean Setting_isViewNewPass = false;
    private boolean Setting_isViewNewPass1 = false;
    private boolean Setting_isViewPass_createAccount = false;

    private List<ChiTietPhieuXuat> danhSachChiTietPhieuXuat = new ArrayList<>();

    private int NCC_CountTimeSearchFieldPressed = 0;
    private int ThongKe_CountTimeSearchFieldPressed = 0;
    private int NhapHang_ItemListCount = 0;
    private int XuatHang_ItemListCount = 0;
    private BigDecimal NhapHang_TongTien = new BigDecimal(0);
    private BigDecimal XuatHang_TongTien = new BigDecimal(0);
    private final DecimalFormat vndCurrency = new DecimalFormat("#,##0");
    Point initialClick = new Point();

    public IndexForm() {
        AnnounceLib.announceErr("Vui lòng đăng nhập !");
        System.exit(0);
    }

    public IndexForm(String username) {
        userName = username;
        initComponents();
        setResizable(false);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        initCustomComponents(); 
        userRole = Auth.roleCheck(username);
        if ( userRole.equalsIgnoreCase("admin") ) {
            initAllData();
        } else if ( userRole.equalsIgnoreCase("staff") ) {
            initStaffDataOnly();
        } else { 
            System.exit(0);
        }

        DecoratedBar.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint(); // Lưu tọa độ khi chuột được nhấn
            }
        });

        DecoratedBar.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;

                setLocation(getLocation().x + xMoved, getLocation().y + yMoved);
            }
        });

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                switch (JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thoát chương trình ?", "Asking Client", JOptionPane.YES_NO_OPTION)) {
                    case JOptionPane.YES_OPTION:
                        System.exit(0);
                    case JOptionPane.NO_OPTION:
                        break;
                    default:
                        break;
                }
            }
        });

        this.setShape(new RoundRectangle2D.Double(0, 0, this.getWidth(), this.getHeight(), 15, 15));

        lblUserTag.setText("@" + username);
    }

    private void hide_all_and_show(JPanel j) {
        pnKhoHang.setVisible(false);
        btnKhoHang.setBackground(Color.decode("#fdc607"));
        pnNhaCungCap.setVisible(false);
        btnNhaCungCap.setBackground(Color.decode("#fdc607"));
        pnNhapHang.setVisible(false);
        btnNhapHang.setBackground(Color.decode("#fdc607"));
        pnPhieuNhap.setVisible(false);
        btnPhieuNhap.setBackground(Color.decode("#fdc607"));
        pnXuatHang.setVisible(false);
        btnXuatHang.setBackground(Color.decode("#fdc607"));
        pnPhieuXuat.setVisible(false);
        btnPhieuXuat.setBackground(Color.decode("#fdc607"));
        pnThongKe.setVisible(false);
        btnDashboard.setBackground(Color.decode("#fdc607"));
        pnTaiKhoan.setVisible(false);
        btnUserEditing.setBackground(Color.decode("#fdc607"));
        pnTaiKhoanForStaff.setVisible(false);
        btnUserEditingForStaff.setBackground(Color.decode("#fdc607"));
        j.setVisible(true);
    }

    private void initAllData() {
        btnUserEditingForStaff.setVisible(false);
        hide_all_and_show(pnKhoHang);

        this.modelKhoHang = (DefaultTableModel) tblKhoHang.getModel();
        this.serviceKhoHang = new KhoHangService();

        this.modelSetting = (DefaultTableModel) tblUsers.getModel();
        this.serviceSetting = new UserSettingService();

        this.modelNCC = (DefaultTableModel) tblNCC.getModel();
        this.serviceNCC = new NhaCungCapService();

        this.modelSetting = (DefaultTableModel) tblUsers.getModel();
        this.serviceSetting = new UserSettingService();

        this.modelPhieuNhap = (DefaultTableModel) tblPN_PNLIST.getModel();
        this.servicePhieuNhap = new PhieuNhapService();

        this.modelNhapHang_ListMaytinh = (DefaultTableModel) tblNH_MayTinhList.getModel();
        this.modelNhapHang_ItemList = (DefaultTableModel) tblNH_ItemList.getModel();
        this.serviceNhapHang = new NhapHangService();

        this.modelXuatHang_ListMaytinh = (DefaultTableModel) tblXH_MayTinhList.getModel();
        this.modelXuatHang_ItemList = (DefaultTableModel) tblXH_ItemList.getModel();
        this.serviceXuatHang = new XuatHangService();

        this.modelPhieuXuat = (DefaultTableModel) tblPX_PXLIST.getModel();
        this.servicePhieuXuat = new PhieuXuatService();

        this.modelPhieuNhap = (DefaultTableModel) tblPN_PNLIST.getModel();
        this.servicePhieuNhap = new PhieuNhapService();

        this.modelTK_MayTinh = (DefaultTableModel) tblTK_MayTinh.getModel();
        this.modelTK_Phieu = (DefaultTableModel) tblTK_Phieu.getModel();
        this.serviceThongKe = new ThongKeService();

        this.serviceCTPN = new ChiTietPhieuNhapService();

        initKhoHangData();
        initNhaCungCapData();
        initNhapHangData();
        initPhieuXuatData();
        initXuatHangData();
        initUserSettingData("@" + userName);
        initPhieuNhapData();
        initThongKeData();

        btnKhoHang.setBackground(Color.decode("#c49800"));
        set_default_changePassword_echoChar();
    }

    private void initStaffDataOnly() {
        hide_all_and_show(pnKhoHang);
        btnPhieuNhap.setVisible(false);
        btnPhieuXuat.setVisible(false);
        btnDashboard.setVisible(false);
        btnUserEditing.setVisible(false);

        this.modelKhoHang = (DefaultTableModel) tblKhoHang.getModel();
        this.serviceKhoHang = new KhoHangService();
        
        this.modelNCC = (DefaultTableModel) tblNCC.getModel();
        this.serviceNCC = new NhaCungCapService();

        this.modelNCC = (DefaultTableModel) tblNCC.getModel();
        this.serviceNCC = new NhaCungCapService();

        this.modelNhapHang_ListMaytinh = (DefaultTableModel) tblNH_MayTinhList.getModel();
        this.modelNhapHang_ItemList = (DefaultTableModel) tblNH_ItemList.getModel();
        this.serviceNhapHang = new NhapHangService();

        this.modelXuatHang_ListMaytinh = (DefaultTableModel) tblXH_MayTinhList.getModel();
        this.modelXuatHang_ItemList = (DefaultTableModel) tblXH_ItemList.getModel();
        this.serviceXuatHang = new XuatHangService();

        this.modelSetting = (DefaultTableModel) tblUsers.getModel();
        this.serviceSetting = new UserSettingService();

        this.modelNCC = (DefaultTableModel) tblNCC.getModel();
        this.serviceNCC = new NhaCungCapService();

        this.modelNhapHang_ListMaytinh = (DefaultTableModel) tblNH_MayTinhList.getModel();
        this.modelNhapHang_ItemList = (DefaultTableModel) tblNH_ItemList.getModel();
        this.serviceNhapHang = new NhapHangService();

        this.modelXuatHang_ListMaytinh = (DefaultTableModel) tblXH_MayTinhList.getModel();
        this.modelXuatHang_ItemList = (DefaultTableModel) tblXH_ItemList.getModel();
        this.serviceXuatHang = new XuatHangService();

        this.serviceCTPN = new ChiTietPhieuNhapService();

        initKhoHangData();
        initNhaCungCapData();
        initNhapHangData();
        initXuatHangData();
        setting_lblUsername1.setText("@" + userName);
        lblUserRole1.setText(userRole);
        
//        initPhieuXuatData();
//        initUserSettingData("@" + userName);
//        initPhieuNhapData();
//        initThongKeData();

        btnKhoHang.setBackground(Color.decode("#c49800"));
        set_default_changePassword_echoChar();
    }

    private void initUserSettingData(String username) {
        setting_lblUsername.setText(username);
        List<Object> settingList = serviceSetting.initSettingData();
        modelSetting.setRowCount(0);
        lblUserRole.setText(userRole);
        for (Object x : settingList) {
            modelSetting.addRow((Object[]) x);
        }
        if (lblRoleText.getText().equalsIgnoreCase("user")) {
            btnUserEditing.setVisible(false);
        }
    }

    private void initThongKe_PhieuData() {
        List<ThongKe_Phieu> phieuList = serviceThongKe.getAllPhieu();
        modelTK_Phieu.setRowCount(0);
        for (ThongKe_Phieu x : phieuList) {
            modelTK_Phieu.addRow(new Object[]{
                x.getMaPhieu(), x.getNguoiTao(), x.getThoiGianTao(), vndCurrency.format(x.getTongTien()) + " VND"
            });
        }
    }

    private void initThongKe_MayTinhData() {
        List<ThongKe_MayTinh> mtList = serviceThongKe.getAllMayTinh();
        modelTK_MayTinh.setRowCount(0);
        for (ThongKe_MayTinh x : mtList) {
            modelTK_MayTinh.addRow(new Object[]{
                x.getStt(), x.getMaMay(), x.getTenMay(), x.getSoLanNhap(), x.getSoLanXuat()
            });
        }
    }

    private void initThongKeCountDatas() {
        int slSanPham = modelKhoHang.getRowCount();
        int slNhaCungCap = modelNCC.getRowCount();
        int slUser = modelSetting.getRowCount();

        lblTK_ProductCount.setText(String.valueOf(slSanPham));
        lblTK_NCCcount.setText(String.valueOf(slNhaCungCap));
        lblTK_userCount.setText(String.valueOf(slUser));
    }

    private void initThongKeData() {
        initThongKe_MayTinhData();
        initThongKe_PhieuData();
        initThongKeCountDatas();
        System.out.println("Done loading ThongKe Data");
    }

    private void initKhoHangData() {
        tblKhoHang.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        TableColumnModel columnModel = tblKhoHang.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(125);
        columnModel.getColumn(1).setPreferredWidth(250); // Tên máy
        columnModel.getColumn(2).setPreferredWidth(75);
        columnModel.getColumn(3).setPreferredWidth(150);
        columnModel.getColumn(4).setPreferredWidth(200); // Tên CPU
        columnModel.getColumn(5).setPreferredWidth(120);
        List<MayTinh> mtList = serviceKhoHang.getMayTinh();
        modelKhoHang.setRowCount(0);
        for (MayTinh x : mtList) {
            // maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, oCung
            modelKhoHang.addRow(new Object[]{
                x.getMaMay(),
                x.getTenMay(),
                x.getSoLuong(),
                vndCurrency.format(x.getGiaTien()) + " VND",
                x.getTenCPU(),
                x.getTsRam(),
                String.valueOf(x.getRom()) + " Gb"
            });
        }
        System.out.println("Done loading KhoHang Data");
    }

    private void initNhaCungCapData() {
        tblNCC.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        TableColumnModel columnModel = tblNCC.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(100);
        columnModel.getColumn(1).setPreferredWidth(300);
        columnModel.getColumn(2).setPreferredWidth(100);
        columnModel.getColumn(3).setPreferredWidth(495);

        // biết sao để setRowCount ở dưới k ? lỡ get không được thì không xóa hàng cũ
        List<NhaCungCap> nccList = serviceNCC.getAllNhaCungCap();
        modelNCC.setRowCount(0);
        for (NhaCungCap x : nccList) {
            modelNCC.addRow(new Object[]{
                x.getMaNCC(),
                x.getTenNCC(),
                x.getSDT(),
                x.getDiaChi()
            });
        }
        System.out.println("Done loading NhaCungCap Data");
    }

    private void initNhapHangData() {
        txtNH_SoLuong.setValue(1);
        txtNH_SoTien.setText("0");
        initKhoHang_TableMayTinhData();
        initKhoHang_NhaCungCapList();
        txtNH_MaPhieuNhap.setText(serviceNhapHang.getNewMaPhieu());
        txtNH_NguoiTaoPhieu.setText(userName);
        System.out.println("Done loading NhapHang Data");
    }

    private void initKhoHang_NhaCungCapList() {
        List<String> nccList = serviceNhapHang.getAllNhaCungCap();
        cboNH_NhaCungCapList.removeAllItems();
        for (String s : nccList) {
            cboNH_NhaCungCapList.addItem(s);
        }
        System.out.println("Done loading NhapHang - NhaCungCapList Data");
    }

    private void initKhoHang_TableMayTinhData() {
        txtNH_SearchField.setText(null);
        List<MayTinh> mtList = serviceNhapHang.getAllNhapHang();
        modelNhapHang_ListMaytinh.setRowCount(0);
        for (MayTinh x : mtList) {
            modelNhapHang_ListMaytinh.addRow(new Object[]{
                x.getMaMay(),
                x.getTenMay(),
                x.getSoLuong(),
                x.getGiaTien()
            });
        }
        modelNhapHang_ItemList.setRowCount(0);
        System.out.println("Done loading NhapHang - MayTinhList Data");
    }

    private void initPhieuXuatData() {
        List<PhieuXuat> pxList = servicePhieuXuat.getAllPhieuXuat();

        modelPhieuXuat.setRowCount(0);

        int countPhieuXuat = 0;
        for (PhieuXuat x : pxList) {
            modelPhieuXuat.addRow(new Object[]{
                ++countPhieuXuat,
                x.getMaPhieu(),
                x.getNguoiTao(),
                x.getThoiGianTao(),
                vndCurrency.format(x.getTongTien()) + " VNĐ"
            });
        }
    }

    private void initXuatHangData() {
        // **1. Hiển thị danh sách máy tính lên bảng**
        List<MayTinh> mtList = serviceKhoHang.getMayTinh(); // Lấy danh sách máy tính từ kho
        modelXuatHang_ListMaytinh.setRowCount(0); // Xóa dữ liệu cũ
        for (MayTinh x : mtList) {
            modelXuatHang_ListMaytinh.addRow(new Object[]{
                x.getMaMay(),
                x.getTenMay(),
                x.getSoLuong(),
                x.getGiaTien()
            });
        }

        // **2. Khởi tạo mã phiếu xuất**
        String maxMaPhieu = serviceXuatHang.getMaxMaPhieu(); // Lấy mã phiếu xuất lớn nhất
        if (maxMaPhieu != null) {
            int soPhieu = Integer.parseInt(maxMaPhieu.substring(2)) + 1;
            txtXH_MaPhieuXuatt.setText("PX" + soPhieu); // Hiển thị mã phiếu xuất mới
        } else {
            txtXH_MaPhieuXuatt.setText("PX1"); // Nếu không có phiếu nào, khởi tạo mã đầu tiên
        }

        // **3. Gán tên người tạo phiếu**
        txtXH_NguoiTaoPhieu.setText(userName);
        txtXH_SoTien.setText("0");
        txtXH_SoLuong.setValue(1);

    }

    public void updateTableKhoHang(DefaultTableModel tableModel) {
        tblKhoHang.setModel(tableModel);
    }

    public void updateTableNCC(DefaultTableModel tableModel) {
        tblNCC.setModel(tableModel);
    }

    public void updateTablePhieuNhap(DefaultTableModel tableModel) {
        tblPN_PNLIST.setModel(tableModel);
    }

    public void updateTablePhieuXuat(DefaultTableModel tableModel) {
        tblPX_PXLIST.setModel(tableModel);
    }

    private void SearchMayTinh(String keyWord) {
        List<MayTinh> filTeredList = serviceKhoHang.searchMayTinh(keyWord);

        if (filTeredList == null || filTeredList.isEmpty()) {
            return;
        }

        modelKhoHang.setRowCount(0);
        for (MayTinh mt : filTeredList) {
            modelKhoHang.addRow(new Object[]{
                mt.getMaMay(),
                mt.getTenMay(),
                mt.getSoLuong(),
                mt.getGiaTien(),
                mt.getTenCPU(),
                mt.getTsRam(),
                String.valueOf(mt.getRom()) + " Gb"
            });
        }
    }

    private void updateSortData(List<MayTinh> sortedList) {
        DefaultTableModel model = (DefaultTableModel) tblKhoHang.getModel();

        // Xóa tất cả các dòng cũ trong bảng
        model.setRowCount(0);

        // Thêm các dòng đã sắp xếp vào bảng
        for (MayTinh mayTinh : sortedList) {
            model.addRow(new Object[]{
                mayTinh.getMaMay(),
                mayTinh.getTenMay(),
                mayTinh.getSoLuong(),
                mayTinh.getGiaTien(),
                mayTinh.getTenCPU(),
                mayTinh.getTsRam(),
                String.valueOf(mayTinh.getRom()) + " Gb"
            });
        }
    }

    private void sortPhieuNhapByTongTien(boolean isAscending, BigDecimal giaTu, BigDecimal giaDen) {
        NhapHangService nhapHangService = new NhapHangService();
        List<Map<String, Object>> danhSachPhieuNhap = nhapHangService.getAllPhieuNhapSortedByTongTien(isAscending, giaTu, giaDen);

        // Xóa dữ liệu cũ trên bảng
        DefaultTableModel tableModel = (DefaultTableModel) tblPN_PNLIST.getModel();
        tableModel.setRowCount(0);

        // Kiểm tra dữ liệu và thêm vào bảng
        if (danhSachPhieuNhap != null) {
            for (Map<String, Object> phieu : danhSachPhieuNhap) {
                tableModel.addRow(new Object[]{
                    phieu.get("STT"),
                    phieu.get("maPhieu"),
                    phieu.get("tenNCC"),
                    phieu.get("nguoiTao"),
                    phieu.get("thoiGianTao"),
                    vndCurrency.format(phieu.get("tongTien"))
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "Không có dữ liệu để hiển thị.");
        }
    }

    private void sortPhieuNhapByDate(boolean isAscending, Date startDate, Date endDate) {
        NhapHangService nhapHangService = new NhapHangService();
        // Gọi phương thức trong service để lấy danh sách phiếu nhập đã sắp xếp theo ngày
        List<Map<String, Object>> danhSachPhieuNhap = nhapHangService.getAllPhieuNhapSortedByDate(isAscending, startDate, endDate);

        // Lấy model của bảng để xóa dữ liệu cũ
        DefaultTableModel tableModel = (DefaultTableModel) tblPN_PNLIST.getModel();
        tableModel.setRowCount(0); // Xóa tất cả dòng trong bảng

        // Kiểm tra xem có dữ liệu không và thêm dữ liệu vào bảng
        if (danhSachPhieuNhap != null) {
            for (Map<String, Object> phieu : danhSachPhieuNhap) {
                tableModel.addRow(new Object[]{
                    phieu.get("STT"),
                    phieu.get("maPhieu"),
                    phieu.get("tenNCC"),
                    phieu.get("nguoiTao"),
                    phieu.get("thoiGianTao"),
                    phieu.get("tongTien")
                });
            }
        } else {
            // Nếu không có dữ liệu, thông báo cho người dùng
            JOptionPane.showMessageDialog(this, "Không có dữ liệu để hiển thị.");
        }
    }

    private void initPhieuNhapData() {
        // Cấu hình chế độ tự động điều chỉnh cột

        // Lấy dữ liệu từ service
        List<PhieuNhap> pnList = servicePhieuNhap.getAllPhieuNhap();

        // Xóa dữ liệu cũ trong model
        modelPhieuNhap.setRowCount(0);

        // Thêm từng dòng dữ liệu vào bảng
        int index = 1;
        for (PhieuNhap pn : pnList) {
            modelPhieuNhap.addRow(new Object[]{
                index++, // STT tự tăng
                pn.getMaPN(), // Mã phiếu
                pn.getNhaCC(), // Nhà cung cấp
                pn.getNguoiTao(), // Người tạo
                pn.getNgayTao(), // Thời gian tạo
                vndCurrency.format(pn.getTongTien()) // Tổng tiền (định dạng VND)
            });
        }

        System.out.println("Done loading PhieuNhap Data");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGroup_pnTaiKhoan_mdCreateAccount_isAdmin = new javax.swing.ButtonGroup();
        DecoratedBar = new javax.swing.JPanel();
        lblTitle_MainText = new javax.swing.JLabel();
        lblTitle_Close = new javax.swing.JLabel();
        lblTitle_Minimize = new javax.swing.JLabel();
        jblMenu = new javax.swing.JPanel();
        UserIcon = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        lblUserTag = new javax.swing.JLabel();
        closeMenu = new javax.swing.JLabel();
        btnKhoHang = new javax.swing.JButton();
        btnNhaCungCap = new javax.swing.JButton();
        btnNhapHang = new javax.swing.JButton();
        btnXuatHang = new javax.swing.JButton();
        btnPhieuNhap = new javax.swing.JButton();
        btnPhieuXuat = new javax.swing.JButton();
        btnDashboard = new javax.swing.JButton();
        btnUserEditing = new javax.swing.JButton();
        btnUserEditingForStaff = new javax.swing.JButton();
        imgBackgroundMenu = new javax.swing.JLabel();
        jblMenuClosed = new javax.swing.JPanel();
        signout = new javax.swing.JLabel();
        exit = new javax.swing.JLabel();
        openMenu = new javax.swing.JLabel();
        imgBackground = new javax.swing.JLabel();
        pnKhoHang = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKhoHang = new javax.swing.JTable();
        paneChucNang = new javax.swing.JPanel();
        btnThem = new javax.swing.JLabel();
        btnDelete = new javax.swing.JLabel();
        btnEdit = new javax.swing.JLabel();
        btnViewInfo = new javax.swing.JLabel();
        btnNhapExcel = new javax.swing.JLabel();
        btnXuatExcel = new javax.swing.JLabel();
        paneKH_TimKiem = new javax.swing.JPanel();
        cboSort = new javax.swing.JComboBox<>();
        txtSearch = new javax.swing.JTextField();
        btnReload = new javax.swing.JLabel();
        pnNhaCungCap = new javax.swing.JPanel();
        paneNCC_ChucNang = new javax.swing.JPanel();
        btnNCC_Add = new javax.swing.JLabel();
        btnNCC_Delete = new javax.swing.JLabel();
        btnNCC_Edit = new javax.swing.JLabel();
        btnNCC_NhapExcel = new javax.swing.JLabel();
        btnNCC_XuatExcel = new javax.swing.JLabel();
        paneNCC_SearchEngine = new javax.swing.JPanel();
        cboNCC_SearchBy = new javax.swing.JComboBox<>();
        txtNCC_Search = new javax.swing.JTextField();
        iconNCC_Reload = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblNCC = new javax.swing.JTable();
        pnNhapHang = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        txtNH_SearchField = new javax.swing.JTextField();
        btnNH_Reload = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblNH_MayTinhList = new javax.swing.JTable();
        lblNH_SoLuong = new javax.swing.JLabel();
        btnNH_AddToNhapHang = new javax.swing.JButton();
        lblNH_MaPhieuNhap = new javax.swing.JLabel();
        txtNH_MaPhieuNhap = new javax.swing.JTextField();
        lblNH_NhaCungCap = new javax.swing.JLabel();
        lblNH_NguoiTaoPhieu = new javax.swing.JLabel();
        txtNH_NguoiTaoPhieu = new javax.swing.JTextField();
        cboNH_NhaCungCapList = new javax.swing.JComboBox<>();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblNH_ItemList = new javax.swing.JTable();
        btnNH_EditQuantity = new javax.swing.JButton();
        btnNH_DeleteItem = new javax.swing.JButton();
        lblNH_TongTien = new javax.swing.JLabel();
        txtNH_SoTien = new javax.swing.JLabel();
        btnNH_CreatePhieuNhap = new javax.swing.JButton();
        txtNH_SoLuong = new javax.swing.JSpinner();
        lblNH_DVTT = new javax.swing.JLabel();
        pnPhieuNhap = new javax.swing.JPanel();
        jSplitPane1 = new javax.swing.JSplitPane();
        jPanel2 = new javax.swing.JPanel();
        btnPN_Delete = new javax.swing.JLabel();
        btnPN_Edit = new javax.swing.JLabel();
        btnPN_View = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnPN_ImportExcel = new javax.swing.JLabel();
        btnPN_ExportExcel = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        cboPN_SortBy = new javax.swing.JComboBox<>();
        txtPN_SearchField = new javax.swing.JTextField();
        btnPN_Reload = new javax.swing.JLabel();
        pnPN_SortFromDateToDate = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtPN_FromDate = new com.toedter.calendar.JDateChooser();
        txtPN_ToDate = new com.toedter.calendar.JDateChooser();
        pnPN_SortFromPriceToPrice = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtPN_FromPrice = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtPN_ToPrice = new javax.swing.JTextField();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblPN_PNLIST = new javax.swing.JTable();
        pnXuatHang = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        txtXH_SearchField = new javax.swing.JTextField();
        btnXH_Reload = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        tblXH_MayTinhList = new javax.swing.JTable();
        lblXH_SoLuong = new javax.swing.JLabel();
        btnNH_AddToXuatHang = new javax.swing.JButton();
        lblXH_MaPhieuXuat = new javax.swing.JLabel();
        txtXH_MaPhieuXuatt = new javax.swing.JTextField();
        lblXH_NguoiTaoPhieu = new javax.swing.JLabel();
        txtXH_NguoiTaoPhieu = new javax.swing.JTextField();
        jScrollPane9 = new javax.swing.JScrollPane();
        tblXH_ItemList = new javax.swing.JTable();
        btnXH_EditQuantity = new javax.swing.JButton();
        btnXH_DeleteItem = new javax.swing.JButton();
        lblXH_TongTien = new javax.swing.JLabel();
        txtXH_SoTien = new javax.swing.JLabel();
        btnXH_CreatePhieuXuat = new javax.swing.JButton();
        txtXH_SoLuong = new javax.swing.JSpinner();
        lblXH_DonViTinh = new javax.swing.JLabel();
        pnPhieuXuat = new javax.swing.JPanel();
        jSplitPane2 = new javax.swing.JSplitPane();
        jPanel6 = new javax.swing.JPanel();
        btnPX_Delete = new javax.swing.JLabel();
        btnPX_Edit = new javax.swing.JLabel();
        btnPX_View = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        btnPX_ImportExcel = new javax.swing.JLabel();
        btnPX_ExportExcel = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        cboPX_SortBy = new javax.swing.JComboBox<>();
        txtPX_SearchField = new javax.swing.JTextField();
        btnPX_Reload = new javax.swing.JLabel();
        pnPX_SortFromDateToDate = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtPX_FromDate = new com.toedter.calendar.JDateChooser();
        txtPX_ToDate = new com.toedter.calendar.JDateChooser();
        pnPN_SortFromPriceToPrice1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtPX_FromPrice = new javax.swing.JTextField();
        txtPX_ToPrice = new javax.swing.JTextField();
        jScrollPane10 = new javax.swing.JScrollPane();
        tblPX_PXLIST = new javax.swing.JTable();
        pnThongKe = new javax.swing.JPanel();
        pnSLSP = new javax.swing.JPanel();
        imgProductCount = new javax.swing.JLabel();
        lblTK_ProductCount = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        pnSNCC = new javax.swing.JPanel();
        lblTK_NCCcount = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        imgNCCcounts = new javax.swing.JLabel();
        pnSLND = new javax.swing.JPanel();
        lblTK_userCount = new javax.swing.JLabel();
        imgUserCount = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblTK_MayTinh = new javax.swing.JTable();
        jPanel11 = new javax.swing.JPanel();
        txtTK_Search = new javax.swing.JTextField();
        btnTK_Reload = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tblTK_Phieu = new javax.swing.JTable();
        jPanel12 = new javax.swing.JPanel();
        btnTK_Phieu_View = new javax.swing.JLabel();
        btnTK_Phieu_Reload = new javax.swing.JLabel();
        jSplitPane3 = new javax.swing.JSplitPane();
        jPanel13 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        txtTK_Phieu_FromDate = new com.toedter.calendar.JDateChooser();
        jLabel15 = new javax.swing.JLabel();
        txtTK_Phieu_ToDate = new com.toedter.calendar.JDateChooser();
        jPanel14 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        txtTK_Phieu_FromPrice = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtTK_Phieu_ToPrice = new javax.swing.JTextField();
        pnTaiKhoan = new javax.swing.JPanel();
        setting_lblUsername = new javax.swing.JLabel();
        lblUserRole = new javax.swing.JLabel();
        lblUsernameText = new javax.swing.JLabel();
        lblRoleText = new javax.swing.JLabel();
        lblUsers = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        lblChangePassword = new javax.swing.JLabel();
        txtCurrPass = new javax.swing.JPasswordField();
        lblCurrentPassword = new javax.swing.JLabel();
        txtNewPass = new javax.swing.JPasswordField();
        lblCurrentPassword1 = new javax.swing.JLabel();
        txtNewPass1 = new javax.swing.JPasswordField();
        lblCurrentPassword2 = new javax.swing.JLabel();
        iconViewCurrentPass = new javax.swing.JLabel();
        iconViewNewPass = new javax.swing.JLabel();
        iconViewNewPass1 = new javax.swing.JLabel();
        btnChangePass = new javax.swing.JButton();
        lblCreateAccount = new javax.swing.JLabel();
        lbl_pnTaiKhoan_mdCreateAccount_Username = new javax.swing.JLabel();
        txt_pnTaiKhoan_mdCreateAccount_Username = new javax.swing.JTextField();
        lbl_pnTaiKhoan_mdCreateAccount_Username1 = new javax.swing.JLabel();
        icon_pnTaiKhoan_mdCreateAccount_ViewPassword = new javax.swing.JLabel();
        txt_pnTaiKhoan_mdCreateAccount_Password = new javax.swing.JPasswordField();
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount = new javax.swing.JButton();
        rdo_pnTaiKhoan_mdCreateAccount_Staff = new javax.swing.JRadioButton();
        rdo_pnTaiKhoan_mdCreateAccount_Admin = new javax.swing.JRadioButton();
        pnTaiKhoanForStaff = new javax.swing.JPanel();
        setting_lblUsername1 = new javax.swing.JLabel();
        lblUserRole1 = new javax.swing.JLabel();
        lblUsernameText1 = new javax.swing.JLabel();
        lblRoleText1 = new javax.swing.JLabel();
        lblChangePassword1 = new javax.swing.JLabel();
        txtCurrPass1 = new javax.swing.JPasswordField();
        lblCurrentPassword3 = new javax.swing.JLabel();
        txtNewPass2 = new javax.swing.JPasswordField();
        lblCurrentPassword4 = new javax.swing.JLabel();
        txtNewPass3 = new javax.swing.JPasswordField();
        lblCurrentPassword5 = new javax.swing.JLabel();
        iconViewCurrentPass1 = new javax.swing.JLabel();
        iconViewNewPass2 = new javax.swing.JLabel();
        iconViewNewPass3 = new javax.swing.JLabel();
        btnChangePass1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        DecoratedBar.setBackground(new java.awt.Color(255, 255, 255));

        lblTitle_MainText.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lblTitle_MainText.setText("Quản Lý Kho Hàng Laptop");

        lblTitle_Close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/TitleBar/close-title-bar.png"))); // NOI18N
        lblTitle_Close.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTitle_CloseMouseClicked(evt);
            }
        });

        lblTitle_Minimize.setIcon(new javax.swing.ImageIcon(getClass().getResource("/TitleBar/minimize-title-bar.png"))); // NOI18N
        lblTitle_Minimize.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblTitle_Minimize.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTitle_Minimize.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        lblTitle_Minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTitle_MinimizeMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout DecoratedBarLayout = new javax.swing.GroupLayout(DecoratedBar);
        DecoratedBar.setLayout(DecoratedBarLayout);
        DecoratedBarLayout.setHorizontalGroup(
            DecoratedBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DecoratedBarLayout.createSequentialGroup()
                .addContainerGap(603, Short.MAX_VALUE)
                .addComponent(lblTitle_MainText)
                .addGap(484, 484, 484)
                .addComponent(lblTitle_Minimize)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTitle_Close)
                .addGap(14, 14, 14))
        );
        DecoratedBarLayout.setVerticalGroup(
            DecoratedBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, DecoratedBarLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblTitle_MainText, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(lblTitle_Close, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblTitle_Minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        getContentPane().add(DecoratedBar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1290, 20));

        jblMenu.setPreferredSize(new java.awt.Dimension(300, 600));
        jblMenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        UserIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Users.png"))); // NOI18N
        jblMenu.add(UserIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblWelcome.setText("Welcome !");
        jblMenu.add(lblWelcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 60, -1, -1));

        lblUserTag.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblUserTag.setText("@tribui106");
        jblMenu.add(lblUserTag, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, -1, -1));

        closeMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/close.png"))); // NOI18N
        closeMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closeMenuMouseClicked(evt);
            }
        });
        jblMenu.add(closeMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 10, -1, 30));

        btnKhoHang.setBackground(new java.awt.Color(253, 198, 7));
        btnKhoHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnKhoHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/khohang.png"))); // NOI18N
        btnKhoHang.setText("Kho Hàng");
        btnKhoHang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnKhoHang.setFocusPainted(false);
        btnKhoHang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnKhoHang.setIconTextGap(15);
        btnKhoHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhoHangActionPerformed(evt);
            }
        });
        jblMenu.add(btnKhoHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 300, 40));

        btnNhaCungCap.setBackground(new java.awt.Color(253, 198, 7));
        btnNhaCungCap.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNhaCungCap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nhacungcap.png"))); // NOI18N
        btnNhaCungCap.setText("Nhà Cung Cấp");
        btnNhaCungCap.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnNhaCungCap.setFocusPainted(false);
        btnNhaCungCap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNhaCungCap.setIconTextGap(15);
        btnNhaCungCap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhaCungCapActionPerformed(evt);
            }
        });
        jblMenu.add(btnNhaCungCap, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 300, 40));

        btnNhapHang.setBackground(new java.awt.Color(253, 198, 7));
        btnNhapHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNhapHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/nhaphang.png"))); // NOI18N
        btnNhapHang.setText("Nhập Hàng");
        btnNhapHang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnNhapHang.setFocusPainted(false);
        btnNhapHang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnNhapHang.setIconTextGap(15);
        btnNhapHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNhapHangActionPerformed(evt);
            }
        });
        jblMenu.add(btnNhapHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 300, 40));

        btnXuatHang.setBackground(new java.awt.Color(253, 198, 7));
        btnXuatHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnXuatHang.setIcon(new javax.swing.ImageIcon(getClass().getResource("/xuathang.png"))); // NOI18N
        btnXuatHang.setText("Xuất Hàng");
        btnXuatHang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnXuatHang.setFocusPainted(false);
        btnXuatHang.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnXuatHang.setIconTextGap(15);
        btnXuatHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXuatHangActionPerformed(evt);
            }
        });
        jblMenu.add(btnXuatHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 300, 40));

        btnPhieuNhap.setBackground(new java.awt.Color(253, 198, 7));
        btnPhieuNhap.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPhieuNhap.setIcon(new javax.swing.ImageIcon(getClass().getResource("/phieunhap.png"))); // NOI18N
        btnPhieuNhap.setText("Phiếu Nhập");
        btnPhieuNhap.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnPhieuNhap.setFocusPainted(false);
        btnPhieuNhap.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPhieuNhap.setIconTextGap(15);
        btnPhieuNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhieuNhapActionPerformed(evt);
            }
        });
        jblMenu.add(btnPhieuNhap, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, 300, 40));

        btnPhieuXuat.setBackground(new java.awt.Color(253, 198, 7));
        btnPhieuXuat.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPhieuXuat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/phieuxuat.png"))); // NOI18N
        btnPhieuXuat.setText("Phiếu Xuất");
        btnPhieuXuat.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnPhieuXuat.setFocusPainted(false);
        btnPhieuXuat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPhieuXuat.setIconTextGap(15);
        btnPhieuXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhieuXuatActionPerformed(evt);
            }
        });
        jblMenu.add(btnPhieuXuat, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 430, 300, 40));

        btnDashboard.setBackground(new java.awt.Color(253, 198, 7));
        btnDashboard.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/thongke.png"))); // NOI18N
        btnDashboard.setText("Thống Kê");
        btnDashboard.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnDashboard.setFocusPainted(false);
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.setIconTextGap(15);
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });
        jblMenu.add(btnDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 470, 300, 40));

        btnUserEditing.setBackground(new java.awt.Color(253, 198, 7));
        btnUserEditing.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnUserEditing.setIcon(new javax.swing.ImageIcon(getClass().getResource("/user.png"))); // NOI18N
        btnUserEditing.setText("Tài Khoản");
        btnUserEditing.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnUserEditing.setFocusPainted(false);
        btnUserEditing.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUserEditing.setIconTextGap(15);
        btnUserEditing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUserEditingActionPerformed(evt);
            }
        });
        jblMenu.add(btnUserEditing, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 300, 40));

        btnUserEditingForStaff.setBackground(new java.awt.Color(253, 198, 7));
        btnUserEditingForStaff.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnUserEditingForStaff.setIcon(new javax.swing.ImageIcon(getClass().getResource("/user.png"))); // NOI18N
        btnUserEditingForStaff.setText("Tài Khoản");
        btnUserEditingForStaff.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 30, 1, 1));
        btnUserEditingForStaff.setFocusPainted(false);
        btnUserEditingForStaff.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnUserEditingForStaff.setIconTextGap(15);
        btnUserEditingForStaff.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUserEditingForStaffActionPerformed(evt);
            }
        });
        jblMenu.add(btnUserEditingForStaff, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 390, 300, 40));

        imgBackgroundMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/menuBar.png"))); // NOI18N
        jblMenu.add(imgBackgroundMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(-3, -4, 300, 610));

        getContentPane().add(jblMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 280, -1));

        jblMenuClosed.setBackground(new java.awt.Color(255, 255, 255));
        jblMenuClosed.setPreferredSize(new java.awt.Dimension(300, 600));
        jblMenuClosed.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        signout.setIcon(new javax.swing.ImageIcon(getClass().getResource("/signout.png"))); // NOI18N
        signout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signoutMouseClicked(evt);
            }
        });
        jblMenuClosed.add(signout, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, -1, -1));

        exit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/exit.png"))); // NOI18N
        exit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exitMouseClicked(evt);
            }
        });
        jblMenuClosed.add(exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, -1, -1));

        openMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/menu.png"))); // NOI18N
        openMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                openMenuMouseClicked(evt);
            }
        });
        jblMenuClosed.add(openMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(17, 10, -1, -1));

        imgBackground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/menuBarClosed.png"))); // NOI18N
        jblMenuClosed.add(imgBackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 280, -1));

        getContentPane().add(jblMenuClosed, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 280, -1));

        pnKhoHang.setBackground(new java.awt.Color(255, 255, 255));

        tblKhoHang.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblKhoHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Máy", "Tên Máy", "Số Lượng", "Đơn Giá", "Chip ( CPU )", "Ram", "Bộ Nhớ"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblKhoHang.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tblKhoHang.setRowHeight(25);
        tblKhoHang.setRowMargin(2);
        tblKhoHang.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblKhoHang.setShowGrid(true);
        tblKhoHang.getTableHeader().setReorderingAllowed(false);
        tblKhoHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKhoHangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKhoHang);
        if (tblKhoHang.getColumnModel().getColumnCount() > 0) {
            tblKhoHang.getColumnModel().getColumn(0).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(1).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(2).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(3).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(4).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(5).setResizable(false);
            tblKhoHang.getColumnModel().getColumn(6).setResizable(false);
        }

        paneChucNang.setBackground(new java.awt.Color(255, 255, 255));
        paneChucNang.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Chức năng", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION));
        paneChucNang.setToolTipText("Chức năng");
        paneChucNang.setName("Chức năng"); // NOI18N

        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnThem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/add.png"))); // NOI18N
        btnThem.setText("Thêm");
        btnThem.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnThem.setIconTextGap(5);
        btnThem.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnThem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnThemMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnThemMouseEntered(evt);
            }
        });

        btnDelete.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/trash.png"))); // NOI18N
        btnDelete.setText("Xóa");
        btnDelete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnDelete.setIconTextGap(5);
        btnDelete.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnDelete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnDeleteMouseClicked(evt);
            }
        });

        btnEdit.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/edit.png"))); // NOI18N
        btnEdit.setText("Sửa");
        btnEdit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnEdit.setIconTextGap(5);
        btnEdit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnEdit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEditMouseClicked(evt);
            }
        });

        btnViewInfo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnViewInfo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/info.png"))); // NOI18N
        btnViewInfo.setText("Xem chi tiết");
        btnViewInfo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnViewInfo.setIconTextGap(5);
        btnViewInfo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnViewInfo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnViewInfoMouseClicked(evt);
            }
        });

        btnNhapExcel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnNhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/excel.png"))); // NOI18N
        btnNhapExcel.setText("Nhập Excel");
        btnNhapExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNhapExcel.setIconTextGap(5);
        btnNhapExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNhapExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNhapExcelMouseClicked(evt);
            }
        });

        btnXuatExcel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnXuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/excel.png"))); // NOI18N
        btnXuatExcel.setText("Xuất Excel");
        btnXuatExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnXuatExcel.setIconTextGap(5);
        btnXuatExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnXuatExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnXuatExcelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout paneChucNangLayout = new javax.swing.GroupLayout(paneChucNang);
        paneChucNang.setLayout(paneChucNangLayout);
        paneChucNangLayout.setHorizontalGroup(
            paneChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneChucNangLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnThem)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addGap(18, 18, 18)
                .addComponent(btnEdit)
                .addGap(18, 18, 18)
                .addComponent(btnViewInfo)
                .addGap(18, 18, 18)
                .addComponent(btnNhapExcel)
                .addGap(18, 18, 18)
                .addComponent(btnXuatExcel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paneChucNangLayout.setVerticalGroup(
            paneChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paneChucNangLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paneChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnXuatExcel)
                    .addComponent(btnNhapExcel)
                    .addComponent(btnViewInfo)
                    .addComponent(btnEdit)
                    .addComponent(btnDelete)
                    .addComponent(btnThem))
                .addContainerGap())
        );

        paneKH_TimKiem.setBackground(new java.awt.Color(255, 255, 255));
        paneKH_TimKiem.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tìm kiếm", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION));

        cboSort.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboSort.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất Cả", "A-Z", "Z-A", "Giá Tăng Dần", "Giá Giảm Dần" }));
        cboSort.setBorder(null);
        cboSort.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboSortActionPerformed(evt);
            }
        });

        txtSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtSearchKeyPressed(evt);
            }
        });

        btnReload.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnReload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/reload32px.png"))); // NOI18N
        btnReload.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnReload.setIconTextGap(5);
        btnReload.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnReload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout paneKH_TimKiemLayout = new javax.swing.GroupLayout(paneKH_TimKiem);
        paneKH_TimKiem.setLayout(paneKH_TimKiemLayout);
        paneKH_TimKiemLayout.setHorizontalGroup(
            paneKH_TimKiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paneKH_TimKiemLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cboSort, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSearch)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnReload)
                .addContainerGap())
        );
        paneKH_TimKiemLayout.setVerticalGroup(
            paneKH_TimKiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneKH_TimKiemLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paneKH_TimKiemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnReload, javax.swing.GroupLayout.DEFAULT_SIZE, 57, Short.MAX_VALUE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 57, Short.MAX_VALUE)
                    .addComponent(cboSort))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnKhoHangLayout = new javax.swing.GroupLayout(pnKhoHang);
        pnKhoHang.setLayout(pnKhoHangLayout);
        pnKhoHangLayout.setHorizontalGroup(
            pnKhoHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1010, Short.MAX_VALUE)
            .addGroup(pnKhoHangLayout.createSequentialGroup()
                .addComponent(paneChucNang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paneKH_TimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnKhoHangLayout.setVerticalGroup(
            pnKhoHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnKhoHangLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnKhoHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paneChucNang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paneKH_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        getContentPane().add(pnKhoHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnNhaCungCap.setBackground(new java.awt.Color(255, 255, 255));
        pnNhaCungCap.setPreferredSize(new java.awt.Dimension(1010, 600));

        paneNCC_ChucNang.setBackground(new java.awt.Color(255, 255, 255));
        paneNCC_ChucNang.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Chức năng"));

        btnNCC_Add.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNCC_Add.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNCC_Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/add.png"))); // NOI18N
        btnNCC_Add.setText("Thêm");
        btnNCC_Add.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNCC_Add.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNCC_Add.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNCC_AddMouseClicked(evt);
            }
        });

        btnNCC_Delete.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNCC_Delete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNCC_Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/trash.png"))); // NOI18N
        btnNCC_Delete.setText("Xoá");
        btnNCC_Delete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNCC_Delete.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNCC_Delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNCC_DeleteMouseClicked(evt);
            }
        });

        btnNCC_Edit.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNCC_Edit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNCC_Edit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/edit.png"))); // NOI18N
        btnNCC_Edit.setText("Sửa");
        btnNCC_Edit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNCC_Edit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNCC_Edit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNCC_EditMouseClicked(evt);
            }
        });

        btnNCC_NhapExcel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNCC_NhapExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNCC_NhapExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/excel.png"))); // NOI18N
        btnNCC_NhapExcel.setText("Nhập Excel");
        btnNCC_NhapExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNCC_NhapExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNCC_NhapExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNCC_NhapExcelMouseClicked(evt);
            }
        });

        btnNCC_XuatExcel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnNCC_XuatExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNCC_XuatExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/excel.png"))); // NOI18N
        btnNCC_XuatExcel.setText("Xuất Excel");
        btnNCC_XuatExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNCC_XuatExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNCC_XuatExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNCC_XuatExcelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout paneNCC_ChucNangLayout = new javax.swing.GroupLayout(paneNCC_ChucNang);
        paneNCC_ChucNang.setLayout(paneNCC_ChucNangLayout);
        paneNCC_ChucNangLayout.setHorizontalGroup(
            paneNCC_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneNCC_ChucNangLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNCC_Add)
                .addGap(18, 18, 18)
                .addComponent(btnNCC_Edit)
                .addGap(18, 18, 18)
                .addComponent(btnNCC_Delete)
                .addGap(18, 18, 18)
                .addComponent(btnNCC_NhapExcel)
                .addGap(18, 18, 18)
                .addComponent(btnNCC_XuatExcel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paneNCC_ChucNangLayout.setVerticalGroup(
            paneNCC_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneNCC_ChucNangLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paneNCC_ChucNangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnNCC_XuatExcel)
                    .addComponent(btnNCC_NhapExcel)
                    .addComponent(btnNCC_Edit)
                    .addComponent(btnNCC_Delete)
                    .addComponent(btnNCC_Add))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        paneNCC_SearchEngine.setBackground(new java.awt.Color(255, 255, 255));
        paneNCC_SearchEngine.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Chức năng"));

        cboNCC_SearchBy.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboNCC_SearchBy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Theo mã", "Theo tên" }));

        txtNCC_Search.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtNCC_Search.setText("Tên");
        txtNCC_Search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNCC_SearchMouseClicked(evt);
            }
        });
        txtNCC_Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNCC_SearchActionPerformed(evt);
            }
        });
        txtNCC_Search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNCC_SearchKeyPressed(evt);
            }
        });

        iconNCC_Reload.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        iconNCC_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhaCungCap/reload.png"))); // NOI18N
        iconNCC_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconNCC_ReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout paneNCC_SearchEngineLayout = new javax.swing.GroupLayout(paneNCC_SearchEngine);
        paneNCC_SearchEngine.setLayout(paneNCC_SearchEngineLayout);
        paneNCC_SearchEngineLayout.setHorizontalGroup(
            paneNCC_SearchEngineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paneNCC_SearchEngineLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cboNCC_SearchBy, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtNCC_Search, javax.swing.GroupLayout.PREFERRED_SIZE, 422, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(iconNCC_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
                .addContainerGap())
        );
        paneNCC_SearchEngineLayout.setVerticalGroup(
            paneNCC_SearchEngineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paneNCC_SearchEngineLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paneNCC_SearchEngineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(iconNCC_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNCC_Search)
                    .addComponent(cboNCC_SearchBy))
                .addContainerGap())
        );

        jScrollPane3.setBackground(new java.awt.Color(255, 255, 255));

        tblNCC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã NCC", "Tên nhà cung cấp", "SDT", "Địa Chỉ"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNCC.setRowHeight(30);
        tblNCC.setRowMargin(5);
        tblNCC.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblNCC.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblNCC);
        if (tblNCC.getColumnModel().getColumnCount() > 0) {
            tblNCC.getColumnModel().getColumn(0).setResizable(false);
            tblNCC.getColumnModel().getColumn(1).setResizable(false);
            tblNCC.getColumnModel().getColumn(2).setResizable(false);
            tblNCC.getColumnModel().getColumn(3).setResizable(false);
        }

        javax.swing.GroupLayout pnNhaCungCapLayout = new javax.swing.GroupLayout(pnNhaCungCap);
        pnNhaCungCap.setLayout(pnNhaCungCapLayout);
        pnNhaCungCapLayout.setHorizontalGroup(
            pnNhaCungCapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNhaCungCapLayout.createSequentialGroup()
                .addGroup(pnNhaCungCapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnNhaCungCapLayout.createSequentialGroup()
                        .addComponent(paneNCC_ChucNang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(paneNCC_SearchEngine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane3))
                .addContainerGap())
        );
        pnNhaCungCapLayout.setVerticalGroup(
            pnNhaCungCapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNhaCungCapLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnNhaCungCapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(paneNCC_ChucNang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(paneNCC_SearchEngine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 465, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(pnNhaCungCap, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnNhapHang.setBackground(new java.awt.Color(255, 255, 255));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tìm kiếm"));

        txtNH_SearchField.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtNH_SearchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNH_SearchFieldKeyPressed(evt);
            }
        });

        btnNH_Reload.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnNH_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/reload.png"))); // NOI18N
        btnNH_Reload.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnNH_Reload.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnNH_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnNH_ReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNH_SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 424, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNH_Reload)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnNH_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNH_SearchField))
                .addContainerGap())
        );

        tblNH_MayTinhList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null}
            },
            new String [] {
                "Mã máy", "Tên máy", "SL", "Đơn giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNH_MayTinhList.setRowHeight(30);
        tblNH_MayTinhList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane5.setViewportView(tblNH_MayTinhList);
        if (tblNH_MayTinhList.getColumnModel().getColumnCount() > 0) {
            tblNH_MayTinhList.getColumnModel().getColumn(0).setResizable(false);
            tblNH_MayTinhList.getColumnModel().getColumn(0).setPreferredWidth(60);
            tblNH_MayTinhList.getColumnModel().getColumn(1).setResizable(false);
            tblNH_MayTinhList.getColumnModel().getColumn(1).setPreferredWidth(200);
            tblNH_MayTinhList.getColumnModel().getColumn(2).setResizable(false);
            tblNH_MayTinhList.getColumnModel().getColumn(2).setPreferredWidth(60);
            tblNH_MayTinhList.getColumnModel().getColumn(3).setResizable(false);
            tblNH_MayTinhList.getColumnModel().getColumn(3).setPreferredWidth(200);
        }

        lblNH_SoLuong.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNH_SoLuong.setText("Số lượng");
        lblNH_SoLuong.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btnNH_AddToNhapHang.setBackground(new java.awt.Color(252, 252, 252));
        btnNH_AddToNhapHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNH_AddToNhapHang.setText("Thêm");
        btnNH_AddToNhapHang.setFocusPainted(false);
        btnNH_AddToNhapHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNH_AddToNhapHangActionPerformed(evt);
            }
        });

        lblNH_MaPhieuNhap.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNH_MaPhieuNhap.setText("Mã phiếu nhập");

        txtNH_MaPhieuNhap.setEditable(false);
        txtNH_MaPhieuNhap.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtNH_MaPhieuNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNH_MaPhieuNhapActionPerformed(evt);
            }
        });

        lblNH_NhaCungCap.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNH_NhaCungCap.setText("Nhà cung cấp");

        lblNH_NguoiTaoPhieu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblNH_NguoiTaoPhieu.setText("Người tạo phiếu");

        txtNH_NguoiTaoPhieu.setEditable(false);
        txtNH_NguoiTaoPhieu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        cboNH_NhaCungCapList.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboNH_NhaCungCapList.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tblNH_ItemList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã máy", "Tên máy", "SL", "Đơn giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNH_ItemList.setRowHeight(30);
        tblNH_ItemList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblNH_ItemList.getTableHeader().setReorderingAllowed(false);
        jScrollPane6.setViewportView(tblNH_ItemList);
        if (tblNH_ItemList.getColumnModel().getColumnCount() > 0) {
            tblNH_ItemList.getColumnModel().getColumn(0).setResizable(false);
            tblNH_ItemList.getColumnModel().getColumn(0).setPreferredWidth(20);
            tblNH_ItemList.getColumnModel().getColumn(1).setResizable(false);
            tblNH_ItemList.getColumnModel().getColumn(1).setPreferredWidth(50);
            tblNH_ItemList.getColumnModel().getColumn(2).setResizable(false);
            tblNH_ItemList.getColumnModel().getColumn(2).setPreferredWidth(185);
            tblNH_ItemList.getColumnModel().getColumn(3).setResizable(false);
            tblNH_ItemList.getColumnModel().getColumn(3).setPreferredWidth(35);
            tblNH_ItemList.getColumnModel().getColumn(4).setResizable(false);
        }

        btnNH_EditQuantity.setBackground(new java.awt.Color(252, 252, 252));
        btnNH_EditQuantity.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNH_EditQuantity.setText("Sửa số lượng");
        btnNH_EditQuantity.setFocusPainted(false);
        btnNH_EditQuantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNH_EditQuantityActionPerformed(evt);
            }
        });

        btnNH_DeleteItem.setBackground(new java.awt.Color(252, 252, 252));
        btnNH_DeleteItem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNH_DeleteItem.setText("Xóa sản phẩm");
        btnNH_DeleteItem.setFocusPainted(false);
        btnNH_DeleteItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNH_DeleteItemActionPerformed(evt);
            }
        });

        lblNH_TongTien.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNH_TongTien.setText("Tổng tiền");

        txtNH_SoTien.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtNH_SoTien.setForeground(new java.awt.Color(255, 0, 51));
        txtNH_SoTien.setText("29,690,000");

        btnNH_CreatePhieuNhap.setBackground(new java.awt.Color(252, 252, 252));
        btnNH_CreatePhieuNhap.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNH_CreatePhieuNhap.setText("Nhập hàng");
        btnNH_CreatePhieuNhap.setFocusPainted(false);
        btnNH_CreatePhieuNhap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNH_CreatePhieuNhapActionPerformed(evt);
            }
        });

        txtNH_SoLuong.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtNH_SoLuong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNH_SoLuongKeyPressed(evt);
            }
        });

        lblNH_DVTT.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNH_DVTT.setForeground(new java.awt.Color(255, 0, 51));
        lblNH_DVTT.setText("đ");

        javax.swing.GroupLayout pnNhapHangLayout = new javax.swing.GroupLayout(pnNhapHang);
        pnNhapHang.setLayout(pnNhapHangLayout);
        pnNhapHangLayout.setHorizontalGroup(
            pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNhapHangLayout.createSequentialGroup()
                .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 498, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addComponent(lblNH_SoLuong)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNH_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(btnNH_AddToNhapHang, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnNhapHangLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnNhapHangLayout.createSequentialGroup()
                                .addComponent(btnNH_EditQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnNH_DeleteItem, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(76, 76, 76))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnNhapHangLayout.createSequentialGroup()
                                .addComponent(lblNH_TongTien)
                                .addGap(21, 21, 21)
                                .addComponent(txtNH_SoTien)
                                .addGap(2, 2, 2)
                                .addComponent(lblNH_DVTT)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnNH_CreatePhieuNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45))))
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnNhapHangLayout.createSequentialGroup()
                                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnNhapHangLayout.createSequentialGroup()
                                .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                                        .addComponent(lblNH_MaPhieuNhap)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtNH_MaPhieuNhap, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                                        .addComponent(lblNH_NguoiTaoPhieu)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtNH_NguoiTaoPhieu))
                                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                                        .addComponent(lblNH_NhaCungCap)
                                        .addGap(26, 26, 26)
                                        .addComponent(cboNH_NhaCungCapList, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE)))
                                .addGap(20, 20, 20))))))
        );
        pnNhapHangLayout.setVerticalGroup(
            pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnNhapHangLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNH_MaPhieuNhap)
                            .addComponent(lblNH_MaPhieuNhap))
                        .addGap(22, 22, 22)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNH_NhaCungCap)
                            .addComponent(cboNH_NhaCungCapList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNH_SoLuong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnNH_AddToNhapHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNH_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12))
                    .addGroup(pnNhapHangLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNH_NguoiTaoPhieu)
                            .addComponent(txtNH_NguoiTaoPhieu))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnNH_EditQuantity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnNH_DeleteItem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnNhapHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnNH_CreatePhieuNhap, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNH_SoTien)
                            .addComponent(lblNH_TongTien)
                            .addComponent(lblNH_DVTT))
                        .addGap(29, 29, 29)))
                .addContainerGap())
        );

        getContentPane().add(pnNhapHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnPhieuNhap.setBackground(new java.awt.Color(255, 255, 255));

        jSplitPane1.setBackground(new java.awt.Color(255, 255, 255));
        jSplitPane1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 14))); // NOI18N
        jSplitPane1.setDividerSize(10);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        btnPN_Delete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/delete.png"))); // NOI18N
        btnPN_Delete.setText("Xóa");
        btnPN_Delete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_Delete.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_Delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_DeleteMouseClicked(evt);
            }
        });

        btnPN_Edit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_Edit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/edit.png"))); // NOI18N
        btnPN_Edit.setText("Sửa");
        btnPN_Edit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_Edit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_Edit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_EditMouseClicked(evt);
            }
        });

        btnPN_View.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_View.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/viewInfo.png"))); // NOI18N
        btnPN_View.setText("Xem chi tiết");
        btnPN_View.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_View.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_View.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_ViewMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPN_Delete)
                .addGap(18, 18, 18)
                .addComponent(btnPN_Edit)
                .addGap(18, 18, 18)
                .addComponent(btnPN_View)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPN_View)
                    .addComponent(btnPN_Edit)
                    .addComponent(btnPN_Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jSplitPane1.setLeftComponent(jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        btnPN_ImportExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_ImportExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/excel.png"))); // NOI18N
        btnPN_ImportExcel.setText("Nhập Excel");
        btnPN_ImportExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_ImportExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_ImportExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_ImportExcelMouseClicked(evt);
            }
        });

        btnPN_ExportExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_ExportExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/excel.png"))); // NOI18N
        btnPN_ExportExcel.setText("Xuất Excel");
        btnPN_ExportExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_ExportExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_ExportExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_ExportExcelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPN_ImportExcel)
                .addGap(18, 18, 18)
                .addComponent(btnPN_ExportExcel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPN_ExportExcel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPN_ImportExcel, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jSplitPane1.setRightComponent(jPanel3);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tìm kiếm"));

        cboPN_SortBy.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboPN_SortBy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Giá cao -> thấp", "Giá thấp -> cao" }));
        cboPN_SortBy.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        cboPN_SortBy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPN_SortByActionPerformed(evt);
            }
        });

        txtPN_SearchField.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtPN_SearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPN_SearchFieldActionPerformed(evt);
            }
        });

        btnPN_Reload.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPN_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/reload.png"))); // NOI18N
        btnPN_Reload.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPN_Reload.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPN_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPN_ReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cboPN_SortBy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPN_SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPN_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, 106, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnPN_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPN_SearchField)
                    .addComponent(cboPN_SortBy))
                .addContainerGap())
        );

        pnPN_SortFromDateToDate.setBackground(new java.awt.Color(255, 255, 255));
        pnPN_SortFromDateToDate.setBorder(javax.swing.BorderFactory.createTitledBorder("Lọc từ ngày"));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Từ");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setText("Tới");

        txtPN_FromDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtPN_FromDatePropertyChange(evt);
            }
        });

        txtPN_ToDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtPN_ToDatePropertyChange(evt);
            }
        });

        javax.swing.GroupLayout pnPN_SortFromDateToDateLayout = new javax.swing.GroupLayout(pnPN_SortFromDateToDate);
        pnPN_SortFromDateToDate.setLayout(pnPN_SortFromDateToDateLayout);
        pnPN_SortFromDateToDateLayout.setHorizontalGroup(
            pnPN_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromDateToDateLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPN_FromDate, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPN_ToDate, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnPN_SortFromDateToDateLayout.setVerticalGroup(
            pnPN_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromDateToDateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPN_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtPN_ToDate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnPN_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtPN_FromDate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(pnPN_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(jLabel11))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnPN_SortFromPriceToPrice.setBackground(new java.awt.Color(255, 255, 255));
        pnPN_SortFromPriceToPrice.setBorder(javax.swing.BorderFactory.createTitledBorder("Lọc từ giá"));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Từ");

        txtPN_FromPrice.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtPN_FromPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPN_FromPriceKeyPressed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Tới");

        txtPN_ToPrice.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtPN_ToPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPN_ToPriceActionPerformed(evt);
            }
        });
        txtPN_ToPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPN_ToPriceKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout pnPN_SortFromPriceToPriceLayout = new javax.swing.GroupLayout(pnPN_SortFromPriceToPrice);
        pnPN_SortFromPriceToPrice.setLayout(pnPN_SortFromPriceToPriceLayout);
        pnPN_SortFromPriceToPriceLayout.setHorizontalGroup(
            pnPN_SortFromPriceToPriceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromPriceToPriceLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPN_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPN_ToPrice)
                .addContainerGap())
        );
        pnPN_SortFromPriceToPriceLayout.setVerticalGroup(
            pnPN_SortFromPriceToPriceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromPriceToPriceLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPN_SortFromPriceToPriceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPN_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtPN_ToPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblPN_PNLIST.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã phiếu nhập", "Nhà cung cấp", "Người tạo", "Thời gian tạo", "Tổng tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPN_PNLIST.getTableHeader().setReorderingAllowed(false);
        jScrollPane7.setViewportView(tblPN_PNLIST);
        if (tblPN_PNLIST.getColumnModel().getColumnCount() > 0) {
            tblPN_PNLIST.getColumnModel().getColumn(0).setResizable(false);
            tblPN_PNLIST.getColumnModel().getColumn(0).setPreferredWidth(35);
            tblPN_PNLIST.getColumnModel().getColumn(1).setResizable(false);
            tblPN_PNLIST.getColumnModel().getColumn(1).setPreferredWidth(75);
            tblPN_PNLIST.getColumnModel().getColumn(2).setResizable(false);
            tblPN_PNLIST.getColumnModel().getColumn(2).setPreferredWidth(250);
            tblPN_PNLIST.getColumnModel().getColumn(3).setResizable(false);
            tblPN_PNLIST.getColumnModel().getColumn(3).setPreferredWidth(50);
            tblPN_PNLIST.getColumnModel().getColumn(4).setResizable(false);
            tblPN_PNLIST.getColumnModel().getColumn(4).setPreferredWidth(200);
            tblPN_PNLIST.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout pnPhieuNhapLayout = new javax.swing.GroupLayout(pnPhieuNhap);
        pnPhieuNhap.setLayout(pnPhieuNhapLayout);
        pnPhieuNhapLayout.setHorizontalGroup(
            pnPhieuNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPhieuNhapLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPhieuNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7)
                    .addGroup(pnPhieuNhapLayout.createSequentialGroup()
                        .addComponent(jSplitPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnPhieuNhapLayout.createSequentialGroup()
                        .addComponent(pnPN_SortFromDateToDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnPN_SortFromPriceToPrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnPhieuNhapLayout.setVerticalGroup(
            pnPhieuNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPhieuNhapLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPhieuNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSplitPane1)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnPhieuNhapLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnPN_SortFromPriceToPrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnPN_SortFromDateToDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 407, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(pnPhieuNhap, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnXuatHang.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tìm kiếm"));

        txtXH_SearchField.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtXH_SearchField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtXH_SearchFieldKeyPressed(evt);
            }
        });

        btnXH_Reload.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnXH_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/reload.png"))); // NOI18N
        btnXH_Reload.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnXH_Reload.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnXH_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnXH_ReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtXH_SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 424, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnXH_Reload)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnXH_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtXH_SearchField))
                .addContainerGap())
        );

        tblXH_MayTinhList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null}
            },
            new String [] {
                "Mã máy", "Tên máy", "SL", "Đơn giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblXH_MayTinhList.setRowHeight(30);
        tblXH_MayTinhList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane8.setViewportView(tblXH_MayTinhList);
        if (tblXH_MayTinhList.getColumnModel().getColumnCount() > 0) {
            tblXH_MayTinhList.getColumnModel().getColumn(0).setResizable(false);
            tblXH_MayTinhList.getColumnModel().getColumn(0).setPreferredWidth(60);
            tblXH_MayTinhList.getColumnModel().getColumn(1).setResizable(false);
            tblXH_MayTinhList.getColumnModel().getColumn(1).setPreferredWidth(200);
            tblXH_MayTinhList.getColumnModel().getColumn(2).setResizable(false);
            tblXH_MayTinhList.getColumnModel().getColumn(2).setPreferredWidth(60);
            tblXH_MayTinhList.getColumnModel().getColumn(3).setResizable(false);
            tblXH_MayTinhList.getColumnModel().getColumn(3).setPreferredWidth(200);
        }

        lblXH_SoLuong.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblXH_SoLuong.setText("Số lượng");
        lblXH_SoLuong.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btnNH_AddToXuatHang.setBackground(new java.awt.Color(252, 252, 252));
        btnNH_AddToXuatHang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnNH_AddToXuatHang.setText("Thêm");
        btnNH_AddToXuatHang.setFocusPainted(false);
        btnNH_AddToXuatHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNH_AddToXuatHangActionPerformed(evt);
            }
        });

        lblXH_MaPhieuXuat.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblXH_MaPhieuXuat.setText("Mã phiếu xuất");

        txtXH_MaPhieuXuatt.setEditable(false);
        txtXH_MaPhieuXuatt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        lblXH_NguoiTaoPhieu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblXH_NguoiTaoPhieu.setText("Người tạo phiếu");

        txtXH_NguoiTaoPhieu.setEditable(false);
        txtXH_NguoiTaoPhieu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        tblXH_ItemList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã máy", "Tên máy", "SL", "Đơn giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblXH_ItemList.setRowHeight(30);
        tblXH_ItemList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblXH_ItemList.getTableHeader().setReorderingAllowed(false);
        jScrollPane9.setViewportView(tblXH_ItemList);
        if (tblXH_ItemList.getColumnModel().getColumnCount() > 0) {
            tblXH_ItemList.getColumnModel().getColumn(0).setResizable(false);
            tblXH_ItemList.getColumnModel().getColumn(0).setPreferredWidth(20);
            tblXH_ItemList.getColumnModel().getColumn(1).setResizable(false);
            tblXH_ItemList.getColumnModel().getColumn(1).setPreferredWidth(50);
            tblXH_ItemList.getColumnModel().getColumn(2).setResizable(false);
            tblXH_ItemList.getColumnModel().getColumn(2).setPreferredWidth(185);
            tblXH_ItemList.getColumnModel().getColumn(3).setResizable(false);
            tblXH_ItemList.getColumnModel().getColumn(3).setPreferredWidth(35);
            tblXH_ItemList.getColumnModel().getColumn(4).setResizable(false);
        }

        btnXH_EditQuantity.setBackground(new java.awt.Color(252, 252, 252));
        btnXH_EditQuantity.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnXH_EditQuantity.setText("Sửa số lượng");
        btnXH_EditQuantity.setFocusPainted(false);
        btnXH_EditQuantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXH_EditQuantityActionPerformed(evt);
            }
        });

        btnXH_DeleteItem.setBackground(new java.awt.Color(252, 252, 252));
        btnXH_DeleteItem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnXH_DeleteItem.setText("Xóa sản phẩm");
        btnXH_DeleteItem.setFocusPainted(false);
        btnXH_DeleteItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXH_DeleteItemActionPerformed(evt);
            }
        });

        lblXH_TongTien.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblXH_TongTien.setText("Tổng tiền");

        txtXH_SoTien.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtXH_SoTien.setForeground(new java.awt.Color(255, 0, 51));
        txtXH_SoTien.setText("35,599,999");

        btnXH_CreatePhieuXuat.setBackground(new java.awt.Color(252, 252, 252));
        btnXH_CreatePhieuXuat.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnXH_CreatePhieuXuat.setText("Xuất Hàng");
        btnXH_CreatePhieuXuat.setFocusPainted(false);
        btnXH_CreatePhieuXuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXH_CreatePhieuXuatActionPerformed(evt);
            }
        });
        btnXH_CreatePhieuXuat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnXH_CreatePhieuXuatKeyPressed(evt);
            }
        });

        txtXH_SoLuong.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtXH_SoLuong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtXH_SoLuongKeyPressed(evt);
            }
        });

        lblXH_DonViTinh.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblXH_DonViTinh.setForeground(new java.awt.Color(255, 0, 51));
        lblXH_DonViTinh.setText("đ");

        javax.swing.GroupLayout pnXuatHangLayout = new javax.swing.GroupLayout(pnXuatHang);
        pnXuatHang.setLayout(pnXuatHangLayout);
        pnXuatHangLayout.setHorizontalGroup(
            pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnXuatHangLayout.createSequentialGroup()
                .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane8)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addComponent(lblXH_SoLuong)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtXH_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39)
                        .addComponent(btnNH_AddToXuatHang, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnXuatHangLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnXuatHangLayout.createSequentialGroup()
                                .addComponent(btnXH_EditQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnXH_DeleteItem, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(76, 76, 76))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnXuatHangLayout.createSequentialGroup()
                                .addComponent(lblXH_TongTien)
                                .addGap(21, 21, 21)
                                .addComponent(txtXH_SoTien)
                                .addGap(2, 2, 2)
                                .addComponent(lblXH_DonViTinh)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnXH_CreatePhieuXuat, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45))))
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnXuatHangLayout.createSequentialGroup()
                                .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(28, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnXuatHangLayout.createSequentialGroup()
                                .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                                        .addComponent(lblXH_MaPhieuXuat)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtXH_MaPhieuXuatt, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                                        .addComponent(lblXH_NguoiTaoPhieu)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtXH_NguoiTaoPhieu)))
                                .addGap(20, 20, 20))))))
        );
        pnXuatHangLayout.setVerticalGroup(
            pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnXuatHangLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnXuatHangLayout.createSequentialGroup()
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtXH_MaPhieuXuatt)
                            .addComponent(lblXH_MaPhieuXuat))
                        .addGap(18, 18, 18)))
                .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblXH_SoLuong, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnNH_AddToXuatHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtXH_SoLuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12))
                    .addGroup(pnXuatHangLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblXH_NguoiTaoPhieu)
                            .addComponent(txtXH_NguoiTaoPhieu))
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnXH_EditQuantity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnXH_DeleteItem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(pnXuatHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnXH_CreatePhieuXuat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtXH_SoTien)
                            .addComponent(lblXH_TongTien)
                            .addComponent(lblXH_DonViTinh))
                        .addGap(32, 32, 32))))
        );

        getContentPane().add(pnXuatHang, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnPhieuXuat.setBackground(new java.awt.Color(255, 255, 255));

        jSplitPane2.setBackground(new java.awt.Color(255, 255, 255));
        jSplitPane2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Chức năng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 14))); // NOI18N
        jSplitPane2.setDividerSize(10);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        btnPX_Delete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/delete.png"))); // NOI18N
        btnPX_Delete.setText("Xóa");
        btnPX_Delete.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_Delete.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_Delete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_DeleteMouseClicked(evt);
            }
        });

        btnPX_Edit.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_Edit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/edit.png"))); // NOI18N
        btnPX_Edit.setText("Sửa");
        btnPX_Edit.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_Edit.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_Edit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_EditMouseClicked(evt);
            }
        });

        btnPX_View.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_View.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/viewInfo.png"))); // NOI18N
        btnPX_View.setText("Xem chi tiết");
        btnPX_View.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_View.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_View.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_ViewMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPX_Delete)
                .addGap(18, 18, 18)
                .addComponent(btnPX_Edit)
                .addGap(18, 18, 18)
                .addComponent(btnPX_View)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPX_View)
                    .addComponent(btnPX_Edit)
                    .addComponent(btnPX_Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jSplitPane2.setLeftComponent(jPanel6);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));

        btnPX_ImportExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_ImportExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/excel.png"))); // NOI18N
        btnPX_ImportExcel.setText("Nhập Excel");
        btnPX_ImportExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_ImportExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_ImportExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_ImportExcelMouseClicked(evt);
            }
        });

        btnPX_ExportExcel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_ExportExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/excel.png"))); // NOI18N
        btnPX_ExportExcel.setText("Xuất Excel");
        btnPX_ExportExcel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_ExportExcel.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_ExportExcel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_ExportExcelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnPX_ImportExcel)
                .addGap(18, 18, 18)
                .addComponent(btnPX_ExportExcel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPX_ExportExcel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPX_ImportExcel, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jSplitPane2.setRightComponent(jPanel7);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Tìm kiếm"));

        cboPX_SortBy.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboPX_SortBy.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả", "Giá cao -> thấp", "Giá thấp -> cao" }));
        cboPX_SortBy.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        cboPX_SortBy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboPX_SortByActionPerformed(evt);
            }
        });

        txtPX_SearchField.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        txtPX_SearchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPX_SearchFieldActionPerformed(evt);
            }
        });

        btnPX_Reload.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        btnPX_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/reload.png"))); // NOI18N
        btnPX_Reload.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnPX_Reload.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnPX_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnPX_ReloadMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(cboPX_SortBy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPX_SearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPX_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, 83, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnPX_Reload, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPX_SearchField)
                    .addComponent(cboPX_SortBy))
                .addContainerGap())
        );

        pnPX_SortFromDateToDate.setBackground(new java.awt.Color(255, 255, 255));
        pnPX_SortFromDateToDate.setBorder(javax.swing.BorderFactory.createTitledBorder("Lọc từ ngày"));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("Từ");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Tới");

        txtPX_FromDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPX_FromDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtPX_FromDatePropertyChange(evt);
            }
        });

        txtPX_ToDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPX_ToDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtPX_ToDatePropertyChange(evt);
            }
        });

        javax.swing.GroupLayout pnPX_SortFromDateToDateLayout = new javax.swing.GroupLayout(pnPX_SortFromDateToDate);
        pnPX_SortFromDateToDate.setLayout(pnPX_SortFromDateToDateLayout);
        pnPX_SortFromDateToDateLayout.setHorizontalGroup(
            pnPX_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPX_SortFromDateToDateLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPX_FromDate, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPX_ToDate, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnPX_SortFromDateToDateLayout.setVerticalGroup(
            pnPX_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPX_SortFromDateToDateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPX_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPX_ToDate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPX_FromDate, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnPX_SortFromDateToDateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(jLabel6)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnPN_SortFromPriceToPrice1.setBackground(new java.awt.Color(255, 255, 255));
        pnPN_SortFromPriceToPrice1.setBorder(javax.swing.BorderFactory.createTitledBorder("Lọc từ giá"));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Từ");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setText("Tới");

        txtPX_FromPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPX_FromPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPX_FromPriceKeyPressed(evt);
            }
        });

        txtPX_ToPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPX_ToPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPX_ToPriceKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout pnPN_SortFromPriceToPrice1Layout = new javax.swing.GroupLayout(pnPN_SortFromPriceToPrice1);
        pnPN_SortFromPriceToPrice1.setLayout(pnPN_SortFromPriceToPrice1Layout);
        pnPN_SortFromPriceToPrice1Layout.setHorizontalGroup(
            pnPN_SortFromPriceToPrice1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromPriceToPrice1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPX_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPX_ToPrice)
                .addContainerGap())
        );
        pnPN_SortFromPriceToPrice1Layout.setVerticalGroup(
            pnPN_SortFromPriceToPrice1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPN_SortFromPriceToPrice1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPN_SortFromPriceToPrice1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(txtPX_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPX_ToPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblPX_PXLIST.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã phiếu xuất", "Người tạo", "Thời gian tạo", "Tổng tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPX_PXLIST.getTableHeader().setReorderingAllowed(false);
        jScrollPane10.setViewportView(tblPX_PXLIST);
        if (tblPX_PXLIST.getColumnModel().getColumnCount() > 0) {
            tblPX_PXLIST.getColumnModel().getColumn(0).setResizable(false);
            tblPX_PXLIST.getColumnModel().getColumn(0).setPreferredWidth(35);
            tblPX_PXLIST.getColumnModel().getColumn(1).setResizable(false);
            tblPX_PXLIST.getColumnModel().getColumn(1).setPreferredWidth(75);
            tblPX_PXLIST.getColumnModel().getColumn(2).setResizable(false);
            tblPX_PXLIST.getColumnModel().getColumn(2).setPreferredWidth(50);
            tblPX_PXLIST.getColumnModel().getColumn(3).setResizable(false);
            tblPX_PXLIST.getColumnModel().getColumn(3).setPreferredWidth(200);
            tblPX_PXLIST.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout pnPhieuXuatLayout = new javax.swing.GroupLayout(pnPhieuXuat);
        pnPhieuXuat.setLayout(pnPhieuXuatLayout);
        pnPhieuXuatLayout.setHorizontalGroup(
            pnPhieuXuatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPhieuXuatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPhieuXuatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane10)
                    .addGroup(pnPhieuXuatLayout.createSequentialGroup()
                        .addComponent(jSplitPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnPhieuXuatLayout.createSequentialGroup()
                        .addComponent(pnPX_SortFromDateToDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnPN_SortFromPriceToPrice1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnPhieuXuatLayout.setVerticalGroup(
            pnPhieuXuatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnPhieuXuatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnPhieuXuatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSplitPane2)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnPhieuXuatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnPX_SortFromDateToDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnPN_SortFromPriceToPrice1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 411, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(pnPhieuXuat, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnThongKe.setBackground(new java.awt.Color(255, 255, 255));
        pnThongKe.setPreferredSize(new java.awt.Dimension(1010, 600));

        pnSLSP.setBackground(new java.awt.Color(255, 142, 0));
        pnSLSP.setMinimumSize(new java.awt.Dimension(0, 0));

        imgProductCount.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ThongKe/maytinh.png"))); // NOI18N

        lblTK_ProductCount.setBackground(new java.awt.Color(255, 255, 255));
        lblTK_ProductCount.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblTK_ProductCount.setForeground(new java.awt.Color(255, 255, 255));
        lblTK_ProductCount.setText("1");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Sản phẩm trong kho");

        javax.swing.GroupLayout pnSLSPLayout = new javax.swing.GroupLayout(pnSLSP);
        pnSLSP.setLayout(pnSLSPLayout);
        pnSLSPLayout.setHorizontalGroup(
            pnSLSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSLSPLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgProductCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnSLSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTK_ProductCount)
                    .addComponent(jLabel10))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnSLSPLayout.setVerticalGroup(
            pnSLSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSLSPLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnSLSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnSLSPLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(lblTK_ProductCount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel10))
                    .addComponent(imgProductCount))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnSNCC.setBackground(new java.awt.Color(255, 113, 66));
        pnSNCC.setPreferredSize(new java.awt.Dimension(320, 100));

        lblTK_NCCcount.setBackground(new java.awt.Color(255, 255, 255));
        lblTK_NCCcount.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblTK_NCCcount.setForeground(new java.awt.Color(255, 255, 255));
        lblTK_NCCcount.setText("1");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Nhà cung cấp");

        imgNCCcounts.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ThongKe/employees.png"))); // NOI18N

        javax.swing.GroupLayout pnSNCCLayout = new javax.swing.GroupLayout(pnSNCC);
        pnSNCC.setLayout(pnSNCCLayout);
        pnSNCCLayout.setHorizontalGroup(
            pnSNCCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSNCCLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgNCCcounts)
                .addGap(18, 18, 18)
                .addGroup(pnSNCCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTK_NCCcount)
                    .addComponent(jLabel12))
                .addContainerGap(66, Short.MAX_VALUE))
        );
        pnSNCCLayout.setVerticalGroup(
            pnSNCCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSNCCLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pnSNCCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnSNCCLayout.createSequentialGroup()
                        .addComponent(lblTK_NCCcount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel12)
                        .addGap(12, 12, 12))
                    .addComponent(imgNCCcounts))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnSLND.setBackground(new java.awt.Color(0, 204, 204));
        pnSLND.setPreferredSize(new java.awt.Dimension(320, 100));

        lblTK_userCount.setBackground(new java.awt.Color(255, 255, 255));
        lblTK_userCount.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblTK_userCount.setForeground(new java.awt.Color(255, 255, 255));
        lblTK_userCount.setText("1");

        imgUserCount.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ThongKe/employees.png"))); // NOI18N

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Tài khoản");

        javax.swing.GroupLayout pnSLNDLayout = new javax.swing.GroupLayout(pnSLND);
        pnSLND.setLayout(pnSLNDLayout);
        pnSLNDLayout.setHorizontalGroup(
            pnSLNDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSLNDLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(imgUserCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnSLNDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14)
                    .addComponent(lblTK_userCount))
                .addContainerGap(92, Short.MAX_VALUE))
        );
        pnSLNDLayout.setVerticalGroup(
            pnSLNDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnSLNDLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(pnSLNDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnSLNDLayout.createSequentialGroup()
                        .addComponent(lblTK_userCount)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel14)
                        .addGap(12, 12, 12))
                    .addComponent(imgUserCount))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        tblTK_MayTinh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "STT", "Mã máy", "Tên máy", "Số lượng nhập", "Số lượng xuất"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(tblTK_MayTinh);
        if (tblTK_MayTinh.getColumnModel().getColumnCount() > 0) {
            tblTK_MayTinh.getColumnModel().getColumn(0).setResizable(false);
            tblTK_MayTinh.getColumnModel().getColumn(0).setPreferredWidth(30);
            tblTK_MayTinh.getColumnModel().getColumn(1).setResizable(false);
            tblTK_MayTinh.getColumnModel().getColumn(1).setPreferredWidth(30);
            tblTK_MayTinh.getColumnModel().getColumn(2).setResizable(false);
            tblTK_MayTinh.getColumnModel().getColumn(2).setPreferredWidth(400);
            tblTK_MayTinh.getColumnModel().getColumn(3).setResizable(false);
            tblTK_MayTinh.getColumnModel().getColumn(3).setPreferredWidth(50);
            tblTK_MayTinh.getColumnModel().getColumn(4).setResizable(false);
            tblTK_MayTinh.getColumnModel().getColumn(4).setPreferredWidth(50);
        }

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tìm kiếm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 14))); // NOI18N

        txtTK_Search.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtTK_Search.setText("Nhập tên sản phẩm");
        txtTK_Search.setBorder(null);
        txtTK_Search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtTK_SearchMouseClicked(evt);
            }
        });
        txtTK_Search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtTK_SearchKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtTK_Search)
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(txtTK_Search, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnTK_Reload.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        btnTK_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/KhoHang/reload.png"))); // NOI18N
        btnTK_Reload.setText("Làm mới");
        btnTK_Reload.setIconTextGap(10);
        btnTK_Reload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTK_ReloadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 1005, Short.MAX_VALUE)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTK_Reload, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnTK_Reload, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 302, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Sản phẩm", jPanel9);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        tblTK_Phieu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã phiếu", "Người tạo", "Thời gian tạo", "Tổng tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane11.setViewportView(tblTK_Phieu);
        if (tblTK_Phieu.getColumnModel().getColumnCount() > 0) {
            tblTK_Phieu.getColumnModel().getColumn(0).setResizable(false);
            tblTK_Phieu.getColumnModel().getColumn(1).setResizable(false);
            tblTK_Phieu.getColumnModel().getColumn(2).setResizable(false);
            tblTK_Phieu.getColumnModel().getColumn(3).setResizable(false);
        }

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setBorder(javax.swing.BorderFactory.createTitledBorder("Chức năng"));

        btnTK_Phieu_View.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/viewInfo.png"))); // NOI18N
        btnTK_Phieu_View.setText("Xem chi tiết");
        btnTK_Phieu_View.setIconTextGap(10);
        btnTK_Phieu_View.setName(""); // NOI18N
        btnTK_Phieu_View.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnTK_Phieu_ViewMouseClicked(evt);
            }
        });

        btnTK_Phieu_Reload.setIcon(new javax.swing.ImageIcon(getClass().getResource("/NhapHang/reload.png"))); // NOI18N
        btnTK_Phieu_Reload.setText("Làm mới");
        btnTK_Phieu_Reload.setIconTextGap(10);
        btnTK_Phieu_Reload.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnTK_Phieu_ReloadMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTK_Phieu_ReloadMouseEntered(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnTK_Phieu_View)
                .addGap(20, 20, 20)
                .addComponent(btnTK_Phieu_Reload)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTK_Phieu_View)
                    .addComponent(btnTK_Phieu_Reload))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jSplitPane3.setBackground(new java.awt.Color(255, 255, 255));
        jSplitPane3.setBorder(javax.swing.BorderFactory.createTitledBorder("Bộ lọc"));
        jSplitPane3.setDividerLocation(355);
        jSplitPane3.setDividerSize(10);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("Từ ngày");
        jPanel13.add(jLabel13);

        txtTK_Phieu_FromDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtTK_Phieu_FromDatePropertyChange(evt);
            }
        });
        jPanel13.add(txtTK_Phieu_FromDate);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel15.setText("Đến ngày");
        jPanel13.add(jLabel15);

        txtTK_Phieu_ToDate.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                txtTK_Phieu_ToDatePropertyChange(evt);
            }
        });
        jPanel13.add(txtTK_Phieu_ToDate);

        jSplitPane3.setLeftComponent(jPanel13);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setText("Từ giá");

        txtTK_Phieu_FromPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTK_Phieu_FromPrice.setText("0");
        txtTK_Phieu_FromPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTK_Phieu_FromPriceActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setText("Đến giá");

        txtTK_Phieu_ToPrice.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTK_Phieu_ToPrice.setText("150000000");
        txtTK_Phieu_ToPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTK_Phieu_ToPriceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTK_Phieu_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTK_Phieu_ToPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel17)
                        .addComponent(txtTK_Phieu_ToPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel16)
                        .addComponent(txtTK_Phieu_FromPrice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jSplitPane3.setRightComponent(jPanel14);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane11)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSplitPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSplitPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Phiếu", jPanel10);

        javax.swing.GroupLayout pnThongKeLayout = new javax.swing.GroupLayout(pnThongKe);
        pnThongKe.setLayout(pnThongKeLayout);
        pnThongKeLayout.setHorizontalGroup(
            pnThongKeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnThongKeLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnThongKeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(pnThongKeLayout.createSequentialGroup()
                        .addComponent(pnSLSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnSNCC, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnSLND, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pnThongKeLayout.setVerticalGroup(
            pnThongKeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnThongKeLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnThongKeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnSLND, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE)
                    .addComponent(pnSLSP, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnSNCC, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 161, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 430, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(pnThongKe, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnTaiKhoan.setBackground(new java.awt.Color(255, 255, 255));

        setting_lblUsername.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        setting_lblUsername.setText("@username");

        lblUserRole.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        lblUserRole.setText("role");

        lblUsernameText.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblUsernameText.setText("Tài Khoản :");

        lblRoleText.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblRoleText.setText("Chức vụ :");

        lblUsers.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblUsers.setText("Danh sách người dùng");

        tblUsers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Username", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblUsers.setRowHeight(30);
        tblUsers.setRowMargin(3);
        tblUsers.getTableHeader().setResizingAllowed(false);
        jScrollPane2.setViewportView(tblUsers);
        if (tblUsers.getColumnModel().getColumnCount() > 0) {
            tblUsers.getColumnModel().getColumn(0).setResizable(false);
            tblUsers.getColumnModel().getColumn(1).setResizable(false);
        }

        lblChangePassword.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblChangePassword.setText("Đổi mật khẩu ");

        txtCurrPass.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCurrPass.setText("Nhập password hiện tại");
        txtCurrPass.setBorder(null);

        lblCurrentPassword.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword.setText("Mật khẩu hiện tại");

        txtNewPass.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNewPass.setText("Nhập pass mới");
        txtNewPass.setBorder(null);

        lblCurrentPassword1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword1.setText("Mật khẩu mới");

        txtNewPass1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNewPass1.setText("Nhập pass mới tiếp");
        txtNewPass1.setBorder(null);

        lblCurrentPassword2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword2.setText("Nhập lại mật khẩu mới");

        iconViewCurrentPass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewCurrentPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewCurrentPassMouseClicked(evt);
            }
        });

        iconViewNewPass.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewNewPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewNewPassMouseClicked(evt);
            }
        });

        iconViewNewPass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewNewPass1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewNewPass1MouseClicked(evt);
            }
        });

        btnChangePass.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnChangePass.setForeground(new java.awt.Color(253, 198, 7));
        btnChangePass.setText("ĐỔI MẬT KHẨU");
        btnChangePass.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 198, 7), 2, true));
        btnChangePass.setFocusPainted(false);
        btnChangePass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangePassActionPerformed(evt);
            }
        });

        lblCreateAccount.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblCreateAccount.setText("Tạo tài khoản");

        lbl_pnTaiKhoan_mdCreateAccount_Username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_pnTaiKhoan_mdCreateAccount_Username.setText("Tên tài khoản");

        txt_pnTaiKhoan_mdCreateAccount_Username.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_pnTaiKhoan_mdCreateAccount_Username.setText("abc");
        txt_pnTaiKhoan_mdCreateAccount_Username.setBorder(null);

        lbl_pnTaiKhoan_mdCreateAccount_Username1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_pnTaiKhoan_mdCreateAccount_Username1.setText("Mật khẩu");

        icon_pnTaiKhoan_mdCreateAccount_ViewPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        icon_pnTaiKhoan_mdCreateAccount_ViewPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                icon_pnTaiKhoan_mdCreateAccount_ViewPasswordMouseClicked(evt);
            }
        });

        txt_pnTaiKhoan_mdCreateAccount_Password.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_pnTaiKhoan_mdCreateAccount_Password.setText("password001");
        txt_pnTaiKhoan_mdCreateAccount_Password.setBorder(null);

        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.setForeground(new java.awt.Color(253, 198, 7));
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.setText("TẠO TÀI KHOẢN");
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 198, 7), 2, true));
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.setFocusPainted(false);
        btn_pnTaiKhoa_mdCreateAccount_CreateAccount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_pnTaiKhoa_mdCreateAccount_CreateAccountActionPerformed(evt);
            }
        });

        rdo_pnTaiKhoan_mdCreateAccount_Staff.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup_pnTaiKhoan_mdCreateAccount_isAdmin.add(rdo_pnTaiKhoan_mdCreateAccount_Staff);
        rdo_pnTaiKhoan_mdCreateAccount_Staff.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdo_pnTaiKhoan_mdCreateAccount_Staff.setText("Staff");
        rdo_pnTaiKhoan_mdCreateAccount_Staff.setBorder(null);

        rdo_pnTaiKhoan_mdCreateAccount_Admin.setBackground(new java.awt.Color(255, 255, 255));
        btnGroup_pnTaiKhoan_mdCreateAccount_isAdmin.add(rdo_pnTaiKhoan_mdCreateAccount_Admin);
        rdo_pnTaiKhoan_mdCreateAccount_Admin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rdo_pnTaiKhoan_mdCreateAccount_Admin.setText("Admin");
        rdo_pnTaiKhoan_mdCreateAccount_Admin.setBorder(null);

        javax.swing.GroupLayout pnTaiKhoanLayout = new javax.swing.GroupLayout(pnTaiKhoan);
        pnTaiKhoan.setLayout(pnTaiKhoanLayout);
        pnTaiKhoanLayout.setHorizontalGroup(
            pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUsernameText)
                            .addComponent(lblRoleText))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(setting_lblUsername)
                            .addComponent(lblUserRole)))
                    .addComponent(lblUsers)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanLayout.createSequentialGroup()
                        .addComponent(lblChangePassword)
                        .addGap(173, 173, 173))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanLayout.createSequentialGroup()
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCurrentPassword)
                            .addComponent(lblCurrentPassword2)
                            .addComponent(lblCurrentPassword1)
                            .addComponent(txtCurrPass, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNewPass, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNewPass1, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(iconViewNewPass, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(iconViewNewPass1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(iconViewCurrentPass, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addGap(34, 34, 34))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanLayout.createSequentialGroup()
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanLayout.createSequentialGroup()
                                    .addComponent(lblCreateAccount)
                                    .addGap(135, 135, 135))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btn_pnTaiKhoa_mdCreateAccount_CreateAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lbl_pnTaiKhoan_mdCreateAccount_Username1)
                                            .addComponent(txt_pnTaiKhoan_mdCreateAccount_Password, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbl_pnTaiKhoan_mdCreateAccount_Username)
                                            .addComponent(txt_pnTaiKhoan_mdCreateAccount_Username, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                                                .addComponent(rdo_pnTaiKhoan_mdCreateAccount_Staff)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(rdo_pnTaiKhoan_mdCreateAccount_Admin)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(icon_pnTaiKhoan_mdCreateAccount_ViewPassword))))
                            .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27))))
        );
        pnTaiKhoanLayout.setVerticalGroup(
            pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(setting_lblUsername)
                            .addComponent(lblUsernameText))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblUserRole)
                            .addComponent(lblRoleText))
                        .addGap(36, 36, 36)
                        .addComponent(lblUsers)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblChangePassword)
                            .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addComponent(lblCurrentPassword)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtCurrPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(iconViewCurrentPass))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblCurrentPassword1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtNewPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(iconViewNewPass))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                                        .addComponent(lblCurrentPassword2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtNewPass1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(iconViewNewPass1))))
                        .addGap(27, 27, 27)
                        .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnTaiKhoanLayout.createSequentialGroup()
                                .addComponent(lblCreateAccount)
                                .addGap(1, 1, 1)
                                .addComponent(lbl_pnTaiKhoan_mdCreateAccount_Username)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txt_pnTaiKhoan_mdCreateAccount_Username, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lbl_pnTaiKhoan_mdCreateAccount_Username1)
                                .addGap(1, 1, 1)
                                .addComponent(txt_pnTaiKhoan_mdCreateAccount_Password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(icon_pnTaiKhoan_mdCreateAccount_ViewPassword))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnTaiKhoanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rdo_pnTaiKhoan_mdCreateAccount_Staff)
                            .addComponent(rdo_pnTaiKhoan_mdCreateAccount_Admin))
                        .addGap(18, 18, 18)
                        .addComponent(btn_pnTaiKhoa_mdCreateAccount_CreateAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        getContentPane().add(pnTaiKhoan, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pnTaiKhoanForStaff.setBackground(new java.awt.Color(255, 255, 255));

        setting_lblUsername1.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        setting_lblUsername1.setText("@username");

        lblUserRole1.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        lblUserRole1.setText("role");

        lblUsernameText1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblUsernameText1.setText("Tài Khoản :");

        lblRoleText1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblRoleText1.setText("Chức vụ :");

        lblChangePassword1.setFont(new java.awt.Font("Segoe UI", 1, 21)); // NOI18N
        lblChangePassword1.setText("Đổi mật khẩu ");

        txtCurrPass1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCurrPass1.setText("Nhập password hiện tại");
        txtCurrPass1.setBorder(null);

        lblCurrentPassword3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword3.setText("Mật khẩu hiện tại");

        txtNewPass2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNewPass2.setText("Nhập pass mới");
        txtNewPass2.setBorder(null);

        lblCurrentPassword4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword4.setText("Mật khẩu mới");

        txtNewPass3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNewPass3.setText("Nhập pass mới tiếp");
        txtNewPass3.setBorder(null);

        lblCurrentPassword5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCurrentPassword5.setText("Nhập lại mật khẩu mới");

        iconViewCurrentPass1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewCurrentPass1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewCurrentPass1MouseClicked(evt);
            }
        });

        iconViewNewPass2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewNewPass2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewNewPass2MouseClicked(evt);
            }
        });

        iconViewNewPass3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Setting/showPassword.png"))); // NOI18N
        iconViewNewPass3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                iconViewNewPass3MouseClicked(evt);
            }
        });

        btnChangePass1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnChangePass1.setForeground(new java.awt.Color(253, 198, 7));
        btnChangePass1.setText("ĐỔI MẬT KHẨU");
        btnChangePass1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(253, 198, 7), 2, true));
        btnChangePass1.setFocusPainted(false);
        btnChangePass1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangePass1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnTaiKhoanForStaffLayout = new javax.swing.GroupLayout(pnTaiKhoanForStaff);
        pnTaiKhoanForStaff.setLayout(pnTaiKhoanForStaffLayout);
        pnTaiKhoanForStaffLayout.setHorizontalGroup(
            pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnTaiKhoanForStaffLayout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanForStaffLayout.createSequentialGroup()
                            .addComponent(lblChangePassword1)
                            .addGap(139, 139, 139))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanForStaffLayout.createSequentialGroup()
                            .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCurrentPassword3)
                                .addComponent(lblCurrentPassword5)
                                .addComponent(lblCurrentPassword4)
                                .addComponent(txtCurrPass1, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNewPass2, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNewPass3, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(iconViewNewPass2, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(iconViewNewPass3, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(iconViewCurrentPass1, javax.swing.GroupLayout.Alignment.TRAILING)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnTaiKhoanForStaffLayout.createSequentialGroup()
                            .addComponent(btnChangePass1, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(9, 9, 9)))
                    .addGroup(pnTaiKhoanForStaffLayout.createSequentialGroup()
                        .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUsernameText1)
                            .addComponent(lblRoleText1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(setting_lblUsername1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblUserRole1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(547, Short.MAX_VALUE))
        );
        pnTaiKhoanForStaffLayout.setVerticalGroup(
            pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnTaiKhoanForStaffLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(setting_lblUsername1)
                    .addComponent(lblUsernameText1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUserRole1)
                    .addComponent(lblRoleText1))
                .addGap(66, 66, 66)
                .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblChangePassword1)
                    .addGroup(pnTaiKhoanForStaffLayout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(lblCurrentPassword3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtCurrPass1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(iconViewCurrentPass1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblCurrentPassword4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtNewPass2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(iconViewNewPass2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnTaiKhoanForStaffLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnTaiKhoanForStaffLayout.createSequentialGroup()
                                .addComponent(lblCurrentPassword5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNewPass3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(iconViewNewPass3))))
                .addGap(27, 27, 27)
                .addComponent(btnChangePass1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(114, Short.MAX_VALUE))
        );

        getContentPane().add(pnTaiKhoanForStaff, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 1010, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnXH_ReloadMouseClicked(java.awt.event.MouseEvent evt) {
        modelXuatHang_ItemList.setRowCount(0); // Xóa tất cả dòng trong bảng tblXH_ItemList
        XuatHang_TongTien = BigDecimal.ZERO;  // Đặt lại tổng tiền về 0
        txtXH_SoTien.setText("0");            // Cập nhật tổng tiền trên giao diện
        txtXH_SoLuong.setValue(1);            // Đặt lại số lượng mặc định là 1
        initXuatHangData();
    }

    private void btnNH_AddToXuatHangActionPerformed(java.awt.event.ActionEvent evt) {
        XuatHang_InsertIntoInsertItemList();
    }

    private void XuatHang_InsertIntoInsertItemList() {
        int index = tblXH_MayTinhList.getSelectedRow(); // Lấy dòng được chọn trong bảng máy tính

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn dòng nào!");
            return;
        }

        int soLuong = (int) txtXH_SoLuong.getValue(); // Lấy số lượng cần xuất
        String maMay = (String) modelXuatHang_ListMaytinh.getValueAt(index, 0);
        String tenMay = (String) modelXuatHang_ListMaytinh.getValueAt(index, 1);
        int soLuongConLai = (int) modelXuatHang_ListMaytinh.getValueAt(index, 2);
        BigDecimal donGia = (BigDecimal) modelXuatHang_ListMaytinh.getValueAt(index, 3);

        if (soLuong <= 0 || soLuong > soLuongConLai) {
            AnnounceLib.announceErr("Số lượng không hợp lệ!");
            return;
        }

        // Cập nhật tổng tiền
        XuatHang_TongTien = XuatHang_TongTien.add(donGia.multiply(BigDecimal.valueOf(soLuong)));
        txtXH_SoTien.setText(vndCurrency.format(XuatHang_TongTien));

        // Giảm số lượng còn lại trong bảng máy tính
        modelXuatHang_ListMaytinh.setValueAt(soLuongConLai - soLuong, index, 2);

        // Kiểm tra xem sản phẩm đã có trong danh sách xuất chưa
        for (int i = 0; i < tblXH_ItemList.getRowCount(); i++) {
            if (maMay.equals(tblXH_ItemList.getValueAt(i, 1))) {
                tblXH_ItemList.setValueAt((int) tblXH_ItemList.getValueAt(i, 3) + soLuong, i, 3);
                return;
            }
        }

        // Thêm sản phẩm mới vào danh sách xuất
        modelXuatHang_ItemList.addRow(new Object[]{
            ++XuatHang_ItemListCount,
            maMay,
            tenMay,
            soLuong,
            donGia
        });
    }

    private void btnNH_AddToNhapHang1ActionPerformed(java.awt.event.ActionEvent evt) {
        // TODO add your handling code here:
    }

    private void btnXH_EditQuantityActionPerformed(java.awt.event.ActionEvent evt) {
        int index = tblXH_ItemList.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceWar("Bạn chưa chọn sản phẩm nào!");
            return;
        }

        String maSanPham = (String) tblXH_ItemList.getValueAt(index, 1);
        String soLuongInput = AnnounceLib.announceInput("Nhập số lượng mới của sản phẩm " + maSanPham);
        int soLuongOld = Integer.parseInt(String.valueOf(tblXH_ItemList.getValueAt(index, 3)));
        int soLuongNew = 0;
        int tongSoLuong = 0;

        if (soLuongInput == null) {
            return;
        }

        try {
            soLuongNew = Integer.parseInt(soLuongInput);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Số lượng bạn nhập không phải số!");
            return;
        }

        for (int i = 0; i < tblXH_MayTinhList.getRowCount(); i++) {
            if (tblXH_MayTinhList.getValueAt(i, 0).equals(maSanPham)) {
                tongSoLuong = (int) tblXH_MayTinhList.getValueAt(i, 2) + soLuongOld;
            }
        }

        int soLuongThayDoi = soLuongOld - soLuongNew;

        if (soLuongNew > tongSoLuong) {
            AnnounceLib.announceErr("Vui lòng nhập số lượng nhỏ hơn hoặc bằng số lượng tồn kho!");
            return;
        }

        // cập nhật slg mới trong danh sách
        tblXH_ItemList.setValueAt(soLuongNew, index, 3);

        // cập nhật số lượng tồn trong bảng
        for (int i = 0; i < tblXH_MayTinhList.getRowCount(); i++) {
            if (modelXuatHang_ListMaytinh.getValueAt(i, 0).equals(maSanPham)) {
                tblXH_MayTinhList.setValueAt((int) tblXH_MayTinhList.getValueAt(i, 2) + soLuongThayDoi, i, 2);
            }
        }

        // cập nhật tổng tiền
        BigDecimal donGia = (BigDecimal) tblXH_ItemList.getValueAt(index, 4);
        XuatHang_TongTien = XuatHang_TongTien.subtract((new BigDecimal(soLuongOld)).multiply(donGia))
                .add((new BigDecimal(soLuongNew)).multiply(donGia));
        txtXH_SoTien.setText(vndCurrency.format(XuatHang_TongTien));
        updateXuatHangTongTien();
    }

    private void btnXH_DeleteItemActionPerformed(java.awt.event.ActionEvent evt) {
        int index = tblXH_ItemList.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceWar("Bạn chưa chọn sản phẩm nào để xóa!");
            return;
        }

        if (AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa " + tblXH_ItemList.getValueAt(index, 2)) == JOptionPane.YES_OPTION) {
            int soLuong = (int) tblXH_ItemList.getValueAt(index, 3);
            BigDecimal donGia = (BigDecimal) tblXH_ItemList.getValueAt(index, 4);
            String maSanPham = (String) tblXH_ItemList.getValueAt(index, 1);

            // xóa hàng đang chọn bên ItemList
            modelXuatHang_ItemList.removeRow(index);

            //thêm lại sp vào list 
            for (int i = 0; i < tblXH_MayTinhList.getRowCount(); i++) {
                if (tblXH_MayTinhList.getValueAt(i, 0).equals(maSanPham)) {
                    tblXH_MayTinhList.setValueAt((int) tblXH_MayTinhList.getValueAt(i, 2) + soLuong, i, 2);
                }
            }

            // cập nhật tổng tiền
            BigDecimal tongTien = (new BigDecimal(soLuong)).multiply(donGia);
            XuatHang_TongTien = XuatHang_TongTien.subtract(tongTien);
            txtXH_SoTien.setText(vndCurrency.format(XuatHang_TongTien));
        }
        updateXuatHangTongTien();
    }

    // btnXuatHangggg
    private void btnXH_CreatePhieuXuatActionPerformed(java.awt.event.ActionEvent evt) {
        if (tblXH_ItemList.getRowCount() == 0) {
            AnnounceLib.announceErr("Danh sách xuất đang trống!");
            return;
        }

        if (AnnounceLib.announceConfirm("Bạn có chắc chắn muốn tạo phiếu xuất?") != JOptionPane.YES_OPTION) {
            return;
        }

        String maPhieuXuat = txtXH_MaPhieuXuatt.getText();
        String nguoiTao = txtXH_NguoiTaoPhieu.getText();
        BigDecimal tongTien = XuatHang_TongTien;

        // Kiểm tra thông tin đầu vào
        if (maPhieuXuat.isEmpty() || nguoiTao.isEmpty() || tongTien.compareTo(BigDecimal.ZERO) <= 0) {
            AnnounceLib.announceErr("Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        List<ChiTietPhieuXuat> chiTietList = new ArrayList<>();

        for (int i = 0; i < tblXH_ItemList.getRowCount(); i++) {

            String maMay = (String) tblXH_ItemList.getValueAt(i, 1);
            String tenMay = (String) tblXH_ItemList.getValueAt(i, 2);
            int soLuong = (int) tblXH_ItemList.getValueAt(i, 3);
            BigDecimal donGia = (BigDecimal) tblXH_ItemList.getValueAt(i, 4);

            chiTietList.add(new ChiTietPhieuXuat(maPhieuXuat, maMay, soLuong, donGia, tongTien));

        }

        XuatHangService serviceXuatHang = new XuatHangService();
        boolean isSuccess = serviceXuatHang.createPhieuXuat(maPhieuXuat, nguoiTao, tongTien, chiTietList);

        if (isSuccess) {
            AnnounceLib.announceInfo("Tạo phiếu xuất thành công!");
            // Thêm phiếu xuất vào bảng hiển thị
            Vector rowData = new Vector();
            rowData.add(tblPX_PXLIST.getRowCount() + 1);
            rowData.add(maPhieuXuat);
            rowData.add(nguoiTao);
            rowData.add(serviceXuatHang.getCurrentDate());
            rowData.add(vndCurrency.format(tongTien) + " VND");
            modelPhieuXuat.addRow(rowData);

            XuatHang_TongTien = new BigDecimal(0);
            txtXH_SoTien.setText(vndCurrency.format(XuatHang_TongTien));
            modelXuatHang_ItemList.setRowCount(0);
            initXuatHangData();
            clearXuatHangItemList(); // Xóa danh sách máy đã thêm
        } else {
            AnnounceLib.announceErr("Tạo phiếu xuất thất bại!");
        }
        updateXuatHangTongTien();
    }

    private void clearXuatHangItemList() {
        modelXuatHang_ItemList.setRowCount(0); // Xóa tất cả dòng trong bảng
        XuatHang_TongTien = BigDecimal.ZERO;  // Đặt lại tổng tiền về 0
        txtXH_SoTien.setText("0");            // Cập nhật giao diện
    }

    private boolean isValidNumber(String str) {
        try {
            // Try parsing to BigDecimal
            new BigDecimal(str.replaceAll("[^0-9.-]", ""));  // Remove any non-numeric characters
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void updateXuatHangTongTien() {
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < modelXuatHang_ItemList.getRowCount(); i++) {
            String priceStr = modelXuatHang_ItemList.getValueAt(i, 3).toString();  // Price column
            String quantityStr = modelXuatHang_ItemList.getValueAt(i, 2).toString();  // Quantity column

            // Check if the price or quantity is a valid number
            if (!isValidNumber(priceStr) || !isValidNumber(quantityStr)) {
                System.err.println("Lỗi định dạng số ở dòng " + (i + 1));  // Log error for invalid number
                continue;  // Skip invalid rows
            }

            BigDecimal price = new BigDecimal(priceStr);  // Convert to BigDecimal for price
            int quantity = Integer.parseInt(quantityStr);  // Convert quantity to int

            total = total.add(price.multiply(BigDecimal.valueOf(quantity)));  // Calculate total
        }

        // Update the total in the interface
        txtXH_SoTien.setText(total.toString());
        XuatHang_TongTien = total;
    }

    private void txtPN_ToPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPN_ToPriceActionPerformed
        String giaTuText = txtPN_FromPrice.getText().trim();
        String giaDenText = txtPN_ToPrice.getText().trim();

        BigDecimal giaTu = BigDecimal.ZERO; // Mặc định giá trị bắt đầu là 0
        BigDecimal giaDen = new BigDecimal("1000000000"); // Mặc định giá trị kết thúc lớn nhất

        try {
            if (!giaTuText.isBlank()) {
                giaTu = new BigDecimal(giaTuText);
            } else {
                // Xử lý khi giá trị "Từ" không hợp lệ hoặc để trống (có thể thông báo cho người dùng)
                giaTu = new BigDecimal(0);
            }

            if (!giaDenText.isEmpty()) {
                giaDen = new BigDecimal(giaDenText);
            } else {
                // Xử lý khi giá trị "Đến" không hợp lệ hoặc để trống (có thể thông báo cho người dùng)
                JOptionPane.showMessageDialog(this, "Chưa nhập giá đến !");
                return;
            }

        } catch (NumberFormatException e) {
            // Bắt lỗi nếu người dùng nhập giá trị không phải số hợp lệ
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ.");
        }
        //gọi phương thức sắp xếp
        boolean isAscending = true; // Hoặc false nếu cần sắp xếp giảm dần
        sortPhieuNhapByTongTien(isAscending, giaTu, giaDen);

    }//GEN-LAST:event_txtPN_ToPriceActionPerformed

    private void btnNCC_NhapExcelMouseClicked(java.awt.event.MouseEvent evt) {
        NhaCungCap_Excel importFileExcel = new NhaCungCap_Excel(this);
        importFileExcel.setVisible(true);
    }

    private void btnNCC_XuatExcelMouseClicked(java.awt.event.MouseEvent evt) {
        serviceNCC = new NhaCungCapService();
        String filePath = "NhaCungCap.xlsx";
        serviceNCC.exportTableToExcel(modelNCC, filePath);
    }

    private void btnPN_ImportExcelMouseClicked(java.awt.event.MouseEvent evt) {
        PhieuNhap_Excel phieuNhapExcel = new PhieuNhap_Excel(this);
        phieuNhapExcel.setVisible(true);
    }

    private void btnPN_ExportExcelMouseClicked(java.awt.event.MouseEvent evt) {
        servicePhieuNhap = new PhieuNhapService();
        String filePath = "PhieuNhap.xlsx";
        servicePhieuNhap.exportTableToExcel(modelPhieuNhap, filePath);
    }


    private void closeMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMenuMouseClicked
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 280; i > 0; i--) {
                    jblMenu.setSize(i, 600);
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(IndexForm.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }).start();
    }//GEN-LAST:event_closeMenuMouseClicked

    private void openMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_openMenuMouseClicked
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 280; i++) {
                    jblMenu.setSize(i, 600);
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException ex) {
                        Logger.getLogger(IndexForm.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }).start();
    }//GEN-LAST:event_openMenuMouseClicked

    private void exitMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exitMouseClicked
        switch (JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thoát chương trình ?")) {
            case JOptionPane.YES_OPTION:
                System.exit(0);
            default:
                break;
        }
    }//GEN-LAST:event_exitMouseClicked

    private void signoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signoutMouseClicked
        switch (JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn đăng xuất ?")) {
            case JOptionPane.YES_OPTION:
                this.dispose();
                LoginForm form = new LoginForm();
                form.setVisible(true);
            default:
                break;
        }
    }//GEN-LAST:event_signoutMouseClicked

    private void btnKhoHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhoHangActionPerformed
        hide_all_and_show(pnKhoHang);
        btnKhoHang.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnKhoHangActionPerformed

    private void btnNhaCungCapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNhaCungCapActionPerformed
        hide_all_and_show(pnNhaCungCap);
        btnNhaCungCap.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnNhaCungCapActionPerformed

    private void btnNhapHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNhapHangActionPerformed
        hide_all_and_show(pnNhapHang);
        btnNhapHang.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnNhapHangActionPerformed

    private void btnPhieuNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhieuNhapActionPerformed
        hide_all_and_show(pnPhieuNhap);
        btnPhieuNhap.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnPhieuNhapActionPerformed

    private void btnXuatHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatHangActionPerformed
        hide_all_and_show(pnXuatHang);
        btnXuatHang.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnXuatHangActionPerformed

    private void btnPhieuXuatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhieuXuatActionPerformed
        hide_all_and_show(pnPhieuXuat);
        btnPhieuXuat.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnPhieuXuatActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        hide_all_and_show(pnThongKe);
        btnDashboard.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnUserEditingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserEditingActionPerformed
        hide_all_and_show(pnTaiKhoan);
        btnUserEditing.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnUserEditingActionPerformed

    private void tblKhoHangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKhoHangMouseClicked
        int index = tblKhoHang.getSelectedRow();
        System.out.println("Viewing Object : " + tblKhoHang.getValueAt(index, 0));
    }//GEN-LAST:event_tblKhoHangMouseClicked

    private void btnThemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseClicked
        KhoHang_Features addSP = new KhoHang_Features();
        this.dispose();
        addSP.setVisible(true);
    }//GEN-LAST:event_btnThemMouseClicked

    private void btnThemMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnThemMouseEntered

    }//GEN-LAST:event_btnThemMouseEntered

    private void btnXuatExcelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnXuatExcelMouseClicked
        serviceKhoHang = new KhoHangService();
        String filePath = "KhoHang.xlsx";
        serviceKhoHang.exportTableToExcel(modelKhoHang, filePath);
    }//GEN-LAST:event_btnXuatExcelMouseClicked

    private void btnNhapExcelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNhapExcelMouseClicked
//       KhoHangService serviceKhoHang = new KhoHangService();
//       String filePath = "KhoHang.xlsx"; // Đường dẫn file Excel
//
//       DefaultTableModel tableModel = serviceKhoHang.importExcelToTableModel(filePath);
//       tblKhoHang.setModel(tableModel);

        KhoHang_Excel importFileExcel = new KhoHang_Excel(this);
        importFileExcel.setVisible(true);
    }//GEN-LAST:event_btnNhapExcelMouseClicked

    private void cboSortActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboSortActionPerformed
        String selectedOption = (String) cboSort.getSelectedItem();
        serviceKhoHang = new KhoHangService();
        List<MayTinh> sortedList = serviceKhoHang.getSortedMayTinhList(selectedOption);
        updateSortData(sortedList);
    }//GEN-LAST:event_cboSortActionPerformed

    private void btnReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnReloadMouseClicked
        initKhoHangData();
        AnnounceLib.announceInfo("Đã reload lại dữ liệu !");
    }//GEN-LAST:event_btnReloadMouseClicked

    private void txtSearchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            SearchMayTinh(txtSearch.getText());
        }
    }//GEN-LAST:event_txtSearchKeyPressed

    private void btnDeleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDeleteMouseClicked
        int index = tblKhoHang.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn máy nào !");
            return;
        }

        String maMay = String.valueOf(modelKhoHang.getValueAt(index, 0));
        boolean b = serviceKhoHang.deleteMayTinh(maMay);
        if (b == true) {
            modelKhoHang.removeRow(index);
            initNhaCungCapData();
        }
    }//GEN-LAST:event_btnDeleteMouseClicked

    private void btnViewInfoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnViewInfoMouseClicked
        int index = tblKhoHang.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn máy nào !");
            return;
        }

        String maMay = String.valueOf(modelKhoHang.getValueAt(index, 0));
        String tenMay = String.valueOf(modelKhoHang.getValueAt(index, 1));
        int soLuong = Integer.parseInt(String.valueOf(modelKhoHang.getValueAt(index, 2)));
        BigDecimal giaTien = new BigDecimal(String.valueOf(modelKhoHang.getValueAt(index, 3)));
        String tenCPU = String.valueOf(modelKhoHang.getValueAt(index, 4));
        String tsRam = String.valueOf(modelKhoHang.getValueAt(index, 5));
        Float rom = Float.valueOf(String.valueOf(modelKhoHang.getValueAt(index, 6)).split("")[0]);

        MayTinh mt = new MayTinh(maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, rom);

        KhoHang_Features frame = new KhoHang_Features("Đang xem laptop mã : " + maMay, mt, false);
        frame.setVisible(true);
    }//GEN-LAST:event_btnViewInfoMouseClicked

    private void btnEditMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEditMouseClicked
        int index = tblKhoHang.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn máy nào !");
            return;
        }

        String maMay = String.valueOf(modelKhoHang.getValueAt(index, 0));
        String tenMay = String.valueOf(modelKhoHang.getValueAt(index, 1));
        int soLuong = Integer.parseInt(String.valueOf(modelKhoHang.getValueAt(index, 2)));
        BigDecimal giaTien = new BigDecimal(String.valueOf(modelKhoHang.getValueAt(index, 3)));
        String tenCPU = String.valueOf(modelKhoHang.getValueAt(index, 4));
        String tsRam = String.valueOf(modelKhoHang.getValueAt(index, 5));
        Float rom = Float.valueOf(String.valueOf(modelKhoHang.getValueAt(index, 6)).split(" Gb")[0]);
        System.out.println(rom);

        MayTinh mt = new MayTinh(maMay, tenMay, soLuong, giaTien, tenCPU, tsRam, rom);

        this.dispose();
        KhoHang_Features frame = new KhoHang_Features("Đang chỉnh sửa laptop : " + maMay, mt, true);
        frame.setVisible(true);

    }//GEN-LAST:event_btnEditMouseClicked

    private void set_default_changePassword_echoChar() {
        txtCurrPass.setEchoChar('*');
        txtNewPass.setEchoChar('*');
        txtNewPass1.setEchoChar('*');
        txt_pnTaiKhoan_mdCreateAccount_Password.setEchoChar('*');
    }

    private void iconViewCurrentPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewCurrentPassMouseClicked
        if (Setting_isViewCurrPass == false) {
            txtCurrPass.setEchoChar((char) 0);
            iconViewCurrentPass.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewCurrPass = true;
        } else {
            txtCurrPass.setEchoChar('*');
            iconViewCurrentPass.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewCurrPass = false;
        }
    }//GEN-LAST:event_iconViewCurrentPassMouseClicked

    private void iconViewNewPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewNewPassMouseClicked
        if (Setting_isViewNewPass == false) {
            txtNewPass.setEchoChar((char) 0);
            iconViewNewPass.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewNewPass = true;
        } else {
            txtNewPass.setEchoChar('*');
            iconViewNewPass.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewNewPass = false;
        }
    }//GEN-LAST:event_iconViewNewPassMouseClicked

    private void iconViewNewPass1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewNewPass1MouseClicked
        if (Setting_isViewNewPass1 == false) {
            txtNewPass1.setEchoChar((char) 0);
            iconViewNewPass1.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewNewPass1 = true;
        } else {
            txtNewPass1.setEchoChar('*');
            iconViewNewPass1.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewNewPass1 = false;
        }
    }//GEN-LAST:event_iconViewNewPass1MouseClicked

    private void btnChangePassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePassActionPerformed

        String currPass = String.valueOf(txtCurrPass.getPassword());
        String newPass = String.valueOf(txtNewPass.getPassword());
        String newPass1 = String.valueOf(txtNewPass1.getPassword());

        boolean b = serviceSetting.changeCurrentUserPassword(setting_lblUsername.getText().split("@")[1], currPass, newPass, newPass1);
        if (b == true) {
            LoginForm form = new LoginForm();
            this.dispose();
            form.setVisible(true);
        }

    }//GEN-LAST:event_btnChangePassActionPerformed

    private void icon_pnTaiKhoan_mdCreateAccount_ViewPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_icon_pnTaiKhoan_mdCreateAccount_ViewPasswordMouseClicked
        if (Setting_isViewPass_createAccount == false) {
            txt_pnTaiKhoan_mdCreateAccount_Password.setEchoChar((char) 0);
            icon_pnTaiKhoan_mdCreateAccount_ViewPassword.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewPass_createAccount = true;
        } else {
            txt_pnTaiKhoan_mdCreateAccount_Password.setEchoChar('*');
            icon_pnTaiKhoan_mdCreateAccount_ViewPassword.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewPass_createAccount = false;
        }
    }//GEN-LAST:event_icon_pnTaiKhoan_mdCreateAccount_ViewPasswordMouseClicked

    private void btn_pnTaiKhoa_mdCreateAccount_CreateAccountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_pnTaiKhoa_mdCreateAccount_CreateAccountActionPerformed
        String username = txt_pnTaiKhoan_mdCreateAccount_Username.getText();
        String password = String.valueOf(txt_pnTaiKhoan_mdCreateAccount_Password.getPassword());
        String role = rdo_pnTaiKhoan_mdCreateAccount_Staff.isSelected() ? "User" : "Admin";
        boolean b = serviceSetting.createAccount(username, password, role);

        if (b == true) {
            modelSetting.addRow(new Object[]{
                username, role
            });
            txt_pnTaiKhoan_mdCreateAccount_Password.setText(null);
            txt_pnTaiKhoan_mdCreateAccount_Username.setText(null);
        }

    }//GEN-LAST:event_btn_pnTaiKhoa_mdCreateAccount_CreateAccountActionPerformed

    private void txtNCC_SearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNCC_SearchMouseClicked
        if (NCC_CountTimeSearchFieldPressed == 0) {
            txtNCC_Search.setText(null);
            NCC_CountTimeSearchFieldPressed++;
        }
    }//GEN-LAST:event_txtNCC_SearchMouseClicked

    private void iconNCC_ReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconNCC_ReloadMouseClicked
        cboNCC_SearchBy.setSelectedIndex(0);
        NCC_CountTimeSearchFieldPressed = 0;
        txtNCC_Search.setText("Nhập sản phẩm muốn tìm");
        List<NhaCungCap> nccList = serviceNCC.getAllNhaCungCap();
        modelNCC.setRowCount(0);
        for (NhaCungCap x : nccList) {
            modelNCC.addRow(new Object[]{
                x.getMaNCC(),
                x.getTenNCC(),
                x.getSDT(),
                x.getDiaChi()
            });
        }


    }//GEN-LAST:event_iconNCC_ReloadMouseClicked

    private void btnNCC_AddMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNCC_AddMouseClicked
        NhaCungCap_Features addNCC = new NhaCungCap_Features();
        this.dispose();
        addNCC.setVisible(true);
    }//GEN-LAST:event_btnNCC_AddMouseClicked

    private void btnNCC_EditMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNCC_EditMouseClicked
        int index = tblNCC.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn nhà cung cấp!");
            return;
        }

        String maNCC = modelNCC.getValueAt(index, 0) != null ? String.valueOf(modelNCC.getValueAt(index, 0)) : "";
        String tenNCC = String.valueOf(modelNCC.getValueAt(index, 1));
        String sdt = String.valueOf(modelNCC.getValueAt(index, 2));
        String diachi = String.valueOf(modelNCC.getValueAt(index, 3));

        NhaCungCap ncc = new NhaCungCap(maNCC, tenNCC, sdt, diachi);

        this.dispose();
        NhaCungCap_Features frame = new NhaCungCap_Features("Đang chỉnh sửa Nhà Cung Cấp: " + maNCC, ncc, true);
        frame.setVisible(true);
    }//GEN-LAST:event_btnNCC_EditMouseClicked

    private void btnNCC_DeleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNCC_DeleteMouseClicked
        int index = tblNCC.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn máy nào !");
            return;
        }

        String maNCC = String.valueOf(modelNCC.getValueAt(index, 0));
        boolean b = serviceNCC.deleteNhaCungCap(maNCC);
        if (b == true) {
            modelNCC.removeRow(index);
        }
    }//GEN-LAST:event_btnNCC_DeleteMouseClicked

    private void txtNCC_SearchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNCC_SearchKeyPressed
        String keyword = txtNCC_Search.getText().trim(); // lấy từ khóa tìm kiếm

        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            List<NhaCungCap> searchResult = serviceNCC.searchNhaCungCap(keyword);
            modelNCC.setRowCount(0); //xóa hàng cũ
            for (NhaCungCap ncc : searchResult) {
                modelNCC.addRow(new Object[]{
                    ncc.getMaNCC(),
                    ncc.getTenNCC(),
                    ncc.getSDT(),
                    ncc.getDiaChi()
                });
            }
        }
    }//GEN-LAST:event_txtNCC_SearchKeyPressed

    private void txtNCC_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNCC_SearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNCC_SearchActionPerformed

    private void txtNH_SearchFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNH_SearchFieldKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            List<MayTinh> mtList = serviceNhapHang.getMayTinhDAO(txtNH_SearchField.getText());
            modelNhapHang_ListMaytinh.setRowCount(0);
            for (MayTinh x : mtList) {
                modelNhapHang_ListMaytinh.addRow(new Object[]{
                    x.getMaMay(),
                    x.getTenMay(),
                    x.getSoLuong(),
                    x.getGiaTien()
                });
            }
        }
    }//GEN-LAST:event_txtNH_SearchFieldKeyPressed

    private void btnNH_ReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNH_ReloadMouseClicked
        initKhoHang_TableMayTinhData();
        NhapHang_ItemListCount = 0;
        NhapHang_TongTien = new BigDecimal(0);
        txtNH_SoTien.setText(vndCurrency.format(NhapHang_TongTien));
    }//GEN-LAST:event_btnNH_ReloadMouseClicked

    private void NhapHang_InsertIntoInsertItemList() {
        int index = tblNH_MayTinhList.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn dòng nào !");
            return;
        }

        int soLuong = (int) txtNH_SoLuong.getValue();

        String maMay = (String) modelNhapHang_ListMaytinh.getValueAt(index, 0);
        String tenMay = (String) modelNhapHang_ListMaytinh.getValueAt(index, 1);
        int soLuongConLai = (int) modelNhapHang_ListMaytinh.getValueAt(index, 2);
        BigDecimal donGia = (BigDecimal) modelNhapHang_ListMaytinh.getValueAt(index, 3);

        MayTinh selected = new MayTinh(maMay, tenMay, soLuongConLai, donGia);

        // Tăng số lượng còn lại trong bảng MayTinhList
        modelNhapHang_ListMaytinh.setValueAt(soLuongConLai + soLuong, index, 2);

        txtNH_SoLuong.setValue(1);
        NhapHang_TongTien = NhapHang_TongTien.add(donGia.multiply(BigDecimal.valueOf(soLuong)));
        txtNH_SoTien.setText(vndCurrency.format(NhapHang_TongTien));

        for (int i = 0; i < tblNH_ItemList.getRowCount(); i++) {
            if (maMay.equals(tblNH_ItemList.getValueAt(i, 1))) {
                // Cập nhật số lượng nếu đã có trong ItemList
                tblNH_ItemList.setValueAt(((int) tblNH_ItemList.getValueAt(i, 3) + soLuong), i, 3);
                return;
            }
        }

        // Thêm sản phẩm mới vào bảng ItemList
        modelNhapHang_ItemList.addRow(new Object[]{
            ++NhapHang_ItemListCount,
            selected.getMaMay(),
            selected.getTenMay(),
            soLuong,
            selected.getGiaTien()
        });
    }

    private void btnNH_AddToNhapHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNH_AddToNhapHangActionPerformed
        NhapHang_InsertIntoInsertItemList();
    }//GEN-LAST:event_btnNH_AddToNhapHangActionPerformed

    private void txtNH_SoLuongKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNH_SoLuongKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            NhapHang_InsertIntoInsertItemList();
        }
    }//GEN-LAST:event_txtNH_SoLuongKeyPressed

    private void btnNH_DeleteItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNH_DeleteItemActionPerformed
        int index = tblNH_ItemList.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceWar("Bạn chưa chọn sản phẩm nào!");
            return;
        }

        // Lấy thông tin sản phẩm từ bảng tblNH_ItemList
        int soLuong = (int) tblNH_ItemList.getValueAt(index, 3);
        BigDecimal donGia = (BigDecimal) tblNH_ItemList.getValueAt(index, 4);
        String maSanPham = (String) tblNH_ItemList.getValueAt(index, 1);

        // Xác nhận xóa sản phẩm
        if (AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa " + tblNH_ItemList.getValueAt(index, 2)) == JOptionPane.YES_OPTION) {
            // Lấy số lượng gốc từ bảng tblNH_MayTinhList và khôi phục lại số lượng đúng
            for (int i = 0; i < tblNH_MayTinhList.getRowCount(); i++) {
                if (tblNH_MayTinhList.getValueAt(i, 0).equals(maSanPham)) {
                    int currentQty = (int) tblNH_MayTinhList.getValueAt(i, 2);
                    tblNH_MayTinhList.setValueAt(currentQty - soLuong, i, 2);
                    break; // Dừng vòng lặp sau khi tìm thấy sản phẩm
                }
            }

            // Xóa hàng trong bảng tblNH_ItemList
            modelNhapHang_ItemList.removeRow(index);

            // Tính toán lại tổng tiền
            BigDecimal tongTienHang = donGia.multiply(BigDecimal.valueOf(soLuong));
            NhapHang_TongTien = NhapHang_TongTien.subtract(tongTienHang);

            // Cập nhật tổng tiền
            txtNH_SoTien.setText(vndCurrency.format(NhapHang_TongTien));
        }
    }//GEN-LAST:event_btnNH_DeleteItemActionPerformed

    private void btnNH_EditQuantityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNH_EditQuantityActionPerformed
        int index = tblNH_ItemList.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceWar("Bạn chưa chọn sản phẩm nào!");
            return;
        }

        String maSanPham = (String) tblNH_ItemList.getValueAt(index, 1);
        String soLuongInput = AnnounceLib.announceInput("Nhập số lượng mới của sản phẩm " + maSanPham);
        int soLuongOld = Integer.parseInt(String.valueOf(tblNH_ItemList.getValueAt(index, 3)));
        int soLuongNew = 0;

        if (soLuongInput == null) {
            return;
        }

        try {
            soLuongNew = Integer.parseInt(soLuongInput);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Số lượng bạn nhập không phải số!");
            return;
        }

        // Tìm tổng số lượng hiện tại trong bảng
        int tongSoLuong = 0;
        for (int i = 0; i < tblNH_MayTinhList.getRowCount(); i++) {
            if (tblNH_MayTinhList.getValueAt(i, 0).equals(maSanPham)) {
                tongSoLuong = (int) tblNH_MayTinhList.getValueAt(i, 2);
                break;
            }
        }

        int soLuongThayDoi = soLuongNew - soLuongOld;

        if (soLuongNew > tongSoLuong + soLuongOld) {
            AnnounceLib.announceErr("Vui lòng nhập số lượng nhỏ hơn.");
            return;
        }

        // Cập nhật số lượng mới trong tblNH_ItemList
        tblNH_ItemList.setValueAt(soLuongNew, index, 3);

        // Cập nhật tổng số lượng trong tblNH_MayTinhList
        for (int i = 0; i < tblNH_MayTinhList.getRowCount(); i++) {
            if (tblNH_MayTinhList.getValueAt(i, 0).equals(maSanPham)) {
                int currentQty = (int) tblNH_MayTinhList.getValueAt(i, 2);
                tblNH_MayTinhList.setValueAt(currentQty + soLuongThayDoi, i, 2);
                break;
            }
        }

        // Cập nhật tổng tiền
        NhapHang_TongTien = (new BigDecimal(soLuongNew)).multiply(((BigDecimal) tblNH_ItemList.getValueAt(index, 4)));
        txtNH_SoTien.setText(vndCurrency.format(NhapHang_TongTien));

    }//GEN-LAST:event_btnNH_EditQuantityActionPerformed

    private void lblTitle_CloseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTitle_CloseMouseClicked
        switch (JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thoát chương trình ?")) {
            case JOptionPane.YES_OPTION:
                System.exit(0);
            default:
                break;
        }
    }//GEN-LAST:event_lblTitle_CloseMouseClicked

    private void lblTitle_MinimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTitle_MinimizeMouseClicked
        this.setExtendedState(JFrame.ICONIFIED);
    }//GEN-LAST:event_lblTitle_MinimizeMouseClicked

    private void btnNH_CreatePhieuNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNH_CreatePhieuNhapActionPerformed
        if (tblNH_ItemList.getRowCount() == 0) {
            AnnounceLib.announceErr("Bạn chưa chọn sản phẩm nào !");
            return;
        }

        if (AnnounceLib.announceConfirm("Bạn có chắc chắn muốn tạo phiếu nhập ?") == JOptionPane.YES_OPTION) {
            // Lấy giá các trường dữ liệu
            String maPhieu = serviceNhapHang.getNewMaPhieu();
            String nguoiTao = txtNH_NguoiTaoPhieu.getText();
            String maNCC = cboNH_NhaCungCapList.getSelectedItem().toString().split(" \\| ")[0];
            int TongTien = NhapHang_TongTien.intValue();

            boolean b = serviceNhapHang.createPhieuNhap(maPhieu, nguoiTao, maNCC, TongTien);
            if (b == true) {
                List<ChiTietPhieuNhap> CTPN_List = new ArrayList<>();

                int soLuong;
                BigDecimal donGia;
                BigDecimal tongTien = new BigDecimal(0);

                for (int i = 0; i < tblNH_ItemList.getRowCount(); i++) {
                    soLuong = (int) tblNH_ItemList.getValueAt(i, 3);
                    donGia = (BigDecimal) tblNH_ItemList.getValueAt(i, 4);
                    tongTien = donGia.multiply(new BigDecimal(soLuong));

                    // Cập nhật thêm tên máy vào đây
                    CTPN_List.add(new ChiTietPhieuNhap(
                            maPhieu,
                            (String) tblNH_ItemList.getValueAt(i, 1), // Mã máy
                            (String) tblNH_ItemList.getValueAt(i, 2), // Tên máy
                            soLuong,
                            donGia,
                            tongTien
                    ));
                }

                // Lưu chi tiết phiếu nhập
                serviceNhapHang.createChiTietPhieuNhapDAO(CTPN_List);

                // Làm mới dữ liệu
                initKhoHang_TableMayTinhData();
                serviceNhapHang.verifyTongTienPhieuNhap(maPhieu);

                // Cập nhật vào bảng chính
                int sttPN = modelPhieuNhap.getRowCount();
                modelPhieuNhap.addRow(new Object[]{
                    sttPN + 1,
                    maPhieu,
                    maNCC,
                    nguoiTao,
                    serviceNhapHang.getThoiGianTaoDAO(maPhieu),
                    vndCurrency.format(tongTien)
                });

                AnnounceLib.announceInfo("Tạo phiếu nhập thành công !");
                NhapHang_TongTien = new BigDecimal(0);
                txtNH_SoLuong.setValue(1);
                txtNH_SoTien.setText(vndCurrency.format(NhapHang_TongTien));
                txtNH_MaPhieuNhap.setText(serviceNhapHang.getNewMaPhieu());
            }
        }

    }//GEN-LAST:event_btnNH_CreatePhieuNhapActionPerformed

    private void btnPN_EditMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPN_EditMouseClicked
        // Lấy chỉ số của dòng được chọn
        int index = tblPN_PNLIST.getSelectedRow();
        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu nhập!");
            return;  // Nếu không chọn dòng, thông báo lỗi
        }

        // Lấy các thông tin khác từ bảng
        String maPhieu = modelPhieuNhap.getValueAt(index, 1).toString();
        String maNCC = modelPhieuNhap.getValueAt(index, 2).toString();
        String nguoiTao = modelPhieuNhap.getValueAt(index, 3).toString();
        String thoiGianTaoString = modelPhieuNhap.getValueAt(index, 4).toString();  // Đây là String

        // Chuyển đổi thời gian tạo
        Date thoiGianTao = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = sdf.parse(thoiGianTaoString);
            thoiGianTao = new java.sql.Date(parsedDate.getTime());
        } catch (ParseException e) {
            AnnounceLib.announceErr("Lỗi định dạng thời gian tạo phiếu nhập!");
            return;
        }

        // Lấy và xử lý chuỗi tổng tiền
        String tongTienInput = String.valueOf(modelPhieuNhap.getValueAt(index, 5))
                .replaceAll("[^\\d.]", ""); // Loại bỏ mọi ký tự không phải chữ số và dấu "."

        try {
            // Chuyển đổi chuỗi thành double
            double TongTien = Double.parseDouble(tongTienInput);

            // Tạo đối tượng phiếu nhập (đảm bảo phieuNhap không null)
            PhieuNhap phieuNhap = new PhieuNhap(maPhieu, maNCC, nguoiTao, thoiGianTao, TongTien);

            // Truyền phieuNhap vào constructor của PhieuNhap_Features
            PhieuNhap_Features pnFeatures = new PhieuNhap_Features("Đang xem phiếu nhập mã:", index, phieuNhap, true);
            this.dispose();
            pnFeatures.setVisible(true);

        } catch (NumberFormatException e) {
            AnnounceLib.announceErr("Tổng tiền không hợp lệ. Vui lòng kiểm tra dữ liệu!");
        }
    }//GEN-LAST:event_btnPN_EditMouseClicked

    private void btnPN_ViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPN_ViewMouseClicked
// Lấy chỉ số của dòng được chọn
        int index = tblPN_PNLIST.getSelectedRow();

// Kiểm tra nếu không chọn dòng nào
        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu nhập!");
            return;
        }

        try {
            // Lấy thông tin từ bảng modelPhieuNhap (bảng phiếu nhập)
            String maPhieu = String.valueOf(modelPhieuNhap.getValueAt(index, 1));
            String maNCC = String.valueOf(modelPhieuNhap.getValueAt(index, 2));
            String nguoiTao = String.valueOf(modelPhieuNhap.getValueAt(index, 3));
            String thoiGianTaoString = String.valueOf(modelPhieuNhap.getValueAt(index, 4));

            // Chuyển đổi chuỗi thời gian từ bảng sang đối tượng java.sql.Date
            java.sql.Date thoiGianTao = null;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                java.util.Date parsedDate = sdf.parse(thoiGianTaoString);
                thoiGianTao = new java.sql.Date(parsedDate.getTime());
            } catch (ParseException ex) {
                AnnounceLib.announceErr("Lỗi định dạng thời gian: " + ex.getMessage());
                return;
            }

            // Chuyển đổi tổng tiền từ bảng
            String tongTienInput = String.valueOf(modelPhieuNhap.getValueAt(index, 5))
                    .replace("đ", "")
                    .replace(".", "")
                    .replace("₫", "")
                    .replaceAll("\\s", "") // Loại bỏ khoảng trắng thông thường
                    .replace(",", "") // Loại bỏ dấu phẩy
                    .replaceAll("\\P{Print}", "") // Loại bỏ ký tự không in được
                    .replaceAll("[^\\d]", "");    // Chỉ giữ lại ký tự số

            if (tongTienInput.isEmpty()) {
                AnnounceLib.announceErr("Tổng tiền không hợp lệ!");
                return;
            }

            double TongTien;
            try {
                TongTien = Double.parseDouble(tongTienInput);
            } catch (NumberFormatException ex) {
                AnnounceLib.announceErr("Tổng tiền không hợp lệ: " + tongTienInput);
                return;
            }

            // Tạo đối tượng phiếu nhập
            PhieuNhap phieuNhap = new PhieuNhap(maPhieu, maNCC, nguoiTao, thoiGianTao, TongTien);

            // Lấy dữ liệu chi tiết phiếu nhập
            List<ChiTietPhieuNhap> chiTietList = servicePhieuNhap.getChiTietPhieuNhapByMaPN(maPhieu);

            DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

            for (ChiTietPhieuNhap ctpn : chiTietList) {
                // Format giá trị donGia và tongTien thành chuỗi
                String formattedDonGia = decimalFormat.format(ctpn.getDonGia());
                String formattedTongTien = decimalFormat.format(ctpn.getTongTien());

                // Loại bỏ dấu phân cách trước khi tạo BigDecimal
                BigDecimal donGiaFormatted = new BigDecimal(formattedDonGia.replace(",", ""));
                BigDecimal tongTienFormatted = new BigDecimal(formattedTongTien.replace(",", ""));

                // Gán lại giá trị đã được format
                ctpn.setDonGia(donGiaFormatted);
                ctpn.setTongTien(tongTienFormatted);
            }

            // Mở giao diện PhieuNhapView_Features và truyền dữ liệu
            PhieuNhapView_Features pnFeatures = new PhieuNhapView_Features();
            pnFeatures.setData(phieuNhap, chiTietList);
            pnFeatures.setVisible(true);

        } catch (Exception ex) {
            AnnounceLib.announceErr("Đã xảy ra lỗi: " + ex.getMessage());
            ex.printStackTrace();
        }

    }//GEN-LAST:event_btnPN_ViewMouseClicked

    private void btnPN_DeleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPN_DeleteMouseClicked
        // Lấy chỉ số dòng được chọn từ bảng
        int index = tblPN_PNLIST.getSelectedRow();

        // Kiểm tra nếu không chọn dòng nào
        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu nhập!");
            return;  // Nếu không chọn dòng, thông báo lỗi
        }

        // Lấy mã phiếu từ dòng được chọn
        String maPhieu = String.valueOf(modelPhieuNhap.getValueAt(index, 1));

        // Tạo đối tượng của PhieuNhapService
        PhieuNhapService service = new PhieuNhapService();

        // Gọi phương thức deletePhieuNhap
        boolean success = service.deletePhieuNhap(maPhieu);

        // Kiểm tra kết quả
        if (success) {
            modelPhieuNhap.removeRow(index);
            AnnounceLib.announceInfo("Xóa phiếu nhập thành công!");
        } else {
        }
    }//GEN-LAST:event_btnPN_DeleteMouseClicked

    private void txtNH_MaPhieuNhapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNH_MaPhieuNhapActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNH_MaPhieuNhapActionPerformed

    private void txtTK_SearchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtTK_SearchMouseClicked
        if (ThongKe_CountTimeSearchFieldPressed == 0) {
            txtTK_Search.setText(null);
            ThongKe_CountTimeSearchFieldPressed++;
        }
    }//GEN-LAST:event_txtTK_SearchMouseClicked

    private void btnPX_ExportExcelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_ExportExcelMouseClicked
        servicePhieuXuat = new PhieuXuatService();
        String filePath = "PhieuXuat.xlsx";
        servicePhieuXuat.exportTableToExcel(modelPhieuXuat, filePath);
    }//GEN-LAST:event_btnPX_ExportExcelMouseClicked

    private void btnPX_ImportExcelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_ImportExcelMouseClicked
        PhieuXuat_Excel xuatExcel = new PhieuXuat_Excel(this);
        xuatExcel.setVisible(true);
    }//GEN-LAST:event_btnPX_ImportExcelMouseClicked

    private void txtTK_SearchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTK_SearchKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_DELETE) {
            ThongKe_CountTimeSearchFieldPressed++;
            txtTK_Search.setText(null);
        }
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            List<ThongKe_MayTinh> mtList = serviceThongKe.getMayTinh(txtTK_Search.getText());

            if (mtList == null || mtList.isEmpty()) {
                return;
            }

            modelTK_MayTinh.setRowCount(0);
            for (ThongKe_MayTinh x : mtList) {
                modelTK_MayTinh.addRow(new Object[]{
                    x.getStt(),
                    x.getMaMay(),
                    x.getTenMay(),
                    x.getSoLanNhap(),
                    x.getSoLanXuat()
                });
            }
        }
    }//GEN-LAST:event_txtTK_SearchKeyPressed

    private void btnTK_ReloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTK_ReloadActionPerformed
        initThongKeCountDatas();
        initThongKe_MayTinhData();
        txtTK_Search.setText("Nhập tên sản phẩm");
        ThongKe_CountTimeSearchFieldPressed = 0;
    }//GEN-LAST:event_btnTK_ReloadActionPerformed

    private void btnPN_ReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPN_ReloadMouseClicked
        // Đặt lại các giá trị tìm kiếm, nếu cần
        txtPN_SearchField.setText("");
        // Đặt lại các bộ lọc tìm kiếm, ví dụ:
        cboPN_SortBy.setSelectedIndex(0);

        // Lấy lại danh sách tất cả phiếu xuất
        List<PhieuNhap> pnList = servicePhieuNhap.getAllPhieuNhap();  // Giả sử servicePX là đối tượng service để lấy dữ liệu phiếu xuất

        // Xóa tất cả các dòng hiện tại trong bảng
        DefaultTableModel model = (DefaultTableModel) tblPX_PXLIST.getModel();
        model.setRowCount(0);  // Xóa tất cả các dòng trong bảng

        // Thêm lại các phiếu xuất vào bảng
        int stt = 1;
        for (PhieuNhap pn : pnList) {
            model.addRow(new Object[]{
                stt++, // Số thứ tự
                pn.getMaPN(), // Mã phiếu nhập
                pn.getNhaCC(), // Người tạo
                pn.getNguoiTao(), // Thời gian tạo
                pn.getNgayTao(), // Mã nhà cung cấp
                vndCurrency.format(pn.getTongTien()) // Tổng tiền (định dạng tiền tệ)
            });
        }
    }//GEN-LAST:event_btnPN_ReloadMouseClicked

    private void btnTK_Phieu_ReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTK_Phieu_ReloadMouseClicked
        List<ThongKe_Phieu> phieuList = serviceThongKe.getReloadAllPhieu();

        // Clear dữ liệu trong bảng
        modelTK_Phieu.setRowCount(0);

        // Kiểm tra xem có dữ liệu hay không
        if (phieuList.isEmpty()) {
            AnnounceLib.announceWar("Không có dữ liệu.");
        } else {
            // Định dạng tiền tệ
            java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0");

            // Thêm dữ liệu vào bảng
            for (ThongKe_Phieu phieu : phieuList) {
                modelTK_Phieu.addRow(new Object[]{
                    phieu.getMaPhieu(),
                    phieu.getNguoiTao(),
                    phieu.getThoiGianTao(),
                    df.format(phieu.getTongTien()) + " VND" // Định dạng tiền và thêm đơn vị "VND"
                });
            }
        }


    }//GEN-LAST:event_btnTK_Phieu_ReloadMouseClicked

    private void txtTK_Phieu_FromDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtTK_Phieu_FromDatePropertyChange
        if ("date".equals(evt.getPropertyName())) {
            // Lấy khoảng thời gian từ giao diện
            java.util.Date fromDate = txtTK_Phieu_FromDate.getDate();
            java.util.Date toDate = txtTK_Phieu_ToDate.getDate();
            // Lọc dữ liệu
            List<ThongKe_Phieu> filteredList = serviceThongKe.getPhieuByDateRange(
                    new java.sql.Date(fromDate.getTime()),
                    new java.sql.Date(toDate.getTime())
            );

            // Xóa dữ liệu cũ trong bảng
            modelTK_Phieu.setRowCount(0);

            if (filteredList.isEmpty()) {
            } else {
                // Định dạng tiền tệ
                java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");

                for (ThongKe_Phieu x : filteredList) {
                    modelTK_Phieu.addRow(new Object[]{
                        x.getMaPhieu(),
                        x.getNguoiTao(),
                        x.getThoiGianTao(),
                        df.format(x.getTongTien()) + " VND" // Định dạng tiền và thêm "VND"
                    });
                }
                // Cập nhật lại bảng
                modelTK_Phieu.fireTableDataChanged();
            }
        }

    }//GEN-LAST:event_txtTK_Phieu_FromDatePropertyChange

    private void txtTK_Phieu_ToDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtTK_Phieu_ToDatePropertyChange
        if ("date".equals(evt.getPropertyName())) {
            // Lấy giá trị ngày bắt đầu và ngày kết thúc từ giao diện
            java.util.Date fromDate = txtTK_Phieu_FromDate.getDate();
            java.util.Date toDate = txtTK_Phieu_ToDate.getDate();

            // Kiểm tra giá trị null
            if (fromDate == null || toDate == null) {
                AnnounceLib.announceWar("Vui lòng chọn cả ngày bắt đầu và ngày kết thúc.");
                return;
            }

            // Kiểm tra nếu ngày bắt đầu lớn hơn ngày kết thúc
            if (fromDate.after(toDate)) {
                AnnounceLib.announceWar("Ngày bắt đầu không thể lớn hơn ngày kết thúc!");
                return;
            }

            // Lọc dữ liệu
            List<ThongKe_Phieu> filteredList = serviceThongKe.getPhieuByDateRange(
                    new java.sql.Date(fromDate.getTime()),
                    new java.sql.Date(toDate.getTime())
            );

            // Xóa dữ liệu cũ trong bảng
            modelTK_Phieu.setRowCount(0);

            if (filteredList.isEmpty()) {
                AnnounceLib.announceWar("Không có dữ liệu trong khoảng thời gian đã chọn.");
            } else {
                // Định dạng tiền tệ
                java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");

                for (ThongKe_Phieu x : filteredList) {
                    modelTK_Phieu.addRow(new Object[]{
                        x.getMaPhieu(),
                        x.getNguoiTao(),
                        x.getThoiGianTao(),
                        df.format(x.getTongTien()) + " VND" // Định dạng tiền và thêm đơn vị
                    });
                }

                // Cập nhật lại bảng
                modelTK_Phieu.fireTableDataChanged();
            }
        }

    }//GEN-LAST:event_txtTK_Phieu_ToDatePropertyChange

    private void txtTK_Phieu_FromPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTK_Phieu_FromPriceActionPerformed
        try {
            // Lấy giá trị từ các trường nhập liệu
            String priceFromText = txtTK_Phieu_FromPrice.getText().trim();
            String priceToText = txtTK_Phieu_ToPrice.getText().trim();

            // Kiểm tra giá trị nhập
            if (priceFromText.isEmpty() || priceToText.isEmpty()) {
                AnnounceLib.announceWar("Vui lòng nhập đầy đủ khoảng giá!");
                return;
            }

            double priceFrom = Double.parseDouble(priceFromText);
            double priceTo = Double.parseDouble(priceToText);

            // Kiểm tra tính hợp lệ của khoảng giá
            if (priceFrom > priceTo) {
                AnnounceLib.announceWar("Giá bắt đầu không thể lớn hơn giá kết thúc!");
                return;
            }

            // Gọi phương thức lọc từ Service
            List<ThongKe_Phieu> filteredList = serviceThongKe.getPhieuByPriceRange(priceFrom, priceTo);

            // Xóa dữ liệu cũ trong bảng
            modelTK_Phieu.setRowCount(0);

            if (filteredList.isEmpty()) {
                AnnounceLib.announceWar("Không có phiếu nào trong khoảng giá đã chọn.");
            } else {
                // Sử dụng DecimalFormat để định dạng tiền tệ
                java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");

                // Thêm dữ liệu vào bảng
                for (ThongKe_Phieu x : filteredList) {
                    modelTK_Phieu.addRow(new Object[]{
                        x.getMaPhieu(),
                        x.getNguoiTao(),
                        x.getThoiGianTao(),
                        df.format(x.getTongTien()) + " VND" // Định dạng tiền và thêm đơn vị
                    });
                }
                // Buộc cập nhật lại bảng
                modelTK_Phieu.fireTableDataChanged();
            }
        } catch (NumberFormatException e) {
            AnnounceLib.announceWar("Vui lòng nhập số hợp lệ cho khoảng giá!");
        }
    }//GEN-LAST:event_txtTK_Phieu_FromPriceActionPerformed

    private void txtTK_Phieu_ToPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTK_Phieu_ToPriceActionPerformed
        try {
            // Lấy giá trị từ các trường nhập liệu
            String priceFromText = txtTK_Phieu_FromPrice.getText().trim();
            String priceToText = txtTK_Phieu_ToPrice.getText().trim();

            // Kiểm tra giá trị nhập
            if (priceFromText.isEmpty() || priceToText.isEmpty()) {
                AnnounceLib.announceWar("Vui lòng nhập đầy đủ khoảng giá!");
                return;
            }

            double priceFrom = Double.parseDouble(priceFromText);
            double priceTo = Double.parseDouble(priceToText);

            // Kiểm tra tính hợp lệ của khoảng giá
            if (priceFrom > priceTo) {
                AnnounceLib.announceWar("Giá bắt đầu không thể lớn hơn giá kết thúc!");
                return;
            }

            // Gọi phương thức lọc từ Service
            List<ThongKe_Phieu> filteredList = serviceThongKe.getPhieuByPriceRange(priceFrom, priceTo);

            // Xóa dữ liệu cũ trong bảng
            modelTK_Phieu.setRowCount(0);

            if (filteredList.isEmpty()) {
                AnnounceLib.announceWar("Không có phiếu nào trong khoảng giá đã chọn.");
            } else {
                // Sử dụng DecimalFormat để định dạng tiền tệ
                java.text.DecimalFormat df = new java.text.DecimalFormat("#,##0.00");

                // Thêm dữ liệu vào bảng
                for (ThongKe_Phieu x : filteredList) {
                    modelTK_Phieu.addRow(new Object[]{
                        x.getMaPhieu(),
                        x.getNguoiTao(),
                        x.getThoiGianTao(),
                        df.format(x.getTongTien()) + " VND" // Định dạng tiền và thêm đơn vị "VND"
                    });
                }

                // Buộc cập nhật lại bảng
                modelTK_Phieu.fireTableDataChanged();
            }
        } catch (NumberFormatException e) {
            AnnounceLib.announceWar("Vui lòng nhập số hợp lệ cho khoảng giá!");
        }

    }//GEN-LAST:event_txtTK_Phieu_ToPriceActionPerformed

    private void btnTK_Phieu_ViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTK_Phieu_ViewMouseClicked
        // Lấy dòng được chọn trong bảng chính
        int selectedRow = tblTK_Phieu.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu để xem chi tiết!");
            return;
        }

        // Lấy Mã phiếu
        String maPhieu = tblTK_Phieu.getValueAt(selectedRow, 0).toString(); // Mã phiếu
        String nguoiTao = tblTK_Phieu.getValueAt(selectedRow, 1).toString(); // Người tạo
        String thoiGianTao = tblTK_Phieu.getValueAt(selectedRow, 2).toString(); // Thời gian tạo
        String tongTien = tblTK_Phieu.getValueAt(selectedRow, 3).toString(); // Tổng tiền

        // Xác định loại phiếu dựa trên tiền tố (PN hoặc PX)
        boolean isPhieuNhap = maPhieu.startsWith("PN");
        boolean isPhieuXuat = maPhieu.startsWith("PX");

        if (!isPhieuNhap && !isPhieuXuat) {
            JOptionPane.showMessageDialog(this, "Mã phiếu không hợp lệ!");
            return;
        }

        // Tạo một đối tượng ThongKePhieu_Features mới
        ThongKePhieu_Features thongKePhieu = new ThongKePhieu_Features();

        // Cập nhật các trường với thông tin phiếu
        thongKePhieu.updateThongKePhieuData(maPhieu, nguoiTao, thoiGianTao, tongTien);

        // Lấy thông tin chi tiết phiếu từ service
        try {
            List<?> chiTietList;

            if (isPhieuNhap) {
                chiTietList = servicePhieuNhap.getChiTietPhieuNhapByMaPN(maPhieu); // Phiếu nhập
            } else {
                chiTietList = servicePhieuXuat.getChiTietPhieuXuatByMaPX(maPhieu); // Phiếu xuất
            }

            // Truyền dữ liệu cho form chi tiết phiếu
            thongKePhieu.setData(maPhieu, chiTietList, isPhieuNhap);  // Gọi setData() để điền chi tiết phiếu

            // Hiển thị cửa sổ ThongKePhieu_Features
            thongKePhieu.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải chi tiết phiếu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnTK_Phieu_ViewMouseClicked

    private void btnPX_ViewMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_ViewMouseClicked
        int index = tblPX_PXLIST.getSelectedRow();

        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu xuất!");
            return;
        }

        try {
            // Lấy thông tin từ bảng
            String maPhieu = String.valueOf(modelPhieuXuat.getValueAt(index, 1));
            if (maPhieu == null || maPhieu.trim().isEmpty()) {
                AnnounceLib.announceErr("Mã phiếu xuất không hợp lệ!");
                return;
            }

            String nguoiTao = String.valueOf(modelPhieuXuat.getValueAt(index, 2));
            String thoiGianTaoString = String.valueOf(modelPhieuXuat.getValueAt(index, 3));
            if (thoiGianTaoString == null || thoiGianTaoString.trim().isEmpty()) {
                AnnounceLib.announceErr("Thời gian tạo không hợp lệ!");
                return;
            }

            // Chuyển đổi chuỗi thời gian sang `java.sql.Date`
            java.sql.Date thoiGianTao;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                java.util.Date parsedDate = sdf.parse(thoiGianTaoString);
                thoiGianTao = new java.sql.Date(parsedDate.getTime());
            } catch (ParseException ex) {
                AnnounceLib.announceErr("Lỗi định dạng thời gian: " + ex.getMessage());
                return;
            }

            // Chuyển đổi tổng tiền
            String tongTienInput = String.valueOf(modelPhieuXuat.getValueAt(index, 4))
                    .replaceAll("[^\\d.]", "");
            if (tongTienInput.isEmpty()) {
                AnnounceLib.announceErr("Dữ liệu tổng tiền không hợp lệ!");
                return;
            }

            double tongTien;
            try {
                tongTien = Double.parseDouble(tongTienInput);
            } catch (NumberFormatException ex) {
                AnnounceLib.announceErr("Không thể chuyển đổi tổng tiền: " + ex.getMessage());
                return;
            }

            // Tạo đối tượng phiếu xuất
            PhieuXuat phieuXuat = new PhieuXuat(maPhieu, nguoiTao, thoiGianTao, tongTien);

            // Lấy dữ liệu chi tiết phiếu xuất
            List<ChiTietPhieuXuat> chiTietList = servicePhieuXuat.getChiTietPhieuXuatByMaPX(maPhieu);

            // Kiểm tra nếu trống
            if (chiTietList == null || chiTietList.isEmpty()) {
                AnnounceLib.announceErr("Không tìm thấy chi tiết phiếu xuất cho mã phiếu: " + maPhieu);
                return;
            }

            // Mở giao diện và truyền dữ liệu
            PhieuXuatView_Features pxFeatures = new PhieuXuatView_Features();
            pxFeatures.setData(phieuXuat, chiTietList);
            pxFeatures.setVisible(true);

        } catch (Exception ex) {
            AnnounceLib.announceErr("Đã xảy ra lỗi: " + ex.getMessage());
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnPX_ViewMouseClicked

    private void btnPX_EditMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_EditMouseClicked
// Lấy chỉ số của dòng được chọn
        int index = tblPX_PXLIST.getSelectedRow();
        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu xuất!");
            return;  // Nếu không chọn dòng, thông báo lỗi
        }

// Lấy các thông tin khác từ bảng phiếu xuất
        String maPhieu = modelPhieuXuat.getValueAt(index, 1).toString(); // Mã phiếu xuất
        String nguoiTao = modelPhieuXuat.getValueAt(index, 2).toString(); // Người tạo
        String thoiGianTaoString = modelPhieuXuat.getValueAt(index, 3).toString(); // Thời gian tạo dưới dạng String

// Chuyển đổi thời gian tạo
        Date thoiGianTao = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date parsedDate = sdf.parse(thoiGianTaoString);
            thoiGianTao = new java.sql.Date(parsedDate.getTime());
        } catch (ParseException e) {
            AnnounceLib.announceErr("Lỗi định dạng thời gian: " + e.getMessage());
            return;
        }

        String tongTienInput = modelPhieuXuat.getValueAt(index, 4).toString()
                .replace("đ", "") // Loại bỏ ký tự "đ"
                .replace("₫", "") // Loại bỏ ký tự "₫"
                .replace("VNĐ", "") // Loại bỏ chữ "VNĐ"
                .replace(",", "") // Loại bỏ dấu phẩy
                .replaceAll("\\s", ""); // Loại bỏ tất cả khoảng trắng

        try {
            // Chuyển đổi chuỗi thành double
            double TongTien = Double.parseDouble(tongTienInput);

            // Tạo đối tượng phiếu xuất (đảm bảo không có giá trị null)
            PhieuXuat phieuXuat = new PhieuXuat(maPhieu, nguoiTao, thoiGianTao, TongTien);

            // Mở giao diện chức năng phiếu xuất
            PhieuXuat_Features pxFeatures = new PhieuXuat_Features("Đang xem phiếu xuất mã:", index, phieuXuat, true);
            this.dispose();
            pxFeatures.setVisible(true);

        } catch (NumberFormatException e) {
            AnnounceLib.announceErr("Tổng tiền không hợp lệ: " + tongTienInput);
            e.printStackTrace();
        }


    }//GEN-LAST:event_btnPX_EditMouseClicked

    private void txtPX_SearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPX_SearchFieldActionPerformed
// Giả sử txtPX_SearchField là trường tìm kiếm
        String searchTerm = txtPX_SearchField.getText().trim();

        if (!searchTerm.isEmpty()) {
            // Tạo đối tượng service và gọi phương thức tìm kiếm
            PhieuXuatService phieuXuatService = new PhieuXuatService();
            List<PhieuXuat> results = phieuXuatService.searchPhieuXuat(searchTerm);

            DefaultTableModel model = (DefaultTableModel) tblPX_PXLIST.getModel();
            model.setRowCount(0);  // Xóa tất cả các dòng trong bảng trước khi thêm kết quả mới

            int stt = 1;  // Khởi tạo giá trị STT từ 1

            // Thêm các kết quả tìm kiếm vào bảng
            for (PhieuXuat phieuXuat : results) {
                model.addRow(new Object[]{
                    stt++, // Tăng STT sau mỗi lần thêm một dòng vào bảng
                    phieuXuat.getMaPhieu(),
                    phieuXuat.getNguoiTao(),
                    phieuXuat.getThoiGianTao(),
                    vndCurrency.format(phieuXuat.getTongTien())
                });
            }
        } else {
            // Nếu không có từ khóa tìm kiếm, có thể hiển thị toàn bộ dữ liệu hoặc thông báo
            AnnounceLib.announceErr("Vui lòng nhập từ khóa tìm kiếm.");
        }
    }//GEN-LAST:event_txtPX_SearchFieldActionPerformed

    private void btnPX_ReloadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_ReloadMouseClicked
        // Đặt lại các giá trị tìm kiếm, nếu cần
        txtPX_SearchField.setText("");
        // Đặt lại các bộ lọc tìm kiếm, ví dụ:
        cboPX_SortBy.setSelectedIndex(0);

        txtPX_FromDate.setDate(null);
        txtPX_ToDate.setDate(null);
        txtPX_FromPrice.setText(null);
        txtPX_ToPrice.setText(null);

        // Lấy lại danh sách tất cả phiếu xuất
        List<PhieuXuat> pxList = servicePhieuXuat.getAllPhieuXuat();  // Giả sử servicePX là đối tượng service để lấy dữ liệu phiếu xuất

        // Xóa tất cả các dòng hiện tại trong bảng
        DefaultTableModel model = (DefaultTableModel) tblPX_PXLIST.getModel();
        model.setRowCount(0);  // Xóa tất cả các dòng trong bảng

        // Thêm lại các phiếu xuất vào bảng
        int stt = 1;
        for (PhieuXuat px : pxList) {
            model.addRow(new Object[]{
                stt++, // Tăng STT từ 1
                px.getMaPhieu(),
                px.getNguoiTao(),
                px.getThoiGianTao(),
                vndCurrency.format(px.getTongTien()) + " VND"
            });
        }
    }//GEN-LAST:event_btnPX_ReloadMouseClicked
    private void updateSortPXData(List<PhieuXuat> sortedList) {
        DefaultTableModel model = (DefaultTableModel) tblPX_PXLIST.getModel();

        // Xóa tất cả các dòng cũ trong bảng
        model.setRowCount(0);

        // Thêm các dòng đã sắp xếp vào bảng
        int stt = 1;
        for (PhieuXuat phieuXuat : sortedList) {
            model.addRow(new Object[]{
                stt++,
                phieuXuat.getMaPhieu(),
                phieuXuat.getNguoiTao(),
                phieuXuat.getThoiGianTao(),
                vndCurrency.format(phieuXuat.getTongTien())
            });
        }
    }

    private void cboPX_SortByActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPX_SortByActionPerformed
        String selectedOption = (String) cboPX_SortBy.getSelectedItem();
        servicePhieuXuat = new PhieuXuatService();
        List<PhieuXuat> sortedList = servicePhieuXuat.getSortedPhieuXuatList(selectedOption);
        updateSortPXData(sortedList);
    }//GEN-LAST:event_cboPX_SortByActionPerformed
    private void updateSortPNData(List<PhieuNhap> sortedList) {
        DefaultTableModel model = (DefaultTableModel) tblPN_PNLIST.getModel();

        // Xóa tất cả các dòng cũ trong bảng
        model.setRowCount(0);

        // Thêm các dòng đã sắp xếp vào bảng
        int stt = 1;
        for (PhieuNhap phieuNhap : sortedList) {
            model.addRow(new Object[]{
                stt++, // Số thứ tự
                phieuNhap.getMaPN(), // Mã phiếu nhập
                phieuNhap.getNhaCC(), // Người tạo
                phieuNhap.getNguoiTao(), // Thời gian tạo
                phieuNhap.getNgayTao(), // Mã nhà cung cấp
                vndCurrency.format(phieuNhap.getTongTien()) // Tổng tiền (định dạng tiền tệ)
            });
        }
    }

    private void cboPN_SortByActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboPN_SortByActionPerformed
        String selectedOption = (String) cboPN_SortBy.getSelectedItem();
        servicePhieuNhap = new PhieuNhapService();
        List<PhieuNhap> sortedList = servicePhieuNhap.getSortedPhieuNhapList(selectedOption);
        updateSortPNData(sortedList);
    }//GEN-LAST:event_cboPN_SortByActionPerformed

    private void txtPN_SearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPN_SearchFieldActionPerformed
        // Giả sử txtPN_SearchField là trường tìm kiếm cho Phiếu Nhập
        String searchTerm = txtPN_SearchField.getText().trim();

        if (!searchTerm.isEmpty()) {
            // Tạo đối tượng service và gọi phương thức tìm kiếm
            PhieuNhapService phieuNhapService = new PhieuNhapService();
            List<PhieuNhap> results = phieuNhapService.searchPhieuNhap(searchTerm);

            DefaultTableModel model = (DefaultTableModel) tblPN_PNLIST.getModel();
            model.setRowCount(0);  // Xóa tất cả các dòng trong bảng trước khi thêm kết quả mới

            int stt = 1;  // Khởi tạo giá trị STT từ 1

            // Thêm các kết quả tìm kiếm vào bảng
            for (PhieuNhap phieuNhap : results) {
                model.addRow(new Object[]{
                    stt++, // Tăng STT sau mỗi lần thêm một dòng vào bảng
                    phieuNhap.getMaPN(), // Mã phiếu nhập
                    phieuNhap.getNhaCC(), // Mã nhà cung cấp
                    phieuNhap.getNguoiTao(), // Người tạo
                    phieuNhap.getNgayTao(), // Ngày tạo
                    vndCurrency.format(phieuNhap.getTongTien()) // Tổng tiền (định dạng tiền tệ)
                });
            }
        } else {
            // Nếu không có từ khóa tìm kiếm, có thể hiển thị toàn bộ dữ liệu hoặc thông báo
            AnnounceLib.announceErr("Vui lòng nhập từ khóa tìm kiếm.");
        }
    }//GEN-LAST:event_txtPN_SearchFieldActionPerformed

    private void btnPX_DeleteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPX_DeleteMouseClicked
        // Lấy chỉ số dòng được chọn từ bảng
        int index = tblPX_PXLIST.getSelectedRow();

        // Kiểm tra nếu không chọn dòng nào
        if (index == -1) {
            AnnounceLib.announceErr("Bạn chưa chọn phiếu xuất!");
            return;  // Nếu không chọn dòng, thông báo lỗi
        }

        // Lấy mã phiếu từ dòng được chọn
        String maPhieu = String.valueOf(modelPhieuXuat.getValueAt(index, 1));

        // Tạo đối tượng của PhieuNhapService
        PhieuXuatService service = new PhieuXuatService();

        // Gọi phương thức deletePhieuNhap
        boolean success = service.deletePhieuXuat(maPhieu);

        // Kiểm tra kết quả
        if (success) {
            modelPhieuXuat.removeRow(index);
            AnnounceLib.announceInfo("Xóa phiếu xuất thành công!");
        } else {
        }
    }//GEN-LAST:event_btnPX_DeleteMouseClicked

    private void btnTK_Phieu_ReloadMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTK_Phieu_ReloadMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTK_Phieu_ReloadMouseEntered

    private void txtXH_SearchFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtXH_SearchFieldKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            List<MayTinh> mtList = serviceNhapHang.getMayTinhDAO(txtXH_SearchField.getText());
            modelXuatHang_ListMaytinh.setRowCount(0);
            txtXH_SearchField.setText(null);
            for (MayTinh x : mtList) {
                modelXuatHang_ListMaytinh.addRow(new Object[]{
                    x.getMaMay(),
                    x.getTenMay(),
                    x.getSoLuong(),
                    x.getGiaTien()
                });
            }
        }

    }//GEN-LAST:event_txtXH_SearchFieldKeyPressed

    private void getSortedPhieuXuatByDate(java.util.Date from, java.util.Date to) {
        if (from == null || to == null) {
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String fromDate = sdf.format(from);
        String toDate = sdf.format(to);

        try {
            java.util.Date parsedFromDate = sdf.parse(fromDate);
            java.util.Date parsedToDate = sdf.parse(toDate);

            // Chuyển từ java.util.Date sang java.sql.Date
            java.sql.Date sqlFromDate = new java.sql.Date(parsedFromDate.getTime());
            java.sql.Date sqlToDate = new java.sql.Date(parsedToDate.getTime());

            ArrayList<PhieuXuat> pxList = servicePhieuXuat.getSortedPhieuXuatByDateDAO(sqlFromDate, sqlToDate);

            if (pxList == null || pxList.isEmpty()) {
                AnnounceLib.announceInfo("Không tìm được phiếu nào với khoảng thời gian này");
                return;
            }

            modelPhieuXuat.setRowCount(0);
            int stt = 0;

            for (PhieuXuat x : pxList) {
                modelPhieuXuat.addRow(new Object[]{
                    ++stt,
                    x.getMaPhieu(),
                    x.getNguoiTao(),
                    x.getThoiGianTao(),
                    vndCurrency.format(x.getTongTien()) + " VND"
                });
            }

            AnnounceLib.announceInfo("Tìm được " + stt + " phiếu xuất");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getSortedPhieuXuatByPrice(String from, String to) {

        if (from.isBlank() || to.isBlank()) {
            return;
        }

        double fromPrice = 0, toPrice = 0;

        try {
            fromPrice = Double.parseDouble(from);
            toPrice = Double.parseDouble(to);
        } catch (NumberFormatException ex1) {
            AnnounceLib.announceErr("Vui lòng nhập giá trị là số !");
            return;
        } catch (Exception ex) {
            AnnounceLib.announceWar("Lỗi không xác định !");
            System.out.println("Err : " + ex);
            return;
        }

        ArrayList<PhieuXuat> pxList = servicePhieuXuat.getSortedPhieuXuatByPriceDAO(fromPrice, toPrice);

        if (pxList == null || pxList.isEmpty()) {
            AnnounceLib.announceInfo("Không tìm được phiếu nào với khoảng giá này");
            return;
        }

        modelPhieuXuat.setRowCount(0);
        int stt = 0;

        for (PhieuXuat x : pxList) {
            modelPhieuXuat.addRow(new Object[]{
                ++stt,
                x.getMaPhieu(),
                x.getNguoiTao(),
                x.getThoiGianTao(),
                vndCurrency.format(x.getTongTien()) + " VND"
            });
        }

        AnnounceLib.announceInfo("Tìm được " + stt + " phiếu xuất");
    }

    private void getSortedPhieuNhapByPrice(String from, String to) {
        if (from.isBlank() || to.isBlank()) {
            return;
        }

        ArrayList<PhieuNhap> pnList = servicePhieuNhap.getSortedPN_ByPriceDAO(Double.parseDouble(from), Double.parseDouble(to));

        if (pnList == null || pnList.isEmpty()) {
            return;
        }

        modelPhieuNhap.setRowCount(0);
        int stt = 0;

        for (PhieuNhap x : pnList) {
            modelPhieuNhap.addRow(new Object[]{
                ++stt,
                x.getMaPN(),
                x.getNhaCC(),
                x.getNguoiTao(),
                x.getNgayTao(),
                vndCurrency.format(x.getTongTien()) + " VND"
            });
        }

    }

    private void txtPX_FromDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtPX_FromDatePropertyChange
        java.util.Date fromDate = txtPX_FromDate.getDate();
        java.util.Date toDate = txtPX_ToDate.getDate();
        getSortedPhieuXuatByDate(fromDate, toDate);
    }//GEN-LAST:event_txtPX_FromDatePropertyChange

    private void txtPX_ToDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtPX_ToDatePropertyChange
        java.util.Date fromDate = txtPX_FromDate.getDate();
        java.util.Date toDate = txtPX_ToDate.getDate();
        getSortedPhieuXuatByDate(fromDate, toDate);
    }//GEN-LAST:event_txtPX_ToDatePropertyChange

    private void txtPX_FromPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPX_FromPriceKeyPressed
        if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
            return;
        }

        String fromPrice = txtPX_FromPrice.getText();
        String toPrice = txtPX_ToPrice.getText();
        getSortedPhieuXuatByPrice(fromPrice, toPrice);
    }//GEN-LAST:event_txtPX_FromPriceKeyPressed

    private void txtPX_ToPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPX_ToPriceKeyPressed

        if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
            return;
        }

        String fromPrice = txtPX_FromPrice.getText();
        String toPrice = txtPX_ToPrice.getText();
        getSortedPhieuXuatByPrice(fromPrice, toPrice);
    }//GEN-LAST:event_txtPX_ToPriceKeyPressed

    private void txtPN_FromDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtPN_FromDatePropertyChange
        if (txtPN_FromDate.getDate() != null) {
            loadSortedPhieuNhapByDate();
        }
    }//GEN-LAST:event_txtPN_FromDatePropertyChange

    private void txtPN_ToDatePropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_txtPN_ToDatePropertyChange
        if (txtPN_ToDate.getDate() != null) {
            loadSortedPhieuNhapByDate();
        }
    }//GEN-LAST:event_txtPN_ToDatePropertyChange
    private void loadSortedPhieuNhapByDate() {
        // Kiểm tra xem người dùng đã chọn ngày hay chưa
        if (txtPN_FromDate.getDate() == null || txtPN_ToDate.getDate() == null) {
            return; // Không làm gì nếu ngày chưa được chọn
        }

        java.sql.Date fromDate = new java.sql.Date(txtPN_FromDate.getDate().getTime());
        java.sql.Date toDate = new java.sql.Date(txtPN_ToDate.getDate().getTime());

        List<PhieuNhap> filteredList = servicePhieuNhap.getSortedPhieuNhapByDateDAO(fromDate, toDate);

        if (filteredList == null || filteredList.isEmpty()) {
            AnnounceLib.announceErr("Không tìm thấy phiếu nhập trong khoảng thời gian này.");
            return;
        }

        // Cập nhật lại bảng
        modelPhieuNhap.setRowCount(0);
        int index = 1;
        for (PhieuNhap pn : filteredList) {
            modelPhieuNhap.addRow(new Object[]{
                index++, // STT
                pn.getMaPN(),
                pn.getNhaCC(),
                pn.getNguoiTao(),
                pn.getNgayTao(),
                vndCurrency.format(pn.getTongTien()) + " VND"
            });
        }
    }

    private void txtPN_FromPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPN_FromPriceKeyPressed
        if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
            return;
        }

        String fromPrice = txtPN_FromPrice.getText();
        String toPrice = txtPN_ToPrice.getText();
        getSortedPhieuNhapByPrice(fromPrice, toPrice);
    }//GEN-LAST:event_txtPN_FromPriceKeyPressed

    private void txtPN_ToPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPN_ToPriceKeyPressed

        if (evt.getKeyCode() != KeyEvent.VK_ENTER) {
            return;
        }

        String fromPrice = txtPN_FromPrice.getText();
        String toPrice = txtPN_ToPrice.getText();
        getSortedPhieuNhapByPrice(fromPrice, toPrice);
    }//GEN-LAST:event_txtPN_ToPriceKeyPressed

    private void btnXH_CreatePhieuXuatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnXH_CreatePhieuXuatKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnXH_CreatePhieuXuatKeyPressed

    private void txtXH_SoLuongKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtXH_SoLuongKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtXH_SoLuongKeyPressed

    private void btnUserEditingForStaffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserEditingForStaffActionPerformed
        hide_all_and_show(pnTaiKhoanForStaff);
        btnUserEditingForStaff.setBackground(Color.decode("#c49800"));
    }//GEN-LAST:event_btnUserEditingForStaffActionPerformed

    private void iconViewCurrentPass1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewCurrentPass1MouseClicked
        if (Setting_isViewCurrPass == false) {
            txtCurrPass1.setEchoChar((char) 0);
            iconViewCurrentPass1.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewCurrPass = true;
        } else {
            txtCurrPass1.setEchoChar('*');
            iconViewCurrentPass1.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewCurrPass = false;
        }
    }//GEN-LAST:event_iconViewCurrentPass1MouseClicked

    private void iconViewNewPass2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewNewPass2MouseClicked
        if (Setting_isViewNewPass == false) {
            txtNewPass2.setEchoChar((char) 0);
            iconViewNewPass2.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewNewPass = true;
        } else {
            txtNewPass2.setEchoChar('*');
            iconViewNewPass2.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewNewPass = false;
        }
    }//GEN-LAST:event_iconViewNewPass2MouseClicked

    private void iconViewNewPass3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_iconViewNewPass3MouseClicked
        if (Setting_isViewNewPass1 == false) {
            txtNewPass3.setEchoChar((char) 0);
            iconViewNewPass3.setIcon(new ImageIcon("src/main/resources/Setting/hidePassword.png"));
            Setting_isViewNewPass1 = true;
        } else {
            txtNewPass3.setEchoChar('*');
            iconViewNewPass3.setIcon(new ImageIcon("src/main/resources/Setting/showPassword.png"));
            Setting_isViewNewPass1 = false;
        }
    }//GEN-LAST:event_iconViewNewPass3MouseClicked

    private void btnChangePass1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePass1ActionPerformed
        String currPass = String.valueOf(txtCurrPass1.getPassword());
        String newPass = String.valueOf(txtNewPass2.getPassword());
        String newPass1 = String.valueOf(txtNewPass3.getPassword());

        boolean b = serviceSetting.changeCurrentUserPassword(setting_lblUsername.getText().split("@")[1], currPass, newPass, newPass1);
        if (b == true) {
            LoginForm form = new LoginForm();
            this.dispose();
            form.setVisible(true);
        }
    }//GEN-LAST:event_btnChangePass1ActionPerformed

    public static void main(String args[]) {
        FlatLightLaf.setup(); // Khởi tạo Look and Feel
        new IndexForm().setVisible(true); // Mở form
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel DecoratedBar;
    private javax.swing.JLabel UserIcon;
    private javax.swing.JButton btnChangePass;
    private javax.swing.JButton btnChangePass1;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JLabel btnDelete;
    private javax.swing.JLabel btnEdit;
    private javax.swing.ButtonGroup btnGroup_pnTaiKhoan_mdCreateAccount_isAdmin;
    private javax.swing.JButton btnKhoHang;
    private javax.swing.JLabel btnNCC_Add;
    private javax.swing.JLabel btnNCC_Delete;
    private javax.swing.JLabel btnNCC_Edit;
    private javax.swing.JLabel btnNCC_NhapExcel;
    private javax.swing.JLabel btnNCC_XuatExcel;
    private javax.swing.JButton btnNH_AddToNhapHang;
    private javax.swing.JButton btnNH_AddToXuatHang;
    private javax.swing.JButton btnNH_CreatePhieuNhap;
    private javax.swing.JButton btnNH_DeleteItem;
    private javax.swing.JButton btnNH_EditQuantity;
    private javax.swing.JLabel btnNH_Reload;
    private javax.swing.JButton btnNhaCungCap;
    private javax.swing.JLabel btnNhapExcel;
    private javax.swing.JButton btnNhapHang;
    private javax.swing.JLabel btnPN_Delete;
    private javax.swing.JLabel btnPN_Edit;
    private javax.swing.JLabel btnPN_ExportExcel;
    private javax.swing.JLabel btnPN_ImportExcel;
    private javax.swing.JLabel btnPN_Reload;
    private javax.swing.JLabel btnPN_View;
    private javax.swing.JLabel btnPX_Delete;
    private javax.swing.JLabel btnPX_Edit;
    private javax.swing.JLabel btnPX_ExportExcel;
    private javax.swing.JLabel btnPX_ImportExcel;
    private javax.swing.JLabel btnPX_Reload;
    private javax.swing.JLabel btnPX_View;
    private javax.swing.JButton btnPhieuNhap;
    private javax.swing.JButton btnPhieuXuat;
    private javax.swing.JLabel btnReload;
    private javax.swing.JLabel btnTK_Phieu_Reload;
    private javax.swing.JLabel btnTK_Phieu_View;
    private javax.swing.JButton btnTK_Reload;
    private javax.swing.JLabel btnThem;
    private javax.swing.JButton btnUserEditing;
    private javax.swing.JButton btnUserEditingForStaff;
    private javax.swing.JLabel btnViewInfo;
    private javax.swing.JButton btnXH_CreatePhieuXuat;
    private javax.swing.JButton btnXH_DeleteItem;
    private javax.swing.JButton btnXH_EditQuantity;
    private javax.swing.JLabel btnXH_Reload;
    private javax.swing.JLabel btnXuatExcel;
    private javax.swing.JButton btnXuatHang;
    private javax.swing.JButton btn_pnTaiKhoa_mdCreateAccount_CreateAccount;
    private javax.swing.JComboBox<String> cboNCC_SearchBy;
    private javax.swing.JComboBox<String> cboNH_NhaCungCapList;
    private javax.swing.JComboBox<String> cboPN_SortBy;
    private javax.swing.JComboBox<String> cboPX_SortBy;
    private javax.swing.JComboBox<String> cboSort;
    private javax.swing.JLabel closeMenu;
    private javax.swing.JLabel exit;
    private javax.swing.JLabel iconNCC_Reload;
    private javax.swing.JLabel iconViewCurrentPass;
    private javax.swing.JLabel iconViewCurrentPass1;
    private javax.swing.JLabel iconViewNewPass;
    private javax.swing.JLabel iconViewNewPass1;
    private javax.swing.JLabel iconViewNewPass2;
    private javax.swing.JLabel iconViewNewPass3;
    private javax.swing.JLabel icon_pnTaiKhoan_mdCreateAccount_ViewPassword;
    private javax.swing.JLabel imgBackground;
    private javax.swing.JLabel imgBackgroundMenu;
    private javax.swing.JLabel imgNCCcounts;
    private javax.swing.JLabel imgProductCount;
    private javax.swing.JLabel imgUserCount;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JSplitPane jSplitPane2;
    private javax.swing.JSplitPane jSplitPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JPanel jblMenu;
    private javax.swing.JPanel jblMenuClosed;
    private javax.swing.JLabel lblChangePassword;
    private javax.swing.JLabel lblChangePassword1;
    private javax.swing.JLabel lblCreateAccount;
    private javax.swing.JLabel lblCurrentPassword;
    private javax.swing.JLabel lblCurrentPassword1;
    private javax.swing.JLabel lblCurrentPassword2;
    private javax.swing.JLabel lblCurrentPassword3;
    private javax.swing.JLabel lblCurrentPassword4;
    private javax.swing.JLabel lblCurrentPassword5;
    private javax.swing.JLabel lblNH_DVTT;
    private javax.swing.JLabel lblNH_MaPhieuNhap;
    private javax.swing.JLabel lblNH_NguoiTaoPhieu;
    private javax.swing.JLabel lblNH_NhaCungCap;
    private javax.swing.JLabel lblNH_SoLuong;
    private javax.swing.JLabel lblNH_TongTien;
    private javax.swing.JLabel lblRoleText;
    private javax.swing.JLabel lblRoleText1;
    private javax.swing.JLabel lblTK_NCCcount;
    private javax.swing.JLabel lblTK_ProductCount;
    private javax.swing.JLabel lblTK_userCount;
    private javax.swing.JLabel lblTitle_Close;
    private javax.swing.JLabel lblTitle_MainText;
    private javax.swing.JLabel lblTitle_Minimize;
    private javax.swing.JLabel lblUserRole;
    private javax.swing.JLabel lblUserRole1;
    private javax.swing.JLabel lblUserTag;
    private javax.swing.JLabel lblUsernameText;
    private javax.swing.JLabel lblUsernameText1;
    private javax.swing.JLabel lblUsers;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JLabel lblXH_DonViTinh;
    private javax.swing.JLabel lblXH_MaPhieuXuat;
    private javax.swing.JLabel lblXH_NguoiTaoPhieu;
    private javax.swing.JLabel lblXH_SoLuong;
    private javax.swing.JLabel lblXH_TongTien;
    private javax.swing.JLabel lbl_pnTaiKhoan_mdCreateAccount_Username;
    private javax.swing.JLabel lbl_pnTaiKhoan_mdCreateAccount_Username1;
    private javax.swing.JLabel openMenu;
    private javax.swing.JPanel paneChucNang;
    private javax.swing.JPanel paneKH_TimKiem;
    private javax.swing.JPanel paneNCC_ChucNang;
    private javax.swing.JPanel paneNCC_SearchEngine;
    private javax.swing.JPanel pnKhoHang;
    private javax.swing.JPanel pnNhaCungCap;
    private javax.swing.JPanel pnNhapHang;
    private javax.swing.JPanel pnPN_SortFromDateToDate;
    private javax.swing.JPanel pnPN_SortFromPriceToPrice;
    private javax.swing.JPanel pnPN_SortFromPriceToPrice1;
    private javax.swing.JPanel pnPX_SortFromDateToDate;
    private javax.swing.JPanel pnPhieuNhap;
    private javax.swing.JPanel pnPhieuXuat;
    private javax.swing.JPanel pnSLND;
    private javax.swing.JPanel pnSLSP;
    private javax.swing.JPanel pnSNCC;
    private javax.swing.JPanel pnTaiKhoan;
    private javax.swing.JPanel pnTaiKhoanForStaff;
    private javax.swing.JPanel pnThongKe;
    private javax.swing.JPanel pnXuatHang;
    private javax.swing.JRadioButton rdo_pnTaiKhoan_mdCreateAccount_Admin;
    private javax.swing.JRadioButton rdo_pnTaiKhoan_mdCreateAccount_Staff;
    private javax.swing.JLabel setting_lblUsername;
    private javax.swing.JLabel setting_lblUsername1;
    private javax.swing.JLabel signout;
    private javax.swing.JTable tblKhoHang;
    private javax.swing.JTable tblNCC;
    private javax.swing.JTable tblNH_ItemList;
    private javax.swing.JTable tblNH_MayTinhList;
    private javax.swing.JTable tblPN_PNLIST;
    private javax.swing.JTable tblPX_PXLIST;
    private javax.swing.JTable tblTK_MayTinh;
    private javax.swing.JTable tblTK_Phieu;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTable tblXH_ItemList;
    private javax.swing.JTable tblXH_MayTinhList;
    private javax.swing.JPasswordField txtCurrPass;
    private javax.swing.JPasswordField txtCurrPass1;
    private javax.swing.JTextField txtNCC_Search;
    private javax.swing.JTextField txtNH_MaPhieuNhap;
    private javax.swing.JTextField txtNH_NguoiTaoPhieu;
    private javax.swing.JTextField txtNH_SearchField;
    private javax.swing.JSpinner txtNH_SoLuong;
    private javax.swing.JLabel txtNH_SoTien;
    private javax.swing.JPasswordField txtNewPass;
    private javax.swing.JPasswordField txtNewPass1;
    private javax.swing.JPasswordField txtNewPass2;
    private javax.swing.JPasswordField txtNewPass3;
    private com.toedter.calendar.JDateChooser txtPN_FromDate;
    private javax.swing.JTextField txtPN_FromPrice;
    private javax.swing.JTextField txtPN_SearchField;
    private com.toedter.calendar.JDateChooser txtPN_ToDate;
    private javax.swing.JTextField txtPN_ToPrice;
    private com.toedter.calendar.JDateChooser txtPX_FromDate;
    private javax.swing.JTextField txtPX_FromPrice;
    private javax.swing.JTextField txtPX_SearchField;
    private com.toedter.calendar.JDateChooser txtPX_ToDate;
    private javax.swing.JTextField txtPX_ToPrice;
    private javax.swing.JTextField txtSearch;
    private com.toedter.calendar.JDateChooser txtTK_Phieu_FromDate;
    private javax.swing.JTextField txtTK_Phieu_FromPrice;
    private com.toedter.calendar.JDateChooser txtTK_Phieu_ToDate;
    private javax.swing.JTextField txtTK_Phieu_ToPrice;
    private javax.swing.JTextField txtTK_Search;
    private javax.swing.JTextField txtXH_MaPhieuXuatt;
    private javax.swing.JTextField txtXH_NguoiTaoPhieu;
    private javax.swing.JTextField txtXH_SearchField;
    private javax.swing.JSpinner txtXH_SoLuong;
    private javax.swing.JLabel txtXH_SoTien;
    private javax.swing.JPasswordField txt_pnTaiKhoan_mdCreateAccount_Password;
    private javax.swing.JTextField txt_pnTaiKhoan_mdCreateAccount_Username;
    // End of variables declaration//GEN-END:variables
}
