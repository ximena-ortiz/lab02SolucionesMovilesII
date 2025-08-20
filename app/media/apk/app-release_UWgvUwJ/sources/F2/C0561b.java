package f2;

import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import x0.AbstractC0832d;
/* renamed from: f2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0561b {
    public static final ThreadLocal d = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0487o0 f4789a;

    /* renamed from: b  reason: collision with root package name */
    public final G f4790b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4791c;

    public C0561b(G g3) {
        AbstractC0832d.h(g3, "defaultInstance cannot be null");
        this.f4790b = g3;
        this.f4789a = (InterfaceC0487o0) g3.j(7);
        this.f4791c = -1;
    }
}
