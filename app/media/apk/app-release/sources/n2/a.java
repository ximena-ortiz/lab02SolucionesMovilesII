package n2;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class a implements InterfaceC0625d, d, Serializable {
    private final InterfaceC0625d completion;

    public a(InterfaceC0625d interfaceC0625d) {
        this.completion = interfaceC0625d;
    }

    public InterfaceC0625d create(InterfaceC0625d completion) {
        i.e(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // n2.d
    public d getCallerFrame() {
        InterfaceC0625d interfaceC0625d = this.completion;
        if (interfaceC0625d instanceof d) {
            return (d) interfaceC0625d;
        }
        return null;
    }

    public final InterfaceC0625d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i3;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Integer num;
        int i4;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v3 = eVar.v();
        if (v3 <= 1) {
            int i5 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj4 = declaredField.get(this);
                if (obj4 instanceof Integer) {
                    num = (Integer) obj4;
                } else {
                    num = null;
                }
                if (num != null) {
                    i4 = num.intValue();
                } else {
                    i4 = 0;
                }
                i3 = i4 - 1;
            } catch (Exception unused) {
                i3 = -1;
            }
            if (i3 >= 0) {
                i5 = eVar.l()[i3];
            }
            A1.b bVar = f.f5526b;
            A1.b bVar2 = f.f5525a;
            if (bVar == null) {
                try {
                    A1.b bVar3 = new A1.b(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    f.f5526b = bVar3;
                    bVar = bVar3;
                } catch (Exception unused2) {
                    f.f5526b = bVar2;
                    bVar = bVar2;
                }
            }
            if (bVar != bVar2) {
                Method method = (Method) bVar.f5a;
                if (method != null) {
                    obj = method.invoke(getClass(), null);
                } else {
                    obj = null;
                }
                if (obj != null) {
                    Method method2 = (Method) bVar.f6b;
                    if (method2 != null) {
                        obj2 = method2.invoke(obj, null);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        Method method3 = (Method) bVar.f7c;
                        if (method3 != null) {
                            obj3 = method3.invoke(obj2, null);
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof String) {
                            str2 = obj3;
                        }
                    }
                }
            }
            if (str2 == null) {
                str = eVar.c();
            } else {
                str = str2 + '/' + eVar.c();
            }
            return new StackTraceElement(str, eVar.m(), eVar.f(), i5);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v3 + ". Please update the Kotlin standard library.").toString());
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        InterfaceC0625d interfaceC0625d = this;
        while (true) {
            a aVar = (a) interfaceC0625d;
            InterfaceC0625d interfaceC0625d2 = aVar.completion;
            i.b(interfaceC0625d2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == EnumC0635a.f5431a) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC0832d.n(th);
            }
            aVar.releaseIntercepted();
            if (interfaceC0625d2 instanceof a) {
                interfaceC0625d = interfaceC0625d2;
            } else {
                interfaceC0625d2.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC0625d create(Object obj, InterfaceC0625d completion) {
        i.e(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
