package c;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0335k;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public final class j implements androidx.lifecycle.p {

    /* renamed from: c  reason: collision with root package name */
    public static int f3621c;
    public static Field d;

    /* renamed from: g  reason: collision with root package name */
    public static Field f3622g;

    /* renamed from: h  reason: collision with root package name */
    public static Field f3623h;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3624a = 1;

    /* renamed from: b  reason: collision with root package name */
    public n f3625b;

    public /* synthetic */ j() {
    }

    @Override // androidx.lifecycle.p
    public final void l(androidx.lifecycle.r rVar, EnumC0335k enumC0335k) {
        switch (this.f3624a) {
            case 0:
                if (enumC0335k == EnumC0335k.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    x xVar = this.f3625b.f3634g;
                    OnBackInvokedDispatcher invoker = k.a((n) rVar);
                    xVar.getClass();
                    kotlin.jvm.internal.i.e(invoker, "invoker");
                    xVar.f3666e = invoker;
                    xVar.b(xVar.f3668g);
                    return;
                }
                return;
            default:
                if (enumC0335k == EnumC0335k.ON_DESTROY) {
                    if (f3621c == 0) {
                        try {
                            f3621c = 2;
                            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                            f3622g = declaredField;
                            declaredField.setAccessible(true);
                            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                            f3623h = declaredField2;
                            declaredField2.setAccessible(true);
                            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                            d = declaredField3;
                            declaredField3.setAccessible(true);
                            f3621c = 1;
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    if (f3621c == 1) {
                        InputMethodManager inputMethodManager = (InputMethodManager) this.f3625b.getSystemService("input_method");
                        try {
                            Object obj = d.get(inputMethodManager);
                            if (obj != null) {
                                synchronized (obj) {
                                    try {
                                        View view = (View) f3622g.get(inputMethodManager);
                                        if (view != null) {
                                            if (!view.isAttachedToWindow()) {
                                                f3623h.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            }
                                        }
                                    } catch (IllegalAccessException unused2) {
                                    } catch (ClassCastException unused3) {
                                    } catch (IllegalAccessException unused4) {
                                    } finally {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (IllegalAccessException unused5) {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public j(n nVar) {
        this.f3625b = nVar;
    }
}
