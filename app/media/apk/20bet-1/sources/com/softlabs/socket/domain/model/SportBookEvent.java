package com.softlabs.socket.domain.model;

import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportBookEvent.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/socket/domain/model/SportBookEvent;", "", "OddsChange", "SportStatusChanged", "Lcom/softlabs/socket/domain/model/SportBookEvent$OddsChange;", "Lcom/softlabs/socket/domain/model/SportBookEvent$SportStatusChanged;", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SportBookEvent {

    /* compiled from: SportBookEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/socket/domain/model/SportBookEvent$OddsChange;", "Lcom/softlabs/socket/domain/model/SportBookEvent;", "payload", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "(Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;)V", "getPayload", "()Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class OddsChange implements SportBookEvent {
        private final OddsChangePayload payload;

        public static /* synthetic */ OddsChange copy$default(OddsChange oddsChange, OddsChangePayload oddsChangePayload, int i, Object obj) {
            if ((i & 1) != 0) {
                oddsChangePayload = oddsChange.payload;
            }
            return oddsChange.copy(oddsChangePayload);
        }

        public final OddsChangePayload component1() {
            return this.payload;
        }

        public final OddsChange copy(OddsChangePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new OddsChange(payload);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OddsChange) && Intrinsics.areEqual(this.payload, ((OddsChange) obj).payload);
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        public String toString() {
            OddsChangePayload oddsChangePayload = this.payload;
            return "OddsChange(payload=" + oddsChangePayload + ")";
        }

        public OddsChange(OddsChangePayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.payload = payload;
        }

        public final OddsChangePayload getPayload() {
            return this.payload;
        }
    }

    /* compiled from: SportBookEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/socket/domain/model/SportBookEvent$SportStatusChanged;", "Lcom/softlabs/socket/domain/model/SportBookEvent;", "payload", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "(Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;)V", "getPayload", "()Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class SportStatusChanged implements SportBookEvent {
        private final SportStatusChangedPayload payload;

        public static /* synthetic */ SportStatusChanged copy$default(SportStatusChanged sportStatusChanged, SportStatusChangedPayload sportStatusChangedPayload, int i, Object obj) {
            if ((i & 1) != 0) {
                sportStatusChangedPayload = sportStatusChanged.payload;
            }
            return sportStatusChanged.copy(sportStatusChangedPayload);
        }

        public final SportStatusChangedPayload component1() {
            return this.payload;
        }

        public final SportStatusChanged copy(SportStatusChangedPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new SportStatusChanged(payload);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SportStatusChanged) && Intrinsics.areEqual(this.payload, ((SportStatusChanged) obj).payload);
        }

        public int hashCode() {
            return this.payload.hashCode();
        }

        public String toString() {
            SportStatusChangedPayload sportStatusChangedPayload = this.payload;
            return "SportStatusChanged(payload=" + sportStatusChangedPayload + ")";
        }

        public SportStatusChanged(SportStatusChangedPayload payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.payload = payload;
        }

        public final SportStatusChangedPayload getPayload() {
            return this.payload;
        }
    }
}
