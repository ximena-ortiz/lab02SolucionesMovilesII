package Y0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
/* loaded from: classes.dex */
public final /* synthetic */ class N implements SQLiteDatabase.CursorFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object[] f2296a;

    public /* synthetic */ N(Object[] objArr) {
        this.f2296a = objArr;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        O.l0(sQLiteQuery, this.f2296a);
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }
}
