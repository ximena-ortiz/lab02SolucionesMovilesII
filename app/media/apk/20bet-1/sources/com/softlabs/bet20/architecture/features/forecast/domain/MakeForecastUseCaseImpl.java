package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.features.forecast.data.ForecastCacheManager;
import com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MakeForecastUseCaseImpl.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/MakeForecastUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/forecast/domain/MakeForecastUseCase;", "forecastRepository", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;", "forecastCacheManager", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;", "loadEventListFromForecastActiveUseCase", "Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadEventListFromForecastActiveUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastCacheManager;Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadEventListFromForecastActiveUseCase;Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "", "input", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "(Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MakeForecastUseCaseImpl implements MakeForecastUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final AppPrefs appPrefs;
    private final ForecastCacheManager forecastCacheManager;
    private final ForecastRepository forecastRepository;
    private final LoadEventListFromForecastActiveUseCase loadEventListFromForecastActiveUseCase;

    /* compiled from: MakeForecastUseCaseImpl.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiResult.Error.Type.values().length];
            try {
                iArr[ApiResult.Error.Type.BANNED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MakeForecastUseCaseImpl(ForecastRepository forecastRepository, ForecastCacheManager forecastCacheManager, LoadEventListFromForecastActiveUseCase loadEventListFromForecastActiveUseCase, AppPrefs appPrefs, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(forecastRepository, "forecastRepository");
        Intrinsics.checkNotNullParameter(forecastCacheManager, "forecastCacheManager");
        Intrinsics.checkNotNullParameter(loadEventListFromForecastActiveUseCase, "loadEventListFromForecastActiveUseCase");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.forecastRepository = forecastRepository;
        this.forecastCacheManager = forecastCacheManager;
        this.loadEventListFromForecastActiveUseCase = loadEventListFromForecastActiveUseCase;
        this.appPrefs = appPrefs;
        this.appLanguageManager = appLanguageManager;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(ForecastPresentationModel forecastPresentationModel, Continuation<? super OperationStatus<? extends Unit>> continuation) {
        return execute2(forecastPresentationModel, (Continuation<? super OperationStatus<Unit>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel r17, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<kotlin.Unit>> r18) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.domain.MakeForecastUseCaseImpl.execute2(com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
