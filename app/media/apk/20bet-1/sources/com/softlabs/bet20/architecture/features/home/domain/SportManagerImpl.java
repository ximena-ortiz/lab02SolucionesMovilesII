package com.softlabs.bet20.architecture.features.home.domain;

import kotlin.Metadata;
/* compiled from: SportManager.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/SportManagerImpl;", "Lcom/softlabs/bet20/architecture/features/home/domain/SportManager;", "()V", "liveEvents", "", "getLiveEvents", "()I", "setLiveEvents", "(I)V", "preMatchEvents", "getPreMatchEvents", "setPreMatchEvents", "getLiveEventsCount", "getPreMatchEventsCount", "updateLiveEventsCount", "", "count", "updatePreMatchEventsCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SportManagerImpl implements SportManager {
    public static final int $stable = 8;
    private int liveEvents;
    private int preMatchEvents;

    public final int getLiveEvents() {
        return this.liveEvents;
    }

    public final void setLiveEvents(int i) {
        this.liveEvents = i;
    }

    public final int getPreMatchEvents() {
        return this.preMatchEvents;
    }

    public final void setPreMatchEvents(int i) {
        this.preMatchEvents = i;
    }

    @Override // com.softlabs.bet20.architecture.features.home.domain.SportManager
    public int getLiveEventsCount() {
        return this.liveEvents;
    }

    @Override // com.softlabs.bet20.architecture.features.home.domain.SportManager
    public int getPreMatchEventsCount() {
        return this.preMatchEvents;
    }

    @Override // com.softlabs.bet20.architecture.features.home.domain.SportManager
    public void updateLiveEventsCount(int i) {
        this.liveEvents = i;
    }

    @Override // com.softlabs.bet20.architecture.features.home.domain.SportManager
    public void updatePreMatchEventsCount(int i) {
        this.preMatchEvents = i;
    }
}
