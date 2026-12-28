package com.pos.ui.base;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * TableModel generic giúp xây dựng JTable có kiểu dữ liệu rõ ràng cho mọi màn hình.
 */
public abstract class BaseTableModel<T> extends AbstractTableModel {

    private final String[] columns;
    private List<T> data = new ArrayList<>();

    protected BaseTableModel(String... columns) {
        this.columns = columns;
    }

    public void setData(List<T> items) {
        this.data = items != null ? new ArrayList<>(items) : new ArrayList<>();
        fireTableDataChanged();
    }

    public List<T> getData() {
        return Collections.unmodifiableList(data);
    }

    public T getRow(int rowIndex) {
        if (rowIndex < 0 || rowIndex >= data.size()) {
            return null;
        }
        return data.get(rowIndex);
    }

    public void addRow(T item) {
        int index = data.size();
        data.add(item);
        fireTableRowsInserted(index, index);
    }

    public void removeRow(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < data.size()) {
            data.remove(rowIndex);
            fireTableRowsDeleted(rowIndex, rowIndex);
        }
    }

    public void clear() {
        data.clear();
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return getColumnValue(data.get(rowIndex), columnIndex);
    }

    protected abstract Object getColumnValue(T item, int columnIndex);
}
