package com.softlabs.network.model.response;

import kotlin.Metadata;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/softlabs/network/model/response/TaxesData;", "", "betAmountAfterExciseTax", "", "exciseTaxAmount", "payoutAmountAfterExciseTax", "mainTaxAmount", "potentialWinAmount", "(FFFFF)V", "getBetAmountAfterExciseTax", "()F", "getExciseTaxAmount", "getMainTaxAmount", "getPayoutAmountAfterExciseTax", "getPotentialWinAmount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaxesData {
    private final float betAmountAfterExciseTax;
    private final float exciseTaxAmount;
    private final float mainTaxAmount;
    private final float payoutAmountAfterExciseTax;
    private final float potentialWinAmount;

    public static /* synthetic */ TaxesData copy$default(TaxesData taxesData, float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 1) != 0) {
            f = taxesData.betAmountAfterExciseTax;
        }
        if ((i & 2) != 0) {
            f2 = taxesData.exciseTaxAmount;
        }
        float f6 = f2;
        if ((i & 4) != 0) {
            f3 = taxesData.payoutAmountAfterExciseTax;
        }
        float f7 = f3;
        if ((i & 8) != 0) {
            f4 = taxesData.mainTaxAmount;
        }
        float f8 = f4;
        if ((i & 16) != 0) {
            f5 = taxesData.potentialWinAmount;
        }
        return taxesData.copy(f, f6, f7, f8, f5);
    }

    public final float component1() {
        return this.betAmountAfterExciseTax;
    }

    public final float component2() {
        return this.exciseTaxAmount;
    }

    public final float component3() {
        return this.payoutAmountAfterExciseTax;
    }

    public final float component4() {
        return this.mainTaxAmount;
    }

    public final float component5() {
        return this.potentialWinAmount;
    }

    public final TaxesData copy(float f, float f2, float f3, float f4, float f5) {
        return new TaxesData(f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TaxesData) {
            TaxesData taxesData = (TaxesData) obj;
            return Float.compare(this.betAmountAfterExciseTax, taxesData.betAmountAfterExciseTax) == 0 && Float.compare(this.exciseTaxAmount, taxesData.exciseTaxAmount) == 0 && Float.compare(this.payoutAmountAfterExciseTax, taxesData.payoutAmountAfterExciseTax) == 0 && Float.compare(this.mainTaxAmount, taxesData.mainTaxAmount) == 0 && Float.compare(this.potentialWinAmount, taxesData.potentialWinAmount) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Float.floatToIntBits(this.betAmountAfterExciseTax) * 31) + Float.floatToIntBits(this.exciseTaxAmount)) * 31) + Float.floatToIntBits(this.payoutAmountAfterExciseTax)) * 31) + Float.floatToIntBits(this.mainTaxAmount)) * 31) + Float.floatToIntBits(this.potentialWinAmount);
    }

    public String toString() {
        float f = this.betAmountAfterExciseTax;
        float f2 = this.exciseTaxAmount;
        float f3 = this.payoutAmountAfterExciseTax;
        float f4 = this.mainTaxAmount;
        float f5 = this.potentialWinAmount;
        return "TaxesData(betAmountAfterExciseTax=" + f + ", exciseTaxAmount=" + f2 + ", payoutAmountAfterExciseTax=" + f3 + ", mainTaxAmount=" + f4 + ", potentialWinAmount=" + f5 + ")";
    }

    public TaxesData(float f, float f2, float f3, float f4, float f5) {
        this.betAmountAfterExciseTax = f;
        this.exciseTaxAmount = f2;
        this.payoutAmountAfterExciseTax = f3;
        this.mainTaxAmount = f4;
        this.potentialWinAmount = f5;
    }

    public final float getBetAmountAfterExciseTax() {
        return this.betAmountAfterExciseTax;
    }

    public final float getExciseTaxAmount() {
        return this.exciseTaxAmount;
    }

    public final float getPayoutAmountAfterExciseTax() {
        return this.payoutAmountAfterExciseTax;
    }

    public final float getMainTaxAmount() {
        return this.mainTaxAmount;
    }

    public final float getPotentialWinAmount() {
        return this.potentialWinAmount;
    }
}
