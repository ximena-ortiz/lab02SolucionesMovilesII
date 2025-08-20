package com.softlabs.userinfo.domain.user.domain.userCountryData;

import com.fredporciuncula.flow.preferences.Preference;
import com.softlabs.network.model.response.common.Country;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.preferences.domain.Serializer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserCountryDataManager.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/userinfo/domain/user/domain/userCountryData/SaveUserCountryDataUseCaseImpl;", "Lcom/softlabs/userinfo/domain/user/domain/userCountryData/SaveUserCountryDataUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "serializer", "Lcom/softlabs/preferences/domain/Serializer;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/preferences/domain/Serializer;)V", "oldValue", "Lcom/softlabs/network/model/response/common/Country;", "execute", "", "input", "(Lcom/softlabs/network/model/response/common/Country;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SaveUserCountryDataUseCaseImpl implements SaveUserCountryDataUseCase {
    private final AppPrefs appPrefs;
    private Country oldValue;
    private final Serializer serializer;

    public SaveUserCountryDataUseCaseImpl(AppPrefs appPrefs, Serializer serializer) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.appPrefs = appPrefs;
        this.serializer = serializer;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Country country, Continuation<? super Unit> continuation) {
        if (!Intrinsics.areEqual(country, this.oldValue)) {
            Preference<String> userCountry = this.appPrefs.getUserCountry();
            String json = this.serializer.getGson().toJson(country);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            userCountry.set(json);
            this.oldValue = country;
        }
        return Unit.INSTANCE;
    }
}
