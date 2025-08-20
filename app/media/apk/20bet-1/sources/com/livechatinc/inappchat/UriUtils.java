package com.livechatinc.inappchat;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.google.firebase.analytics.FirebaseAnalytics;
/* loaded from: classes5.dex */
public class UriUtils {
    private static boolean isVersionKitKat() {
        return true;
    }

    private UriUtils() {
    }

    public static String getFilePathFromUri(Context context, Uri uri) {
        if (isVersionKitKat() && isDocumentUri(context, uri)) {
            return getFilePathFromDocumentUriKitKat(context, uri);
        }
        if (isContentUri(uri)) {
            return getDataColumnForContentUri(context, uri, null, null);
        }
        return uri.getPath();
    }

    private static boolean isDocumentUri(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }

    private static boolean isContentUri(Uri uri) {
        return FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme());
    }

    private static String getFilePathFromDocumentUriKitKat(Context context, Uri uri) {
        if (isExternalStorageDocument(uri)) {
            return getFilePathForExternalStorageDocumentUri(uri);
        }
        if (isDownloadsDocument(uri)) {
            return getFilePathForDownloadsDocumentUri(context, uri);
        }
        if (isMediaDocument(uri)) {
            return getFilePathFromMediaDocumentUri(context, uri);
        }
        return uri.getPath();
    }

    private static String getFilePathForExternalStorageDocumentUri(Uri uri) {
        String[] split = DocumentsContract.getDocumentId(uri).split(":");
        String str = split[0];
        String str2 = split[1];
        if ("primary".equalsIgnoreCase(str)) {
            return Environment.getExternalStorageDirectory() + "/" + str2;
        }
        return uri.getPath();
    }

    private static String getFilePathForDownloadsDocumentUri(Context context, Uri uri) {
        return getDataColumnForContentUri(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
    }

    private static String getFilePathFromMediaDocumentUri(Context context, Uri uri) {
        String[] split = DocumentsContract.getDocumentId(uri).split(":");
        return getDataColumnForContentUri(context, getUriForContentType(split[0]), "_id=?", new String[]{split[1]});
    }

    private static Uri getUriForContentType(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 93166550:
                if (str.equals("audio")) {
                    c = 0;
                    break;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    c = 1;
                    break;
                }
                break;
            case 112202875:
                if (str.equals("video")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            case 1:
                return MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            case 2:
                return MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            default:
                return null;
        }
    }

    public static String getDataColumnForContentUri(Context context, Uri uri, String str, String[] strArr) {
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndexOrThrow("_data"));
                        if (query != null) {
                            query.close();
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    public static boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    public static boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }
}
