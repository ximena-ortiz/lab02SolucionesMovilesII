package T1;

import M1.g;
import S1.h;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.HashMap;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f1697a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f1698b;

    public /* synthetic */ c(e eVar, g gVar) {
        this.f1697a = eVar;
        this.f1698b = gVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Exception exc;
        e eVar = this.f1697a;
        eVar.getClass();
        HashMap hashMap = new HashMap();
        if (task.getException() == null && ((h) task.getResult()).f1528a == null) {
            if (task.getResult() != null) {
                hashMap.put("complete", Boolean.TRUE);
            }
        } else {
            if (task.getException() != null) {
                exc = task.getException();
            } else {
                exc = ((h) task.getResult()).f1528a;
            }
            J0.h hVar = eVar.f1703b.f4391g;
            hVar.a();
            hashMap.put("appName", hVar.f763b);
            hashMap.put("error", AbstractC0832d.m(exc));
        }
        eVar.f1708h.post(new d(this.f1698b, hashMap, 0));
    }
}
