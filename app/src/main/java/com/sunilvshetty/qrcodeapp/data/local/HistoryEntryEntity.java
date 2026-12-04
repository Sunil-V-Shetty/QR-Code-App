package com.sunilvshetty.qrcodeapp.data.local;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.sunilvshetty.qrcodeapp.domain.model.Type;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;

import java.util.Date;

@Entity(tableName = "code_memento_table")
public class HistoryEntryEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "data_type")
    private Type dataType;

    @ColumnInfo(name = "format")
    private int format;

    @ColumnInfo
    private Data data;

    @ColumnInfo(name = "date")
    private Date date;

    public HistoryEntryEntity(Type dataType, int format, Data data, Date date) {
        this.date = date;
        this.dataType = dataType;
        this.format = format;
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Type getDataType() {
        return dataType;
    }

    public void setDataType(Type dataType) {
        this.dataType = dataType;
    }

    public int getFormat() {
        return format;
    }

    public void setFormat(int format) {
        this.format = format;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public String getDisplayData() {
        return data.getStringRepresentation();
    }
}
