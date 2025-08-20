package c2;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* loaded from: classes.dex */
public final class f extends j {

    /* renamed from: e  reason: collision with root package name */
    public final A1.b f3824e;

    /* renamed from: f  reason: collision with root package name */
    public final A1.b f3825f;

    /* renamed from: g  reason: collision with root package name */
    public final A1.b f3826g;

    /* renamed from: h  reason: collision with root package name */
    public final A1.b f3827h;

    /* renamed from: i  reason: collision with root package name */
    public final int f3828i;

    public f(A1.b bVar, A1.b bVar2, A1.b bVar3, A1.b bVar4, Provider provider, int i3) {
        super(provider);
        this.f3824e = bVar;
        this.f3825f = bVar2;
        this.f3826g = bVar3;
        this.f3827h = bVar4;
        this.f3828i = i3;
    }

    @Override // c2.j
    public final void c(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.f3824e.X(sSLSocket, Boolean.TRUE);
            this.f3825f.X(sSLSocket, str);
        }
        A1.b bVar = this.f3827h;
        if (bVar.Q(sSLSocket.getClass()) != null) {
            bVar.Y(sSLSocket, j.b(list));
        }
    }

    @Override // c2.j
    public final String d(SSLSocket sSLSocket) {
        boolean z3;
        byte[] bArr;
        A1.b bVar = this.f3826g;
        if (bVar.Q(sSLSocket.getClass()) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 || (bArr = (byte[]) bVar.Y(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, m.f3854b);
    }

    @Override // c2.j
    public final int e() {
        return this.f3828i;
    }
}
