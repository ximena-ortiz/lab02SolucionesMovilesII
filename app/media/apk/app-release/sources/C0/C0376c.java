package c0;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;
/* renamed from: c0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0376c implements Comparator {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ C0376c f3678b = new C0376c(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3679a;

    public /* synthetic */ C0376c(int i3) {
        this.f3679a = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3679a) {
            case 0:
                return ((Scope) obj).f3926b.compareTo(((Scope) obj2).f3926b);
            default:
                return ((Scope) obj).f3926b.compareTo(((Scope) obj2).f3926b);
        }
    }
}
