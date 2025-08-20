package a2;

import b2.C0364t;
import e1.C0550d;
import java.io.OutputStream;
import java.util.ArrayList;
/* renamed from: a2.f1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0265f1 extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3129a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public C0364t f3130b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0271h1 f3131c;

    public C0265f1(C0271h1 c0271h1) {
        this.f3131c = c0271h1;
    }

    @Override // java.io.OutputStream
    public final void write(int i3) {
        C0364t c0364t = this.f3130b;
        if (c0364t != null && c0364t.f3592b > 0) {
            c0364t.f3591a.o((byte) i3);
            c0364t.f3592b--;
            c0364t.f3593c++;
            return;
        }
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i3, int i4) {
        C0364t c0364t = this.f3130b;
        ArrayList arrayList = this.f3129a;
        C0271h1 c0271h1 = this.f3131c;
        if (c0364t == null) {
            c0271h1.f3165i.getClass();
            C0364t b3 = C0550d.b(i4);
            this.f3130b = b3;
            arrayList.add(b3);
        }
        while (i4 > 0) {
            int min = Math.min(i4, this.f3130b.f3592b);
            if (min == 0) {
                int max = Math.max(i4, this.f3130b.f3593c * 2);
                c0271h1.f3165i.getClass();
                C0364t b4 = C0550d.b(max);
                this.f3130b = b4;
                arrayList.add(b4);
            } else {
                this.f3130b.a(bArr, i3, min);
                i3 += min;
                i4 -= min;
            }
        }
    }
}
