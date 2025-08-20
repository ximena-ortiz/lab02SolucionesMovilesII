package com.softlabs.bet20.model.betOld;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
/* compiled from: Info.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0005\"\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/model/betOld/Info;", "", "()V", "isCashOut", "", "()Z", "setCashOut", "(Z)V", "isFalseCashOut", "setFalseCashOut", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Info {
    public static final int $stable = 8;
    @SerializedName("isCashOut")
    private boolean isCashOut;
    @SerializedName("falseCashOut")
    private boolean isFalseCashOut;

    public final boolean isCashOut() {
        return this.isCashOut;
    }

    public final void setCashOut(boolean z) {
        this.isCashOut = z;
    }

    public final boolean isFalseCashOut() {
        return this.isFalseCashOut;
    }

    public final void setFalseCashOut(boolean z) {
        this.isFalseCashOut = z;
    }
}
