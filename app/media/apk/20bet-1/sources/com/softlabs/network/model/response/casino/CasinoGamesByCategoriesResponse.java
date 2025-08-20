package com.softlabs.network.model.response.casino;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.protocol.DebugMeta;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoGamesResponse.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u00120\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007\u0012$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u0007¢\u0006\u0002\u0010\nJ1\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007HÆ\u0003J%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u0007HÆ\u0003Ja\u0010\u0010\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00072$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R-\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR9\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoGamesByCategoriesResponse;", "", FirebaseAnalytics.Param.ITEMS, "Ljava/util/HashMap;", "", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "Lkotlin/collections/HashMap;", DebugMeta.JsonKeys.IMAGES, "Lcom/softlabs/network/model/response/casino/CasinoGameImages;", "(Ljava/util/HashMap;Ljava/util/HashMap;)V", "getImages", "()Ljava/util/HashMap;", "getItems", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoGamesByCategoriesResponse {
    private final HashMap<String, CasinoGameImages> images;
    private final HashMap<String, List<CasinoGame>> items;

    public CasinoGamesByCategoriesResponse() {
        this(null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CasinoGamesByCategoriesResponse copy$default(CasinoGamesByCategoriesResponse casinoGamesByCategoriesResponse, HashMap hashMap, HashMap hashMap2, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = casinoGamesByCategoriesResponse.items;
        }
        if ((i & 2) != 0) {
            hashMap2 = casinoGamesByCategoriesResponse.images;
        }
        return casinoGamesByCategoriesResponse.copy(hashMap, hashMap2);
    }

    public final HashMap<String, List<CasinoGame>> component1() {
        return this.items;
    }

    public final HashMap<String, CasinoGameImages> component2() {
        return this.images;
    }

    public final CasinoGamesByCategoriesResponse copy(HashMap<String, List<CasinoGame>> items, HashMap<String, CasinoGameImages> images) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(images, "images");
        return new CasinoGamesByCategoriesResponse(items, images);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoGamesByCategoriesResponse) {
            CasinoGamesByCategoriesResponse casinoGamesByCategoriesResponse = (CasinoGamesByCategoriesResponse) obj;
            return Intrinsics.areEqual(this.items, casinoGamesByCategoriesResponse.items) && Intrinsics.areEqual(this.images, casinoGamesByCategoriesResponse.images);
        }
        return false;
    }

    public int hashCode() {
        return (this.items.hashCode() * 31) + this.images.hashCode();
    }

    public String toString() {
        HashMap<String, List<CasinoGame>> hashMap = this.items;
        HashMap<String, CasinoGameImages> hashMap2 = this.images;
        return "CasinoGamesByCategoriesResponse(items=" + hashMap + ", images=" + hashMap2 + ")";
    }

    public CasinoGamesByCategoriesResponse(HashMap<String, List<CasinoGame>> items, HashMap<String, CasinoGameImages> images) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(images, "images");
        this.items = items;
        this.images = images;
    }

    public /* synthetic */ CasinoGamesByCategoriesResponse(HashMap hashMap, HashMap hashMap2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : hashMap, (i & 2) != 0 ? new HashMap() : hashMap2);
    }

    public final HashMap<String, List<CasinoGame>> getItems() {
        return this.items;
    }

    public final HashMap<String, CasinoGameImages> getImages() {
        return this.images;
    }
}
