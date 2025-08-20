package x2;

import java.util.Iterator;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class a implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final char f5949a;

    /* renamed from: b  reason: collision with root package name */
    public final char f5950b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5951c = 1;

    public a(char c3, char c4) {
        this.f5949a = c3;
        this.f5950b = (char) AbstractC0644a.r(c3, c4, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f5949a, this.f5950b, this.f5951c);
    }
}
