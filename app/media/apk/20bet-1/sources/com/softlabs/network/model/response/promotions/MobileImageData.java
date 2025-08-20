package com.softlabs.network.model.response.promotions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/promotions/MobileImageData;", "", "original", "", "webp", "(Ljava/lang/String;Ljava/lang/String;)V", "getOriginal", "()Ljava/lang/String;", "getWebp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MobileImageData {
    private final String original;
    private final String webp;

    public static /* synthetic */ MobileImageData copy$default(MobileImageData mobileImageData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileImageData.original;
        }
        if ((i & 2) != 0) {
            str2 = mobileImageData.webp;
        }
        return mobileImageData.copy(str, str2);
    }

    public final String component1() {
        return this.original;
    }

    public final String component2() {
        return this.webp;
    }

    public final MobileImageData copy(String str, String str2) {
        return new MobileImageData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MobileImageData) {
            MobileImageData mobileImageData = (MobileImageData) obj;
            return Intrinsics.areEqual(this.original, mobileImageData.original) && Intrinsics.areEqual(this.webp, mobileImageData.webp);
        }
        return false;
    }

    public int hashCode() {
        String str = this.original;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.webp;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.original;
        String str2 = this.webp;
        return "MobileImageData(original=" + str + ", webp=" + str2 + ")";
    }

    public MobileImageData(String str, String str2) {
        this.original = str;
        this.webp = str2;
    }

    public final String getOriginal() {
        return this.original;
    }

    public final String getWebp() {
        return this.webp;
    }
}
