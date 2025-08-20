package com.softlabs.core.domain;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.InlineMarker;
/* compiled from: UseCase.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005"}, d2 = {"execute", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/core/domain/UseCase;", "", "(Lcom/softlabs/core/domain/UseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UseCaseKt {
    public static final <T> Object execute(UseCase<Unit, T> useCase, Continuation<? super T> continuation) {
        return useCase.execute(Unit.INSTANCE, continuation);
    }

    private static final <T> Object execute$$forInline(UseCase<Unit, T> useCase, Continuation<? super T> continuation) {
        Unit unit = Unit.INSTANCE;
        InlineMarker.mark(0);
        Object execute = useCase.execute(unit, continuation);
        InlineMarker.mark(1);
        return execute;
    }
}
