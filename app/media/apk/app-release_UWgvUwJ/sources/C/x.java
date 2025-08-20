package c;

import android.os.Build;
import android.util.Log;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import k2.AbstractC0604g;
import k2.C0602e;
import y.AbstractComponentCallbacksC0856t;
import y.C0837B;
import y.C0838a;
import y.C0849l;
import y.J;
import y.P;
import y.T;
import y.U;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f3663a;

    /* renamed from: b  reason: collision with root package name */
    public final C0602e f3664b = new C0602e();

    /* renamed from: c  reason: collision with root package name */
    public C0837B f3665c;
    public final OnBackInvokedCallback d;

    /* renamed from: e  reason: collision with root package name */
    public OnBackInvokedDispatcher f3666e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3667f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3668g;

    public x(Runnable runnable) {
        OnBackInvokedCallback a3;
        this.f3663a = runnable;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            if (i3 >= 34) {
                a3 = t.f3656a.a(new p(this, 0), new p(this, 1), new q(this, 0), new q(this, 1));
            } else {
                a3 = r.f3652a.a(new q(this, 2));
            }
            this.d = a3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    public final void a() {
        ?? r22;
        C0837B c0837b = this.f3665c;
        if (c0837b == null) {
            C0602e c0602e = this.f3664b;
            c0602e.getClass();
            ListIterator listIterator = c0602e.listIterator(c0602e.f5322c);
            while (true) {
                if (listIterator.hasPrevious()) {
                    r22 = listIterator.previous();
                    if (((C0837B) r22).f5963a) {
                        break;
                    }
                } else {
                    r22 = 0;
                    break;
                }
            }
            c0837b = r22;
        }
        this.f3665c = null;
        if (c0837b != null) {
            boolean isLoggable = Log.isLoggable("FragmentManager", 3);
            J j3 = c0837b.d;
            if (isLoggable) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + j3);
            }
            j3.A(true);
            C0838a c0838a = j3.f5995h;
            C0837B c0837b2 = j3.f5996i;
            if (c0838a != null) {
                ArrayList arrayList = j3.f6000m;
                if (!arrayList.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(J.F(j3.f5995h));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            Iterator it2 = linkedHashSet.iterator();
                            if (it2.hasNext()) {
                                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) it2.next();
                                throw null;
                            }
                        } else {
                            throw new ClassCastException();
                        }
                    }
                }
                Iterator it3 = j3.f5995h.f6057a.iterator();
                while (it3.hasNext()) {
                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = ((P) it3.next()).f6043b;
                    if (abstractComponentCallbacksC0856t2 != null) {
                        abstractComponentCallbacksC0856t2.f6162m = false;
                    }
                }
                Iterator it4 = j3.f(new ArrayList(Collections.singletonList(j3.f5995h)), 0, 1).iterator();
                while (it4.hasNext()) {
                    C0849l c0849l = (C0849l) it4.next();
                    c0849l.getClass();
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    ArrayList<U> operations = c0849l.f6104c;
                    c0849l.f(operations);
                    c0849l.getClass();
                    kotlin.jvm.internal.i.e(operations, "operations");
                    ArrayList arrayList2 = new ArrayList();
                    for (U u : operations) {
                        u.getClass();
                        k2.m.T(arrayList2, null);
                    }
                    List Z2 = AbstractC0604g.Z(AbstractC0604g.c0(arrayList2));
                    int size = Z2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ((T) Z2.get(i3)).a(c0849l.f6102a);
                    }
                    int size2 = operations.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        c0849l.a((U) operations.get(i4));
                    }
                    List Z3 = AbstractC0604g.Z(operations);
                    if (Z3.size() > 0) {
                        ((U) Z3.get(0)).getClass();
                        throw null;
                    }
                }
                j3.f5995h = null;
                j3.e0();
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + c0837b2.f5963a + " for  FragmentManager " + j3);
                    return;
                }
                return;
            } else if (c0837b2.f5963a) {
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                j3.Q();
                return;
            } else {
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                j3.f5994g.a();
                return;
            }
        }
        this.f3663a.run();
    }

    public final void b(boolean z3) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f3666e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher != null && onBackInvokedCallback != null) {
            r rVar = r.f3652a;
            if (z3 && !this.f3667f) {
                rVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f3667f = true;
            } else if (!z3 && this.f3667f) {
                rVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f3667f = false;
            }
        }
    }

    public final void c() {
        boolean z3 = this.f3668g;
        C0602e c0602e = this.f3664b;
        boolean z4 = false;
        if (!(c0602e instanceof Collection) || !c0602e.isEmpty()) {
            Iterator<E> it = c0602e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C0837B) it.next()).f5963a) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f3668g = z4;
        if (z4 != z3 && Build.VERSION.SDK_INT >= 33) {
            b(z4);
        }
    }
}
