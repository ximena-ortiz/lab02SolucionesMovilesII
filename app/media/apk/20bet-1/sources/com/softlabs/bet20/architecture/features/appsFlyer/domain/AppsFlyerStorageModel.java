package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppsFlyerStorage.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerStorageModel;", "", "pid", "", "lPid", "bid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBid", "()Ljava/lang/String;", "getLPid", "getPid", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerStorageModel {
    public static final int $stable = 0;
    private final String bid;
    private final String lPid;
    private final String pid;

    public AppsFlyerStorageModel(String pid, String lPid, String bid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        Intrinsics.checkNotNullParameter(lPid, "lPid");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.pid = pid;
        this.lPid = lPid;
        this.bid = bid;
    }

    public final String getPid() {
        return this.pid;
    }

    public final String getLPid() {
        return this.lPid;
    }

    public final String getBid() {
        return this.bid;
    }
}
