package a2;

import Y1.C0197b;
import Y1.C0219y;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: a2.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0322z {

    /* renamed from: a  reason: collision with root package name */
    public String f3338a;

    /* renamed from: b  reason: collision with root package name */
    public C0197b f3339b;

    /* renamed from: c  reason: collision with root package name */
    public C0219y f3340c;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0322z)) {
            return false;
        }
        C0322z c0322z = (C0322z) obj;
        if (!this.f3338a.equals(c0322z.f3338a) || !this.f3339b.equals(c0322z.f3339b) || !AbstractC0822g.e(null, null) || !AbstractC0822g.e(this.f3340c, c0322z.f3340c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3338a, this.f3339b, null, this.f3340c});
    }
}
