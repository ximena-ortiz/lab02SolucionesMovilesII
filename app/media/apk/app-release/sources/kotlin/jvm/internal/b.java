package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class b implements y2.b, Serializable {
    public static final Object NO_RECEIVER = a.f5343a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient y2.b reflected;
    private final String signature;

    public b(Object obj, Class cls, String str, String str2, boolean z3) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z3;
    }

    @Override // y2.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // y2.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public y2.b compute() {
        y2.b bVar = this.reflected;
        if (bVar == null) {
            y2.b computeReflected = computeReflected();
            this.reflected = computeReflected;
            return computeReflected;
        }
        return bVar;
    }

    public abstract y2.b computeReflected();

    @Override // y2.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // y2.b
    public String getName() {
        return this.name;
    }

    public y2.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            o.f5351a.getClass();
            return new k(cls);
        }
        return o.a(cls);
    }

    @Override // y2.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract y2.b getReflected();

    @Override // y2.b
    public y2.h getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // y2.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // y2.b
    public y2.i getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // y2.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // y2.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // y2.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
