package c;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import y.AbstractActivityC0859w;
import y.C0858v;
/* renamed from: c.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0373f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3607a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0859w f3608b;

    public /* synthetic */ C0373f(AbstractActivityC0859w abstractActivityC0859w, int i3) {
        this.f3607a = i3;
        this.f3608b = abstractActivityC0859w;
    }

    public final void a() {
        switch (this.f3607a) {
            case 0:
                AbstractActivityC0859w abstractActivityC0859w = this.f3608b;
                Bundle d = ((F.e) abstractActivityC0859w.f3632e.f558c).d("android:support:activity-result");
                if (d != null) {
                    h hVar = abstractActivityC0859w.f3637j;
                    hVar.getClass();
                    ArrayList<Integer> integerArrayList = d.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = d.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        hVar.d = d.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        Bundle bundle = d.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = hVar.f3617g;
                        bundle2.putAll(bundle);
                        for (int i3 = 0; i3 < stringArrayList.size(); i3++) {
                            String str = stringArrayList.get(i3);
                            HashMap hashMap = hVar.f3613b;
                            boolean containsKey = hashMap.containsKey(str);
                            HashMap hashMap2 = hVar.f3612a;
                            if (containsKey) {
                                Integer num = (Integer) hashMap.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    hashMap2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i3);
                            num2.intValue();
                            String str2 = stringArrayList.get(i3);
                            hashMap2.put(num2, str2);
                            hashMap.put(str2, num2);
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C0858v c0858v = (C0858v) this.f3608b.f6182r.f4759b;
                c0858v.f6180j.b(c0858v, c0858v, null);
                return;
        }
    }
}
