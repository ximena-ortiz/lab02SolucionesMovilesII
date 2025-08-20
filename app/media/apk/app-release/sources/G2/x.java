package G2;

import B2.A0;
import l2.InterfaceC0628g;
/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.j implements u2.p {

    /* renamed from: b  reason: collision with root package name */
    public static final x f675b = new x(2, 0);

    /* renamed from: c  reason: collision with root package name */
    public static final x f676c = new x(2, 1);
    public static final x d = new x(2, 2);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f677a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i3, int i4) {
        super(i3);
        this.f677a = i4;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        Integer num;
        int i3;
        switch (this.f677a) {
            case 0:
                InterfaceC0628g interfaceC0628g = (InterfaceC0628g) obj2;
                if (interfaceC0628g instanceof A0) {
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        i3 = num.intValue();
                    } else {
                        i3 = 1;
                    }
                    if (i3 == 0) {
                        return interfaceC0628g;
                    }
                    return Integer.valueOf(i3 + 1);
                }
                return obj;
            case 1:
                A0 a02 = (A0) obj;
                InterfaceC0628g interfaceC0628g2 = (InterfaceC0628g) obj2;
                if (a02 == null) {
                    if (interfaceC0628g2 instanceof A0) {
                        return (A0) interfaceC0628g2;
                    }
                    return null;
                }
                return a02;
            default:
                InterfaceC0628g interfaceC0628g3 = (InterfaceC0628g) obj2;
                return (z) obj;
        }
    }
}
