package z2;

import B2.n0;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class e implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6310a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f6311b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f6310a = i3;
        this.f6311b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Iterator, z2.c, java.lang.Object, l2.d] */
    @Override // z2.b
    public final Iterator iterator() {
        switch (this.f6310a) {
            case 0:
                ?? obj = new Object();
                obj.f6309c = ((n0) this.f6311b).create(obj, obj);
                return obj;
            default:
                return (Iterator) this.f6311b;
        }
    }
}
