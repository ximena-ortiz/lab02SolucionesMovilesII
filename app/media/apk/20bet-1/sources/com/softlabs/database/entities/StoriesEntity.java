package com.softlabs.database.entities;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: StoriesEntity.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/softlabs/database/entities/StoriesEntity;", "", "id", "", "isStoriesEmpty", "", "(JZ)V", "getId", "()J", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StoriesEntity {
    private final long id;
    private final boolean isStoriesEmpty;

    public static /* synthetic */ StoriesEntity copy$default(StoriesEntity storiesEntity, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = storiesEntity.id;
        }
        if ((i & 2) != 0) {
            z = storiesEntity.isStoriesEmpty;
        }
        return storiesEntity.copy(j, z);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.isStoriesEmpty;
    }

    public final StoriesEntity copy(long j, boolean z) {
        return new StoriesEntity(j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StoriesEntity) {
            StoriesEntity storiesEntity = (StoriesEntity) obj;
            return this.id == storiesEntity.id && this.isStoriesEmpty == storiesEntity.isStoriesEmpty;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        boolean z = this.isStoriesEmpty;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return m + i;
    }

    public String toString() {
        long j = this.id;
        boolean z = this.isStoriesEmpty;
        return "StoriesEntity(id=" + j + ", isStoriesEmpty=" + z + ")";
    }

    public StoriesEntity(long j, boolean z) {
        this.id = j;
        this.isStoriesEmpty = z;
    }

    public /* synthetic */ StoriesEntity(long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, z);
    }

    public final long getId() {
        return this.id;
    }

    public final boolean isStoriesEmpty() {
        return this.isStoriesEmpty;
    }
}
