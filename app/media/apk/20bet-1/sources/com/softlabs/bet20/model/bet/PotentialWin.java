package com.softlabs.bet20.model.bet;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PotentialWin.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR:\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/model/bet/PotentialWin;", "", "()V", "multi", "", "getMulti", "()F", "setMulti", "(F)V", "single", "getSingle", "setSingle", AmplitudeUtilsKt.KEYBOARD_TYPE_SYSTEM_PARAMETER, "Ljava/util/HashMap;", "", "Lcom/softlabs/bet20/model/bet/System;", "Lkotlin/collections/HashMap;", "getSystem", "()Ljava/util/HashMap;", "setSystem", "(Ljava/util/HashMap;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PotentialWin {
    public static final int $stable = 8;
    @SerializedName("multi")
    private float multi;
    @SerializedName("single")
    private float single;
    @SerializedName(AmplitudeUtilsKt.KEYBOARD_TYPE_SYSTEM_PARAMETER)
    private HashMap<Integer, System> system = new HashMap<>();

    public final float getSingle() {
        return this.single;
    }

    public final void setSingle(float f) {
        this.single = f;
    }

    public final float getMulti() {
        return this.multi;
    }

    public final void setMulti(float f) {
        this.multi = f;
    }

    public final HashMap<Integer, System> getSystem() {
        return this.system;
    }

    public final void setSystem(HashMap<Integer, System> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.system = hashMap;
    }
}
