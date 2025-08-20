package Y0;

import android.database.Cursor;
import android.util.SparseArray;
import d1.InterfaceC0517i;
import java.util.ArrayList;
import java.util.HashSet;
/* loaded from: classes.dex */
public final /* synthetic */ class K implements InterfaceC0517i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2290a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2291b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Cloneable f2292c;
    public final /* synthetic */ Object d;

    public /* synthetic */ K(Object obj, Cloneable cloneable, Object obj2, int i3) {
        this.f2290a = i3;
        this.f2291b = obj;
        this.f2292c = cloneable;
        this.d = obj2;
    }

    @Override // d1.InterfaceC0517i
    public final void accept(Object obj) {
        Object obj2 = this.d;
        Cloneable cloneable = this.f2292c;
        Object obj3 = this.f2291b;
        Cursor cursor = (Cursor) obj;
        switch (this.f2290a) {
            case 0:
                O0.a aVar = (O0.a) obj3;
                aVar.getClass();
                int i3 = cursor.getInt(0);
                HashSet hashSet = (HashSet) cloneable;
                if (!hashSet.contains(Integer.valueOf(i3))) {
                    hashSet.add(Integer.valueOf(i3));
                    ((ArrayList) obj2).add(aVar.n(cursor.getBlob(1), i3));
                    return;
                }
                return;
            default:
                T t2 = (T) obj3;
                t2.getClass();
                int i4 = cursor.getInt(0);
                if (((SparseArray) cloneable).get(i4) == null) {
                    t2.h(i4);
                    t2.f2314a.o0("DELETE FROM targets WHERE target_id = ?", Integer.valueOf(i4));
                    t2.f2318f--;
                    int[] iArr = (int[]) obj2;
                    iArr[0] = iArr[0] + 1;
                    return;
                }
                return;
        }
    }
}
