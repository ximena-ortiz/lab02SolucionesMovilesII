package com.google.android.gms.common.api.internal;

import Y1.p0;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class g0 extends Fragment implements InterfaceC0426m {
    public static final WeakHashMap d = new WeakHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Map f4014a = Collections.synchronizedMap(new i.k());

    /* renamed from: b  reason: collision with root package name */
    public int f4015b = 0;

    /* renamed from: c  reason: collision with root package name */
    public Bundle f4016c;

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final void d(String str, LifecycleCallback lifecycleCallback) {
        Map map = this.f4014a;
        if (!map.containsKey(str)) {
            map.put(str, lifecycleCallback);
            if (this.f4015b > 0) {
                new zzi(Looper.getMainLooper()).post(new p0(this, lifecycleCallback, str, 6));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(W0.z.l("LifecycleCallback with tag ", str, " already added to this fragment."));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final LifecycleCallback e(Class cls, String str) {
        return (LifecycleCallback) cls.cast(this.f4014a.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0426m
    public final Activity h() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i3, int i4, Intent intent) {
        super.onActivityResult(i3, i4, intent);
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.onActivityResult(i3, i4, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        super.onCreate(bundle);
        this.f4015b = 1;
        this.f4016c = bundle;
        for (Map.Entry entry : this.f4014a.entrySet()) {
            LifecycleCallback lifecycleCallback = (LifecycleCallback) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lifecycleCallback.onCreate(bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f4015b = 5;
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f4015b = 3;
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            for (Map.Entry entry : this.f4014a.entrySet()) {
                Bundle bundle2 = new Bundle();
                ((LifecycleCallback) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f4015b = 2;
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f4015b = 4;
        for (LifecycleCallback lifecycleCallback : this.f4014a.values()) {
            lifecycleCallback.onStop();
        }
    }
}
