package e1;

import M0.C0060j;
import android.content.Context;
import b2.C0364t;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p0.C0704d;
import p0.InterfaceC0703c;
import p0.InterfaceC0705e;
/* renamed from: e1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0550d implements Continuation, InterfaceC0705e {
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, L2.d] */
    public static C0364t b(int i3) {
        return new C0364t(new Object(), Math.min(1048576, Math.max(4096, i3)));
    }

    @Override // p0.InterfaceC0705e
    public C0704d a(Context context, String str, InterfaceC0703c interfaceC0703c) {
        int b3;
        C0704d c0704d = new C0704d();
        int a3 = interfaceC0703c.a(context, str);
        c0704d.f5553a = a3;
        int i3 = 1;
        int i4 = 0;
        if (a3 != 0) {
            b3 = interfaceC0703c.b(context, str, false);
            c0704d.f5554b = b3;
        } else {
            b3 = interfaceC0703c.b(context, str, true);
            c0704d.f5554b = b3;
        }
        int i5 = c0704d.f5553a;
        if (i5 == 0) {
            if (b3 == 0) {
                i3 = 0;
                c0704d.f5555c = i3;
                return c0704d;
            }
        } else {
            i4 = i5;
        }
        if (i4 >= b3) {
            i3 = -1;
        }
        c0704d.f5555c = i3;
        return c0704d;
    }

    public List c(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (O0.b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f1207a;
            if (str != null) {
                A1.g gVar = new A1.g(18, str, bVar);
                bVar = new O0.b(str, bVar.f1208b, bVar.f1209c, bVar.d, gVar, bVar.f1211f);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        String str;
        if (task.isSuccessful()) {
            return Tasks.forResult(null);
        }
        Exception exception = task.getException();
        if (exception != null) {
            str = exception.getMessage();
        } else {
            str = "";
        }
        return Tasks.forException(new C0060j("INTERNAL_ERROR", zzae.zzb(str)));
    }
}
