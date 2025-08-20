package L1;

import android.util.Log;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f868b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f869c;

    public /* synthetic */ i(int i3, Object obj, Object obj2) {
        this.f867a = i3;
        this.f869c = obj;
        this.f868b = obj2;
    }

    public final void a(Object obj, String str, String str2) {
        switch (this.f867a) {
            case 0:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                return;
            default:
                ((E1.f) this.f868b).a(((M1.n) ((A1.b) ((B.d) this.f869c).f60c).f7c).h(obj, str, str2));
                return;
        }
    }

    public void b() {
        ((E1.f) this.f868b).a(null);
    }

    public final void c(Object obj) {
        switch (this.f867a) {
            case 0:
                ((j) this.f869c).f871b = (byte[]) this.f868b;
                return;
            default:
                ((E1.f) this.f868b).a(((M1.n) ((A1.b) ((B.d) this.f869c).f60c).f7c).d(obj));
                return;
        }
    }
}
