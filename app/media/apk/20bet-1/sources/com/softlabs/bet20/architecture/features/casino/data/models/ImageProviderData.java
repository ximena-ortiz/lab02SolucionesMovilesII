package com.softlabs.bet20.architecture.features.casino.data.models;

import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.network.model.response.casino.CasinoGameImages;
import io.sentry.protocol.DebugMeta;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ImageProviderData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J%\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J?\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032$\b\u0002\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/data/models/ImageProviderData;", "", "games", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", DebugMeta.JsonKeys.IMAGES, "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/casino/CasinoGameImages;", "Lkotlin/collections/HashMap;", "(Ljava/util/List;Ljava/util/HashMap;)V", "getGames", "()Ljava/util/List;", "getImages", "()Ljava/util/HashMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ImageProviderData {
    public static final int $stable = 8;
    private final List<CasinoGame> games;
    private final HashMap<String, CasinoGameImages> images;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImageProviderData copy$default(ImageProviderData imageProviderData, List list, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            list = imageProviderData.games;
        }
        if ((i & 2) != 0) {
            hashMap = imageProviderData.images;
        }
        return imageProviderData.copy(list, hashMap);
    }

    public final List<CasinoGame> component1() {
        return this.games;
    }

    public final HashMap<String, CasinoGameImages> component2() {
        return this.images;
    }

    public final ImageProviderData copy(List<CasinoGame> games, HashMap<String, CasinoGameImages> images) {
        Intrinsics.checkNotNullParameter(games, "games");
        Intrinsics.checkNotNullParameter(images, "images");
        return new ImageProviderData(games, images);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageProviderData) {
            ImageProviderData imageProviderData = (ImageProviderData) obj;
            return Intrinsics.areEqual(this.games, imageProviderData.games) && Intrinsics.areEqual(this.images, imageProviderData.images);
        }
        return false;
    }

    public int hashCode() {
        return (this.games.hashCode() * 31) + this.images.hashCode();
    }

    public String toString() {
        List<CasinoGame> list = this.games;
        HashMap<String, CasinoGameImages> hashMap = this.images;
        return "ImageProviderData(games=" + list + ", images=" + hashMap + ")";
    }

    public ImageProviderData(List<CasinoGame> games, HashMap<String, CasinoGameImages> images) {
        Intrinsics.checkNotNullParameter(games, "games");
        Intrinsics.checkNotNullParameter(images, "images");
        this.games = games;
        this.images = images;
    }

    public final List<CasinoGame> getGames() {
        return this.games;
    }

    public final HashMap<String, CasinoGameImages> getImages() {
        return this.images;
    }
}
