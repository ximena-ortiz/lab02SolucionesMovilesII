package com.softlabs.bet20.architecture.features.comboboost;

import com.softlabs.bet20.GlobalKt;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
/* compiled from: ComboBoostOddManager.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\b\u0010\n\u001a\u00020\bH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager;", "", "oddFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager$ComboBoostOdd;", "getOddFlow", "()Lkotlinx/coroutines/flow/Flow;", "emitOdd", "", Device.JsonKeys.MODEL, "userAddedNewOutcome", "ComboBoostOdd", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ComboBoostOddManager {
    void emitOdd(ComboBoostOdd comboBoostOdd);

    Flow<ComboBoostOdd> getOddFlow();

    void userAddedNewOutcome();

    /* compiled from: ComboBoostOddManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/comboboost/ComboBoostOddManager$ComboBoostOdd;", "", GlobalKt.STORY_POSITION, "", "totalCount", "odd", "", "(IIF)V", "getOdd", "()F", "getPosition", "()I", "getTotalCount", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ComboBoostOdd {
        public static final int $stable = 0;
        private final float odd;
        private final int position;
        private final int totalCount;

        public static /* synthetic */ ComboBoostOdd copy$default(ComboBoostOdd comboBoostOdd, int i, int i2, float f, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = comboBoostOdd.position;
            }
            if ((i3 & 2) != 0) {
                i2 = comboBoostOdd.totalCount;
            }
            if ((i3 & 4) != 0) {
                f = comboBoostOdd.odd;
            }
            return comboBoostOdd.copy(i, i2, f);
        }

        public final int component1() {
            return this.position;
        }

        public final int component2() {
            return this.totalCount;
        }

        public final float component3() {
            return this.odd;
        }

        public final ComboBoostOdd copy(int i, int i2, float f) {
            return new ComboBoostOdd(i, i2, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ComboBoostOdd) {
                ComboBoostOdd comboBoostOdd = (ComboBoostOdd) obj;
                return this.position == comboBoostOdd.position && this.totalCount == comboBoostOdd.totalCount && Float.compare(this.odd, comboBoostOdd.odd) == 0;
            }
            return false;
        }

        public int hashCode() {
            return (((this.position * 31) + this.totalCount) * 31) + Float.floatToIntBits(this.odd);
        }

        public String toString() {
            int i = this.position;
            int i2 = this.totalCount;
            float f = this.odd;
            return "ComboBoostOdd(position=" + i + ", totalCount=" + i2 + ", odd=" + f + ")";
        }

        public ComboBoostOdd(int i, int i2, float f) {
            this.position = i;
            this.totalCount = i2;
            this.odd = f;
        }

        public final float getOdd() {
            return this.odd;
        }

        public final int getPosition() {
            return this.position;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }
    }
}
