package Y0;

import W1.C0173z;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteProgram;
import c1.C0382E;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class O extends AbstractC0708h {
    public final M d;

    /* renamed from: e  reason: collision with root package name */
    public final D1.i f2297e;

    /* renamed from: f  reason: collision with root package name */
    public final T f2298f;

    /* renamed from: g  reason: collision with root package name */
    public final C0173z f2299g;

    /* renamed from: h  reason: collision with root package name */
    public final A1.b f2300h;

    /* renamed from: i  reason: collision with root package name */
    public final J f2301i;

    /* renamed from: j  reason: collision with root package name */
    public final L f2302j;

    /* renamed from: k  reason: collision with root package name */
    public SQLiteDatabase f2303k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2304l;

    public O(Context context, String str, Z0.f fVar, D1.i iVar, W0.x xVar) {
        M m3 = new M(context, iVar, n0(str, fVar));
        this.f2302j = new L(this);
        this.d = m3;
        this.f2297e = iVar;
        this.f2298f = new T(this, iVar);
        this.f2299g = new C0173z(5, this, iVar);
        this.f2300h = new A1.b(this, iVar);
        this.f2301i = new J(this, xVar);
    }

    public static void l0(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                sQLiteProgram.bindNull(i3 + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i3 + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i3 + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i3 + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i3 + 1, ((Double) obj).doubleValue());
            } else if (obj instanceof byte[]) {
                sQLiteProgram.bindBlob(i3 + 1, (byte[]) obj);
            } else {
                AbstractC0708h.r("Unknown argument %s of type %s", obj, obj.getClass());
                throw null;
            }
        }
    }

    public static void m0(Context context, Z0.f fVar, String str) {
        String path = context.getDatabasePath(n0(str, fVar)).getPath();
        String f3 = W0.z.f(path, "-journal");
        String f4 = W0.z.f(path, "-wal");
        File file = new File(path);
        File file2 = new File(f3);
        File file3 = new File(f4);
        try {
            AbstractC0822g.c(file);
            AbstractC0822g.c(file2);
            AbstractC0822g.c(file3);
        } catch (IOException e3) {
            throw new T0.H("Failed to clear persistence." + e3, T0.G.UNKNOWN);
        }
    }

    public static String n0(String str, Z0.f fVar) {
        try {
            return "firestore." + URLEncoder.encode(str, "utf-8") + "." + URLEncoder.encode(fVar.f2643a, "utf-8") + "." + URLEncoder.encode(fVar.f2644b, "utf-8");
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // p0.AbstractC0708h
    public final V A() {
        return this.f2298f;
    }

    @Override // p0.AbstractC0708h
    public final boolean D() {
        return this.f2304l;
    }

    @Override // p0.AbstractC0708h
    public final Object R(String str, d1.p pVar) {
        AbstractC0832d.s(1, "h", "Starting transaction: %s", str);
        this.f2303k.beginTransactionWithListener(this.f2302j);
        try {
            Object obj = pVar.get();
            this.f2303k.setTransactionSuccessful();
            return obj;
        } finally {
            this.f2303k.endTransaction();
        }
    }

    @Override // p0.AbstractC0708h
    public final void S(String str, Runnable runnable) {
        AbstractC0832d.s(1, "h", "Starting transaction: %s", str);
        this.f2303k.beginTransactionWithListener(this.f2302j);
        try {
            runnable.run();
            this.f2303k.setTransactionSuccessful();
        } finally {
            this.f2303k.endTransaction();
        }
    }

    @Override // p0.AbstractC0708h
    public final void T() {
        AbstractC0708h.B("SQLitePersistence shutdown without start!", this.f2304l, new Object[0]);
        this.f2304l = false;
        this.f2303k.close();
        this.f2303k = null;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, W0.x] */
    @Override // p0.AbstractC0708h
    public final void W() {
        boolean z3;
        boolean z4 = true;
        AbstractC0708h.B("SQLitePersistence double-started!", !this.f2304l, new Object[0]);
        this.f2304l = true;
        try {
            this.f2303k = this.d.getWritableDatabase();
            T t2 = this.f2298f;
            A1.b p02 = t2.f2314a.p0("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1");
            F f3 = new F(t2, 2);
            Cursor k02 = p02.k0();
            try {
                if (k02.moveToFirst()) {
                    f3.accept(k02);
                    k02.close();
                    z3 = true;
                } else {
                    k02.close();
                    z3 = false;
                }
                if (!z3) {
                    z4 = false;
                }
                AbstractC0708h.B("Missing target_globals entry", z4, new Object[0]);
                long j3 = t2.d;
                J j4 = this.f2301i;
                j4.getClass();
                ?? obj = new Object();
                obj.f1906a = j3;
                j4.f2287b = obj;
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteDatabaseLockedException e3) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e3);
        }
    }

    public final void o0(String str, Object... objArr) {
        this.f2303k.execSQL(str, objArr);
    }

    public final A1.b p0(String str) {
        return new A1.b(this.f2303k, str);
    }

    @Override // p0.AbstractC0708h
    public final InterfaceC0174a t() {
        return this.f2299g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Y0.b, java.lang.Object, A1.b] */
    @Override // p0.AbstractC0708h
    public final InterfaceC0175b u(U0.e eVar) {
        D1.i iVar = this.f2297e;
        ?? obj = new Object();
        obj.f5a = this;
        obj.f6b = iVar;
        String str = eVar.f1731a;
        if (str == null) {
            str = "";
        }
        obj.f7c = str;
        return obj;
    }

    @Override // p0.AbstractC0708h
    public final InterfaceC0179f v(U0.e eVar) {
        return new H(this, this.f2297e, eVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [O0.a, Y0.x, java.lang.Object] */
    @Override // p0.AbstractC0708h
    public final x w(U0.e eVar, InterfaceC0179f interfaceC0179f) {
        D1.i iVar = this.f2297e;
        ?? obj = new Object();
        obj.f1204c = this;
        obj.d = iVar;
        String str = eVar.f1731a;
        if (str == null) {
            str = "";
        }
        obj.f1203b = str;
        obj.f1206f = C0382E.u;
        obj.f1205e = interfaceC0179f;
        return obj;
    }

    @Override // p0.AbstractC0708h
    public final y x() {
        return new j1.c(this, 13);
    }

    @Override // p0.AbstractC0708h
    public final B y() {
        return this.f2301i;
    }

    @Override // p0.AbstractC0708h
    public final C z() {
        return this.f2300h;
    }
}
