package N0;

import com.google.firebase.auth.FirebaseAuth;
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public final String f1098a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1099b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1100c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1101e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1102f;

    /* renamed from: g  reason: collision with root package name */
    public final FirebaseAuth f1103g;

    public A(String str, String str2, int i3, int i4, long j3, String str3, FirebaseAuth firebaseAuth) {
        com.google.android.gms.common.internal.F.f(str3, "sessionInfo cannot be empty.");
        com.google.android.gms.common.internal.F.f(str, "sharedSecretKey cannot be empty. This is required to generate QR code URL.");
        this.f1098a = str;
        com.google.android.gms.common.internal.F.f(str2, "hashAlgorithm cannot be empty.");
        this.f1099b = str2;
        this.f1100c = i3;
        this.d = i4;
        this.f1101e = j3;
        this.f1102f = str3;
        this.f1103g = firebaseAuth;
    }

    public final String a(String str, String str2) {
        com.google.android.gms.common.internal.F.f(str, "accountName cannot be empty.");
        com.google.android.gms.common.internal.F.f(str2, "issuer cannot be empty.");
        return "otpauth://totp/" + str2 + ":" + str + "?secret=" + this.f1098a + "&issuer=" + str2 + "&algorithm=" + this.f1099b + "&digits=" + this.f1100c;
    }
}
