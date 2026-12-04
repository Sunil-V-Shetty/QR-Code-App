package com.sunilvshetty.qrcodeapp.data.local;

import androidx.room.Dao;
import androidx.lifecycle.LiveData;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoryDao {
    @Query("SELECT * FROM code_memento_table ORDER BY date DESC")
    LiveData<List<HistoryEntryEntity>> observeAll();

    @Insert
    void add(HistoryEntryEntity code);

    @Query("DELETE FROM code_memento_table")
    void clearAll();

}
