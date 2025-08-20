package M1;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes.dex */
public final class s implements n {

    /* renamed from: b  reason: collision with root package name */
    public static final s f1059b = new s(r.f1056a);

    /* renamed from: a  reason: collision with root package name */
    public final r f1060a;

    public s(r rVar) {
        this.f1060a = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.ByteArrayOutputStream, M1.q] */
    @Override // M1.n
    public final ByteBuffer a(B.d dVar) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        r rVar = this.f1060a;
        rVar.k(byteArrayOutputStream, (String) dVar.f59b);
        rVar.k(byteArrayOutputStream, dVar.f60c);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, M1.q] */
    @Override // M1.n
    public final ByteBuffer d(Object obj) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(0);
        this.f1060a.k(byteArrayOutputStream, obj);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    @Override // M1.n
    public final B.d e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.nativeOrder());
        r rVar = this.f1060a;
        Object e3 = rVar.e(byteBuffer);
        Object e4 = rVar.e(byteBuffer);
        if ((e3 instanceof String) && !byteBuffer.hasRemaining()) {
            return new B.d(18, (String) e3, e4);
        }
        throw new IllegalArgumentException("Method call corrupted");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
        if (r0 == 1) goto L8;
     */
    @Override // M1.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.nio.ByteBuffer r5) {
        /*
            r4 = this;
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            r5.order(r0)
            byte r0 = r5.get()
            M1.r r1 = r4.f1060a
            if (r0 == 0) goto L13
            r2 = 1
            if (r0 != r2) goto L44
            goto L1e
        L13:
            java.lang.Object r0 = r1.e(r5)
            boolean r2 = r5.hasRemaining()
            if (r2 != 0) goto L1e
            return r0
        L1e:
            java.lang.Object r0 = r1.e(r5)
            java.lang.Object r2 = r1.e(r5)
            java.lang.Object r1 = r1.e(r5)
            boolean r3 = r0 instanceof java.lang.String
            if (r3 == 0) goto L44
            if (r2 == 0) goto L34
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L44
        L34:
            boolean r5 = r5.hasRemaining()
            if (r5 != 0) goto L44
            M1.j r5 = new M1.j
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = (java.lang.String) r2
            r5.<init>(r1, r0, r2)
            throw r5
        L44:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Envelope corrupted"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: M1.s.f(java.nio.ByteBuffer):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, M1.q] */
    @Override // M1.n
    public final ByteBuffer g(String str, String str2) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        r rVar = this.f1060a;
        rVar.k(byteArrayOutputStream, "error");
        rVar.k(byteArrayOutputStream, str);
        rVar.k(byteArrayOutputStream, null);
        rVar.k(byteArrayOutputStream, str2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, M1.q] */
    @Override // M1.n
    public final ByteBuffer h(Object obj, String str, String str2) {
        ?? byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        r rVar = this.f1060a;
        rVar.k(byteArrayOutputStream, str);
        rVar.k(byteArrayOutputStream, str2);
        if (obj instanceof Throwable) {
            rVar.k(byteArrayOutputStream, Log.getStackTraceString((Throwable) obj));
        } else {
            rVar.k(byteArrayOutputStream, obj);
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteArrayOutputStream.size());
        allocateDirect.put(byteArrayOutputStream.a(), 0, byteArrayOutputStream.size());
        return allocateDirect;
    }
}
