package com.softlabs.network.model.response.casino;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoGame.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003Ja\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006+"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoGame;", "", "id", "", GlobalKt.ARG_TITLE, "", "identifier", "producer", "Lcom/softlabs/network/model/response/casino/Producer;", "category", "hasLive", "", "categories", "", "image", "(JLjava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/casino/Producer;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "getCategories", "()Ljava/util/List;", "getCategory", "()Ljava/lang/String;", "getHasLive", "()Z", "getId", "()J", "getIdentifier", "getImage", "getProducer", "()Lcom/softlabs/network/model/response/casino/Producer;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoGame {
    private final List<String> categories;
    private final String category;
    @SerializedName("has_live")
    private final boolean hasLive;
    private final long id;
    private final String identifier;
    private final String image;
    private final Producer producer;
    private final String title;

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.identifier;
    }

    public final Producer component4() {
        return this.producer;
    }

    public final String component5() {
        return this.category;
    }

    public final boolean component6() {
        return this.hasLive;
    }

    public final List<String> component7() {
        return this.categories;
    }

    public final String component8() {
        return this.image;
    }

    public final CasinoGame copy(long j, String title, String identifier, Producer producer, String category, boolean z, List<String> categories, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new CasinoGame(j, title, identifier, producer, category, z, categories, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoGame) {
            CasinoGame casinoGame = (CasinoGame) obj;
            return this.id == casinoGame.id && Intrinsics.areEqual(this.title, casinoGame.title) && Intrinsics.areEqual(this.identifier, casinoGame.identifier) && Intrinsics.areEqual(this.producer, casinoGame.producer) && Intrinsics.areEqual(this.category, casinoGame.category) && this.hasLive == casinoGame.hasLive && Intrinsics.areEqual(this.categories, casinoGame.categories) && Intrinsics.areEqual(this.image, casinoGame.image);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.title.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.producer.hashCode()) * 31) + this.category.hashCode()) * 31;
        boolean z = this.hasLive;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode = (((m + i) * 31) + this.categories.hashCode()) * 31;
        String str = this.image;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        long j = this.id;
        String str = this.title;
        String str2 = this.identifier;
        Producer producer = this.producer;
        String str3 = this.category;
        boolean z = this.hasLive;
        List<String> list = this.categories;
        String str4 = this.image;
        return "CasinoGame(id=" + j + ", title=" + str + ", identifier=" + str2 + ", producer=" + producer + ", category=" + str3 + ", hasLive=" + z + ", categories=" + list + ", image=" + str4 + ")";
    }

    public CasinoGame(long j, String title, String identifier, Producer producer, String category, boolean z, List<String> categories, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(producer, "producer");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.id = j;
        this.title = title;
        this.identifier = identifier;
        this.producer = producer;
        this.category = category;
        this.hasLive = z;
        this.categories = categories;
        this.image = str;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final Producer getProducer() {
        return this.producer;
    }

    public final String getCategory() {
        return this.category;
    }

    public final boolean getHasLive() {
        return this.hasLive;
    }

    public final List<String> getCategories() {
        return this.categories;
    }

    public final String getImage() {
        return this.image;
    }
}
