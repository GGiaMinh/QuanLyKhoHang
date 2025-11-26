package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.NhaCungCapDAO;
import chezis.sof203.Model.NhaCungCap;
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

public class NhaCungCapService {

    // Lấy danh sách tất cả nhà cung cấp
    public List<NhaCungCap> getAllNhaCungCap() {
        return NhaCungCapDAO.getAllNhaCungCap();
    }

    // Lấy danh sách tất cả mã nhà cung cấp
    public List<String> getAllMaNCC() {
        NhaCungCapDAO dao = new NhaCungCapDAO() {
        }; // Sử dụng đối tượng ẩn danh cho default method
        return dao.getAllmaNCCDAO();
    }

    // Thêm nhà cung cấp mới
    public boolean addNhaCungCap(String maNCC, String tenNCC, String sdti, String diaChi) {
        if (maNCC.isEmpty() || tenNCC.isEmpty() || sdti.isEmpty() || diaChi.isEmpty()) {
            AnnounceLib.announceWar("Tất cả các trường không được để trống!");
            return false;
        }
        
        NhaCungCapDAO dao = new NhaCungCapDAO() {};
        
        if (dao.addNhaCungCapDAO(maNCC, tenNCC, sdti, diaChi)) {
            AnnounceLib.announceInfo("Thêm nhà cung cấp thành công với mã: " + maNCC);
            return true;
        }
        AnnounceLib.announceErr("Thêm nhà cung cấp thất bại!");
        return false;
    }

    // Cập nhật nhà cung cấp
    public boolean updateNhaCungCap(String maNCC, String tenNCC, String sdt, String diaChi) {
        if (maNCC.isEmpty() || tenNCC.isEmpty() || sdt.isEmpty() || diaChi.isEmpty()) {
            AnnounceLib.announceWar("Tất cả các trường không được để trống!");
            return false;
        }

        NhaCungCapDAO dao = new NhaCungCapDAO() {
        };
        if (dao.updateNhaCungCapDAO(maNCC, tenNCC, sdt, diaChi)) {
            AnnounceLib.announceInfo("Cập nhật nhà cung cấp thành công với mã: " + maNCC);
            return true;
        }
        AnnounceLib.announceErr("Cập nhật nhà cung cấp thất bại!");
        return false;
    }

    // Xóa nhà cung cấp
    public boolean deleteNhaCungCap(String maNCC) {
        if (maNCC.isEmpty()) {
            AnnounceLib.announceWar("Mã nhà cung cấp không được để trống!");
            return false;
        }

        int confirm = AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa nhà cung cấp với mã: " + maNCC + "?");
        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            if (NhaCungCapDAO.deleteNhaCungCapDAO(maNCC)) {
                AnnounceLib.announceInfo("Xóa nhà cung cấp thành công với mã: " + maNCC);
                return true;
            } else {
                AnnounceLib.announceErr("Xóa nhà cung cấp thất bại!");
            }
        }
        return false;    
    }
    
    public List<NhaCungCap> searchNhaCungCap(String keyword) {
        return NhaCungCapDAO.searchNhaCungCap(keyword);
    }
    
    // Tạo dòng tiêu đề cho Excel
    private void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Mã NCC");
        headerRow.createCell(1).setCellValue("Tên nhà cung cấp");
        headerRow.createCell(2).setCellValue("SDT");
        headerRow.createCell(3).setCellValue("Địa Chỉ");
    }
    
    // Điền dữ liệu từ TableModel vào Sheet
    private void fillSheetWithData(Sheet sheet, TableModel tableModel) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < tableModel.getColumnCount(); j++) {
                row.createCell(j).setCellValue(tableModel.getValueAt(i, j).toString());
            }
        }
    }
    
    public void exportTableToExcel(TableModel tableModel, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("NhaCungCap");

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
        if (cell == null) return "";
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
        tableModel.addColumn("Mã NCC");
        tableModel.addColumn("Tên nhà cung cấp");
        tableModel.addColumn("SDT");
        tableModel.addColumn("Địa Chỉ");
        return tableModel;
    }
    
    public List<Object[]> readExcel(File filePath) throws IOException {
        List<Object[]> data = new ArrayList<>();
        String fileName = filePath.getName().toLowerCase();

        if (fileName.endsWith(".xlsx")) {
            try (FileInputStream fis = new FileInputStream(filePath);
                 XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
                XSSFSheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
                    Object[] rowData = new Object[row.getLastCellNum()];
                    for (int i = 0; i < row.getLastCellNum(); i++) {
                        Cell cell = row.getCell(i);
                        rowData[i] = (cell == null) ? "" : getCellValue(cell);
                    }
                    data.add(rowData);
                }
            }
        } else if (fileName.endsWith(".xls")) {
            try (FileInputStream fis = new FileInputStream(filePath);
                 HSSFWorkbook workbook = new HSSFWorkbook(fis)) {
                 HSSFSheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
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
}
