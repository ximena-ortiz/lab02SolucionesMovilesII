package T1;

import C1.B;
import M1.g;
import M1.h;
import T0.P;
import V0.f;
import W0.s;
import com.google.firebase.firestore.FirebaseFirestore;
import java.io.ByteArrayInputStream;
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: a  reason: collision with root package name */
    public g f1694a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f1695b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f1696c;

    public b(FirebaseFirestore firebaseFirestore, byte[] bArr) {
        this.f1695b = firebaseFirestore;
        this.f1696c = bArr;
    }

    @Override // M1.h
    public final void a(g gVar) {
        this.f1694a = gVar;
        FirebaseFirestore firebaseFirestore = this.f1695b;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f1696c);
        P p3 = new P();
        A1.b bVar = firebaseFirestore.f4395k;
        synchronized (bVar) {
            bVar.M();
            s sVar = (s) bVar.f6b;
            sVar.e();
            sVar.d.a(new B(sVar, new f(sVar.f1892e, byteArrayInputStream), p3, 12));
        }
        p3.a(new R1.d(gVar, 4));
        p3.addOnFailureListener(new A1.g(5, this, gVar));
    }

    @Override // M1.h
    public final void b() {
        this.f1694a.a();
    }
}
