package E2;

import B2.InterfaceC0011e0;
import m2.EnumC0635a;
/* loaded from: classes.dex */
public final class f extends n2.c {

    /* renamed from: a  reason: collision with root package name */
    public g f539a;

    /* renamed from: b  reason: collision with root package name */
    public d f540b;

    /* renamed from: c  reason: collision with root package name */
    public i f541c;
    public InterfaceC0011e0 d;

    /* renamed from: e  reason: collision with root package name */
    public Object f542e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f543f;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ g f544i;

    /* renamed from: j  reason: collision with root package name */
    public int f545j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, n2.c cVar) {
        super(cVar);
        this.f544i = gVar;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        this.f543f = obj;
        this.f545j |= Integer.MIN_VALUE;
        this.f544i.a(null, this);
        return EnumC0635a.f5431a;
    }
}
