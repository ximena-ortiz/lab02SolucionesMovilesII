package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.softlabs.bet20.architecture.features.token.domain.FirebaseTokenUseCase;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppsFlyerPropertiesUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerPropertiesUseCase;", "", "storage", "Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerStorage;", "firebaseTokenUseCase", "Lcom/softlabs/bet20/architecture/features/token/domain/FirebaseTokenUseCase;", "(Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerStorage;Lcom/softlabs/bet20/architecture/features/token/domain/FirebaseTokenUseCase;)V", "getBtag", "", "saveBtag", "", "btag", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerPropertiesUseCase {
    public static final int $stable = 8;
    private final FirebaseTokenUseCase firebaseTokenUseCase;
    private final AppsFlyerStorage storage;

    public AppsFlyerPropertiesUseCase(AppsFlyerStorage storage, FirebaseTokenUseCase firebaseTokenUseCase) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(firebaseTokenUseCase, "firebaseTokenUseCase");
        this.storage = storage;
        this.firebaseTokenUseCase = firebaseTokenUseCase;
    }

    public final void saveBtag(String btag) {
        Intrinsics.checkNotNullParameter(btag, "btag");
        this.storage.saveBtag(btag);
    }

    @Deprecated(message = "use another getBtag() in this class. It's temporary solution only")
    public final String getBtag() {
        String readBtag = this.storage.readBtag();
        if (readBtag.length() == 0) {
            readBtag = this.firebaseTokenUseCase.getBTagFlow().getValue();
        }
        return readBtag;
    }
}
