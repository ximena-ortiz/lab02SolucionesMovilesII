package y;

import W1.C0173z;
import a.AbstractC0221a;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import com.example.ubicacion_amigos.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import k2.AbstractC0604g;
/* renamed from: y.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0849l {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f6102a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6103b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6104c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6105e;

    public C0849l(ViewGroup container) {
        kotlin.jvm.internal.i.e(container, "container");
        this.f6102a = container;
        this.f6103b = new ArrayList();
        this.f6104c = new ArrayList();
    }

    public static final C0849l e(ViewGroup container, J fragmentManager) {
        kotlin.jvm.internal.i.e(container, "container");
        kotlin.jvm.internal.i.e(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.i.d(fragmentManager.I(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0849l) {
            return (C0849l) tag;
        }
        C0849l c0849l = new C0849l(container);
        container.setTag(R.id.special_effects_controller_view_tag, c0849l);
        return c0849l;
    }

    public final void a(U operation) {
        kotlin.jvm.internal.i.e(operation, "operation");
        if (!operation.f6054b) {
            return;
        }
        throw null;
    }

    public final void b(ArrayList arrayList, boolean z3) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            if (!listIterator.hasPrevious()) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Executing operations from " + ((Object) null) + " to " + ((Object) null));
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (!arrayList.isEmpty()) {
                    ((U) arrayList.get(arrayList.size() - 1)).getClass();
                    Iterator it2 = arrayList.iterator();
                    if (!it2.hasNext()) {
                        Iterator it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            U u = (U) it3.next();
                            arrayList2.add(new C0843f(u, z3));
                            new AbstractC0221a(u);
                            u.getClass();
                            if (z3) {
                                throw null;
                            }
                            throw null;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            Object next = it4.next();
                            if (!((C0848k) next).p()) {
                                arrayList4.add(next);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it5 = arrayList4.iterator();
                        while (it5.hasNext()) {
                            ((C0848k) it5.next()).getClass();
                        }
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            ((C0848k) it6.next()).getClass();
                        }
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        Iterator it7 = arrayList2.iterator();
                        if (!it7.hasNext()) {
                            arrayList7.isEmpty();
                            Iterator it8 = arrayList2.iterator();
                            while (it8.hasNext()) {
                                C0843f c0843f = (C0843f) it8.next();
                                Context context = this.f6102a.getContext();
                                c0843f.getClass();
                                kotlin.jvm.internal.i.d(context, "context");
                                C0173z M = c0843f.M(context);
                                if (M != null) {
                                    if (((AnimatorSet) M.f2208c) == null) {
                                        arrayList6.add(c0843f);
                                    } else {
                                        throw null;
                                    }
                                }
                            }
                            Iterator it9 = arrayList6.iterator();
                            if (!it9.hasNext()) {
                                return;
                            }
                            ((C0843f) it9.next()).getClass();
                            throw null;
                        }
                        ((C0843f) it7.next()).getClass();
                        throw null;
                    }
                    ((U) it2.next()).getClass();
                    throw null;
                }
                throw new NoSuchElementException("List is empty.");
            }
            ((U) listIterator.previous()).getClass();
            throw null;
        }
        ((U) it.next()).getClass();
        throw null;
    }

    public final void c() {
        if (this.f6105e) {
            return;
        }
        if (!this.f6102a.isAttachedToWindow()) {
            d();
            this.d = false;
            return;
        }
        synchronized (this.f6103b) {
            try {
                if (this.f6103b.isEmpty()) {
                    ArrayList b02 = AbstractC0604g.b0(this.f6104c);
                    this.f6104c.clear();
                    Iterator it = b02.iterator();
                    while (it.hasNext()) {
                        U u = (U) it.next();
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + u + " with no incoming pendingOperations");
                        }
                        ViewGroup container = this.f6102a;
                        u.getClass();
                        kotlin.jvm.internal.i.e(container, "container");
                        u.a(container);
                        this.f6104c.add(u);
                    }
                } else {
                    ArrayList b03 = AbstractC0604g.b0(this.f6104c);
                    this.f6104c.clear();
                    Iterator it2 = b03.iterator();
                    if (it2.hasNext()) {
                        U u3 = (U) it2.next();
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + u3);
                        }
                        u3.getClass();
                        throw null;
                    }
                    g();
                    ArrayList b04 = AbstractC0604g.b0(this.f6103b);
                    if (b04.isEmpty()) {
                        return;
                    }
                    this.f6103b.clear();
                    this.f6104c.addAll(b04);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(b04, this.d);
                    Iterator it3 = b04.iterator();
                    if (!it3.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it4 = b04.iterator();
                        while (it4.hasNext()) {
                            ((U) it4.next()).getClass();
                            k2.m.T(arrayList, null);
                        }
                        if (!arrayList.isEmpty()) {
                            f(b04);
                            int size = b04.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                a((U) b04.get(i3));
                            }
                        }
                        this.d = false;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                        }
                    } else {
                        ((U) it3.next()).getClass();
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        String str;
        String str2;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f6102a.isAttachedToWindow();
        synchronized (this.f6103b) {
            try {
                g();
                f(this.f6103b);
                Iterator it = AbstractC0604g.b0(this.f6104c).iterator();
                while (it.hasNext()) {
                    U u = (U) it.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f6102a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + u);
                    }
                    u.a(this.f6102a);
                }
                Iterator it2 = AbstractC0604g.b0(this.f6103b).iterator();
                while (it2.hasNext()) {
                    U u3 = (U) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f6102a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + u3);
                    }
                    u3.a(this.f6102a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            U u = (U) arrayList.get(i3);
            if (!u.f6053a) {
                u.f6053a = true;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((U) it.next()).getClass();
            k2.m.T(arrayList2, null);
        }
        List Z2 = AbstractC0604g.Z(AbstractC0604g.c0(arrayList2));
        int size2 = Z2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            T t2 = (T) Z2.get(i4);
            t2.getClass();
            ViewGroup container = this.f6102a;
            kotlin.jvm.internal.i.e(container, "container");
            if (!t2.f6052a) {
                t2.c(container);
            }
            t2.f6052a = true;
        }
    }

    public final void g() {
        Iterator it = this.f6103b.iterator();
        while (it.hasNext()) {
            ((U) it.next()).getClass();
        }
    }
}
