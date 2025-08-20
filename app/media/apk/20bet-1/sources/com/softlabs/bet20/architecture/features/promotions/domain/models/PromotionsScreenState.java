package com.softlabs.bet20.architecture.features.promotions.domain.models;

import com.softlabs.bet20.architecture.features.promotions.presentation.PromotionItemFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionsScreenState.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState;", "", "()V", "Error", "Loading", "Success", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Error;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Loading;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class PromotionsScreenState {
    public static final int $stable = 0;

    public /* synthetic */ PromotionsScreenState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PromotionsScreenState() {
    }

    /* compiled from: PromotionsScreenState.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Success;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState;", "tabLabels", "", "", "fragmentList", "Lcom/softlabs/bet20/architecture/features/promotions/presentation/PromotionItemFragment;", "(Ljava/util/List;Ljava/util/List;)V", "getFragmentList", "()Ljava/util/List;", "getTabLabels", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success extends PromotionsScreenState {
        public static final int $stable = 8;
        private final List<PromotionItemFragment> fragmentList;
        private final List<Integer> tabLabels;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.tabLabels;
            }
            if ((i & 2) != 0) {
                list2 = success.fragmentList;
            }
            return success.copy(list, list2);
        }

        public final List<Integer> component1() {
            return this.tabLabels;
        }

        public final List<PromotionItemFragment> component2() {
            return this.fragmentList;
        }

        public final Success copy(List<Integer> tabLabels, List<PromotionItemFragment> fragmentList) {
            Intrinsics.checkNotNullParameter(tabLabels, "tabLabels");
            Intrinsics.checkNotNullParameter(fragmentList, "fragmentList");
            return new Success(tabLabels, fragmentList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Success) {
                Success success = (Success) obj;
                return Intrinsics.areEqual(this.tabLabels, success.tabLabels) && Intrinsics.areEqual(this.fragmentList, success.fragmentList);
            }
            return false;
        }

        public int hashCode() {
            return (this.tabLabels.hashCode() * 31) + this.fragmentList.hashCode();
        }

        public String toString() {
            List<Integer> list = this.tabLabels;
            List<PromotionItemFragment> list2 = this.fragmentList;
            return "Success(tabLabels=" + list + ", fragmentList=" + list2 + ")";
        }

        public final List<Integer> getTabLabels() {
            return this.tabLabels;
        }

        public final List<PromotionItemFragment> getFragmentList() {
            return this.fragmentList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<Integer> tabLabels, List<PromotionItemFragment> fragmentList) {
            super(null);
            Intrinsics.checkNotNullParameter(tabLabels, "tabLabels");
            Intrinsics.checkNotNullParameter(fragmentList, "fragmentList");
            this.tabLabels = tabLabels;
            this.fragmentList = fragmentList;
        }
    }

    /* compiled from: PromotionsScreenState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Loading;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Loading extends PromotionsScreenState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* compiled from: PromotionsScreenState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState$Error;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsScreenState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error extends PromotionsScreenState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }
}
