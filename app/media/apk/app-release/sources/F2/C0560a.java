package f2;

import Y1.H;
import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0497u;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import com.google.protobuf.r;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.logging.Logger;
/* renamed from: f2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0560a extends InputStream implements H {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0458a f4786a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0487o0 f4787b;

    /* renamed from: c  reason: collision with root package name */
    public ByteArrayInputStream f4788c;

    public C0560a(AbstractC0458a abstractC0458a, InterfaceC0487o0 interfaceC0487o0) {
        this.f4786a = abstractC0458a;
        this.f4787b = interfaceC0487o0;
    }

    @Override // java.io.InputStream
    public final int available() {
        AbstractC0458a abstractC0458a = this.f4786a;
        if (abstractC0458a != null) {
            return ((G) abstractC0458a).c(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.f4788c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f4786a != null) {
            this.f4788c = new ByteArrayInputStream(this.f4786a.d());
            this.f4786a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f4788c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) {
        AbstractC0458a abstractC0458a = this.f4786a;
        if (abstractC0458a != null) {
            int c3 = ((G) abstractC0458a).c(null);
            if (c3 == 0) {
                this.f4786a = null;
                this.f4788c = null;
                return -1;
            } else if (i4 >= c3) {
                Logger logger = AbstractC0497u.d;
                r rVar = new r(bArr, i3, c3);
                this.f4786a.e(rVar);
                if (rVar.P0() == 0) {
                    this.f4786a = null;
                    this.f4788c = null;
                    return c3;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            } else {
                this.f4788c = new ByteArrayInputStream(this.f4786a.d());
                this.f4786a = null;
            }
        }
        ByteArrayInputStream byteArrayInputStream = this.f4788c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i3, i4);
        }
        return -1;
    }
}
