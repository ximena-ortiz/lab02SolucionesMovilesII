package t;

import android.os.Build;
import android.view.View;
import java.util.Objects;
/* loaded from: classes.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f5687b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final s f5688a;

    static {
        l iVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            iVar = new k();
        } else if (i3 >= 29) {
            iVar = new j();
        } else {
            iVar = new i();
        }
        iVar.b().f5689a.a().f5689a.b().f5689a.c();
    }

    public r(s sVar) {
        this.f5688a = sVar;
    }

    public s a() {
        return this.f5688a;
    }

    public s b() {
        return this.f5688a;
    }

    public s c() {
        return this.f5688a;
    }

    public C0740a e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (i() == rVar.i() && h() == rVar.h() && Objects.equals(g(), rVar.g()) && Objects.equals(f(), rVar.f()) && Objects.equals(e(), rVar.e())) {
            return true;
        }
        return false;
    }

    public o.b f() {
        return o.b.f5528e;
    }

    public o.b g() {
        return o.b.f5528e;
    }

    public boolean h() {
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(i()), Boolean.valueOf(h()), g(), f(), e());
    }

    public boolean i() {
        return false;
    }

    public void d(View view) {
    }

    public void j(o.b[] bVarArr) {
    }

    public void k(s sVar) {
    }

    public void l(o.b bVar) {
    }
}
