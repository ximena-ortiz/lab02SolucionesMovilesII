package Q1;

import M0.AbstractC0065o;
import a.AbstractC0221a;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: Q1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0084a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f1401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HashMap f1402b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ M1.g f1403c;

    public /* synthetic */ C0084a(AtomicBoolean atomicBoolean, HashMap hashMap, M1.g gVar) {
        this.f1401a = atomicBoolean;
        this.f1402b = hashMap;
        this.f1403c = gVar;
    }

    public final void a(FirebaseAuth firebaseAuth) {
        AtomicBoolean atomicBoolean = this.f1401a;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            return;
        }
        AbstractC0065o abstractC0065o = firebaseAuth.f4357f;
        HashMap hashMap = this.f1402b;
        if (abstractC0065o == null) {
            hashMap.put("user", null);
        } else {
            hashMap.put("user", AbstractC0221a.r(AbstractC0221a.w(abstractC0065o)));
        }
        this.f1403c.c(hashMap);
    }
}
