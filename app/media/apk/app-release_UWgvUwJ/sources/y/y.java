package y;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.example.ubicacion_amigos.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import x.AbstractC0828a;
/* loaded from: classes.dex */
public final class y extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6189a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6190b;

    /* renamed from: c  reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f6191c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, AttributeSet attrs, J fm) {
        super(context, attrs);
        AbstractActivityC0859w abstractActivityC0859w;
        String str;
        kotlin.jvm.internal.i.e(context, "context");
        kotlin.jvm.internal.i.e(attrs, "attrs");
        kotlin.jvm.internal.i.e(fm, "fm");
        this.f6189a = new ArrayList();
        this.f6190b = new ArrayList();
        this.d = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, AbstractC0828a.f5940b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC0856t C3 = fm.C(id);
        if (classAttribute != null && C3 == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                throw new IllegalStateException(W0.z.l("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
            }
            D H2 = fm.H();
            context.getClassLoader();
            AbstractComponentCallbacksC0856t a3 = H2.a(classAttribute);
            kotlin.jvm.internal.i.d(a3, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            a3.f6171w = id;
            a3.f6172x = id;
            a3.f6173y = string;
            a3.f6168s = fm;
            C0858v c0858v = fm.f6008v;
            a3.f6169t = c0858v;
            a3.f6138D = true;
            if (c0858v == null) {
                abstractActivityC0859w = null;
            } else {
                abstractActivityC0859w = c0858v.f6177g;
            }
            if (abstractActivityC0859w != null) {
                a3.f6138D = true;
            }
            C0838a c0838a = new C0838a(fm);
            c0838a.f6070o = true;
            a3.f6139E = this;
            c0838a.e(getId(), a3, string);
            if (!c0838a.f6062g) {
                J j3 = c0838a.f6071p;
                if (j3.f6008v != null && !j3.f5983I) {
                    j3.z(true);
                    c0838a.a(j3.f5985K, j3.f5986L);
                    j3.f5990b = true;
                    try {
                        j3.T(j3.f5985K, j3.f5986L);
                        j3.d();
                        j3.e0();
                        j3.v();
                        ((HashMap) j3.f5991c.f882c).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        j3.d();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = fm.f5991c.h().iterator();
        while (it.hasNext()) {
            int i3 = ((O) it.next()).f6040c.f6172x;
            getId();
        }
    }

    public final void a(View view) {
        if (this.f6190b.contains(view)) {
            this.f6189a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i3, ViewGroup.LayoutParams layoutParams) {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t;
        kotlin.jvm.internal.i.e(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof AbstractComponentCallbacksC0856t) {
            abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) tag;
        } else {
            abstractComponentCallbacksC0856t = null;
        }
        if (abstractComponentCallbacksC0856t != null) {
            super.addView(child, i3, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        WindowInsets windowInsets;
        WindowInsets windowInsets2;
        kotlin.jvm.internal.i.e(insets, "insets");
        t.s a3 = t.s.a(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f6191c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            kotlin.jvm.internal.i.d(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            a3 = t.s.a(null, onApplyWindowInsets);
        } else {
            int i3 = t.h.f5672a;
            t.r rVar = a3.f5689a;
            if (rVar instanceof t.m) {
                windowInsets = ((t.m) rVar).f5683c;
            } else {
                windowInsets = null;
            }
            if (windowInsets != null) {
                WindowInsets b3 = t.e.b(this, windowInsets);
                if (!b3.equals(windowInsets)) {
                    a3 = t.s.a(this, b3);
                }
            }
        }
        t.r rVar2 = a3.f5689a;
        if (!rVar2.h()) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                int i5 = t.h.f5672a;
                if (rVar2 instanceof t.m) {
                    windowInsets2 = ((t.m) rVar2).f5683c;
                } else {
                    windowInsets2 = null;
                }
                if (windowInsets2 != null) {
                    WindowInsets a4 = t.e.a(childAt, windowInsets2);
                    if (!a4.equals(windowInsets2)) {
                        t.s.a(childAt, a4);
                    }
                }
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.i.e(canvas, "canvas");
        if (this.d) {
            Iterator it = this.f6189a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j3) {
        kotlin.jvm.internal.i.e(canvas, "canvas");
        kotlin.jvm.internal.i.e(child, "child");
        if (this.d) {
            ArrayList arrayList = this.f6189a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j3);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        kotlin.jvm.internal.i.e(view, "view");
        this.f6190b.remove(view);
        if (this.f6189a.remove(view)) {
            this.d = true;
        }
        super.endViewTransition(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    public final <F extends AbstractComponentCallbacksC0856t> F getFragment() {
        AbstractActivityC0859w abstractActivityC0859w;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t;
        J j3;
        y yVar = this;
        while (true) {
            abstractActivityC0859w = null;
            if (yVar != 0) {
                Object tag = yVar.getTag(R.id.fragment_container_view_tag);
                if (tag instanceof AbstractComponentCallbacksC0856t) {
                    abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) tag;
                } else {
                    abstractComponentCallbacksC0856t = null;
                }
                if (abstractComponentCallbacksC0856t != null) {
                    break;
                }
                ViewParent parent = yVar.getParent();
                if (parent instanceof View) {
                    yVar = (View) parent;
                } else {
                    yVar = 0;
                }
            } else {
                abstractComponentCallbacksC0856t = null;
                break;
            }
        }
        if (abstractComponentCallbacksC0856t != null) {
            if (abstractComponentCallbacksC0856t.r()) {
                j3 = abstractComponentCallbacksC0856t.m();
            } else {
                throw new IllegalStateException("The Fragment " + abstractComponentCallbacksC0856t + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
        } else {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof AbstractActivityC0859w) {
                    abstractActivityC0859w = (AbstractActivityC0859w) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (abstractActivityC0859w != null) {
                j3 = abstractActivityC0859w.j();
            } else {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
        }
        return (F) j3.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        kotlin.jvm.internal.i.e(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View view = getChildAt(childCount);
                kotlin.jvm.internal.i.d(view, "view");
                a(view);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        kotlin.jvm.internal.i.e(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i3) {
        View view = getChildAt(i3);
        kotlin.jvm.internal.i.d(view, "view");
        a(view);
        super.removeViewAt(i3);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        kotlin.jvm.internal.i.e(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i3, int i4) {
        int i5 = i3 + i4;
        for (int i6 = i3; i6 < i5; i6++) {
            View view = getChildAt(i6);
            kotlin.jvm.internal.i.d(view, "view");
            a(view);
        }
        super.removeViews(i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i3, int i4) {
        int i5 = i3 + i4;
        for (int i6 = i3; i6 < i5; i6++) {
            View view = getChildAt(i6);
            kotlin.jvm.internal.i.d(view, "view");
            a(view);
        }
        super.removeViewsInLayout(i3, i4);
    }

    public final void setDrawDisappearingViewsLast(boolean z3) {
        this.d = z3;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        kotlin.jvm.internal.i.e(listener, "listener");
        this.f6191c = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        kotlin.jvm.internal.i.e(view, "view");
        if (view.getParent() == this) {
            this.f6190b.add(view);
        }
        super.startViewTransition(view);
    }
}
