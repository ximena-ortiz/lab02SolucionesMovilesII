package com.google.protobuf;
/* renamed from: com.google.protobuf.s0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0494s0 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0458a f4566a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4567b;

    /* renamed from: c  reason: collision with root package name */
    public final Object[] f4568c;
    public final int d;

    public C0494s0(AbstractC0458a abstractC0458a, String str, Object[] objArr) {
        this.f4566a = abstractC0458a;
        this.f4567b = str;
        this.f4568c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.d = charAt;
            return;
        }
        int i3 = charAt & 8191;
        int i4 = 1;
        int i5 = 13;
        while (true) {
            int i6 = i4 + 1;
            char charAt2 = str.charAt(i4);
            if (charAt2 >= 55296) {
                i3 |= (charAt2 & 8191) << i5;
                i5 += 13;
                i4 = i6;
            } else {
                this.d = i3 | (charAt2 << i5);
                return;
            }
        }
    }

    public final AbstractC0458a a() {
        return this.f4566a;
    }

    public final Object[] b() {
        return this.f4568c;
    }

    public final String c() {
        return this.f4567b;
    }

    public final int d() {
        int i3 = this.d;
        if ((i3 & 1) != 0) {
            return 1;
        }
        if ((i3 & 4) == 4) {
            return 3;
        }
        return 2;
    }
}
