package E2;

import D2.q;
/* loaded from: classes.dex */
public final class a extends n2.c {

    /* renamed from: a  reason: collision with root package name */
    public q f527a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f529c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, n2.c cVar) {
        super(cVar);
        this.f529c = bVar;
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        this.f528b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.f529c.b(null, this);
    }
}
