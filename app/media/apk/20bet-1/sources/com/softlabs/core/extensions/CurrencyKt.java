package com.softlabs.core.extensions;

import kotlin.Metadata;
/* compiled from: Currency.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\f\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0003"}, d2 = {"orEuro", "", "orEuroSymbol", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrencyKt {
    public static final String orEuro(String str) {
        return str == null ? "EUR" : str;
    }

    public static final String orEuroSymbol(String str) {
        return str == null ? "€" : str;
    }
}
