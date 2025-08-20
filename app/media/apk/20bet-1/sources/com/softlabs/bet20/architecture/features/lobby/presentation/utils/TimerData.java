package com.softlabs.bet20.architecture.features.lobby.presentation.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TimerFlow.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/utils/TimerData;", "", "seconds", "", "timeFormatText", "", "(ILjava/lang/String;)V", "getSeconds", "()I", "getTimeFormatText", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class TimerData {
    private final int seconds;
    private final String timeFormatText;

    public TimerData(int i, String timeFormatText) {
        Intrinsics.checkNotNullParameter(timeFormatText, "timeFormatText");
        this.seconds = i;
        this.timeFormatText = timeFormatText;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final String getTimeFormatText() {
        return this.timeFormatText;
    }
}
