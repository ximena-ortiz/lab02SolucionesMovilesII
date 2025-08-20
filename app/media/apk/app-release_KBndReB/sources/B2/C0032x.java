package B2;

import l2.InterfaceC0628g;
import l2.InterfaceC0630i;
/* renamed from: B2.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0032x extends kotlin.jvm.internal.j implements u2.p {

    /* renamed from: b  reason: collision with root package name */
    public static final C0032x f176b = new C0032x(2, 0);

    /* renamed from: c  reason: collision with root package name */
    public static final C0032x f177c = new C0032x(2, 1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f178a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0032x(int i3, int i4) {
        super(i3);
        this.f178a = i4;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f178a) {
            case 0:
                return ((InterfaceC0630i) obj).plus((InterfaceC0628g) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                InterfaceC0628g interfaceC0628g = (InterfaceC0628g) obj2;
                return bool;
            default:
                return ((InterfaceC0630i) obj).plus((InterfaceC0628g) obj2);
        }
    }
}
