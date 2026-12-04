package com.sunilvshetty.qrcodeapp.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.sunilvshetty.qrcodeapp.QRCodeApp;
import com.sunilvshetty.qrcodeapp.domain.model.Code;

@Database(entities = {HistoryEntryEntity.class}, version = 4, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class HistoryDatabase extends RoomDatabase {

    private static HistoryDatabase INSTANCE;

    public abstract HistoryDao historyDao();

    public static synchronized HistoryDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(), HistoryDatabase.class, "code")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }

    public static void insertCode(Context context, Code code) {

        HistoryDao dao = HistoryDatabase.getInstance(context).historyDao();
        HistoryEntryEntity codeHistoryElement = code.toHistoryEntry();
        QRCodeApp.globalExService.submit(() -> dao.add(codeHistoryElement));
    }
}
