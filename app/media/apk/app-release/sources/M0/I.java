package M0;

import com.google.firebase.auth.FirebaseAuthRegistrar;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final /* synthetic */ class I implements O0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f956a;

    /* renamed from: b  reason: collision with root package name */
    public Object f957b;

    /* renamed from: c  reason: collision with root package name */
    public Object f958c;
    public Object d;

    /* renamed from: g  reason: collision with root package name */
    public Object f959g;

    /* renamed from: h  reason: collision with root package name */
    public Object f960h;

    public /* synthetic */ I(int i3) {
        this.f956a = i3;
    }

    @Override // O0.e
    public Object c(N0.w wVar) {
        return FirebaseAuthRegistrar.lambda$getComponents$0((O0.r) this.f957b, (O0.r) this.f958c, (O0.r) this.d, (O0.r) this.f959g, (O0.r) this.f960h, wVar);
    }

    public String toString() {
        switch (this.f956a) {
            case 3:
                return "RemoteEvent{snapshotVersion=" + ((Z0.n) this.f957b) + ", targetChanges=" + ((Map) this.f958c) + ", targetMismatches=" + ((Map) this.d) + ", documentUpdates=" + ((Map) this.f959g) + ", resolvedLimboDocuments=" + ((Set) this.f960h) + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ I(Object obj, Object obj2, Object obj3, Object obj4, Iterable iterable, int i3) {
        this.f956a = i3;
        this.f957b = obj;
        this.f958c = obj2;
        this.d = obj3;
        this.f959g = obj4;
        this.f960h = iterable;
    }
}
