package D1;

import android.util.SparseArray;
import io.flutter.plugin.platform.n;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f351a;

    public a(c cVar) {
        this.f351a = cVar;
    }

    @Override // D1.b
    public final void a() {
        c cVar = this.f351a;
        Iterator it = cVar.f369s.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        while (true) {
            n nVar = cVar.f368r;
            SparseArray sparseArray = nVar.f5093k;
            if (sparseArray.size() > 0) {
                nVar.f5103v.e(sparseArray.keyAt(0));
            } else {
                cVar.f361k.f871b = null;
                return;
            }
        }
    }

    @Override // D1.b
    public final void b() {
    }
}
