package com.softlabs.bet20.architecture.core.common.utlis;

import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
/* compiled from: TimeUtils.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"getUtcOffset", "", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TimeUtilsKt {
    public static final int getUtcOffset() {
        return (TimeZone.getDefault().getOffset(new Date().getTime()) / 1000) / 3600;
    }
}
