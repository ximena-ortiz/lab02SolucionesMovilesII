package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class B implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final Object f3941a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3942b;

    public /* synthetic */ B(Object obj, Object obj2) {
        this.f3942b = obj;
        this.f3941a = obj2;
    }

    public void a(Status status, boolean z3) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.f3941a)) {
            hashMap = new HashMap((Map) this.f3941a);
        }
        synchronized (((Map) this.f3942b)) {
            hashMap2 = new HashMap((Map) this.f3942b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z3 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z3 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new com.google.android.gms.common.api.j(status));
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((Map) ((B) this.f3942b).f3942b).remove((TaskCompletionSource) this.f3941a);
    }

    public B() {
        this.f3941a = Collections.synchronizedMap(new WeakHashMap());
        this.f3942b = Collections.synchronizedMap(new WeakHashMap());
    }
}
