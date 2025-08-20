package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionEpoxyModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/PromotionItem;", "", "id", "", "promotionName", "url", "action", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAction", "()Lkotlin/jvm/functions/Function1;", "getId", "()Ljava/lang/String;", "getPromotionName", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionItem {
    public static final int $stable = 0;
    private final Function1<PromotionItem, Unit> action;
    private final String id;
    private final String promotionName;
    private final String url;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PromotionItem copy$default(PromotionItem promotionItem, String str, String str2, String str3, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = promotionItem.id;
        }
        if ((i & 2) != 0) {
            str2 = promotionItem.promotionName;
        }
        if ((i & 4) != 0) {
            str3 = promotionItem.url;
        }
        if ((i & 8) != 0) {
            function1 = promotionItem.action;
        }
        return promotionItem.copy(str, str2, str3, function1);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.promotionName;
    }

    public final String component3() {
        return this.url;
    }

    public final Function1<PromotionItem, Unit> component4() {
        return this.action;
    }

    public final PromotionItem copy(String id, String promotionName, String url, Function1<? super PromotionItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(promotionName, "promotionName");
        Intrinsics.checkNotNullParameter(url, "url");
        return new PromotionItem(id, promotionName, url, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionItem) {
            PromotionItem promotionItem = (PromotionItem) obj;
            return Intrinsics.areEqual(this.id, promotionItem.id) && Intrinsics.areEqual(this.promotionName, promotionItem.promotionName) && Intrinsics.areEqual(this.url, promotionItem.url) && Intrinsics.areEqual(this.action, promotionItem.action);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.promotionName.hashCode()) * 31) + this.url.hashCode()) * 31;
        Function1<PromotionItem, Unit> function1 = this.action;
        return hashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        String str = this.id;
        String str2 = this.promotionName;
        String str3 = this.url;
        Function1<PromotionItem, Unit> function1 = this.action;
        return "PromotionItem(id=" + str + ", promotionName=" + str2 + ", url=" + str3 + ", action=" + function1 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromotionItem(String id, String promotionName, String url, Function1<? super PromotionItem, Unit> function1) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(promotionName, "promotionName");
        Intrinsics.checkNotNullParameter(url, "url");
        this.id = id;
        this.promotionName = promotionName;
        this.url = url;
        this.action = function1;
    }

    public /* synthetic */ PromotionItem(String str, String str2, String str3, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : function1);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPromotionName() {
        return this.promotionName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Function1<PromotionItem, Unit> getAction() {
        return this.action;
    }
}
