package y;

import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* renamed from: y.B  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0837B {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5963a = false;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f5964b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    public kotlin.jvm.internal.h f5965c;
    public final /* synthetic */ J d;

    public C0837B(J j3) {
        this.d = j3;
    }

    public final void a() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        J j3 = this.d;
        if (isLoggable) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + j3);
        }
        C0838a c0838a = j3.f5995h;
        if (c0838a != null) {
            c0838a.f6072q = false;
            c0838a.d(false);
            j3.A(true);
            j3.E();
            Iterator it = j3.f6000m.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        j3.f5995h = null;
    }
}
