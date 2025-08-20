package i;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map;
import java.util.Set;
/* renamed from: i.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0576b extends k implements Map {

    /* renamed from: j  reason: collision with root package name */
    public C0575a f4904j;

    public C0576b(int i3) {
        if (i3 == 0) {
            this.f4932a = d.f4914a;
            this.f4933b = d.f4915b;
        } else {
            a(i3);
        }
        this.f4934c = 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f4904j == null) {
            this.f4904j = new C0575a(this, 0);
        }
        C0575a c0575a = this.f4904j;
        if (c0575a.f4900a == null) {
            c0575a.f4900a = new h(c0575a, 0);
        }
        return c0575a.f4900a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f4904j == null) {
            this.f4904j = new C0575a(this, 0);
        }
        C0575a c0575a = this.f4904j;
        if (c0575a.f4901b == null) {
            c0575a.f4901b = new h(c0575a, 1);
        }
        return c0575a.f4901b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f4934c;
        int i3 = this.f4934c;
        int[] iArr = this.f4932a;
        if (iArr.length < size) {
            Object[] objArr = this.f4933b;
            a(size);
            if (this.f4934c > 0) {
                System.arraycopy(iArr, 0, this.f4932a, 0, i3);
                System.arraycopy(objArr, 0, this.f4933b, 0, i3 << 1);
            }
            k.b(iArr, objArr, i3);
        }
        if (this.f4934c == i3) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f4904j == null) {
            this.f4904j = new C0575a(this, 0);
        }
        C0575a c0575a = this.f4904j;
        if (c0575a.f4902c == null) {
            c0575a.f4902c = new j(c0575a);
        }
        return c0575a.f4902c;
    }
}
