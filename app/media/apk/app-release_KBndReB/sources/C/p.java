package c;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k2.AbstractC0604g;
import k2.C0602e;
import y.C0837B;
import y.C0849l;
import y.I;
import y.J;
import y.T;
import y.U;
/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.j implements u2.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3648a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x f3649b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(x xVar, int i3) {
        super(1);
        this.f3648a = i3;
        this.f3649b = xVar;
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f3648a) {
            case 0:
                kotlin.jvm.internal.i.e((C0369b) obj, "backEvent");
                x xVar = this.f3649b;
                C0602e c0602e = xVar.f3664b;
                c0602e.getClass();
                ListIterator listIterator = c0602e.listIterator(c0602e.f5322c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((C0837B) obj2).f5963a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0837B c0837b = (C0837B) obj2;
                xVar.f3665c = c0837b;
                if (c0837b != null) {
                    boolean isLoggable = Log.isLoggable("FragmentManager", 3);
                    J j3 = c0837b.d;
                    if (isLoggable) {
                        Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + j3);
                    }
                    j3.x();
                    j3.y(new I(j3), false);
                }
                return j2.i.f5311a;
            default:
                C0369b backEvent = (C0369b) obj;
                kotlin.jvm.internal.i.e(backEvent, "backEvent");
                x xVar2 = this.f3649b;
                C0837B c0837b2 = xVar2.f3665c;
                if (c0837b2 == null) {
                    C0602e c0602e2 = xVar2.f3664b;
                    c0602e2.getClass();
                    ListIterator listIterator2 = c0602e2.listIterator(c0602e2.f5322c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((C0837B) obj3).f5963a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    c0837b2 = (C0837B) obj3;
                }
                if (c0837b2 != null) {
                    boolean isLoggable2 = Log.isLoggable("FragmentManager", 2);
                    J j4 = c0837b2.d;
                    if (isLoggable2) {
                        Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + j4);
                    }
                    if (j4.f5995h != null) {
                        Iterator it = j4.f(new ArrayList(Collections.singletonList(j4.f5995h)), 0, 1).iterator();
                        while (it.hasNext()) {
                            C0849l c0849l = (C0849l) it.next();
                            c0849l.getClass();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f3603c);
                            }
                            ArrayList arrayList = c0849l.f6104c;
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                ((U) it2.next()).getClass();
                                k2.m.T(arrayList2, null);
                            }
                            List Z2 = AbstractC0604g.Z(AbstractC0604g.c0(arrayList2));
                            int size = Z2.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                ((T) Z2.get(i3)).b(backEvent, c0849l.f6102a);
                            }
                        }
                        Iterator it3 = j4.f6000m.iterator();
                        if (it3.hasNext()) {
                            it3.next().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                return j2.i.f5311a;
        }
    }
}
