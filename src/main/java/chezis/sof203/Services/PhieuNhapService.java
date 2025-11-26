/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.ChiTietPhieuNhapDAO;
import chezis.sof203.DAO.PhieuNhapDAO;
import chezis.sof203.Model.ChiTietPhieuNhap;
import chezis.sof203.Model.PhieuNhap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.FORMULA;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;
import static org.apache.poi.ss.usermodel.CellType.STRING;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author nguyenhau
 */
public class PhieuNhapService implements PhieuNhapDAO {

    // Tạo dòng tiêu đề cho Excel
    private void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("STT");
        headerRow.createCell(1).setCellValue("Mã Phiếu Nhập");
        headerRow.createCell(2).setCellValue("Nhà Cung Cấp");
        headerRow.createCell(3).setCellValue("Người Tạo");
        headerRow.createCell(4).setCellValue("Thời Gian Tạo");
        headerRow.createCell(5).setCellValue("Tổng Tiền");
    }

    // Điền dữ liệu từ TableModel vào Sheet
    private void fillSheetWithData(Sheet sheet, TableModel tableModel) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            Row row = sheet.createRow(i + 1); // Tạo hàng trong Excel, dòng đầu tiên là tiêu đề
            for (int j = 0; j < tableModel.getColumnCount(); j++) {
                Object value = tableModel.getValueAt(i, j); // Lấy giá trị tại hàng i, cột j
                String cellValue = (value != null) ? value.toString() : ""; // Kiểm tra null
                row.createCell(j).setCellValue(cellValue); // Gán giá trị vào ô Excel
            }
        }
    }

    // Xuất file Excel
    public void exportTableToExcel(TableModel tableModel, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("PhieuNhap");

            createHeaderRow(sheet);
            fillSheetWithData(sheet, tableModel);

            try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
                JOptionPane.showMessageDialog(null, "Xuất file Excel thành công");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Xuất file Excel thất bại");
            e.printStackTrace();
        }
    }

    // Nhập file Excel
    public DefaultTableModel importExcelToTableModel(String filePath) {
        DefaultTableModel tableModel = createEmptyTableModel();

        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            Workbook workbook = new XSSFWorkbook(fileInputStream);
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // Bỏ qua dòng đầu tiên
                Row row = sheet.getRow(i);
                if (row != null) {
                    Object[] rowData = new Object[row.getLastCellNum()];
                    for (int j = 0; j < row.getLastCellNum(); j++) {
                        rowData[j] = getCellValue(row.getCell(j));
                    }
                    tableModel.addRow(rowData);
                }
            }
            workbook.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi nhập file Excel.");
            e.printStackTrace();
        }
        return tableModel;
    }

    // Hàm hỗ trợ để chuyển đổi giá trị Cell sang Object
    private Object getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return cell.getNumericCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    public DefaultTableModel readExcelAndGenerateTable(File file) throws IOException {
        List<Object[]> data = readExcel(file);

        DefaultTableModel tableModel = createEmptyTableModel();
        for (Object[] rowData : data) {
            tableModel.addRow(rowData);
        }

        return tableModel;
    }

    // Tạo TableModel trống với các cột mặc định
    private DefaultTableModel createEmptyTableModel() {
        DefaultTableModel tableModel = new DefaultTableModel();
        tableModel.addColumn("STT");
        tableModel.addColumn("Mã phiếu nhập");
        tableModel.addColumn("Nhà cung cấp");
        tableModel.addColumn("Người tạo");
        tableModel.addColumn("Thời gian tạo");
        tableModel.addColumn("Tổng tiền");
        return tableModel;
    }

    public List<Object[]> readExcel(File filePath) throws IOException {
        List<Object[]> data = new ArrayList<>();
        String fileName = filePath.getName().toLowerCase();

        if (fileName.endsWith(".xlsx")) {
            try (FileInputStream fis = new FileInputStream(filePath); XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
                XSSFSheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) {
                        continue;
                    }
                    Object[] rowData = new Object[row.getLastCellNum()];
                    for (int i = 0; i < row.getLastCellNum(); i++) {
                        Cell cell = row.getCell(i);
                        rowData[i] = (cell == null) ? "" : getCellValue(cell);
                    }
                    data.add(rowData);
                }
            }
        } else if (fileName.endsWith(".xls")) {
            try (FileInputStream fis = new FileInputStream(filePath); HSSFWorkbook workbook = new HSSFWorkbook(fis)) {
                HSSFSheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) {
                        continue;
                    }
                    Object[] rowData = new Object[row.getLastCellNum()];
                    for (int i = 0; i < row.getLastCellNum(); i++) {
                        Cell cell = row.getCell(i);
                        rowData[i] = (cell == null) ? "" : getCellValue(cell);
                    }
                    data.add(rowData);
                }
            }
        } else {
            throw new IOException("Tệp không đúng định dạng Excel (.xls, .xlsx)");
        }
        return data;
    }
//         Lấy tất cả chi tiết phiếu nhập

    public List<PhieuNhap> getAllPhieuNhap() {
        return PhieuNhapDAO.getAllPhieuNhap();
    }

    public List<ChiTietPhieuNhap> getChiTietPhieuNhapByMaPN(String maPN) {
        if (maPN == null || maPN.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã phiếu nhập không được để trống!");
        }

        return ChiTietPhieuNhapDAO.getCTPNByMaPN(maPN);
    }

    // Tính tổng tiền của tất cả chi tiết phiếu nhập
    public BigDecimal calculateTotalCost(List<ChiTietPhieuNhap> ctpnList) {
        BigDecimal total = BigDecimal.ZERO;
        for (ChiTietPhieuNhap ctpn : ctpnList) {
            total = total.add(ctpn.getTongTien());
        }
        return total;
    }

    // Lọc danh sách chi tiết phiếu nhập theo mã phiếu
    public List<ChiTietPhieuNhap> filterByMaPhieu(String maPhieu, List<ChiTietPhieuNhap> ctpnList) {
        List<ChiTietPhieuNhap> filteredList = new ArrayList<>();
        for (ChiTietPhieuNhap ctpn : ctpnList) {
            if (ctpn.getMaPhieu().equalsIgnoreCase(maPhieu)) {
                filteredList.add(ctpn);
            }
        }
        return filteredList;
    }

    public boolean deletePhieuNhap(String maPhieu) {
        // Kiểm tra mã phiếu không được để trống
        if (maPhieu.isEmpty()) {
            AnnounceLib.announceWar("Mã phiếu nhập không được để trống!");
            return false;
        }

        // Hiển thị thông báo xác nhận
        int confirm = AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa phiếu nhập với mã: " + maPhieu + "?");
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            // Gọi phương thức delete từ DAO để thực hiện xóa
            if (PhieuNhapDAO.deletePhieuNhap(maPhieu)) { // Gọi phương thức trong DAO
                AnnounceLib.announceInfo("Xóa phiếu nhập thành công với mã: " + maPhieu);
                return true;
            } else {
                AnnounceLib.announceErr("Xóa phiếu nhập thất bại!");
            }
        }
        return false;  // Trả về false nếu không thực hiện xóa
    }

    public boolean updatePhieuNhap(String maPhieu, String NCC, String NguoiTao, String NgayTaoInput, String TongTienInput) {

        if (NguoiTao.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Người Tạo");
            return false;
        }

        if (NgayTaoInput.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Ngày Tạo");
            return false;
        }

        if (TongTienInput.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Tổng Tiền");
            return false;
        }

        double TongTien;

        try {
            TongTien = Double.parseDouble(TongTienInput);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Tổng tiền chỉ được nhập số");
            return false;
        }

        java.sql.Date NgayTaoPhieu = null;

        try {
            NgayTaoPhieu = java.sql.Date.valueOf(NgayTaoInput);
        } catch (IllegalArgumentException e) {
            AnnounceLib.announceErr("Lỗi: Định dạng ngày không hợp lệ");
            return false;
        }

        return PhieuNhapDAO.updatePhieuNhapDAO(maPhieu, NgayTaoPhieu, NguoiTao, NCC, TongTien);

    }

    public List<PhieuNhap> searchPhieuNhap(String searchTerm) {
        return PhieuNhapDAO.searchPhieuNhap(searchTerm);
    }

    public List<PhieuNhap> getSortedPhieuNhapList(String sortOption) {
        return PhieuNhapDAO.getsortPhieuNhap(sortOption);
    }

    public PhieuNhap getPhieuNhapByMaPN(String maPN) {
        // Giả sử bạn có một danh sách phiếu nhập hoặc gọi từ cơ sở dữ liệu
        for (PhieuNhap phieu : getAllPhieuNhap()) {  // allPhieuNhapList là danh sách phiếu nhập của bạn
            if (phieu.getMaPN().equals(maPN)) {
                return phieu;
            }
        }
        return null;  // Trả về null nếu không tìm thấy
    }

    public List<PhieuNhap> getSortedPhieuNhapByDateDAO(java.sql.Date from, java.sql.Date to) {
        return PhieuNhapDAO.getSortedPhieuNhapByDateDAO(from, to);
    }
}
