package com.google.android.play.core.integrity;
/* loaded from: classes.dex */
final class ao extends IntegrityTokenRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f4260a;

    /* renamed from: b  reason: collision with root package name */
    private final Long f4261b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f4262c = null;

    public /* synthetic */ ao(String str, Long l3, Object obj, an anVar) {
        this.f4260a = str;
        this.f4261b = l3;
    }

    private static boolean a() {
        return true;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long cloudProjectNumber() {
        return this.f4261b;
    }

    public final boolean equals(Object obj) {
        boolean z3;
        Long l3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (this.f4260a.equals(integrityTokenRequest.nonce()) && ((l3 = this.f4261b) != null ? l3.equals(integrityTokenRequest.cloudProjectNumber()) : integrityTokenRequest.cloudProjectNumber() == null)) {
                z3 = true;
                if (!(obj instanceof ao) && a()) {
                    ao aoVar = (ao) obj;
                    if (!z3) {
                        return false;
                    }
                    Object obj2 = aoVar.f4262c;
                    return true;
                }
                return z3;
            }
        }
        z3 = false;
        if (!(obj instanceof ao)) {
        }
        return z3;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f4260a.hashCode() ^ 1000003;
        Long l3 = this.f4261b;
        if (l3 == null) {
            hashCode = 0;
        } else {
            hashCode = l3.hashCode();
        }
        int i3 = (hashCode2 * 1000003) ^ hashCode;
        if (a()) {
            return i3 * 1000003;
        }
        return i3;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String nonce() {
        return this.f4260a;
    }

    public final String toString() {
        String str = "IntegrityTokenRequest{nonce=" + this.f4260a + ", cloudProjectNumber=" + this.f4261b;
        if (a()) {
            str = str.concat(", network=null");
        }
        return str.concat("}");
    }
}
