package Y1;

import com.google.android.gms.common.api.internal.C0415b;
import com.google.android.gms.common.api.internal.C0422i;
import com.google.android.gms.common.internal.InterfaceC0442d;
import e0.C0537a;
import f2.C0560a;
import f2.C0561b;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d0 implements InterfaceC0442d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2465a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2466b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2467c;
    public final Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f2468e;

    /* renamed from: f  reason: collision with root package name */
    public Object f2469f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2470g;

    public d0(C0422i c0422i, com.google.android.gms.common.api.g gVar, C0415b c0415b) {
        this.f2465a = 1;
        this.f2470g = c0422i;
        this.f2468e = null;
        this.f2469f = null;
        this.f2466b = false;
        this.f2467c = gVar;
        this.d = c0415b;
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        AbstractC0832d.h(str, "fullServiceName");
        sb.append(str);
        sb.append("/");
        AbstractC0832d.h(str2, "methodName");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E1.b, java.lang.Object] */
    public static E1.b c() {
        ?? obj = new Object();
        obj.f504b = null;
        obj.f505c = null;
        return obj;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0442d
    public void a(C0537a c0537a) {
        ((C0422i) this.f2470g).f4036n.post(new com.google.android.gms.common.api.internal.d0(1, this, c0537a));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[Catch: IOException -> 0x004a, TryCatch #1 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:62:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[Catch: IOException -> 0x004a, TryCatch #1 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:62:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006d A[Catch: IOException -> 0x004a, TryCatch #1 {IOException -> 0x004a, blocks: (B:11:0x0025, B:13:0x002a, B:17:0x0034, B:19:0x003e, B:21:0x0046, B:29:0x005a, B:32:0x0064, B:34:0x0068, B:35:0x006d, B:36:0x008d, B:26:0x004d, B:38:0x0090), top: B:62:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3 A[Catch: Q -> 0x00d7, TryCatch #0 {Q -> 0x00d7, blocks: (B:49:0x00b0, B:51:0x00c3, B:53:0x00c8, B:54:0x00d6), top: B:61:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c8 A[Catch: Q -> 0x00d7, TryCatch #0 {Q -> 0x00d7, blocks: (B:49:0x00b0, B:51:0x00c3, B:53:0x00c8, B:54:0x00d6), top: B:61:0x00b0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.protobuf.AbstractC0458a d(java.io.InputStream r8) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.d0.d(java.io.InputStream):com.google.protobuf.a");
    }

    public C0560a e(com.google.protobuf.G g3) {
        C0561b c0561b = (C0561b) this.f2469f;
        c0561b.getClass();
        return new C0560a(g3, c0561b.f4789a);
    }

    public void f(C0537a c0537a) {
        com.google.android.gms.common.api.internal.G g3 = (com.google.android.gms.common.api.internal.G) ((C0422i) this.f2470g).f4032j.get((C0415b) this.d);
        if (g3 != null) {
            com.google.android.gms.common.internal.F.d(g3.f3964n.f4036n);
            com.google.android.gms.common.api.g gVar = g3.f3954b;
            String name = gVar.getClass().getName();
            String valueOf = String.valueOf(c0537a);
            gVar.disconnect("onSignInFailed for " + name + " with " + valueOf);
            g3.p(c0537a, null);
        }
    }

    public String toString() {
        switch (this.f2465a) {
            case 0:
                E0.f X2 = AbstractC0708h.X(this);
                X2.a((String) this.d, "fullMethodName");
                X2.a((c0) this.f2467c, "type");
                X2.c("idempotent", false);
                X2.c("safe", false);
                X2.c("sampledToLocalTracing", this.f2466b);
                X2.a((C0561b) this.f2469f, "requestMarshaller");
                X2.a((C0561b) this.f2470g, "responseMarshaller");
                X2.a(null, "schemaDescriptor");
                X2.f492c = true;
                return X2.toString();
            default:
                return super.toString();
        }
    }

    public d0(c0 c0Var, String str, C0561b c0561b, C0561b c0561b2, boolean z3) {
        this.f2465a = 0;
        new AtomicReferenceArray(2);
        AbstractC0832d.h(c0Var, "type");
        this.f2467c = c0Var;
        AbstractC0832d.h(str, "fullMethodName");
        this.d = str;
        int lastIndexOf = str.lastIndexOf(47);
        this.f2468e = lastIndexOf == -1 ? null : str.substring(0, lastIndexOf);
        AbstractC0832d.h(c0561b, "requestMarshaller");
        this.f2469f = c0561b;
        AbstractC0832d.h(c0561b2, "responseMarshaller");
        this.f2470g = c0561b2;
        this.f2466b = z3;
    }
}
