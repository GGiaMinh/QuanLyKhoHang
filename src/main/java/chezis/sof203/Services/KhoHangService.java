/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chezis.sof203.Services;

import chezis.sof203.ExtendsLibrary.AnnounceLib;
import chezis.sof203.DAO.KhoHangDAO;
import chezis.sof203.Model.MayTinh;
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
import org.apache.poi.ss.usermodel.*;
import static org.apache.poi.ss.usermodel.CellType.BOOLEAN;
import static org.apache.poi.ss.usermodel.CellType.FORMULA;
import static org.apache.poi.ss.usermodel.CellType.NUMERIC;
import static org.apache.poi.ss.usermodel.CellType.STRING;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Chezis P
 */
public class KhoHangService implements KhoHangDAO {
    
    private List<MayTinh> mtList = new ArrayList<>();
    
    public List<MayTinh> getMayTinh() {
        mtList = getMayTinhData();
        return mtList;
    }
    
    public List getAllMaMay() {
        return getAllmaMayDAO();
    }
    
    public boolean addMayTinh( String maMay, String tenMay, String soLuong, String giaTien, String tenCPU, String tsRam, String oCung ) {
        if ( maMay.isEmpty() || tenMay.isEmpty() || soLuong.isEmpty() || giaTien.isEmpty() || tenCPU.isEmpty() || tsRam.isEmpty() || oCung.isEmpty() ) {
            AnnounceLib.announceWar("Tất cả các ô không được bỏ trống !");
            return false;
        } 
        
        int soLuong1;
        
        try {
            soLuong1 = Integer.parseInt(soLuong);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Số lượng phải là 1 số !");
            return false;
        }
        
        BigDecimal giaTien1;
        
        try {
            giaTien1 = new BigDecimal(giaTien);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Giá tiền phải là 1 số !");
            return false;
        }
        
        float rom1;
        
        try {
            rom1 = Float.parseFloat(oCung);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Ổ cứng phải là 1 số !");
            return false;
        }
        
        int maMayNum = getMaxMaMay(maMay);
        maMay = ( maMayNum < 100 ) ? 
                ( maMay.substring(0,3).toLowerCase() + "0" + String.valueOf(maMayNum + 1) ) : 
                ( maMay.substring(0,3).toLowerCase() +  String.valueOf(maMayNum + 1) );
        
        if ( addMayTinhDAO(maMay, tenMay, soLuong1, giaTien1, tenCPU, tsRam, rom1) == true ) {
            AnnounceLib.announceInfo("Thêm máy tính với mã " + maMay + " thành công !");
            return true;
        }
        
        return false;
        
    }
    
    public boolean capNhatMayTinh( String maMay, String tenMay, String soLuong, String giaTien, String tenCPU, String tsRam, String oCung ) {
        if ( maMay.isEmpty() || tenMay.isEmpty() || soLuong.isEmpty() || giaTien.isEmpty() || tenCPU.isEmpty() || tsRam.isEmpty() || oCung.isEmpty() ) {
            AnnounceLib.announceWar("Tất cả các ô không được bỏ trống !");
            return false;
        } 
        
        int soLuong1;
        
        try {
            soLuong1 = Integer.parseInt(soLuong);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Số lượng phải là 1 số !");
            return false;
        }
        
        BigDecimal giaTien1;
        
        try {
            giaTien1 = new BigDecimal(giaTien);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Giá tiền phải là 1 số !");
            return false;
        }
        
        float rom1;
        
        try {
            rom1 = Float.parseFloat(oCung);
        } catch (NumberFormatException ex) {
            AnnounceLib.announceErr("Ổ cứng phải là 1 số !");
            return false;
        }
        
        if ( updateMayTinhDAO(maMay, tenMay, soLuong1, giaTien1, tenCPU, tsRam, rom1) == true ) {
            AnnounceLib.announceInfo("Cập nhật máy tính với mã " + maMay + " thành công !");
            return true;
        }
        
        return false;
        
    }
    
    
    public List<MayTinh> searchMayTinh(String keyWord) {
        ArrayList<MayTinh> filteredList = getSearchMayTinh(keyWord.toLowerCase());
        return filteredList;
    }
    
    public List<MayTinh> getSortedMayTinhList(String sortOption) {
        return getSortMayTinh(sortOption);
    }
    
    public boolean deleteMayTinh(String maMay) {
        switch (AnnounceLib.announceConfirm("Bạn có chắc chắn muốn xóa máy tính với mã : " + maMay + " ?")) {
            case JOptionPane.YES_OPTION:
                return deleteMayTinhDAO(maMay);
            case JOptionPane.NO_OPTION:
                return false;
            default:
                System.out.println("???");
        }
        return false;
    }
    
    public void exportTableToExcel(TableModel tableModel, String filePath) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("KhoHang");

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

    // Đọc dữ liệu từ file Excel và tạo TableModel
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
        tableModel.addColumn("Mã Máy");
        tableModel.addColumn("Tên Máy");
        tableModel.addColumn("Số Lượng");
        tableModel.addColumn("Đơn Giá");
        tableModel.addColumn("Chip (GPU)");
        tableModel.addColumn("Ram");
        tableModel.addColumn("Bộ Nhớ");
        return tableModel;
    }

    // Tạo dòng tiêu đề cho Excel
    private void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Mã Máy");
        headerRow.createCell(1).setCellValue("Tên Máy");
        headerRow.createCell(2).setCellValue("Số Lượng");
        headerRow.createCell(3).setCellValue("Đơn Giá");
        headerRow.createCell(4).setCellValue("Chip (GPU)");
        headerRow.createCell(5).setCellValue("Ram");
        headerRow.createCell(6).setCellValue("Bộ Nhớ");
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
