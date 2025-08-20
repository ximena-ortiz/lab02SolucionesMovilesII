package n;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
/* renamed from: n.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0642g {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f5447a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap f5448b = new WeakHashMap(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f5449c = new Object();

    public static void a(C0641f c0641f, int i3, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f5449c) {
            try {
                WeakHashMap weakHashMap = f5448b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(c0641f);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(c0641f, sparseArray);
                }
                sparseArray.append(i3, new C0640e(colorStateList, c0641f.f5445a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
