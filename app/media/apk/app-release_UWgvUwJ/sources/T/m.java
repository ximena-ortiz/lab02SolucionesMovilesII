package t;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
/* loaded from: classes.dex */
public abstract class m extends r {

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5678f = false;

    /* renamed from: g  reason: collision with root package name */
    public static Method f5679g;

    /* renamed from: h  reason: collision with root package name */
    public static Class f5680h;

    /* renamed from: i  reason: collision with root package name */
    public static Field f5681i;

    /* renamed from: j  reason: collision with root package name */
    public static Field f5682j;

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets f5683c;
    public o.b d;

    /* renamed from: e  reason: collision with root package name */
    public o.b f5684e;

    public m(s sVar, WindowInsets windowInsets) {
        super(sVar);
        this.d = null;
        this.f5683c = windowInsets;
    }

    private o.b m(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f5678f) {
                n();
            }
            Method method = f5679g;
            if (method != null && f5680h != null && f5681i != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f5681i.get(f5682j.get(invoke));
                    if (rect == null) {
                        return null;
                    }
                    return o.b.a(rect.left, rect.top, rect.right, rect.bottom);
                } catch (ReflectiveOperationException e3) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private static void n() {
        try {
            f5679g = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f5680h = cls;
            f5681i = cls.getDeclaredField("mVisibleInsets");
            f5682j = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f5681i.setAccessible(true);
            f5682j.setAccessible(true);
        } catch (ReflectiveOperationException e3) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e3.getMessage(), e3);
        }
        f5678f = true;
    }

    @Override // t.r
    public void d(View view) {
        o.b m3 = m(view);
        if (m3 == null) {
            m3 = o.b.f5528e;
        }
        o(m3);
    }

    @Override // t.r
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.f5684e, ((m) obj).f5684e);
    }

    @Override // t.r
    public final o.b g() {
        if (this.d == null) {
            WindowInsets windowInsets = this.f5683c;
            this.d = o.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.d;
    }

    @Override // t.r
    public boolean i() {
        return this.f5683c.isRound();
    }

    public void o(o.b bVar) {
        this.f5684e = bVar;
    }

    @Override // t.r
    public void j(o.b[] bVarArr) {
    }

    @Override // t.r
    public void k(s sVar) {
    }
}
