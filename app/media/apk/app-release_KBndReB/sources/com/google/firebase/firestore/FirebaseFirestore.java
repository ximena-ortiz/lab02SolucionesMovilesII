package com.google.firebase.firestore;

import A1.b;
import C1.B;
import E.g;
import J0.h;
import J0.i;
import O0.p;
import T0.C;
import T0.C0110h;
import T0.C0116n;
import T0.G;
import T0.H;
import T0.I;
import T0.J;
import T0.K;
import T0.S;
import T0.V;
import T0.Y;
import U0.a;
import U0.d;
import W0.s;
import W0.z;
import Z0.f;
import Z0.m;
import android.content.Context;
import c1.C0391i;
import c1.C0396n;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import d0.j;
import d1.C0514f;
import d1.ExecutorC0512d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import n0.AbstractC0644a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class FirebaseFirestore {

    /* renamed from: a  reason: collision with root package name */
    public final i f4386a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4387b;

    /* renamed from: c  reason: collision with root package name */
    public final f f4388c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final d f4389e;

    /* renamed from: f  reason: collision with root package name */
    public final a f4390f;

    /* renamed from: g  reason: collision with root package name */
    public final h f4391g;

    /* renamed from: h  reason: collision with root package name */
    public final j f4392h;

    /* renamed from: i  reason: collision with root package name */
    public final K f4393i;

    /* renamed from: j  reason: collision with root package name */
    public J f4394j;

    /* renamed from: k  reason: collision with root package name */
    public final b f4395k;

    /* renamed from: l  reason: collision with root package name */
    public final C0391i f4396l;

    /* renamed from: m  reason: collision with root package name */
    public D1.i f4397m;

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, A1.b] */
    public FirebaseFirestore(Context context, f fVar, String str, d dVar, a aVar, i iVar, h hVar, K k3, C0391i c0391i) {
        context.getClass();
        this.f4387b = context;
        this.f4388c = fVar;
        this.f4392h = new j(fVar, 9);
        str.getClass();
        this.d = str;
        this.f4389e = dVar;
        this.f4390f = aVar;
        this.f4386a = iVar;
        C c3 = new C(this);
        ?? obj = new Object();
        obj.f5a = c3;
        obj.f7c = new C0514f();
        this.f4395k = obj;
        this.f4391g = hVar;
        this.f4393i = k3;
        this.f4396l = c0391i;
        this.f4394j = new I().a();
    }

    public static FirebaseFirestore e(h hVar, String str) {
        FirebaseFirestore firebaseFirestore;
        AbstractC0644a.j(str, "Provided database name must not be null.");
        hVar.a();
        K k3 = (K) hVar.d.a(K.class);
        AbstractC0644a.j(k3, "Firestore component is not present.");
        synchronized (k3) {
            firebaseFirestore = (FirebaseFirestore) k3.f1609a.get(str);
            if (firebaseFirestore == null) {
                firebaseFirestore = g(k3.f1611c, k3.f1610b, k3.d, k3.f1612e, str, k3, k3.f1613f);
                k3.f1609a.put(str, firebaseFirestore);
            }
        }
        return firebaseFirestore;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [U0.a, java.lang.Object] */
    public static FirebaseFirestore g(Context context, h hVar, p pVar, p pVar2, String str, K k3, C0391i c0391i) {
        hVar.a();
        String str2 = hVar.f764c.f777g;
        if (str2 != null) {
            f fVar = new f(str2, str);
            d dVar = new d(pVar);
            ?? obj = new Object();
            pVar2.a(new R1.d(obj, 5));
            hVar.a();
            return new FirebaseFirestore(context, fVar, hVar.f763b, dVar, obj, new i(26), hVar, k3, c0391i);
        }
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    public static void setClientLanguage(String str) {
        C0396n.f3746j = str;
    }

    public final Task a() {
        Task task;
        b bVar = this.f4395k;
        synchronized (bVar) {
            s sVar = (s) bVar.f6b;
            if (sVar != null && !sVar.d.f4647a.b()) {
                task = Tasks.forException(new H("Persistence cannot be cleared while the firestore instance is running.", G.FAILED_PRECONDITION));
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            g gVar = new g(14, this, taskCompletionSource);
            ExecutorC0512d executorC0512d = ((C0514f) bVar.f7c).f4647a;
            executorC0512d.getClass();
            try {
                executorC0512d.f4634a.execute(gVar);
            } catch (RejectedExecutionException unused) {
                AbstractC0832d.s(2, C0514f.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
            }
            task = taskCompletionSource.getTask();
        }
        return task;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T0.h, T0.Y] */
    public final C0110h b(String str) {
        AbstractC0644a.j(str, "Provided collection path must not be null.");
        this.f4395k.M();
        m l3 = m.l(str);
        ?? y3 = new Y(new W0.C(l3, null), this);
        List list = l3.f2642a;
        if (list.size() % 2 == 1) {
            return y3;
        }
        throw new IllegalArgumentException("Invalid collection reference. Collection references must have an odd number of segments, but " + l3.c() + " has " + list.size());
    }

    public final Y c(String str) {
        AbstractC0644a.j(str, "Provided collection ID must not be null.");
        if (!str.contains("/")) {
            this.f4395k.M();
            return new Y(new W0.C(m.f2660b, str), this);
        }
        throw new IllegalArgumentException(z.l("Invalid collectionId '", str, "'. Collection IDs must not contain '/'."));
    }

    public final C0116n d(String str) {
        AbstractC0644a.j(str, "Provided document path must not be null.");
        this.f4395k.M();
        m l3 = m.l(str);
        List list = l3.f2642a;
        if (list.size() % 2 == 0) {
            return new C0116n(new Z0.h(l3), this);
        }
        throw new IllegalArgumentException("Invalid document reference. Document references must have an even number of segments, but " + l3.c() + " has " + list.size());
    }

    public final Task f(String str) {
        Task task;
        b bVar = this.f4395k;
        synchronized (bVar) {
            bVar.M();
            s sVar = (s) bVar.f6b;
            sVar.e();
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            sVar.d.a(new B(sVar, str, taskCompletionSource, 11));
            task = taskCompletionSource.getTask();
        }
        return task.continueWith(new C(this));
    }

    public final void h(J j3) {
        boolean z3;
        AbstractC0644a.j(j3, "Provided settings must not be null.");
        synchronized (this.f4388c) {
            try {
                if (((s) this.f4395k.f6b) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && !this.f4394j.equals(j3)) {
                    throw new IllegalStateException("FirebaseFirestore has already been started and its settings can no longer be changed. You can only call setFirestoreSettings() before calling any other methods on a FirebaseFirestore object.");
                }
                this.f4394j = j3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Task i(String str) {
        boolean z3;
        Task a3;
        this.f4395k.M();
        J j3 = this.f4394j;
        S s2 = j3.f1608e;
        if (s2 != null) {
            z3 = s2 instanceof V;
        } else {
            z3 = j3.f1607c;
        }
        if (z3) {
            ArrayList arrayList = new ArrayList();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("indexes")) {
                    JSONArray jSONArray = jSONObject.getJSONArray("indexes");
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                        String string = jSONObject2.getString("collectionGroup");
                        ArrayList arrayList2 = new ArrayList();
                        JSONArray optJSONArray = jSONObject2.optJSONArray("fields");
                        for (int i4 = 0; optJSONArray != null && i4 < optJSONArray.length(); i4++) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(i4);
                            Z0.j l3 = Z0.j.l(jSONObject3.getString("fieldPath"));
                            if ("CONTAINS".equals(jSONObject3.optString("arrayConfig"))) {
                                arrayList2.add(new Z0.d(3, l3));
                            } else if ("ASCENDING".equals(jSONObject3.optString("order"))) {
                                arrayList2.add(new Z0.d(1, l3));
                            } else {
                                arrayList2.add(new Z0.d(2, l3));
                            }
                        }
                        arrayList.add(new Z0.a(-1, string, arrayList2, Z0.a.f2629e));
                    }
                }
                b bVar = this.f4395k;
                synchronized (bVar) {
                    bVar.M();
                    s sVar = (s) bVar.f6b;
                    sVar.e();
                    a3 = sVar.d.a(new g(17, sVar, arrayList));
                }
                return a3;
            } catch (JSONException e3) {
                throw new IllegalArgumentException("Failed to parse index configuration", e3);
            }
        }
        throw new IllegalStateException("Cannot enable indexes when persistence is disabled");
    }

    public final Task j() {
        K k3 = this.f4393i;
        String str = this.f4388c.f2644b;
        synchronized (k3) {
            k3.f1609a.remove(str);
        }
        return this.f4395k.l0();
    }

    public final void k(C0116n c0116n) {
        if (c0116n.f1671b == this) {
            return;
        }
        throw new IllegalArgumentException("Provided document reference is from a different Cloud Firestore instance.");
    }

    public final Task l() {
        Task task;
        b bVar = this.f4395k;
        synchronized (bVar) {
            bVar.M();
            s sVar = (s) bVar.f6b;
            sVar.e();
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            sVar.d.a(new g(16, sVar, taskCompletionSource));
            task = taskCompletionSource.getTask();
        }
        return task;
    }
}
