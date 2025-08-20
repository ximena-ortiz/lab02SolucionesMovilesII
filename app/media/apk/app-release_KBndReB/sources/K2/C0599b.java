package k2;

import C1.AbstractC0046i;
import java.util.RandomAccess;
/* renamed from: k2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0599b extends AbstractC0600c implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0600c f5315a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5316b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5317c;

    public C0599b(AbstractC0600c list, int i3, int i4) {
        kotlin.jvm.internal.i.e(list, "list");
        this.f5315a = list;
        this.f5316b = i3;
        int f3 = list.f();
        if (i3 >= 0 && i4 <= f3) {
            if (i3 <= i4) {
                this.f5317c = i4 - i3;
                return;
            }
            throw new IllegalArgumentException(AbstractC0046i.d("fromIndex: ", i3, i4, " > toIndex: "));
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i3 + ", toIndex: " + i4 + ", size: " + f3);
    }

    @Override // k2.AbstractC0600c
    public final int f() {
        return this.f5317c;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        int i4 = this.f5317c;
        if (i3 >= 0 && i3 < i4) {
            return this.f5315a.get(this.f5316b + i3);
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i4, ", size: "));
    }
}
