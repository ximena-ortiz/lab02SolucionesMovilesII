package com.softlabs.bet20.architecture.features.smart_id.presentation;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.smart_id.data.SmartIdData;
import com.softlabs.bet20.architecture.features.smart_id.domain.GetSmartIdDataUseCase;
import com.softlabs.bet20.architecture.features.smart_id.domain.StartSmartIdSessionUseCase;
import com.softlabs.network.model.request.smartId.GetSmartIdDataRequestBody;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
/* compiled from: SmartIdViewModel.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u001f\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001e\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/smart_id/presentation/SmartIdViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "startSmartIdSessionUseCase", "Lcom/softlabs/bet20/architecture/features/smart_id/domain/StartSmartIdSessionUseCase;", "getSmartIdDataUseCase", "Lcom/softlabs/bet20/architecture/features/smart_id/domain/GetSmartIdDataUseCase;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "(Lcom/softlabs/bet20/architecture/features/smart_id/domain/StartSmartIdSessionUseCase;Lcom/softlabs/bet20/architecture/features/smart_id/domain/GetSmartIdDataUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;)V", "allowSmartIdJob", "", "requestBody", "Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;", "getRequestBody", "()Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;", "setRequestBody", "(Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;)V", "sessionCode", "Landroidx/lifecycle/MutableLiveData;", "", "getSessionCode", "()Landroidx/lifecycle/MutableLiveData;", "sessionCode$delegate", "Lkotlin/Lazy;", "smartIdData", "Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdData;", "getSmartIdData", "smartIdData$delegate", "continueSmartIdJob", "", "launchSmartIdJob", "startSmartIdSession", "personalCode", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SmartIdViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private boolean allowSmartIdJob;
    private final AppTranslationsManager appTranslationsManager;
    private final GetSmartIdDataUseCase getSmartIdDataUseCase;
    private GetSmartIdDataRequestBody requestBody;
    private final Lazy sessionCode$delegate;
    private final Lazy smartIdData$delegate;
    private final StartSmartIdSessionUseCase startSmartIdSessionUseCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIdViewModel(StartSmartIdSessionUseCase startSmartIdSessionUseCase, GetSmartIdDataUseCase getSmartIdDataUseCase, AppTranslationsManager appTranslationsManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(startSmartIdSessionUseCase, "startSmartIdSessionUseCase");
        Intrinsics.checkNotNullParameter(getSmartIdDataUseCase, "getSmartIdDataUseCase");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        this.startSmartIdSessionUseCase = startSmartIdSessionUseCase;
        this.getSmartIdDataUseCase = getSmartIdDataUseCase;
        this.appTranslationsManager = appTranslationsManager;
        this.sessionCode$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.smartIdData$delegate = LazyKt.lazy(new Function0<MutableLiveData<SmartIdData>>() { // from class: com.softlabs.bet20.architecture.features.smart_id.presentation.SmartIdViewModel$special$$inlined$lazyLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<SmartIdData> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    public final GetSmartIdDataRequestBody getRequestBody() {
        return this.requestBody;
    }

    public final void setRequestBody(GetSmartIdDataRequestBody getSmartIdDataRequestBody) {
        this.requestBody = getSmartIdDataRequestBody;
    }

    public final MutableLiveData<String> getSessionCode() {
        return (MutableLiveData) this.sessionCode$delegate.getValue();
    }

    public final MutableLiveData<SmartIdData> getSmartIdData() {
        return (MutableLiveData) this.smartIdData$delegate.getValue();
    }

    public static /* synthetic */ void startSmartIdSession$default(SmartIdViewModel smartIdViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        smartIdViewModel.startSmartIdSession(str, z);
    }

    public final void startSmartIdSession(String str, boolean z) {
        if (str != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SmartIdViewModel$startSmartIdSession$1(this, str, z, null), 2, null);
        }
    }

    public final void continueSmartIdJob() {
        GetSmartIdDataRequestBody getSmartIdDataRequestBody = this.requestBody;
        if (getSmartIdDataRequestBody == null || !this.allowSmartIdJob) {
            return;
        }
        launchSmartIdJob(getSmartIdDataRequestBody);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchSmartIdJob(GetSmartIdDataRequestBody getSmartIdDataRequestBody) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SmartIdViewModel$launchSmartIdJob$1(this, getSmartIdDataRequestBody, null), 2, null);
    }
}
