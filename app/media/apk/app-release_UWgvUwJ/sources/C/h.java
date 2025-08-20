package c;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import e.C0532a;
import e.C0534c;
import e.C0536e;
import e.InterfaceC0533b;
import java.util.ArrayList;
import java.util.HashMap;
import l.AbstractC0613e;
import n1.C;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3612a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3613b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f3614c = new HashMap();
    public ArrayList d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final transient HashMap f3615e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f3616f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final Bundle f3617g = new Bundle();

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0859w f3618h;

    public h(AbstractActivityC0859w abstractActivityC0859w) {
        this.f3618h = abstractActivityC0859w;
    }

    public final boolean a(int i3, int i4, Intent intent) {
        String str = (String) this.f3612a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        C0534c c0534c = (C0534c) this.f3615e.get(str);
        if (c0534c != null) {
            InterfaceC0533b interfaceC0533b = c0534c.f4734a;
            if (this.d.contains(str)) {
                interfaceC0533b.g(c0534c.f4735b.x(i4, intent));
                this.d.remove(str);
                return true;
            }
        }
        this.f3616f.remove(str);
        this.f3617g.putParcelable(str, new C0532a(i4, intent));
        return true;
    }

    public final void b(int i3, C c3, Intent intent) {
        Bundle bundle;
        AbstractActivityC0859w abstractActivityC0859w = this.f3618h;
        d0.j t2 = c3.t(abstractActivityC0859w, intent);
        if (t2 != null) {
            new Handler(Looper.getMainLooper()).post(new g(this, i3, t2, 0));
            return;
        }
        Intent l3 = c3.l(abstractActivityC0859w, intent);
        if (l3.getExtras() != null && l3.getExtras().getClassLoader() == null) {
            l3.setExtrasClassLoader(abstractActivityC0859w.getClassLoader());
        }
        if (l3.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = l3.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            l3.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(l3.getAction())) {
            String[] stringArrayExtra = l3.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0613e.a(abstractActivityC0859w, stringArrayExtra, i3);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(l3.getAction())) {
            C0536e c0536e = (C0536e) l3.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                abstractActivityC0859w.startIntentSenderForResult(c0536e.f4736a, i3, c0536e.f4737b, c0536e.f4738c, c0536e.d, 0, bundle);
            } catch (IntentSender.SendIntentException e3) {
                new Handler(Looper.getMainLooper()).post(new g(this, i3, e3, 1));
            }
        } else {
            abstractActivityC0859w.startActivityForResult(l3, i3, bundle);
        }
    }

    public final A1.b c(String str, C c3, InterfaceC0533b interfaceC0533b) {
        int i3;
        HashMap hashMap;
        HashMap hashMap2 = this.f3613b;
        if (((Integer) hashMap2.get(str)) == null) {
            v2.d.f5912a.getClass();
            int nextInt = v2.d.f5913b.a().nextInt(2147418112);
            while (true) {
                i3 = nextInt + 65536;
                hashMap = this.f3612a;
                if (!hashMap.containsKey(Integer.valueOf(i3))) {
                    break;
                }
                v2.d.f5912a.getClass();
                nextInt = v2.d.f5913b.a().nextInt(2147418112);
            }
            hashMap.put(Integer.valueOf(i3), str);
            hashMap2.put(str, Integer.valueOf(i3));
        }
        this.f3615e.put(str, new C0534c(interfaceC0533b, c3));
        HashMap hashMap3 = this.f3616f;
        if (hashMap3.containsKey(str)) {
            Object obj = hashMap3.get(str);
            hashMap3.remove(str);
            interfaceC0533b.g(obj);
        }
        Bundle bundle = this.f3617g;
        C0532a c0532a = (C0532a) bundle.getParcelable(str);
        if (c0532a != null) {
            bundle.remove(str);
            interfaceC0533b.g(c3.x(c0532a.f4732a, c0532a.f4733b));
        }
        return new A1.b((Object) this, str, (Object) c3);
    }
}
