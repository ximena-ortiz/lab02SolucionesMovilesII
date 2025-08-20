package com.softlabs.bet20.architecture.features.userInfo.presentation;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.preferences.data.DateData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/DateDto;", "", "text", "", GlobalKt.ARG_DATE, "Lcom/softlabs/preferences/data/DateData;", "(Ljava/lang/String;Lcom/softlabs/preferences/data/DateData;)V", "getDate", "()Lcom/softlabs/preferences/data/DateData;", "getText", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class DateDto {
    private final DateData date;
    private final String text;

    public DateDto() {
        this(null, null, 3, null);
    }

    public DateDto(String str, DateData dateData) {
        this.text = str;
        this.date = dateData;
    }

    public /* synthetic */ DateDto(String str, DateData dateData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : dateData);
    }

    public final String getText() {
        return this.text;
    }

    public final DateData getDate() {
        return this.date;
    }
}
