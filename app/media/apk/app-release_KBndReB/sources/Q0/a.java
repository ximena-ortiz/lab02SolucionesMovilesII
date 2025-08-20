package Q0;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import k2.AbstractC0600c;
/* loaded from: classes.dex */
public class a implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1305a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f1306b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1307c;

    public a(Object[] array) {
        kotlin.jvm.internal.i.e(array, "array");
        this.f1307c = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1305a) {
            case 0:
                if (this.f1306b < ((b) this.f1307c).f1308a.length) {
                    return true;
                }
                return false;
            case 1:
                if (this.f1306b >= 0) {
                    return true;
                }
                return false;
            case 2:
                if (this.f1306b < ((AbstractC0600c) this.f1307c).f()) {
                    return true;
                }
                return false;
            default:
                if (this.f1306b < ((Object[]) this.f1307c).length) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1305a) {
            case 0:
                b bVar = (b) this.f1307c;
                Object[] objArr = bVar.f1308a;
                int i3 = this.f1306b;
                Object obj = objArr[i3];
                Object obj2 = bVar.f1309b[i3];
                this.f1306b = i3 + 1;
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            case 1:
                long j3 = ((k) this.f1307c).f1319a;
                int i4 = this.f1306b;
                Object obj3 = new Object();
                Math.pow(2.0d, i4);
                this.f1306b--;
                return obj3;
            case 2:
                if (hasNext()) {
                    int i5 = this.f1306b;
                    this.f1306b = i5 + 1;
                    return ((AbstractC0600c) this.f1307c).get(i5);
                }
                throw new NoSuchElementException();
            default:
                try {
                    int i6 = this.f1306b;
                    this.f1306b = i6 + 1;
                    return ((Object[]) this.f1307c)[i6];
                } catch (ArrayIndexOutOfBoundsException e3) {
                    this.f1306b--;
                    throw new NoSuchElementException(e3.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1305a) {
            case 0:
                throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
            case 1:
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(AbstractC0600c abstractC0600c) {
        this.f1307c = abstractC0600c;
    }

    public a(b bVar, int i3) {
        this.f1307c = bVar;
        this.f1306b = i3;
    }

    public a(k kVar) {
        this.f1307c = kVar;
        this.f1306b = kVar.f1320b - 1;
    }

    private final void a() {
    }
}
