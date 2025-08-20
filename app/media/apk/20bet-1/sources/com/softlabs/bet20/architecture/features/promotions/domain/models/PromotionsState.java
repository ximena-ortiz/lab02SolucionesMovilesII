package com.softlabs.bet20.architecture.features.promotions.domain.models;

import com.softlabs.core.domain.enums.PromotionsType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionsState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "", "()V", "Error", "Loading", "Success", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Error;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Loading;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class PromotionsState {
    public static final int $stable = 0;

    public /* synthetic */ PromotionsState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PromotionsState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J+\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Success;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "promotionsDomainDataList", "", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsDomainData;", "currentPromotionsTypesList", "Lcom/softlabs/core/domain/enums/PromotionsType;", "(Ljava/util/List;Ljava/util/List;)V", "getCurrentPromotionsTypesList", "()Ljava/util/List;", "getPromotionsDomainDataList", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success extends PromotionsState {
        public static final int $stable = 8;
        private final List<PromotionsType> currentPromotionsTypesList;
        private final List<PromotionsDomainData> promotionsDomainDataList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.promotionsDomainDataList;
            }
            if ((i & 2) != 0) {
                list2 = success.currentPromotionsTypesList;
            }
            return success.copy(list, list2);
        }

        public final List<PromotionsDomainData> component1() {
            return this.promotionsDomainDataList;
        }

        public final List<PromotionsType> component2() {
            return this.currentPromotionsTypesList;
        }

        public final Success copy(List<PromotionsDomainData> promotionsDomainDataList, List<? extends PromotionsType> list) {
            Intrinsics.checkNotNullParameter(promotionsDomainDataList, "promotionsDomainDataList");
            return new Success(promotionsDomainDataList, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Success) {
                Success success = (Success) obj;
                return Intrinsics.areEqual(this.promotionsDomainDataList, success.promotionsDomainDataList) && Intrinsics.areEqual(this.currentPromotionsTypesList, success.currentPromotionsTypesList);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.promotionsDomainDataList.hashCode() * 31;
            List<PromotionsType> list = this.currentPromotionsTypesList;
            return hashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            List<PromotionsDomainData> list = this.promotionsDomainDataList;
            List<PromotionsType> list2 = this.currentPromotionsTypesList;
            return "Success(promotionsDomainDataList=" + list + ", currentPromotionsTypesList=" + list2 + ")";
        }

        public /* synthetic */ Success(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : list2);
        }

        public final List<PromotionsDomainData> getPromotionsDomainDataList() {
            return this.promotionsDomainDataList;
        }

        public final List<PromotionsType> getCurrentPromotionsTypesList() {
            return this.currentPromotionsTypesList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Success(List<PromotionsDomainData> promotionsDomainDataList, List<? extends PromotionsType> list) {
            super(null);
            Intrinsics.checkNotNullParameter(promotionsDomainDataList, "promotionsDomainDataList");
            this.promotionsDomainDataList = promotionsDomainDataList;
            this.currentPromotionsTypesList = list;
        }
    }

    private PromotionsState() {
    }

    /* compiled from: PromotionsState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Error;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error extends PromotionsState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* compiled from: PromotionsState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState$Loading;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Loading extends PromotionsState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }
}
