package l2;

import u2.p;
/* renamed from: l2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0623b extends kotlin.jvm.internal.j implements p {

    /* renamed from: b  reason: collision with root package name */
    public static final C0623b f5420b = new C0623b(2, 0);

    /* renamed from: c  reason: collision with root package name */
    public static final C0623b f5421c = new C0623b(2, 1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5422a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0623b(int i3, int i4) {
        super(i3);
        this.f5422a = i4;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        C0624c c0624c;
        switch (this.f5422a) {
            case 0:
                String acc = (String) obj;
                InterfaceC0628g element = (InterfaceC0628g) obj2;
                kotlin.jvm.internal.i.e(acc, "acc");
                kotlin.jvm.internal.i.e(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            default:
                InterfaceC0630i acc2 = (InterfaceC0630i) obj;
                InterfaceC0628g element2 = (InterfaceC0628g) obj2;
                kotlin.jvm.internal.i.e(acc2, "acc");
                kotlin.jvm.internal.i.e(element2, "element");
                InterfaceC0630i minusKey = acc2.minusKey(element2.getKey());
                C0631j c0631j = C0631j.f5426a;
                if (minusKey != c0631j) {
                    C0626e c0626e = C0626e.f5425a;
                    InterfaceC0627f interfaceC0627f = (InterfaceC0627f) minusKey.get(c0626e);
                    if (interfaceC0627f == null) {
                        c0624c = new C0624c(minusKey, element2);
                    } else {
                        InterfaceC0630i minusKey2 = minusKey.minusKey(c0626e);
                        if (minusKey2 == c0631j) {
                            return new C0624c(element2, interfaceC0627f);
                        }
                        c0624c = new C0624c(new C0624c(minusKey2, element2), interfaceC0627f);
                    }
                    return c0624c;
                }
                return element2;
        }
    }
}
