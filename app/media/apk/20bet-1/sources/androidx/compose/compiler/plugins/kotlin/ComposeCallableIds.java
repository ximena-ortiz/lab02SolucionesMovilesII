package androidx.compose.compiler.plugins.kotlin;

import kotlin.Metadata;
import org.jetbrains.kotlin.name.CallableId;
import org.jetbrains.kotlin.name.FqName;
import org.jetbrains.kotlin.name.Name;
/* compiled from: ComposeFqNames.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0006R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0011\u0010\u001b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0011\u0010\u001f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006R\u0011\u0010!\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0006¨\u0006("}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/ComposeCallableIds;", "", "()V", "cache", "Lorg/jetbrains/kotlin/name/CallableId;", "getCache", "()Lorg/jetbrains/kotlin/name/CallableId;", "composableLambda", "getComposableLambda", "composableLambdaInstance", "getComposableLambdaInstance", "composableLambdaN", "getComposableLambdaN", "composableLambdaNInstance", "getComposableLambdaNInstance", "currentComposer", "getCurrentComposer", "isLiveLiteralsEnabled", "isTraceInProgress", "liveLiteral", "getLiveLiteral", "remember", "getRemember", "sourceInformation", "getSourceInformation", "sourceInformationMarkerEnd", "getSourceInformationMarkerEnd", "sourceInformationMarkerStart", "getSourceInformationMarkerStart", "traceEventEnd", "getTraceEventEnd", "traceEventStart", "getTraceEventStart", "updateChangedFlags", "getUpdateChangedFlags", "internalTopLevelCallableId", "name", "", "internalTopLevelCallableId$compiler_hosted", "topLevelCallableId", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ComposeCallableIds {
    public static final ComposeCallableIds INSTANCE;
    private static final CallableId cache;
    private static final CallableId composableLambda;
    private static final CallableId composableLambdaInstance;
    private static final CallableId composableLambdaN;
    private static final CallableId composableLambdaNInstance;
    private static final CallableId currentComposer;
    private static final CallableId isLiveLiteralsEnabled;
    private static final CallableId isTraceInProgress;
    private static final CallableId liveLiteral;
    private static final CallableId remember;
    private static final CallableId sourceInformation;
    private static final CallableId sourceInformationMarkerEnd;
    private static final CallableId sourceInformationMarkerStart;
    private static final CallableId traceEventEnd;
    private static final CallableId traceEventStart;
    private static final CallableId updateChangedFlags;

    private ComposeCallableIds() {
    }

    private final CallableId topLevelCallableId(String str) {
        FqName fqName;
        fqName = ComposeFqNamesKt.rootFqName;
        return new CallableId(fqName, Name.identifier(str));
    }

    public final CallableId internalTopLevelCallableId$compiler_hosted(String str) {
        FqName fqName;
        fqName = ComposeFqNamesKt.internalRootFqName;
        return new CallableId(fqName, Name.identifier(str));
    }

    static {
        ComposeCallableIds composeCallableIds = new ComposeCallableIds();
        INSTANCE = composeCallableIds;
        cache = composeCallableIds.topLevelCallableId("cache");
        composableLambda = composeCallableIds.internalTopLevelCallableId$compiler_hosted("composableLambda");
        composableLambdaInstance = composeCallableIds.internalTopLevelCallableId$compiler_hosted("composableLambdaInstance");
        composableLambdaN = composeCallableIds.internalTopLevelCallableId$compiler_hosted("composableLambdaN");
        composableLambdaNInstance = composeCallableIds.internalTopLevelCallableId$compiler_hosted("composableLambdaNInstance");
        currentComposer = composeCallableIds.topLevelCallableId("currentComposer");
        isLiveLiteralsEnabled = composeCallableIds.internalTopLevelCallableId$compiler_hosted("isLiveLiteralsEnabled");
        isTraceInProgress = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getIS_TRACE_IN_PROGRESS());
        liveLiteral = composeCallableIds.internalTopLevelCallableId$compiler_hosted("liveLiteral");
        remember = composeCallableIds.topLevelCallableId("remember");
        sourceInformation = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getSOURCEINFORMATION());
        sourceInformationMarkerEnd = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getSOURCEINFORMATIONMARKEREND());
        sourceInformationMarkerStart = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getSOURCEINFORMATIONMARKERSTART());
        traceEventEnd = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getTRACE_EVENT_END());
        traceEventStart = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getTRACE_EVENT_START());
        updateChangedFlags = composeCallableIds.topLevelCallableId(KtxNameConventions.INSTANCE.getUPDATE_CHANGED_FLAGS());
    }

    public final CallableId getCache() {
        return cache;
    }

    public final CallableId getComposableLambda() {
        return composableLambda;
    }

    public final CallableId getComposableLambdaInstance() {
        return composableLambdaInstance;
    }

    public final CallableId getComposableLambdaN() {
        return composableLambdaN;
    }

    public final CallableId getComposableLambdaNInstance() {
        return composableLambdaNInstance;
    }

    public final CallableId getCurrentComposer() {
        return currentComposer;
    }

    public final CallableId isLiveLiteralsEnabled() {
        return isLiveLiteralsEnabled;
    }

    public final CallableId isTraceInProgress() {
        return isTraceInProgress;
    }

    public final CallableId getLiveLiteral() {
        return liveLiteral;
    }

    public final CallableId getRemember() {
        return remember;
    }

    public final CallableId getSourceInformation() {
        return sourceInformation;
    }

    public final CallableId getSourceInformationMarkerEnd() {
        return sourceInformationMarkerEnd;
    }

    public final CallableId getSourceInformationMarkerStart() {
        return sourceInformationMarkerStart;
    }

    public final CallableId getTraceEventEnd() {
        return traceEventEnd;
    }

    public final CallableId getTraceEventStart() {
        return traceEventStart;
    }

    public final CallableId getUpdateChangedFlags() {
        return updateChangedFlags;
    }
}
