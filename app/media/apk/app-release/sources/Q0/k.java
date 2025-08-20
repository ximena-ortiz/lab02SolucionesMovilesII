package Q0;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class k implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final long f1319a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1320b;

    public k(int i3) {
        int i4 = i3 + 1;
        int floor = (int) Math.floor(Math.log(i4) / Math.log(2.0d));
        this.f1320b = floor;
        this.f1319a = (((long) Math.pow(2.0d, floor)) - 1) & i4;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a(this);
    }
}
