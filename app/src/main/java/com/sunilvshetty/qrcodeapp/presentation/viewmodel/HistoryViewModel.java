package com.sunilvshetty.qrcodeapp.presentation.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.sunilvshetty.qrcodeapp.data.local.HistoryDatabase;
import com.sunilvshetty.qrcodeapp.data.local.HistoryEntryEntity;
import com.sunilvshetty.qrcodeapp.data.repository.HistoryRepository;

import java.util.List;

public final class HistoryViewModel extends AndroidViewModel {
    private final HistoryRepository repository;

    public HistoryViewModel(@NonNull Application application) {
        super(application);
        repository = new HistoryRepository(
                HistoryDatabase.getInstance(application).historyDao());
    }

    public LiveData<List<HistoryEntryEntity>> getHistory() {
        return repository.observeHistory();
    }

    public void clearHistory() {
        repository.clearHistory();
    }
}
