package k2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class u extends n2.g implements u2.p {

    /* renamed from: b  reason: collision with root package name */
    public Object f5334b;

    /* renamed from: c  reason: collision with root package name */
    public Iterator f5335c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f5336e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f5337f;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Iterator f5338i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Iterator it, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.f5338i = it;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        u uVar = new u(this.f5338i, interfaceC0625d);
        uVar.f5337f = obj;
        return uVar;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create((z2.c) obj, (InterfaceC0625d) obj2)).invokeSuspend(j2.i.f5311a);
    }

    @Override // n2.a
    public final Object invokeSuspend(Object obj) {
        z2.c cVar;
        Iterator it;
        ArrayList arrayList;
        int i3;
        t tVar;
        z2.c cVar2;
        Object[] array;
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        int i4 = this.f5336e;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            tVar = (t) this.f5334b;
                            cVar2 = (z2.c) this.f5337f;
                            AbstractC0832d.B(obj);
                            tVar.g();
                        }
                    } else {
                        Iterator it2 = this.f5335c;
                        t tVar2 = (t) this.f5334b;
                        z2.c cVar3 = (z2.c) this.f5337f;
                        AbstractC0832d.B(obj);
                        tVar2.g();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int f3 = tVar2.f();
                            int i5 = tVar2.f5332b;
                            if (f3 != i5) {
                                int i6 = tVar2.f5333c;
                                int i7 = tVar2.d;
                                Object[] objArr = tVar2.f5331a;
                                objArr[(i6 + i7) % i5] = next;
                                tVar2.d = i7 + 1;
                                if (tVar2.f() == i5) {
                                    if (tVar2.d < 20) {
                                        int i8 = i5 + (i5 >> 1) + 1;
                                        if (i8 > 20) {
                                            i8 = 20;
                                        }
                                        if (tVar2.f5333c == 0) {
                                            array = Arrays.copyOf(objArr, i8);
                                            kotlin.jvm.internal.i.d(array, "copyOf(...)");
                                        } else {
                                            array = tVar2.toArray(new Object[i8]);
                                        }
                                        tVar2 = new t(array, tVar2.d);
                                    } else {
                                        ArrayList arrayList2 = new ArrayList(tVar2);
                                        this.f5337f = cVar3;
                                        this.f5334b = tVar2;
                                        this.f5335c = it2;
                                        this.f5336e = 3;
                                        cVar3.d(arrayList2, this);
                                        EnumC0635a enumC0635a2 = EnumC0635a.f5431a;
                                        return enumC0635a;
                                    }
                                }
                            } else {
                                throw new IllegalStateException("ring buffer is full");
                            }
                        }
                        tVar = tVar2;
                        cVar2 = cVar3;
                    }
                    if (tVar.d > 20) {
                        ArrayList arrayList3 = new ArrayList(tVar);
                        this.f5337f = cVar2;
                        this.f5334b = tVar;
                        this.f5335c = null;
                        this.f5336e = 4;
                        cVar2.d(arrayList3, this);
                        EnumC0635a enumC0635a3 = EnumC0635a.f5431a;
                        return enumC0635a;
                    }
                    if (!tVar.isEmpty()) {
                        this.f5337f = null;
                        this.f5334b = null;
                        this.f5335c = null;
                        this.f5336e = 5;
                        cVar2.d(tVar, this);
                        EnumC0635a enumC0635a4 = EnumC0635a.f5431a;
                        return enumC0635a;
                    }
                    return j2.i.f5311a;
                }
                AbstractC0832d.B(obj);
                return j2.i.f5311a;
            }
            i3 = this.d;
            it = this.f5335c;
            ArrayList arrayList4 = (ArrayList) this.f5334b;
            cVar = (z2.c) this.f5337f;
            AbstractC0832d.B(obj);
            arrayList = new ArrayList(20);
        } else {
            AbstractC0832d.B(obj);
            cVar = (z2.c) this.f5337f;
            it = this.f5338i;
            arrayList = new ArrayList(20);
            i3 = 0;
        }
        z2.c cVar4 = cVar;
        Iterator it3 = it;
        int i9 = i3;
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (i3 > 0) {
                i3--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.f5337f = cVar4;
                    this.f5334b = arrayList;
                    this.f5335c = it3;
                    this.d = i9;
                    this.f5336e = 1;
                    cVar4.d(arrayList, this);
                    EnumC0635a enumC0635a5 = EnumC0635a.f5431a;
                    return enumC0635a;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.f5337f = null;
            this.f5334b = null;
            this.f5335c = null;
            this.f5336e = 2;
            cVar4.d(arrayList, this);
            EnumC0635a enumC0635a6 = EnumC0635a.f5431a;
            return enumC0635a;
        }
        return j2.i.f5311a;
    }
}
