package com.softlabs.socket.domain.model;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BroadcastSocketEvent.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u000b\f\r\u000e\u000fB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState;", "", "()V", GlobalKt.ARG_EVENT_ID, "", "getEventId", "()J", "link", "", "getLink", "()Ljava/lang/String;", "BroadcastAdded", "BroadcastDisabled", "BroadcastEnabled", "BroadcastRemoved", "BroadcastUpdated", "Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastAdded;", "Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastDisabled;", "Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastEnabled;", "Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastRemoved;", "Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastUpdated;", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class BroadcastState {
    public /* synthetic */ BroadcastState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getEventId();

    public abstract String getLink();

    private BroadcastState() {
    }

    /* compiled from: BroadcastSocketEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastAdded;", "Lcom/softlabs/socket/domain/model/BroadcastState;", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BroadcastAdded extends BroadcastState {
        private final long eventId;
        private final String link;

        public static /* synthetic */ BroadcastAdded copy$default(BroadcastAdded broadcastAdded, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = broadcastAdded.eventId;
            }
            if ((i & 2) != 0) {
                str = broadcastAdded.link;
            }
            return broadcastAdded.copy(j, str);
        }

        public final long component1() {
            return this.eventId;
        }

        public final String component2() {
            return this.link;
        }

        public final BroadcastAdded copy(long j, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            return new BroadcastAdded(j, link);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BroadcastAdded) {
                BroadcastAdded broadcastAdded = (BroadcastAdded) obj;
                return this.eventId == broadcastAdded.eventId && Intrinsics.areEqual(this.link, broadcastAdded.link);
            }
            return false;
        }

        public int hashCode() {
            return (EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.link.hashCode();
        }

        public String toString() {
            long j = this.eventId;
            String str = this.link;
            return "BroadcastAdded(eventId=" + j + ", link=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BroadcastAdded(long j, String link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.eventId = j;
            this.link = link;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public long getEventId() {
            return this.eventId;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public String getLink() {
            return this.link;
        }
    }

    /* compiled from: BroadcastSocketEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastUpdated;", "Lcom/softlabs/socket/domain/model/BroadcastState;", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BroadcastUpdated extends BroadcastState {
        private final long eventId;
        private final String link;

        public static /* synthetic */ BroadcastUpdated copy$default(BroadcastUpdated broadcastUpdated, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = broadcastUpdated.eventId;
            }
            if ((i & 2) != 0) {
                str = broadcastUpdated.link;
            }
            return broadcastUpdated.copy(j, str);
        }

        public final long component1() {
            return this.eventId;
        }

        public final String component2() {
            return this.link;
        }

        public final BroadcastUpdated copy(long j, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            return new BroadcastUpdated(j, link);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BroadcastUpdated) {
                BroadcastUpdated broadcastUpdated = (BroadcastUpdated) obj;
                return this.eventId == broadcastUpdated.eventId && Intrinsics.areEqual(this.link, broadcastUpdated.link);
            }
            return false;
        }

        public int hashCode() {
            return (EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.link.hashCode();
        }

        public String toString() {
            long j = this.eventId;
            String str = this.link;
            return "BroadcastUpdated(eventId=" + j + ", link=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BroadcastUpdated(long j, String link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.eventId = j;
            this.link = link;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public long getEventId() {
            return this.eventId;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public String getLink() {
            return this.link;
        }
    }

    /* compiled from: BroadcastSocketEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastEnabled;", "Lcom/softlabs/socket/domain/model/BroadcastState;", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BroadcastEnabled extends BroadcastState {
        private final long eventId;
        private final String link;

        public static /* synthetic */ BroadcastEnabled copy$default(BroadcastEnabled broadcastEnabled, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = broadcastEnabled.eventId;
            }
            if ((i & 2) != 0) {
                str = broadcastEnabled.link;
            }
            return broadcastEnabled.copy(j, str);
        }

        public final long component1() {
            return this.eventId;
        }

        public final String component2() {
            return this.link;
        }

        public final BroadcastEnabled copy(long j, String link) {
            Intrinsics.checkNotNullParameter(link, "link");
            return new BroadcastEnabled(j, link);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BroadcastEnabled) {
                BroadcastEnabled broadcastEnabled = (BroadcastEnabled) obj;
                return this.eventId == broadcastEnabled.eventId && Intrinsics.areEqual(this.link, broadcastEnabled.link);
            }
            return false;
        }

        public int hashCode() {
            return (EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.link.hashCode();
        }

        public String toString() {
            long j = this.eventId;
            String str = this.link;
            return "BroadcastEnabled(eventId=" + j + ", link=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BroadcastEnabled(long j, String link) {
            super(null);
            Intrinsics.checkNotNullParameter(link, "link");
            this.eventId = j;
            this.link = link;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public long getEventId() {
            return this.eventId;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public String getLink() {
            return this.link;
        }
    }

    /* compiled from: BroadcastSocketEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastDisabled;", "Lcom/softlabs/socket/domain/model/BroadcastState;", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BroadcastDisabled extends BroadcastState {
        private final long eventId;
        private final String link;

        public static /* synthetic */ BroadcastDisabled copy$default(BroadcastDisabled broadcastDisabled, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = broadcastDisabled.eventId;
            }
            if ((i & 2) != 0) {
                str = broadcastDisabled.link;
            }
            return broadcastDisabled.copy(j, str);
        }

        public final long component1() {
            return this.eventId;
        }

        public final String component2() {
            return this.link;
        }

        public final BroadcastDisabled copy(long j, String str) {
            return new BroadcastDisabled(j, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BroadcastDisabled) {
                BroadcastDisabled broadcastDisabled = (BroadcastDisabled) obj;
                return this.eventId == broadcastDisabled.eventId && Intrinsics.areEqual(this.link, broadcastDisabled.link);
            }
            return false;
        }

        public int hashCode() {
            int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
            String str = this.link;
            return m + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            long j = this.eventId;
            String str = this.link;
            return "BroadcastDisabled(eventId=" + j + ", link=" + str + ")";
        }

        public BroadcastDisabled(long j, String str) {
            super(null);
            this.eventId = j;
            this.link = str;
        }

        public /* synthetic */ BroadcastDisabled(long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? null : str);
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public long getEventId() {
            return this.eventId;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public String getLink() {
            return this.link;
        }
    }

    /* compiled from: BroadcastSocketEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/softlabs/socket/domain/model/BroadcastState$BroadcastRemoved;", "Lcom/softlabs/socket/domain/model/BroadcastState;", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BroadcastRemoved extends BroadcastState {
        private final long eventId;
        private final String link;

        public static /* synthetic */ BroadcastRemoved copy$default(BroadcastRemoved broadcastRemoved, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = broadcastRemoved.eventId;
            }
            if ((i & 2) != 0) {
                str = broadcastRemoved.link;
            }
            return broadcastRemoved.copy(j, str);
        }

        public final long component1() {
            return this.eventId;
        }

        public final String component2() {
            return this.link;
        }

        public final BroadcastRemoved copy(long j, String str) {
            return new BroadcastRemoved(j, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BroadcastRemoved) {
                BroadcastRemoved broadcastRemoved = (BroadcastRemoved) obj;
                return this.eventId == broadcastRemoved.eventId && Intrinsics.areEqual(this.link, broadcastRemoved.link);
            }
            return false;
        }

        public int hashCode() {
            int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
            String str = this.link;
            return m + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            long j = this.eventId;
            String str = this.link;
            return "BroadcastRemoved(eventId=" + j + ", link=" + str + ")";
        }

        public BroadcastRemoved(long j, String str) {
            super(null);
            this.eventId = j;
            this.link = str;
        }

        public /* synthetic */ BroadcastRemoved(long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? null : str);
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public long getEventId() {
            return this.eventId;
        }

        @Override // com.softlabs.socket.domain.model.BroadcastState
        public String getLink() {
            return this.link;
        }
    }
}
