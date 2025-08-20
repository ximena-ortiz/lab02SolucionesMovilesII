package P1;

import A1.b;
import C1.AbstractActivityC0042e;
import D1.d;
import L1.i;
import M1.o;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes.dex */
public class a implements I1.a, J1.a, o {

    /* renamed from: a  reason: collision with root package name */
    public final PackageManager f1282a;

    /* renamed from: b  reason: collision with root package name */
    public d f1283b;

    /* renamed from: c  reason: collision with root package name */
    public HashMap f1284c;
    public final HashMap d = new HashMap();

    public a(B.d dVar) {
        this.f1282a = (PackageManager) dVar.f59b;
        dVar.f60c = this;
    }

    @Override // M1.o
    public final boolean a(int i3, int i4, Intent intent) {
        String str;
        HashMap hashMap = this.d;
        if (!hashMap.containsKey(Integer.valueOf(i3))) {
            return false;
        }
        if (i4 == -1) {
            str = intent.getStringExtra("android.intent.extra.PROCESS_TEXT");
        } else {
            str = null;
        }
        ((i) hashMap.remove(Integer.valueOf(i3))).c(str);
        return true;
    }

    @Override // J1.a
    public final void c(d dVar) {
        this.f1283b = dVar;
        ((HashSet) dVar.d).add(this);
    }

    @Override // J1.a
    public final void d(d dVar) {
        this.f1283b = dVar;
        ((HashSet) dVar.d).add(this);
    }

    @Override // J1.a
    public final void e() {
        ((HashSet) this.f1283b.d).remove(this);
        this.f1283b = null;
    }

    @Override // J1.a
    public final void f() {
        ((HashSet) this.f1283b.d).remove(this);
        this.f1283b = null;
    }

    public final void h(String str, String str2, boolean z3, i iVar) {
        if (this.f1283b == null) {
            iVar.a(null, "error", "Plugin not bound to an Activity");
            return;
        }
        HashMap hashMap = this.f1284c;
        if (hashMap == null) {
            iVar.a(null, "error", "Can not process text actions before calling queryTextActions");
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) hashMap.get(str);
        if (resolveInfo == null) {
            iVar.a(null, "error", "Text processing activity not found");
            return;
        }
        int hashCode = iVar.hashCode();
        this.d.put(Integer.valueOf(hashCode), iVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z3);
        ((AbstractActivityC0042e) this.f1283b.f371a).startActivityForResult(intent, hashCode);
    }

    public final HashMap i() {
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        HashMap hashMap = this.f1284c;
        PackageManager packageManager = this.f1282a;
        if (hashMap == null) {
            this.f1284c = new HashMap();
            int i3 = Build.VERSION.SDK_INT;
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            if (i3 >= 33) {
                of = PackageManager.ResolveInfoFlags.of(0L);
                queryIntentActivities = packageManager.queryIntentActivities(type, of);
            } else {
                queryIntentActivities = packageManager.queryIntentActivities(type, 0);
            }
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f1284c.put(str, resolveInfo);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (String str2 : this.f1284c.keySet()) {
            hashMap2.put(str2, ((ResolveInfo) this.f1284c.get(str2)).loadLabel(packageManager).toString());
        }
        return hashMap2;
    }

    @Override // I1.a
    public final void b(b bVar) {
    }

    @Override // I1.a
    public final void g(b bVar) {
    }
}
