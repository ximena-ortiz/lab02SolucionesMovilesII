package z2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.i;
import l2.C0631j;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import n2.g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class c implements Iterator, InterfaceC0625d {

    /* renamed from: a  reason: collision with root package name */
    public int f6307a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6308b;

    /* renamed from: c  reason: collision with root package name */
    public InterfaceC0625d f6309c;

    public final RuntimeException c() {
        int i3 = this.f6307a;
        if (i3 != 4) {
            if (i3 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f6307a);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    public final void d(Object obj, g gVar) {
        this.f6308b = obj;
        this.f6307a = 3;
        this.f6309c = gVar;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return C0631j.f5426a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3;
        while (true) {
            i3 = this.f6307a;
            if (i3 != 0) {
                break;
            }
            this.f6307a = 5;
            InterfaceC0625d interfaceC0625d = this.f6309c;
            i.b(interfaceC0625d);
            this.f6309c = null;
            interfaceC0625d.resumeWith(j2.i.f5311a);
        }
        if (i3 != 1) {
            if (i3 == 2 || i3 == 3) {
                return true;
            }
            if (i3 == 4) {
                return false;
            }
            throw c();
        }
        i.b(null);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f6307a;
        if (i3 != 0 && i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    this.f6307a = 0;
                    Object obj = this.f6308b;
                    this.f6308b = null;
                    return obj;
                }
                throw c();
            }
            this.f6307a = 1;
            i.b(null);
            throw null;
        } else if (hasNext()) {
            return next();
        } else {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        AbstractC0832d.B(obj);
        this.f6307a = 4;
    }
}
