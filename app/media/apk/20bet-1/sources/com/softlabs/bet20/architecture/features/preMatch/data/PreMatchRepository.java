package com.softlabs.bet20.architecture.features.preMatch.data;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: PreMatchRepository.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J5\u0010\t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b0\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010\u000e\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u000e\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/PreMatchRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "api", "Lcom/softlabs/bet20/architecture/features/preMatch/data/PreMatchService;", "getApi", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/PreMatchService;", "api$delegate", "Lkotlin/Lazy;", "getCalendar", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/google/gson/internal/LinkedTreeMap;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeagueData;", "lang", "calendar", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchCalendar;", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/preMatch/domain/PreMatchCalendar;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewCalendar", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/CalendarDataResponse;", "getOutrights", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightDataModel;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTopChampionshipsLine", "Lcom/softlabs/bet20/model/common/LeagueData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy api$delegate;

    public PreMatchRepository() {
        final PreMatchRepository preMatchRepository = this;
        this.api$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<PreMatchService>() { // from class: com.softlabs.bet20.architecture.features.preMatch.data.PreMatchRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.features.preMatch.data.PreMatchService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreMatchService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(PreMatchService.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final PreMatchService getApi() {
        return (PreMatchService) this.api$delegate.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:3|(22:5|6|7|(1:(2:10|11)(2:76|77))(3:78|79|(1:81)(1:82))|12|(2:15|(1:17)(16:18|19|(3:29|30|31)|33|(3:45|30|31)|46|(1:48)(1:74)|(6:50|(3:72|69|56)|66|(3:68|69|56)|55|56)(1:73)|57|58|(1:60)(1:65)|61|(1:63)|64|30|31))|75|19|(6:21|23|26|29|30|31)|33|(7:35|37|40|43|45|30|31)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31))|108|6|7|(0)(0)|12|(2:15|(0)(0))|75|19|(0)|33|(0)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01d6, code lost:
        if (r1 == 401) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01e1, code lost:
        if (r1 == 403) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01e3, code lost:
        r6 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r6, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.FORBIDDEN, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0200, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Unknown error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.REQUEST, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x021f, code lost:
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
        return com.softlabs.network.utils.UtilsKt.formError(null, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.BANNED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0160, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0163, code lost:
        if ((r0 instanceof java.net.UnknownHostException) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0165, code lost:
        io.sentry.Sentry.captureException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016b, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Global error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.GLOBAL, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0185, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0186, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("StandaloneCoroutine was cancelled", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a0, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a1, code lost:
        r1 = r0.code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a7, code lost:
        if (500 <= r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ad, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b0, code lost:
        if (r9 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b2, code lost:
        r12 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r12, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.SERVER, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0091 A[Catch: Exception -> 0x0160, CancellationException -> 0x0185, HttpException -> 0x01a0, TryCatch #2 {CancellationException -> 0x0185, HttpException -> 0x01a0, Exception -> 0x0160, blocks: (B:12:0x0031, B:21:0x0065, B:24:0x0071, B:29:0x0089, B:31:0x0091, B:33:0x0097, B:36:0x009e, B:39:0x00a6, B:40:0x00b3, B:42:0x00b9, B:44:0x00bf, B:47:0x00c7, B:50:0x00ce, B:52:0x00d4, B:53:0x00e4, B:55:0x00f8, B:58:0x00fe, B:73:0x0135, B:78:0x013e, B:81:0x0143, B:67:0x011d, B:69:0x0125, B:61:0x0105, B:63:0x010d, B:17:0x0040), top: B:109:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9 A[Catch: Exception -> 0x0160, CancellationException -> 0x0185, HttpException -> 0x01a0, TryCatch #2 {CancellationException -> 0x0185, HttpException -> 0x01a0, Exception -> 0x0160, blocks: (B:12:0x0031, B:21:0x0065, B:24:0x0071, B:29:0x0089, B:31:0x0091, B:33:0x0097, B:36:0x009e, B:39:0x00a6, B:40:0x00b3, B:42:0x00b9, B:44:0x00bf, B:47:0x00c7, B:50:0x00ce, B:52:0x00d4, B:53:0x00e4, B:55:0x00f8, B:58:0x00fe, B:73:0x0135, B:78:0x013e, B:81:0x0143, B:67:0x011d, B:69:0x0125, B:61:0x0105, B:63:0x010d, B:17:0x0040), top: B:109:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8 A[Catch: Exception -> 0x0160, CancellationException -> 0x0185, HttpException -> 0x01a0, TryCatch #2 {CancellationException -> 0x0185, HttpException -> 0x01a0, Exception -> 0x0160, blocks: (B:12:0x0031, B:21:0x0065, B:24:0x0071, B:29:0x0089, B:31:0x0091, B:33:0x0097, B:36:0x009e, B:39:0x00a6, B:40:0x00b3, B:42:0x00b9, B:44:0x00bf, B:47:0x00c7, B:50:0x00ce, B:52:0x00d4, B:53:0x00e4, B:55:0x00f8, B:58:0x00fe, B:73:0x0135, B:78:0x013e, B:81:0x0143, B:67:0x011d, B:69:0x0125, B:61:0x0105, B:63:0x010d, B:17:0x0040), top: B:109:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe A[Catch: Exception -> 0x0160, CancellationException -> 0x0185, HttpException -> 0x01a0, TryCatch #2 {CancellationException -> 0x0185, HttpException -> 0x01a0, Exception -> 0x0160, blocks: (B:12:0x0031, B:21:0x0065, B:24:0x0071, B:29:0x0089, B:31:0x0091, B:33:0x0097, B:36:0x009e, B:39:0x00a6, B:40:0x00b3, B:42:0x00b9, B:44:0x00bf, B:47:0x00c7, B:50:0x00ce, B:52:0x00d4, B:53:0x00e4, B:55:0x00f8, B:58:0x00fe, B:73:0x0135, B:78:0x013e, B:81:0x0143, B:67:0x011d, B:69:0x0125, B:61:0x0105, B:63:0x010d, B:17:0x0040), top: B:109:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getCalendar(java.lang.String r31, com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchCalendar r32, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.google.gson.internal.LinkedTreeMap<java.lang.String, com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeagueData>>> r33) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.data.PreMatchRepository.getCalendar(java.lang.String, com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchCalendar, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:3|(22:5|6|7|(1:(2:10|11)(2:76|77))(3:78|79|(1:81)(1:82))|12|(2:15|(1:17)(16:18|19|(3:29|30|31)|33|(3:45|30|31)|46|(1:48)(1:74)|(6:50|(3:72|69|56)|66|(3:68|69|56)|55|56)(1:73)|57|58|(1:60)(1:65)|61|(1:63)|64|30|31))|75|19|(6:21|23|26|29|30|31)|33|(7:35|37|40|43|45|30|31)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31))|108|6|7|(0)(0)|12|(2:15|(0)(0))|75|19|(0)|33|(0)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c8, code lost:
        if (r1 == 401) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01d3, code lost:
        if (r1 == 403) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d5, code lost:
        r6 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r6, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.FORBIDDEN, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f2, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Unknown error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.REQUEST, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0211, code lost:
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
        return com.softlabs.network.utils.UtilsKt.formError(null, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.BANNED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0156, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0159, code lost:
        if ((r0 instanceof java.net.UnknownHostException) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015b, code lost:
        io.sentry.Sentry.captureException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0161, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Global error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.GLOBAL, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017b, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x017c, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("StandaloneCoroutine was cancelled", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0196, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0197, code lost:
        r1 = r0.code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x019d, code lost:
        if (500 <= r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a3, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a6, code lost:
        if (r5 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a8, code lost:
        r8 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r8, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.SERVER, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008c A[Catch: Exception -> 0x0156, CancellationException -> 0x017b, HttpException -> 0x0196, TryCatch #2 {CancellationException -> 0x017b, HttpException -> 0x0196, Exception -> 0x0156, blocks: (B:12:0x0030, B:21:0x0060, B:24:0x006c, B:29:0x0084, B:31:0x008c, B:33:0x0092, B:36:0x0099, B:39:0x00a1, B:40:0x00ae, B:42:0x00b4, B:44:0x00ba, B:47:0x00c2, B:50:0x00c9, B:52:0x00cf, B:53:0x00df, B:55:0x00f3, B:58:0x00f9, B:73:0x012e, B:78:0x0137, B:81:0x013c, B:67:0x0118, B:69:0x0120, B:61:0x0100, B:63:0x0108, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4 A[Catch: Exception -> 0x0156, CancellationException -> 0x017b, HttpException -> 0x0196, TryCatch #2 {CancellationException -> 0x017b, HttpException -> 0x0196, Exception -> 0x0156, blocks: (B:12:0x0030, B:21:0x0060, B:24:0x006c, B:29:0x0084, B:31:0x008c, B:33:0x0092, B:36:0x0099, B:39:0x00a1, B:40:0x00ae, B:42:0x00b4, B:44:0x00ba, B:47:0x00c2, B:50:0x00c9, B:52:0x00cf, B:53:0x00df, B:55:0x00f3, B:58:0x00f9, B:73:0x012e, B:78:0x0137, B:81:0x013c, B:67:0x0118, B:69:0x0120, B:61:0x0100, B:63:0x0108, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3 A[Catch: Exception -> 0x0156, CancellationException -> 0x017b, HttpException -> 0x0196, TryCatch #2 {CancellationException -> 0x017b, HttpException -> 0x0196, Exception -> 0x0156, blocks: (B:12:0x0030, B:21:0x0060, B:24:0x006c, B:29:0x0084, B:31:0x008c, B:33:0x0092, B:36:0x0099, B:39:0x00a1, B:40:0x00ae, B:42:0x00b4, B:44:0x00ba, B:47:0x00c2, B:50:0x00c9, B:52:0x00cf, B:53:0x00df, B:55:0x00f3, B:58:0x00f9, B:73:0x012e, B:78:0x0137, B:81:0x013c, B:67:0x0118, B:69:0x0120, B:61:0x0100, B:63:0x0108, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9 A[Catch: Exception -> 0x0156, CancellationException -> 0x017b, HttpException -> 0x0196, TryCatch #2 {CancellationException -> 0x017b, HttpException -> 0x0196, Exception -> 0x0156, blocks: (B:12:0x0030, B:21:0x0060, B:24:0x006c, B:29:0x0084, B:31:0x008c, B:33:0x0092, B:36:0x0099, B:39:0x00a1, B:40:0x00ae, B:42:0x00b4, B:44:0x00ba, B:47:0x00c2, B:50:0x00c9, B:52:0x00cf, B:53:0x00df, B:55:0x00f3, B:58:0x00f9, B:73:0x012e, B:78:0x0137, B:81:0x013c, B:67:0x0118, B:69:0x0120, B:61:0x0100, B:63:0x0108, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getNewCalendar(java.lang.String r31, com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchCalendar r32, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.CalendarDataResponse>> r33) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.data.PreMatchRepository.getNewCalendar(java.lang.String, com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchCalendar, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:3|(22:5|6|7|(1:(2:10|11)(2:76|77))(3:78|79|(1:81)(1:82))|12|(2:15|(1:17)(16:18|19|(3:29|30|31)|33|(3:45|30|31)|46|(1:48)(1:74)|(6:50|(3:72|69|56)|66|(3:68|69|56)|55|56)(1:73)|57|58|(1:60)(1:65)|61|(1:63)|64|30|31))|75|19|(6:21|23|26|29|30|31)|33|(7:35|37|40|43|45|30|31)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31))|108|6|7|(0)(0)|12|(2:15|(0)(0))|75|19|(0)|33|(0)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bc, code lost:
        if (r1 == 401) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c7, code lost:
        if (r1 == 403) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c9, code lost:
        r6 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r6, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.FORBIDDEN, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e6, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Unknown error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.REQUEST, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0205, code lost:
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
        return com.softlabs.network.utils.UtilsKt.formError(null, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.BANNED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014d, code lost:
        if ((r0 instanceof java.net.UnknownHostException) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014f, code lost:
        io.sentry.Sentry.captureException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0155, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Global error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.GLOBAL, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016f, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0170, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("StandaloneCoroutine was cancelled", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018b, code lost:
        r1 = r0.code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0191, code lost:
        if (500 <= r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0197, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x019a, code lost:
        if (r5 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019c, code lost:
        r8 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r8, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.SERVER, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e7 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getTopChampionshipsLine(java.lang.String r31, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.model.common.LeagueData>> r32) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.data.PreMatchRepository.getTopChampionshipsLine(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:3|(22:5|6|7|(1:(2:10|11)(2:76|77))(3:78|79|(1:81)(1:82))|12|(2:15|(1:17)(16:18|19|(3:29|30|31)|33|(3:45|30|31)|46|(1:48)(1:74)|(6:50|(3:72|69|56)|66|(3:68|69|56)|55|56)(1:73)|57|58|(1:60)(1:65)|61|(1:63)|64|30|31))|75|19|(6:21|23|26|29|30|31)|33|(7:35|37|40|43|45|30|31)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31))|108|6|7|(0)(0)|12|(2:15|(0)(0))|75|19|(0)|33|(0)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01bc, code lost:
        if (r1 == 401) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c7, code lost:
        if (r1 == 403) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c9, code lost:
        r6 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r6, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.FORBIDDEN, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e6, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Unknown error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.REQUEST, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0205, code lost:
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
        return com.softlabs.network.utils.UtilsKt.formError(null, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.BANNED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014d, code lost:
        if ((r0 instanceof java.net.UnknownHostException) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014f, code lost:
        io.sentry.Sentry.captureException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0155, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("Global error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.GLOBAL, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016f, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0170, code lost:
        r1 = new com.softlabs.network.retrofit.ApiResult.Error("StandaloneCoroutine was cancelled", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018b, code lost:
        r1 = r0.code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0191, code lost:
        if (500 <= r1) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0197, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x019a, code lost:
        if (r5 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019c, code lost:
        r8 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "message(...)");
        r1 = new com.softlabs.network.retrofit.ApiResult.Error(r8, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.SERVER, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e7 A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed A[Catch: Exception -> 0x014a, CancellationException -> 0x016f, HttpException -> 0x018a, TryCatch #2 {CancellationException -> 0x016f, HttpException -> 0x018a, Exception -> 0x014a, blocks: (B:12:0x0030, B:21:0x0054, B:24:0x0060, B:29:0x0078, B:31:0x0080, B:33:0x0086, B:36:0x008d, B:39:0x0095, B:40:0x00a2, B:42:0x00a8, B:44:0x00ae, B:47:0x00b6, B:50:0x00bd, B:52:0x00c3, B:53:0x00d3, B:55:0x00e7, B:58:0x00ed, B:73:0x0122, B:78:0x012b, B:81:0x0130, B:67:0x010c, B:69:0x0114, B:61:0x00f4, B:63:0x00fc, B:17:0x003f), top: B:109:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOutrights(java.lang.String r31, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.architecture.features.preMatch.domain.data.OutrightDataModel>> r32) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.preMatch.data.PreMatchRepository.getOutrights(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
