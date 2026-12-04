package com.sunilvshetty.qrcodeapp.data.local;

import android.util.Log;

import androidx.annotation.Keep;
import androidx.room.TypeConverter;

import com.sunilvshetty.qrcodeapp.AppUtils;
import com.sunilvshetty.qrcodeapp.domain.model.data.Data;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.Moshi;

import java.io.IOException;
import java.util.Date;
import java.util.Locale;

@Keep
public class Converters {
    private static final String TAG = "Converters";

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static int typeToInt(com.sunilvshetty.qrcodeapp.domain.model.Type type) {
        return type.getTypeInt();
    }

    @TypeConverter
    public static com.sunilvshetty.qrcodeapp.domain.model.Type intToType(int typeInt) {
        return com.sunilvshetty.qrcodeapp.domain.model.Type.getTypeFromCode(typeInt);
    }

    @TypeConverter
    public static String serializeData(Data data) {
        Moshi moshi = new Moshi.Builder().build();
        String serialized = "";

        Class cl = data.getClass();
        String type = data.getClass().getName();
        try {
            Class.forName(type, false, cl.getClassLoader());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw AppUtils.suppressExceptionRuntime(e);
        }

        String typeLength = String.format(Locale.getDefault(), "%03d", type.length());
        serialized += typeLength;

        serialized += type;
        Log.e(TAG, type);
        JsonAdapter dataAdapter = moshi.adapter(cl);

        serialized += dataAdapter.toJson(data);

        return serialized;
    }

    @TypeConverter
    public static Data deserializeData(String str) {
        Moshi moshi = new Moshi.Builder().build();

        int length = Integer.parseInt(str.substring(0, 3));

        String className = str.substring(3, 3 + length);
        Class cl;
        try {
            cl = Class.forName(className, false, Barcode.UrlBookmark.class.getClassLoader());
        } catch (ClassNotFoundException exc) {
            cl = Object.class;
            exc.printStackTrace();
            Log.e(TAG, "deserializeContents: Class Not Found!", exc.getCause());
        }

        JsonAdapter dataAdapter = moshi.adapter(cl);
        Data data;
        try {
            data = (Data) dataAdapter.fromJson(str.substring(3 + length));

        } catch (IOException e) {
            throw new RuntimeException("JSON Serialization cannot be read: IOException occured.", e.getCause());
        } catch (JsonDataException e) {
            throw new RuntimeException("JSON is in invalid format.", e.getCause());
        }
        return data;
    }

}
