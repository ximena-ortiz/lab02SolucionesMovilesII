package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class S extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public Iterator f4446a;

    /* renamed from: b  reason: collision with root package name */
    public ByteBuffer f4447b;

    /* renamed from: c  reason: collision with root package name */
    public int f4448c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f4449e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4450f;

    /* renamed from: i  reason: collision with root package name */
    public byte[] f4451i;

    /* renamed from: j  reason: collision with root package name */
    public int f4452j;

    /* renamed from: k  reason: collision with root package name */
    public long f4453k;

    public final boolean a() {
        this.d++;
        Iterator it = this.f4446a;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f4447b = byteBuffer;
        this.f4449e = byteBuffer.position();
        if (this.f4447b.hasArray()) {
            this.f4450f = true;
            this.f4451i = this.f4447b.array();
            this.f4452j = this.f4447b.arrayOffset();
        } else {
            this.f4450f = false;
            this.f4453k = Q0.f4440c.j(this.f4447b, Q0.f4443g);
            this.f4451i = null;
        }
        return true;
    }

    public final void d(int i3) {
        int i4 = this.f4449e + i3;
        this.f4449e = i4;
        if (i4 == this.f4447b.limit()) {
            a();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.d == this.f4448c) {
            return -1;
        }
        if (this.f4450f) {
            int i3 = this.f4451i[this.f4449e + this.f4452j] & 255;
            d(1);
            return i3;
        }
        int e3 = Q0.f4440c.e(this.f4449e + this.f4453k) & 255;
        d(1);
        return e3;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) {
        if (this.d == this.f4448c) {
            return -1;
        }
        int limit = this.f4447b.limit();
        int i5 = this.f4449e;
        int i6 = limit - i5;
        if (i4 > i6) {
            i4 = i6;
        }
        if (this.f4450f) {
            System.arraycopy(this.f4451i, i5 + this.f4452j, bArr, i3, i4);
            d(i4);
        } else {
            int position = this.f4447b.position();
            this.f4447b.position(this.f4449e);
            this.f4447b.get(bArr, i3, i4);
            this.f4447b.position(position);
            d(i4);
        }
        return i4;
    }
}
