package Y0;

import android.database.Cursor;
import d1.InterfaceC0517i;
import java.util.HashMap;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final /* synthetic */ class F implements InterfaceC0517i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2268a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2269b;

    public /* synthetic */ F(Object obj, int i3) {
        this.f2268a = i3;
        this.f2269b = obj;
    }

    @Override // d1.InterfaceC0517i
    public final void accept(Object obj) {
        Object obj2 = this.f2269b;
        switch (this.f2268a) {
            case 0:
                Cursor cursor = (Cursor) obj;
                ((HashMap) obj2).put(Integer.valueOf(cursor.getInt(0)), new Z0.c(cursor.getLong(1), new Z0.b(new Z0.n(new J0.q(cursor.getInt(3), cursor.getLong(2))), new Z0.h(n1.C.m(cursor.getString(4))), cursor.getInt(5))));
                return;
            case 1:
                Boolean[] boolArr = (Boolean[]) obj2;
                try {
                    if ("BUILD_OVERLAYS".equals(((Cursor) obj).getString(0))) {
                        boolArr[0] = Boolean.TRUE;
                        return;
                    }
                    return;
                } catch (IllegalArgumentException e3) {
                    AbstractC0708h.r("SQLitePersistence.DataMigration failed to parse: %s", e3);
                    throw null;
                }
            default:
                Cursor cursor2 = (Cursor) obj;
                T t2 = (T) obj2;
                t2.getClass();
                t2.f2316c = cursor2.getInt(0);
                t2.d = cursor2.getInt(1);
                t2.f2317e = new Z0.n(new J0.q(cursor2.getInt(3), cursor2.getLong(2)));
                t2.f2318f = cursor2.getLong(4);
                return;
        }
    }
}
