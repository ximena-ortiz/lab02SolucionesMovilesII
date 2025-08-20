package Y0;

import W1.C0173z;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import d1.InterfaceC0517i;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final /* synthetic */ class S implements InterfaceC0517i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2312a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0173z f2313b;

    public /* synthetic */ S(C0173z c0173z, int i3) {
        this.f2312a = i3;
        this.f2313b = c0173z;
    }

    @Override // d1.InterfaceC0517i
    public final void accept(Object obj) {
        boolean z3;
        C0173z c0173z = this.f2313b;
        int i3 = this.f2312a;
        Cursor cursor = (Cursor) obj;
        c0173z.getClass();
        switch (i3) {
            case 0:
                int i4 = cursor.getInt(0);
                try {
                    b1.g M = b1.g.M(cursor.getBlob(1));
                    com.google.protobuf.E e3 = (com.google.protobuf.E) M.j(5);
                    if (!e3.f4419a.equals(M)) {
                        e3.d();
                        com.google.protobuf.E.e(e3.f4420b, M);
                    }
                    b1.e eVar = (b1.e) e3;
                    eVar.d();
                    b1.g.y((b1.g) eVar.f4420b);
                    ((SQLiteDatabase) c0173z.f2207b).execSQL("UPDATE targets SET target_proto = ? WHERE target_id = ?", new Object[]{((b1.g) eVar.b()).d(), Integer.valueOf(i4)});
                    return;
                } catch (com.google.protobuf.Q unused) {
                    AbstractC0708h.r("Failed to decode Query data for target %s", Integer.valueOf(i4));
                    throw null;
                }
            case 1:
                int i5 = cursor.getInt(0);
                try {
                    ((SQLiteDatabase) c0173z.f2207b).execSQL("UPDATE targets SET canonical_id  = ? WHERE target_id = ?", new Object[]{((D1.i) c0173z.f2208c).l(b1.g.M(cursor.getBlob(1))).f2319a.b(), Integer.valueOf(i5)});
                    return;
                } catch (com.google.protobuf.Q unused2) {
                    AbstractC0708h.r("Failed to decode Query data for target %s", Integer.valueOf(i5));
                    throw null;
                }
            default:
                String string = cursor.getString(0);
                N n3 = new N(new Object[]{string, Long.valueOf(cursor.getLong(1))});
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) c0173z.f2207b;
                Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(n3, "SELECT batch_id FROM mutations WHERE uid = ? AND batch_id <= ?", null, null);
                while (rawQueryWithFactory.moveToNext()) {
                    try {
                        int i6 = rawQueryWithFactory.getInt(0);
                        SQLiteStatement compileStatement = sQLiteDatabase.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
                        compileStatement.bindString(1, string);
                        compileStatement.bindLong(2, i6);
                        if (compileStatement.executeUpdateDelete() != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC0708h.B("Mutation batch (%s, %d) did not exist", z3, string, Integer.valueOf(i6));
                        sQLiteDatabase.execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{string, Integer.valueOf(i6)});
                    } catch (Throwable th) {
                        if (rawQueryWithFactory != null) {
                            try {
                                rawQueryWithFactory.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                rawQueryWithFactory.close();
                return;
        }
    }
}
