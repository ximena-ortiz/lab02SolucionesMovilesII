package com.softlabs.bet20.architecture.features.fullLeague.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDomainModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState;", "", "()V", "Default", "NoDataForEventFound", "Success", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$Default;", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$NoDataForEventFound;", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class OutrightDomainState {
    public static final int $stable = 0;

    public /* synthetic */ OutrightDomainState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: FullLeagueDomainModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$Default;", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Default extends OutrightDomainState {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }
    }

    private OutrightDomainState() {
    }

    /* compiled from: FullLeagueDomainModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$Success;", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState;", "fullLeagueDomainModel", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/FullLeagueDomainModel;", "(Lcom/softlabs/bet20/architecture/features/fullLeague/domain/FullLeagueDomainModel;)V", "getFullLeagueDomainModel", "()Lcom/softlabs/bet20/architecture/features/fullLeague/domain/FullLeagueDomainModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Success extends OutrightDomainState {
        public static final int $stable = 8;
        private final FullLeagueDomainModel fullLeagueDomainModel;

        public static /* synthetic */ Success copy$default(Success success, FullLeagueDomainModel fullLeagueDomainModel, int i, Object obj) {
            if ((i & 1) != 0) {
                fullLeagueDomainModel = success.fullLeagueDomainModel;
            }
            return success.copy(fullLeagueDomainModel);
        }

        public final FullLeagueDomainModel component1() {
            return this.fullLeagueDomainModel;
        }

        public final Success copy(FullLeagueDomainModel fullLeagueDomainModel) {
            return new Success(fullLeagueDomainModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.fullLeagueDomainModel, ((Success) obj).fullLeagueDomainModel);
        }

        public int hashCode() {
            FullLeagueDomainModel fullLeagueDomainModel = this.fullLeagueDomainModel;
            if (fullLeagueDomainModel == null) {
                return 0;
            }
            return fullLeagueDomainModel.hashCode();
        }

        public String toString() {
            FullLeagueDomainModel fullLeagueDomainModel = this.fullLeagueDomainModel;
            return "Success(fullLeagueDomainModel=" + fullLeagueDomainModel + ")";
        }

        public Success(FullLeagueDomainModel fullLeagueDomainModel) {
            super(null);
            this.fullLeagueDomainModel = fullLeagueDomainModel;
        }

        public final FullLeagueDomainModel getFullLeagueDomainModel() {
            return this.fullLeagueDomainModel;
        }
    }

    /* compiled from: FullLeagueDomainModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState$NoDataForEventFound;", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class NoDataForEventFound extends OutrightDomainState {
        public static final int $stable = 0;
        public static final NoDataForEventFound INSTANCE = new NoDataForEventFound();

        private NoDataForEventFound() {
            super(null);
        }
    }
}
