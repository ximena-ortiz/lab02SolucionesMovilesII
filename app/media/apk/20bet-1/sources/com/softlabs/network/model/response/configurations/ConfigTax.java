package com.softlabs.network.model.response.configurations;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigTax.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006 "}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigTax;", "", "enabled", "", "strategyType", "", "winTaxPercent", "", "exciseTaxPercent", "minOddWhenTaxApplied", "(ZLjava/lang/Integer;FFF)V", "getEnabled", "()Z", "getExciseTaxPercent", "()F", "getMinOddWhenTaxApplied", "getStrategyType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWinTaxPercent", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/Integer;FFF)Lcom/softlabs/network/model/response/configurations/ConfigTax;", "equals", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigTax {
    private final boolean enabled;
    @SerializedName("exciseTaxSize")
    private final float exciseTaxPercent;
    private final float minOddWhenTaxApplied;
    private final Integer strategyType;
    @SerializedName("size")
    private final float winTaxPercent;

    public static /* synthetic */ ConfigTax copy$default(ConfigTax configTax, boolean z, Integer num, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = configTax.enabled;
        }
        if ((i & 2) != 0) {
            num = configTax.strategyType;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            f = configTax.winTaxPercent;
        }
        float f4 = f;
        if ((i & 8) != 0) {
            f2 = configTax.exciseTaxPercent;
        }
        float f5 = f2;
        if ((i & 16) != 0) {
            f3 = configTax.minOddWhenTaxApplied;
        }
        return configTax.copy(z, num2, f4, f5, f3);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final Integer component2() {
        return this.strategyType;
    }

    public final float component3() {
        return this.winTaxPercent;
    }

    public final float component4() {
        return this.exciseTaxPercent;
    }

    public final float component5() {
        return this.minOddWhenTaxApplied;
    }

    public final ConfigTax copy(boolean z, Integer num, float f, float f2, float f3) {
        return new ConfigTax(z, num, f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigTax) {
            ConfigTax configTax = (ConfigTax) obj;
            return this.enabled == configTax.enabled && Intrinsics.areEqual(this.strategyType, configTax.strategyType) && Float.compare(this.winTaxPercent, configTax.winTaxPercent) == 0 && Float.compare(this.exciseTaxPercent, configTax.exciseTaxPercent) == 0 && Float.compare(this.minOddWhenTaxApplied, configTax.minOddWhenTaxApplied) == 0;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.enabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Integer num = this.strategyType;
        return ((((((i + (num == null ? 0 : num.hashCode())) * 31) + Float.floatToIntBits(this.winTaxPercent)) * 31) + Float.floatToIntBits(this.exciseTaxPercent)) * 31) + Float.floatToIntBits(this.minOddWhenTaxApplied);
    }

    public String toString() {
        boolean z = this.enabled;
        Integer num = this.strategyType;
        float f = this.winTaxPercent;
        float f2 = this.exciseTaxPercent;
        float f3 = this.minOddWhenTaxApplied;
        return "ConfigTax(enabled=" + z + ", strategyType=" + num + ", winTaxPercent=" + f + ", exciseTaxPercent=" + f2 + ", minOddWhenTaxApplied=" + f3 + ")";
    }

    public ConfigTax(boolean z, Integer num, float f, float f2, float f3) {
        this.enabled = z;
        this.strategyType = num;
        this.winTaxPercent = f;
        this.exciseTaxPercent = f2;
        this.minOddWhenTaxApplied = f3;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Integer getStrategyType() {
        return this.strategyType;
    }

    public final float getWinTaxPercent() {
        return this.winTaxPercent;
    }

    public final float getExciseTaxPercent() {
        return this.exciseTaxPercent;
    }

    public final float getMinOddWhenTaxApplied() {
        return this.minOddWhenTaxApplied;
    }
}
