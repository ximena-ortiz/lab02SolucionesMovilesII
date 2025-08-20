package com.softlabs.bet20.architecture.features.live.domain;

import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.live.data.LiveRepository;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeagueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: LiveUseCase.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/domain/LiveUseCase;", "", "liveRepository", "Lcom/softlabs/bet20/architecture/features/live/data/LiveRepository;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/bet20/architecture/features/live/data/LiveRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "criticalErrorFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getCriticalErrorFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "getLiveSport", "Lcom/softlabs/bet20/architecture/features/live/data/models/LiveSport;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportMenu", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeagueData;", "type", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LiveUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final MutableStateFlow<String> criticalErrorFlow;
    private final LiveRepository liveRepository;

    public LiveUseCase(LiveRepository liveRepository, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(liveRepository, "liveRepository");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.liveRepository = liveRepository;
        this.appLanguageManager = appLanguageManager;
        this.criticalErrorFlow = StateFlowKt.MutableStateFlow(null);
    }

    public final MutableStateFlow<String> getCriticalErrorFlow() {
        return this.criticalErrorFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSportMenu(String str, Continuation<? super BaseResponse<SportLeagueData>> continuation) {
        return this.liveRepository.getSportMenu(str, this.appLanguageManager.getCurrentAppLanguageSynchronously().getUrl(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:138:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:138:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:138:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:138:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getLiveSport(kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.live.data.models.LiveSport> r35) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.live.domain.LiveUseCase.getLiveSport(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
