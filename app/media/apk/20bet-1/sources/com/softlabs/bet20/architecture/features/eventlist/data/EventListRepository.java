package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.network.BaseResponse;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: EventListRepository.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u001b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRepository;", "Lorg/koin/core/component/KoinComponent;", "()V", "api", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListService;", "getApi", "()Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListService;", "api$delegate", "Lkotlin/Lazy;", "eventListData", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;", "getEventListData", "()Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;", "setEventListData", "(Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;)V", "getEventList", "Lcom/softlabs/network/retrofit/ApiResult;", "requestData", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;", "(Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventListTopPrematch", "getOutrights", "Lcom/softlabs/bet20/architecture/features/eventlist/data/OutrightDataModel;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getResult", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListRepository implements KoinComponent {
    public static final int $stable = 8;
    private final Lazy api$delegate;
    private EventData eventListData;

    public EventListRepository() {
        final EventListRepository eventListRepository = this;
        this.api$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<EventListService>() { // from class: com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, com.softlabs.bet20.architecture.features.eventlist.data.EventListService] */
            @Override // kotlin.jvm.functions.Function0
            public final EventListService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(EventListService.class), qualifier, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    private final EventListService getApi() {
        return (EventListService) this.api$delegate.getValue();
    }

    public final EventData getEventListData() {
        return this.eventListData;
    }

    public final void setEventListData(EventData eventData) {
        this.eventListData = eventData;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7 A[Catch: Exception -> 0x0036, CancellationException -> 0x0039, HttpException -> 0x003c, TryCatch #3 {CancellationException -> 0x0039, HttpException -> 0x003c, Exception -> 0x0036, blocks: (B:12:0x0032, B:27:0x005e, B:30:0x006a, B:35:0x0082, B:37:0x008a, B:39:0x0090, B:42:0x0097, B:45:0x009f, B:46:0x00ac, B:48:0x00b2, B:50:0x00b8, B:53:0x00c0, B:56:0x00c7, B:58:0x00cd, B:59:0x00dd, B:61:0x00f1, B:64:0x00f7, B:79:0x012c, B:84:0x0135, B:87:0x013a, B:73:0x0116, B:75:0x011e, B:67:0x00fe, B:69:0x0106), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getEventList(com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData r33, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.architecture.features.eventlist.data.EventData>> r34) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository.getEventList(com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:1|(2:3|(22:5|6|7|(1:(2:10|11)(2:76|77))(3:78|79|(1:81)(1:82))|12|(2:15|(1:17)(16:18|19|(3:29|30|31)|33|(3:45|30|31)|46|(1:48)(1:74)|(6:50|(3:72|69|56)|66|(3:68|69|56)|55|56)(1:73)|57|58|(1:60)(1:65)|61|(1:63)|64|30|31))|75|19|(6:21|23|26|29|30|31)|33|(7:35|37|40|43|45|30|31)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31))|108|6|7|(0)(0)|12|(2:15|(0)(0))|75|19|(0)|33|(0)|46|(0)(0)|(0)(0)|57|58|(0)(0)|61|(0)|64|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b7, code lost:
        if (r2 == 401) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c2, code lost:
        if (r2 == 403) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c4, code lost:
        r6 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "message(...)");
        r2 = new com.softlabs.network.retrofit.ApiResult.Error(r6, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.FORBIDDEN, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01e1, code lost:
        r2 = new com.softlabs.network.retrofit.ApiResult.Error("Unknown error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.REQUEST, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0200, code lost:
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:?, code lost:
        return com.softlabs.network.utils.UtilsKt.formError(null, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.BANNED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0144, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0147, code lost:
        if ((r0 instanceof java.net.UnknownHostException) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0149, code lost:
        io.sentry.Sentry.captureException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x014f, code lost:
        r2 = new com.softlabs.network.retrofit.ApiResult.Error("Global error", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.GLOBAL, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0169, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016a, code lost:
        r2 = new com.softlabs.network.retrofit.ApiResult.Error("StandaloneCoroutine was cancelled", r0, com.softlabs.network.retrofit.ApiResult.Error.Type.CANCELLED, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0185, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0186, code lost:
        r2 = r0.code();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018c, code lost:
        if (500 <= r2) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0192, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0195, code lost:
        if (r5 != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0197, code lost:
        r8 = r0.message();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, "message(...)");
        r2 = new com.softlabs.network.retrofit.ApiResult.Error(r8, r0, com.softlabs.network.retrofit.ApiResult.Error.Type.SERVER, null, null, null, null, null, null, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a A[Catch: Exception -> 0x0144, CancellationException -> 0x0169, HttpException -> 0x0185, TryCatch #2 {CancellationException -> 0x0169, HttpException -> 0x0185, Exception -> 0x0144, blocks: (B:12:0x002e, B:21:0x004e, B:24:0x005a, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:36:0x0087, B:39:0x008f, B:40:0x009c, B:42:0x00a2, B:44:0x00a8, B:47:0x00b0, B:50:0x00b7, B:52:0x00bd, B:53:0x00cd, B:55:0x00e1, B:58:0x00e7, B:73:0x011c, B:78:0x0125, B:81:0x012a, B:67:0x0106, B:69:0x010e, B:61:0x00ee, B:63:0x00f6, B:17:0x003d), top: B:109:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[Catch: Exception -> 0x0144, CancellationException -> 0x0169, HttpException -> 0x0185, TryCatch #2 {CancellationException -> 0x0169, HttpException -> 0x0185, Exception -> 0x0144, blocks: (B:12:0x002e, B:21:0x004e, B:24:0x005a, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:36:0x0087, B:39:0x008f, B:40:0x009c, B:42:0x00a2, B:44:0x00a8, B:47:0x00b0, B:50:0x00b7, B:52:0x00bd, B:53:0x00cd, B:55:0x00e1, B:58:0x00e7, B:73:0x011c, B:78:0x0125, B:81:0x012a, B:67:0x0106, B:69:0x010e, B:61:0x00ee, B:63:0x00f6, B:17:0x003d), top: B:109:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1 A[Catch: Exception -> 0x0144, CancellationException -> 0x0169, HttpException -> 0x0185, TryCatch #2 {CancellationException -> 0x0169, HttpException -> 0x0185, Exception -> 0x0144, blocks: (B:12:0x002e, B:21:0x004e, B:24:0x005a, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:36:0x0087, B:39:0x008f, B:40:0x009c, B:42:0x00a2, B:44:0x00a8, B:47:0x00b0, B:50:0x00b7, B:52:0x00bd, B:53:0x00cd, B:55:0x00e1, B:58:0x00e7, B:73:0x011c, B:78:0x0125, B:81:0x012a, B:67:0x0106, B:69:0x010e, B:61:0x00ee, B:63:0x00f6, B:17:0x003d), top: B:109:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7 A[Catch: Exception -> 0x0144, CancellationException -> 0x0169, HttpException -> 0x0185, TryCatch #2 {CancellationException -> 0x0169, HttpException -> 0x0185, Exception -> 0x0144, blocks: (B:12:0x002e, B:21:0x004e, B:24:0x005a, B:29:0x0072, B:31:0x007a, B:33:0x0080, B:36:0x0087, B:39:0x008f, B:40:0x009c, B:42:0x00a2, B:44:0x00a8, B:47:0x00b0, B:50:0x00b7, B:52:0x00bd, B:53:0x00cd, B:55:0x00e1, B:58:0x00e7, B:73:0x011c, B:78:0x0125, B:81:0x012a, B:67:0x0106, B:69:0x010e, B:61:0x00ee, B:63:0x00f6, B:17:0x003d), top: B:109:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getEventListTopPrematch(com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData r31, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.architecture.features.eventlist.data.EventData>> r32) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository.getEventListTopPrematch(com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getResult(EventListRequestData eventListRequestData, Continuation<? super BaseResponse<EventData>> continuation) {
        return getApi().getEventListCoroutine(eventListRequestData.isTopLiveEq(), eventListRequestData.getSportId(), eventListRequestData.getLimit(), eventListRequestData.getOddsExists(), eventListRequestData.getLeagueId(), eventListRequestData.getLeagueIdList(), eventListRequestData.isTopEq(), eventListRequestData.getMain(), eventListRequestData.getTeam1eq(), eventListRequestData.getTeam1neq(), eventListRequestData.getTeam2eq(), eventListRequestData.getTeam2neq(), eventListRequestData.getEventId(), eventListRequestData.getEventIdList(), eventListRequestData.getStatusIn(), eventListRequestData.getTimeGreatThan(), eventListRequestData.getTimeGreatThanEq(), eventListRequestData.getTimeLessThan(), eventListRequestData.getTimeLessThanEq(), eventListRequestData.getRelations(), eventListRequestData.getPeriod(), eventListRequestData.getPage(), eventListRequestData.getLang(), eventListRequestData.getSearch(), continuation);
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
    public final java.lang.Object getOutrights(java.lang.String r31, kotlin.coroutines.Continuation<? super com.softlabs.network.retrofit.ApiResult<com.softlabs.bet20.architecture.features.eventlist.data.OutrightDataModel>> r32) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository.getOutrights(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
