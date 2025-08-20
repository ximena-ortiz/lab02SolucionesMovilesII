package x2;

import java.util.Iterator;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class d implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final int f5955a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5956b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5957c;

    public d(int i3, int i4, int i5) {
        if (i5 != 0) {
            if (i5 != Integer.MIN_VALUE) {
                this.f5955a = i3;
                this.f5956b = AbstractC0644a.r(i3, i4, i5);
                this.f5957c = i5;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new e(this.f5955a, this.f5956b, this.f5957c);
    }
}
