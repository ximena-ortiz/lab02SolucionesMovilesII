package com.softlabs.core.data.models;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportBackground.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/core/data/models/SportBackground;", "", "id", "", "backgroundImage", "", "type", "(JLjava/lang/String;J)V", "getBackgroundImage", "()Ljava/lang/String;", "getId", "()J", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportBackground {
    private final String backgroundImage;
    private final long id;
    private final long type;

    public static /* synthetic */ SportBackground copy$default(SportBackground sportBackground, long j, String str, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = sportBackground.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = sportBackground.backgroundImage;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j2 = sportBackground.type;
        }
        return sportBackground.copy(j3, str2, j2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.backgroundImage;
    }

    public final long component3() {
        return this.type;
    }

    public final SportBackground copy(long j, String backgroundImage, long j2) {
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        return new SportBackground(j, backgroundImage, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportBackground) {
            SportBackground sportBackground = (SportBackground) obj;
            return this.id == sportBackground.id && Intrinsics.areEqual(this.backgroundImage, sportBackground.backgroundImage) && this.type == sportBackground.type;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.backgroundImage.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.type);
    }

    public String toString() {
        long j = this.id;
        String str = this.backgroundImage;
        long j2 = this.type;
        return "SportBackground(id=" + j + ", backgroundImage=" + str + ", type=" + j2 + ")";
    }

    public SportBackground(long j, String backgroundImage, long j2) {
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        this.id = j;
        this.backgroundImage = backgroundImage;
        this.type = j2;
    }

    public final long getId() {
        return this.id;
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final long getType() {
        return this.type;
    }
}
