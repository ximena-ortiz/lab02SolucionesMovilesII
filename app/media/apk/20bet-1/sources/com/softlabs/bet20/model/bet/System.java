package com.softlabs.bet20.model.bet;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
/* compiled from: System.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/model/bet/System;", "", "()V", "betsCount", "", "getBetsCount", "()I", "setBetsCount", "(I)V", "coefficient", "", "getCoefficient", "()F", "setCoefficient", "(F)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class System {
    public static final int $stable = 8;
    @SerializedName("betsCount")
    private int betsCount;
    @SerializedName("coefficient")
    private float coefficient;

    public final float getCoefficient() {
        return this.coefficient;
    }

    public final void setCoefficient(float f) {
        this.coefficient = f;
    }

    public final int getBetsCount() {
        return this.betsCount;
    }

    public final void setBetsCount(int i) {
        this.betsCount = i;
    }
}
