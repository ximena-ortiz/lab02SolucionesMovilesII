package com.softlabs.network.model.response.coupon;

import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/coupon/PotentialWinItem;", "", "single", "", "multi", AmplitudeUtilsKt.KEYBOARD_TYPE_SYSTEM_PARAMETER, "", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)V", "getMulti", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSingle", "getSystem", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;)Lcom/softlabs/network/model/response/coupon/PotentialWinItem;", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PotentialWinItem {
    private final Float multi;
    private final Float single;
    private final List<Object> system;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PotentialWinItem copy$default(PotentialWinItem potentialWinItem, Float f, Float f2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            f = potentialWinItem.single;
        }
        if ((i & 2) != 0) {
            f2 = potentialWinItem.multi;
        }
        if ((i & 4) != 0) {
            list = potentialWinItem.system;
        }
        return potentialWinItem.copy(f, f2, list);
    }

    public final Float component1() {
        return this.single;
    }

    public final Float component2() {
        return this.multi;
    }

    public final List<Object> component3() {
        return this.system;
    }

    public final PotentialWinItem copy(Float f, Float f2, List<? extends Object> list) {
        return new PotentialWinItem(f, f2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PotentialWinItem) {
            PotentialWinItem potentialWinItem = (PotentialWinItem) obj;
            return Intrinsics.areEqual((Object) this.single, (Object) potentialWinItem.single) && Intrinsics.areEqual((Object) this.multi, (Object) potentialWinItem.multi) && Intrinsics.areEqual(this.system, potentialWinItem.system);
        }
        return false;
    }

    public int hashCode() {
        Float f = this.single;
        int hashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.multi;
        int hashCode2 = (hashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        List<Object> list = this.system;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        Float f = this.single;
        Float f2 = this.multi;
        List<Object> list = this.system;
        return "PotentialWinItem(single=" + f + ", multi=" + f2 + ", system=" + list + ")";
    }

    public PotentialWinItem(Float f, Float f2, List<? extends Object> list) {
        this.single = f;
        this.multi = f2;
        this.system = list;
    }

    public final Float getSingle() {
        return this.single;
    }

    public final Float getMulti() {
        return this.multi;
    }

    public final List<Object> getSystem() {
        return this.system;
    }
}
