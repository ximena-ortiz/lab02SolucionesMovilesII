package Y0;

import W1.C0173z;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
/* loaded from: classes.dex */
public final class M extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    public final D1.i f2294a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2295b;

    public M(Context context, D1.i iVar, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 17);
        this.f2294a = iVar;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f2295b = true;
        sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.f2295b) {
            onConfigure(sQLiteDatabase);
        }
        new C0173z(6, sQLiteDatabase, this.f2294a).h0(0);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        if (!this.f2295b) {
            onConfigure(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.f2295b) {
            onConfigure(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        if (!this.f2295b) {
            onConfigure(sQLiteDatabase);
        }
        new C0173z(6, sQLiteDatabase, this.f2294a).h0(i3);
    }
}
