package S1;

import java.util.ArrayList;
import y.V;
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public int f1546a;

    /* renamed from: b  reason: collision with root package name */
    public r f1547b;

    /* renamed from: c  reason: collision with root package name */
    public Long f1548c;
    public Long d;

    public final ArrayList a() {
        Integer valueOf;
        ArrayList arrayList = new ArrayList(4);
        int i3 = this.f1546a;
        ArrayList arrayList2 = null;
        if (i3 == 0) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(V.g(i3));
        }
        arrayList.add(valueOf);
        r rVar = this.f1547b;
        if (rVar != null) {
            arrayList2 = rVar.b();
        }
        arrayList.add(arrayList2);
        arrayList.add(this.f1548c);
        arrayList.add(this.d);
        return arrayList;
    }
}
