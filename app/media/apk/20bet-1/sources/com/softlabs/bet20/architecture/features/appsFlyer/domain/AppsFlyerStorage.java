package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppsFlyerStorage.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\f\u0010\f\u001a\u00020\r*\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerStorage;", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/preferences/AppPrefs;)V", "read", "Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerStorageModel;", "readBtag", "", "saveBtag", "", "btag", "isAllFieldsEmpty", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerStorage {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;

    public AppsFlyerStorage(AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.appPrefs = appPrefs;
    }

    public final AppsFlyerStorageModel read() {
        AppsFlyerStorageModel appsFlyerStorageModel = new AppsFlyerStorageModel(this.appPrefs.getAppsFlyerPid().get(), this.appPrefs.getAppsFlyerLPid().get(), this.appPrefs.getAppsFlyerBid().get());
        if (isAllFieldsEmpty(appsFlyerStorageModel)) {
            return null;
        }
        return appsFlyerStorageModel;
    }

    public final void saveBtag(String btag) {
        Intrinsics.checkNotNullParameter(btag, "btag");
        this.appPrefs.getAppsFlyerBTag().set(btag);
    }

    public final String readBtag() {
        return this.appPrefs.getAppsFlyerBTag().get();
    }

    private final boolean isAllFieldsEmpty(AppsFlyerStorageModel appsFlyerStorageModel) {
        if (appsFlyerStorageModel.getBid().length() == 0) {
            if (appsFlyerStorageModel.getPid().length() == 0) {
                if (appsFlyerStorageModel.getLPid().length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
