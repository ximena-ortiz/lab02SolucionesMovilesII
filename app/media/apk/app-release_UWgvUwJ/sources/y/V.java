package y;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
/* loaded from: classes.dex */
public abstract /* synthetic */ class V {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f6055a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29};

    public static final void a(int i3, View view, ViewGroup container) {
        kotlin.jvm.internal.i.e(view, "view");
        kotlin.jvm.internal.i.e(container, "container");
        int g3 = g(i3);
        ViewGroup viewGroup = null;
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 != 2) {
                    if (g3 == 3) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                        }
                        view.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                }
                view.setVisibility(8);
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            if (viewGroup == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                }
                container.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        ViewParent parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent2;
        }
        if (viewGroup != null) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
            }
            viewGroup.removeView(view);
        }
    }

    public static /* synthetic */ int b(int i3, int i4) {
        if (i3 == 0 || i4 == 0) {
            throw null;
        }
        return i3 - i4;
    }

    public static /* synthetic */ boolean c(int i3, int i4) {
        if (i3 != 0) {
            return i3 == i4;
        }
        throw null;
    }

    public static String d(int i3, String str) {
        return str + i3;
    }

    public static String e(String str, String str2) {
        return str + str2;
    }

    public static StringBuilder f(String str, int i3, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i3);
        sb.append(str2);
        return sb;
    }

    public static /* synthetic */ int g(int i3) {
        if (i3 != 0) {
            return i3 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] h(int i3) {
        int[] iArr = new int[i3];
        System.arraycopy(f6055a, 0, iArr, 0, i3);
        return iArr;
    }
}
