/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.ChiTietPhieuXuatDAO;
import chezis.sof203.DAO.PhieuXuatDAO;
import chezis.sof203.Model.ChiTietPhieuXuat;
import chezis.sof203.Model.PhieuXuat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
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
 * @author Chezis P
 */
public class PhieuXuatService implements PhieuXuatDAO {

    public List getAllPhieuXuat() {
        return getAllPhieuXuatDAO();
    }

    // Tạo dòng tiêu đề cho Excel
    private void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("STT");
        headerRow.createCell(1).setCellValue("Mã Phiếu Nhập");
        headerRow.createCell(2).setCellValue("Người Tạo");
        headerRow.createCell(3).setCellValue("Thời Gian Tạo");
        headerRow.createCell(4).setCellValue("Tổng Tiền");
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
            Sheet sheet = workbook.createSheet("PhieuXuat");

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

    public List<ChiTietPhieuXuat> getChiTietPhieuXuatByMaPX(String maPX) {
        return ChiTietPhieuXuatDAO.getCTPXByMaPX(maPX);
    }

        public boolean deletePhieuXuat(String maPhieu) {
    // Kiểm tra mã phiếu không được để trống
    if (maPhieu.isEmpty()) {
        AnnounceLib.announceWar("Mã phiếu xuất không được để trống!");
        return false;
    }

    // Hiển thị thông báo xác nhận
    int confirm = AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa phiếu xuất với mã: " + maPhieu + "?");
    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        try {
            // Gọi phương thức delete từ DAO để thực hiện xóa
            if (PhieuXuatDAO.deletePhieuXuat(maPhieu)) { // Gọi phương thức trong DAO
                AnnounceLib.announceInfo("Xóa phiếu xuất thành công với mã: " + maPhieu);
                return true;
            } else {
                AnnounceLib.announceErr("Xóa phiếu xuất thất bại!");
            }
        } catch (Exception e) {
            // In lỗi ra console và hiển thị thông báo cho người dùng
            e.printStackTrace(); // Ghi lỗi chi tiết vào console
            AnnounceLib.announceErr("Lỗi xảy ra khi xóa phiếu xuất: " + e.getMessage());
        }
    }
    return false; // Trả về false nếu không thực hiện xóa
}

    public boolean updatePhieuXuat(String maPhieu, String nguoiTao, String ngayTaoInput, String tongTienInput) {

        // Kiểm tra nếu người tạo không được nhập
        if (nguoiTao.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Người Tạo");
            return false;
        }

        // Kiểm tra nếu ngày tạo không được nhập
        if (ngayTaoInput.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Ngày Tạo");
            return false;
        }

        // Kiểm tra nếu tổng tiền không được nhập
        if (tongTienInput.isBlank()) {
            AnnounceLib.announceErr("Bạn chưa nhập Tổng Tiền");
            return false;
        }

        double tongTien;

        // Kiểm tra định dạng tổng tiền
        try {
            tongTien = Double.parseDouble(tongTienInput);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Tổng tiền chỉ được nhập số");
            return false;
        }

        java.sql.Date ngayTaoPhieu;

        // Kiểm tra định dạng ngày tạo
        try {
            ngayTaoPhieu = java.sql.Date.valueOf(ngayTaoInput);
        } catch (IllegalArgumentException e) {
            AnnounceLib.announceErr("Lỗi: Định dạng ngày không hợp lệ");
            return false;
        }

        // Gọi DAO để thực hiện cập nhật
        return PhieuXuatDAO.updatePhieuXuatDAO(maPhieu, ngayTaoPhieu, nguoiTao, tongTien);
    }

    public List<PhieuXuat> searchPhieuXuat(String searchTerm) {
        return PhieuXuatDAO.searchPhieuXuat(searchTerm);
    }

    public List<PhieuXuat> getSortedPhieuXuatList(String sortOption) {
        return PhieuXuatDAO.getSortPhieuXuat(sortOption);
    }
    public PhieuXuat getPhieuXuatByMaPX(String maPX) {
    // Lấy tất cả các phiếu xuất
    List<PhieuXuat> allPhieuXuatList = getAllPhieuXuat();
    
    // Duyệt qua danh sách và tìm phiếu xuất có mã trùng với maPX
    for (PhieuXuat phieu : allPhieuXuatList) {
        if (phieu.getMaPhieu().equals(maPX)) {
            return phieu;  // Trả về phiếu xuất nếu tìm thấy
        }
    }

    // Trả về null nếu không tìm thấy phiếu xuất
    return null;
}


}
