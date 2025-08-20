package com.softlabs.bet20.architecture.features.home.domain;

import kotlin.Metadata;
/* compiled from: SportManager.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/SportManager;", "", "getLiveEventsCount", "", "getPreMatchEventsCount", "updateLiveEventsCount", "", "count", "updatePreMatchEventsCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SportManager {
    int getLiveEventsCount();

    int getPreMatchEventsCount();

    void updateLiveEventsCount(int i);

    void updatePreMatchEventsCount(int i);
}
