package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.Data;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase __db) {
        this.__db = __db;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b9 A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1 A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100 A[Catch: all -> 0x011d, Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0022, B:8:0x004b, B:10:0x0051, B:12:0x005d, B:13:0x0065, B:15:0x0071, B:16:0x007a, B:17:0x008d, B:42:0x00e1, B:44:0x00ed, B:45:0x00f2, B:47:0x0100, B:48:0x0105, B:41:0x00dc, B:38:0x00d1, B:30:0x00b9, B:34:0x00c5, B:33:0x00c1, B:27:0x00a8, B:21:0x0097, B:24:0x009e), top: B:64:0x0022, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105 A[SYNTHETIC] */
    @Override // androidx.work.impl.model.RawWorkInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<androidx.work.impl.model.WorkSpec.WorkInfoPojo> getWorkInfoPojos(final androidx.sqlite.db.SupportSQLiteQuery r23) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.RawWorkInfoDao_Impl.getWorkInfoPojos(androidx.sqlite.db.SupportSQLiteQuery):java.util.List");
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery query) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00ab A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00bc A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00d4 A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00df A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00f0 A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0103 A[Catch: all -> 0x0120, Exception -> 0x0122, TryCatch #1 {Exception -> 0x0122, blocks: (B:7:0x0021, B:8:0x004a, B:10:0x0050, B:12:0x005c, B:13:0x0064, B:15:0x0070, B:16:0x0079, B:17:0x0090, B:42:0x00e4, B:44:0x00f0, B:45:0x00f5, B:47:0x0103, B:48:0x0108, B:41:0x00df, B:38:0x00d4, B:30:0x00bc, B:34:0x00c8, B:33:0x00c4, B:27:0x00ab, B:21:0x009a, B:24:0x00a1), top: B:64:0x0021, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0108 A[SYNTHETIC] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.util.List<androidx.work.impl.model.WorkSpec.WorkInfoPojo> call() throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 311
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.model.RawWorkInfoDao_Impl.AnonymousClass1.call():java.util.List");
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(final ArrayMap<String, ArrayList<String>> _map) {
        Set<String> keySet = _map.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = _map.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                arrayMap.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                    arrayMap = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                return;
            }
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size2);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size2 + 0);
        int i3 = 1;
        for (String str : keySet) {
            if (str == null) {
                acquire.bindNull(i3);
            } else {
                acquire.bindString(i3, str);
            }
            i3++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<String> arrayList = _map.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(query.isNull(0) ? null : query.getString(0));
                }
            }
        } finally {
            query.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(final ArrayMap<String, ArrayList<Data>> _map) {
        Set<String> keySet = _map.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (_map.size() > 999) {
            ArrayMap<String, ArrayList<Data>> arrayMap = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = _map.size();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                arrayMap.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap);
                    arrayMap = new ArrayMap<>((int) RoomDatabase.MAX_BIND_PARAMETER_CNT);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap);
                return;
            }
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size2);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size2 + 0);
        int i3 = 1;
        for (String str : keySet) {
            if (str == null) {
                acquire.bindNull(i3);
            } else {
                acquire.bindString(i3, str);
            }
            i3++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<Data> arrayList = _map.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(query.isNull(0) ? null : query.getBlob(0)));
                }
            }
        } finally {
            query.close();
        }
    }
}
