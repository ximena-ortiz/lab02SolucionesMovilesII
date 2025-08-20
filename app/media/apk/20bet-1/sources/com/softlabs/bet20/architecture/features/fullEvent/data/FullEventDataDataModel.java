package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventDataDataModel;", "", "events", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventEvent;", "relations", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;)V", "getEvents", "()Ljava/util/List;", "getRelations", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventDataDataModel {
    public static final int $stable = 8;
    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<FullEventEvent> events;
    private final FullEventRelations relations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FullEventDataDataModel copy$default(FullEventDataDataModel fullEventDataDataModel, List list, FullEventRelations fullEventRelations, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fullEventDataDataModel.events;
        }
        if ((i & 2) != 0) {
            fullEventRelations = fullEventDataDataModel.relations;
        }
        return fullEventDataDataModel.copy(list, fullEventRelations);
    }

    public final List<FullEventEvent> component1() {
        return this.events;
    }

    public final FullEventRelations component2() {
        return this.relations;
    }

    public final FullEventDataDataModel copy(List<FullEventEvent> events, FullEventRelations fullEventRelations) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new FullEventDataDataModel(events, fullEventRelations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventDataDataModel) {
            FullEventDataDataModel fullEventDataDataModel = (FullEventDataDataModel) obj;
            return Intrinsics.areEqual(this.events, fullEventDataDataModel.events) && Intrinsics.areEqual(this.relations, fullEventDataDataModel.relations);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.events.hashCode() * 31;
        FullEventRelations fullEventRelations = this.relations;
        return hashCode + (fullEventRelations == null ? 0 : fullEventRelations.hashCode());
    }

    public String toString() {
        List<FullEventEvent> list = this.events;
        FullEventRelations fullEventRelations = this.relations;
        return "FullEventDataDataModel(events=" + list + ", relations=" + fullEventRelations + ")";
    }

    public FullEventDataDataModel(List<FullEventEvent> events, FullEventRelations fullEventRelations) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.events = events;
        this.relations = fullEventRelations;
    }

    public final List<FullEventEvent> getEvents() {
        return this.events;
    }

    public final FullEventRelations getRelations() {
        return this.relations;
    }
}
