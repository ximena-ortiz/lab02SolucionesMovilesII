package Y0;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import c1.C0402t;
import c1.EnumC0389g;
import d1.C0514f;
import d1.InterfaceC0517i;
import java.util.ArrayList;
import java.util.HashMap;
import l1.C0621g;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final /* synthetic */ class G implements InterfaceC0517i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2272c;

    public /* synthetic */ G(int i3, Object obj, Object obj2) {
        this.f2270a = i3;
        this.f2271b = obj;
        this.f2272c = obj2;
    }

    @Override // d1.InterfaceC0517i
    public final void accept(Object obj) {
        Z0.c cVar;
        switch (this.f2270a) {
            case 0:
                HashMap hashMap = (HashMap) this.f2272c;
                Cursor cursor = (Cursor) obj;
                H h3 = (H) this.f2271b;
                h3.getClass();
                try {
                    int i3 = cursor.getInt(0);
                    String string = cursor.getString(1);
                    D1.i iVar = h3.f2275b;
                    C0621g z3 = C0621g.z(cursor.getBlob(2));
                    iVar.getClass();
                    ArrayList h4 = D1.i.h(z3);
                    if (hashMap.containsKey(Integer.valueOf(i3))) {
                        cVar = (Z0.c) hashMap.get(Integer.valueOf(i3));
                    } else {
                        cVar = Z0.a.f2629e;
                    }
                    h3.q(new Z0.a(i3, string, h4, cVar));
                    return;
                } catch (com.google.protobuf.Q e3) {
                    AbstractC0708h.r("Failed to decode index: " + e3, new Object[0]);
                    throw null;
                }
            case 1:
                Z0.m mVar = (Z0.m) obj;
                if (((d0.j) this.f2271b).o(mVar)) {
                    String f3 = mVar.f();
                    SQLiteStatement sQLiteStatement = (SQLiteStatement) this.f2272c;
                    sQLiteStatement.clearBindings();
                    sQLiteStatement.bindString(1, f3);
                    sQLiteStatement.bindString(2, n1.C.p((Z0.m) mVar.k()));
                    sQLiteStatement.execute();
                    return;
                }
                return;
            default:
                C0402t c0402t = (C0402t) this.f2271b;
                c0402t.getClass();
                ((C0514f) this.f2272c).a(new E.g(28, c0402t, (EnumC0389g) obj));
                return;
        }
    }
}
