package com.softlabs.network.model.request.bet_duration;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetDurationModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;", "", "metric", "", "value", "", "labels", "Lcom/softlabs/network/model/request/bet_duration/BetDurationLabels;", "(Ljava/lang/String;JLcom/softlabs/network/model/request/bet_duration/BetDurationLabels;)V", "getLabels", "()Lcom/softlabs/network/model/request/bet_duration/BetDurationLabels;", "getMetric", "()Ljava/lang/String;", "getValue", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetDurationRequestModel {
    private final BetDurationLabels labels;
    private final String metric;
    private final long value;

    public static /* synthetic */ BetDurationRequestModel copy$default(BetDurationRequestModel betDurationRequestModel, String str, long j, BetDurationLabels betDurationLabels, int i, Object obj) {
        if ((i & 1) != 0) {
            str = betDurationRequestModel.metric;
        }
        if ((i & 2) != 0) {
            j = betDurationRequestModel.value;
        }
        if ((i & 4) != 0) {
            betDurationLabels = betDurationRequestModel.labels;
        }
        return betDurationRequestModel.copy(str, j, betDurationLabels);
    }

    public final String component1() {
        return this.metric;
    }

    public final long component2() {
        return this.value;
    }

    public final BetDurationLabels component3() {
        return this.labels;
    }

    public final BetDurationRequestModel copy(String metric, long j, BetDurationLabels labels) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(labels, "labels");
        return new BetDurationRequestModel(metric, j, labels);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetDurationRequestModel) {
            BetDurationRequestModel betDurationRequestModel = (BetDurationRequestModel) obj;
            return Intrinsics.areEqual(this.metric, betDurationRequestModel.metric) && this.value == betDurationRequestModel.value && Intrinsics.areEqual(this.labels, betDurationRequestModel.labels);
        }
        return false;
    }

    public int hashCode() {
        return (((this.metric.hashCode() * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.value)) * 31) + this.labels.hashCode();
    }

    public String toString() {
        String str = this.metric;
        long j = this.value;
        BetDurationLabels betDurationLabels = this.labels;
        return "BetDurationRequestModel(metric=" + str + ", value=" + j + ", labels=" + betDurationLabels + ")";
    }

    public BetDurationRequestModel(String metric, long j, BetDurationLabels labels) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(labels, "labels");
        this.metric = metric;
        this.value = j;
        this.labels = labels;
    }

    public /* synthetic */ BetDurationRequestModel(String str, long j, BetDurationLabels betDurationLabels, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "bet_duration_ms" : str, j, betDurationLabels);
    }

    public final String getMetric() {
        return this.metric;
    }

    public final long getValue() {
        return this.value;
    }

    public final BetDurationLabels getLabels() {
        return this.labels;
    }
}
