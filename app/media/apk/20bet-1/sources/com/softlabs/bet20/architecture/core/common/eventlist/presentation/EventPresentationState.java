package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListPresentationData.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "", "()V", "Error", "Loading", "Success", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Error;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Loading;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Success;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class EventPresentationState {
    public static final int $stable = 0;

    public /* synthetic */ EventPresentationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EventPresentationState() {
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Success;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "eventList", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "outrightData", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/OutrightData;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/OutrightData;)V", "getEventList", "()Ljava/util/List;", "getOutrightData", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/OutrightData;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Success extends EventPresentationState {
        public static final int $stable = 8;
        private final List<EventListPresentationData> eventList;
        private final OutrightData outrightData;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, OutrightData outrightData, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.eventList;
            }
            if ((i & 2) != 0) {
                outrightData = success.outrightData;
            }
            return success.copy(list, outrightData);
        }

        public final List<EventListPresentationData> component1() {
            return this.eventList;
        }

        public final OutrightData component2() {
            return this.outrightData;
        }

        public final Success copy(List<EventListPresentationData> eventList, OutrightData outrightData) {
            Intrinsics.checkNotNullParameter(eventList, "eventList");
            return new Success(eventList, outrightData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Success) {
                Success success = (Success) obj;
                return Intrinsics.areEqual(this.eventList, success.eventList) && Intrinsics.areEqual(this.outrightData, success.outrightData);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.eventList.hashCode() * 31;
            OutrightData outrightData = this.outrightData;
            return hashCode + (outrightData == null ? 0 : outrightData.hashCode());
        }

        public String toString() {
            List<EventListPresentationData> list = this.eventList;
            OutrightData outrightData = this.outrightData;
            return "Success(eventList=" + list + ", outrightData=" + outrightData + ")";
        }

        public final List<EventListPresentationData> getEventList() {
            return this.eventList;
        }

        public final OutrightData getOutrightData() {
            return this.outrightData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<EventListPresentationData> eventList, OutrightData outrightData) {
            super(null);
            Intrinsics.checkNotNullParameter(eventList, "eventList");
            this.eventList = eventList;
            this.outrightData = outrightData;
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Error;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Error extends EventPresentationState {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }

    /* compiled from: EventListPresentationData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState$Loading;", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventPresentationState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Loading extends EventPresentationState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }
}
