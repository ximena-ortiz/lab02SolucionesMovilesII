package kotlin.jvm.internal;

import java.io.Serializable;
/* loaded from: classes.dex */
public abstract class j implements f, Serializable {
    private final int arity;

    public j(int i3) {
        this.arity = i3;
    }

    @Override // kotlin.jvm.internal.f
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        o.f5351a.getClass();
        String a3 = p.a(this);
        i.d(a3, "renderLambdaToString(...)");
        return a3;
    }
}
