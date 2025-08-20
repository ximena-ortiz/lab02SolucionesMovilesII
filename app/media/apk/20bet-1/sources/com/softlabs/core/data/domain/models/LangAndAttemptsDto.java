package com.softlabs.core.data.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LangAndAttemptsDto.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/softlabs/core/data/domain/models/LangAndAttemptsDto;", "", "lang", "", "attempts", "", "(Ljava/lang/String;I)V", "getAttempts", "()I", "getLang", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LangAndAttemptsDto {
    private final int attempts;
    private final String lang;

    public static /* synthetic */ LangAndAttemptsDto copy$default(LangAndAttemptsDto langAndAttemptsDto, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = langAndAttemptsDto.lang;
        }
        if ((i2 & 2) != 0) {
            i = langAndAttemptsDto.attempts;
        }
        return langAndAttemptsDto.copy(str, i);
    }

    public final String component1() {
        return this.lang;
    }

    public final int component2() {
        return this.attempts;
    }

    public final LangAndAttemptsDto copy(String lang, int i) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        return new LangAndAttemptsDto(lang, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LangAndAttemptsDto) {
            LangAndAttemptsDto langAndAttemptsDto = (LangAndAttemptsDto) obj;
            return Intrinsics.areEqual(this.lang, langAndAttemptsDto.lang) && this.attempts == langAndAttemptsDto.attempts;
        }
        return false;
    }

    public int hashCode() {
        return (this.lang.hashCode() * 31) + this.attempts;
    }

    public String toString() {
        String str = this.lang;
        int i = this.attempts;
        return "LangAndAttemptsDto(lang=" + str + ", attempts=" + i + ")";
    }

    public LangAndAttemptsDto(String lang, int i) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        this.lang = lang;
        this.attempts = i;
    }

    public /* synthetic */ LangAndAttemptsDto(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 3 : i);
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final String getLang() {
        return this.lang;
    }
}
