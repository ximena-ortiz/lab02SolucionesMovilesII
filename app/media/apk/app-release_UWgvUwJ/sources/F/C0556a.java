package f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import d0.j;
import e.C0532a;
import e.C0536e;
import j2.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import k2.AbstractC0606i;
import k2.p;
import k2.r;
import kotlin.jvm.internal.i;
import m.h;
import n1.C;
import y.AbstractActivityC0859w;
/* renamed from: f.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0556a extends C {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f4785g;

    public /* synthetic */ C0556a(int i3) {
        this.f4785g = i3;
    }

    @Override // n1.C
    public final Intent l(AbstractActivityC0859w abstractActivityC0859w, Intent input) {
        Bundle bundleExtra;
        switch (this.f4785g) {
            case 0:
                String[] input2 = (String[]) input;
                i.e(input2, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input2);
                i.d(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            case 1:
                i.e(input, "input");
                return input;
            default:
                C0536e c0536e = (C0536e) input;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = c0536e.f4737b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        c0536e = new C0536e(c0536e.f4736a, null, c0536e.f4738c, c0536e.d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c0536e);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
        }
    }

    @Override // n1.C
    public j t(AbstractActivityC0859w abstractActivityC0859w, Intent intent) {
        switch (this.f4785g) {
            case 0:
                String[] input = (String[]) intent;
                i.e(input, "input");
                if (input.length == 0) {
                    return new j(p.f5325a, 16);
                }
                for (String str : input) {
                    if (h.checkSelfPermission(abstractActivityC0859w, str) != 0) {
                        return null;
                    }
                }
                int D3 = r.D(input.length);
                if (D3 < 16) {
                    D3 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(D3);
                for (String str2 : input) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new j(linkedHashMap, 16);
            default:
                return super.t(abstractActivityC0859w, intent);
        }
    }

    @Override // n1.C
    public final Object x(int i3, Intent intent) {
        boolean z3;
        switch (this.f4785g) {
            case 0:
                p pVar = p.f5325a;
                if (i3 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i4 : intArrayExtra) {
                            if (i4 == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            arrayList.add(Boolean.valueOf(z3));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArrayExtra) {
                            if (str != null) {
                                arrayList2.add(str);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        Iterator it2 = arrayList.iterator();
                        ArrayList arrayList3 = new ArrayList(Math.min(AbstractC0606i.S(arrayList2), AbstractC0606i.S(arrayList)));
                        while (it.hasNext() && it2.hasNext()) {
                            arrayList3.add(new d(it.next(), it2.next()));
                        }
                        return r.G(arrayList3);
                    }
                    return pVar;
                }
                return pVar;
            case 1:
                return new C0532a(i3, intent);
            default:
                return new C0532a(i3, intent);
        }
    }
}
