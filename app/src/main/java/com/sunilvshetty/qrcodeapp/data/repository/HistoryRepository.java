package com.sunilvshetty.qrcodeapp.data.repository;

import androidx.lifecycle.LiveData;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.data.local.HistoryDao;
import com.sunilvshetty.qrcodeapp.data.local.HistoryEntryEntity;

import java.util.List;

public final class HistoryRepository {
    private final HistoryDao historyDao;

    public HistoryRepository(HistoryDao historyDao) {
        this.historyDao = historyDao;
    }

    public LiveData<List<HistoryEntryEntity>> observeHistory() {
        return historyDao.observeAll();
    }

    public void clearHistory() {
        QRCodeApp.globalExService.execute(historyDao::clearAll);
    }
}
