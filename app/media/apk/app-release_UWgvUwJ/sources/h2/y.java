package h2;

import Y1.AbstractC0200e;
import Y1.N;
import Y1.O;
import Y1.f0;
import java.util.Map;
/* loaded from: classes.dex */
public final class y extends O {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f4899a = 0;

    @Override // Y1.O
    public String a() {
        return "round_robin";
    }

    @Override // Y1.O
    public int b() {
        return 5;
    }

    @Override // Y1.O
    public boolean c() {
        return true;
    }

    @Override // Y1.O
    public final N d(AbstractC0200e abstractC0200e) {
        return new x(abstractC0200e);
    }

    @Override // Y1.O
    public f0 e(Map map) {
        return new f0("no service config");
    }
}
