package h2;

import Y1.AbstractC0202g;
import Y1.AbstractC0203h;
import Y1.b0;
/* loaded from: classes.dex */
public final class r extends AbstractC0202g {

    /* renamed from: a  reason: collision with root package name */
    public final k f4871a;

    /* renamed from: b  reason: collision with root package name */
    public final r f4872b;

    public r(k kVar, r rVar) {
        this.f4871a = kVar;
        this.f4872b = rVar;
    }

    @Override // Y1.AbstractC0202g
    public final AbstractC0203h a(F0.b bVar, b0 b0Var) {
        r rVar = this.f4872b;
        if (rVar != null) {
            return new p(this, rVar.a(bVar, b0Var));
        }
        return new q(this);
    }
}
