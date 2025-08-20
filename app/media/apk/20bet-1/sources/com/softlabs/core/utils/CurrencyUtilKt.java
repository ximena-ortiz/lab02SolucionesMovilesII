package com.softlabs.core.utils;

import java.math.BigDecimal;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Currency;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import timber.log.Timber;
/* compiled from: CurrencyUtil.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001c\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001\u001a9\u0010\u0006\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0001\u001a\u000e\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0004\u001a\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"DEFAULT_CURRENCY", "", "formatAmount", "amount", "", "code", "formatAmountWithCustomFraction", "maximumFractionDigits", "", "minimumFractionDigits", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "formatAmountWithoutFraction", "formatNumberByLocale", "number", "getCurrencySymbol", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrencyUtilKt {
    public static final String DEFAULT_CURRENCY = "EUR";

    public static final String getCurrencySymbol(String str) {
        try {
            return Currency.getInstance(str).getSymbol();
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ String formatAmount$default(Object obj, String str, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = null;
        }
        return formatAmount(obj, str);
    }

    public static final String formatAmount(Object obj, String str) {
        String formatAmountWithCustomFraction = formatAmountWithCustomFraction(obj, str, 2, 2);
        char decimalSeparator = new DecimalFormatSymbols(Locale.getDefault()).getDecimalSeparator();
        if (StringsKt.contains$default((CharSequence) formatAmountWithCustomFraction, (CharSequence) (decimalSeparator + "00"), false, 2, (Object) null)) {
            return StringsKt.replace$default(formatAmountWithCustomFraction, decimalSeparator + "00", "", false, 4, (Object) null);
        }
        return formatAmountWithCustomFraction;
    }

    public static final String formatAmountWithoutFraction(Object obj, String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        return formatAmountWithCustomFraction$default(obj, code, 0, null, 8, null);
    }

    static /* synthetic */ String formatAmountWithCustomFraction$default(Object obj, String str, Integer num, Integer num2, int i, Object obj2) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        return formatAmountWithCustomFraction(obj, str, num, num2);
    }

    private static final String formatAmountWithCustomFraction(Object obj, String str, Integer num, Integer num2) {
        String str2;
        String replace$default;
        if (!(obj == null ? true : obj instanceof Number)) {
            throw new IllegalArgumentException("ожидается число, а получено иное");
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        Currency currency = currencyInstance.getCurrency();
        String symbol = currency != null ? currency.getSymbol() : null;
        try {
            str2 = Currency.getInstance(str).getSymbol();
        } catch (Exception unused) {
            str2 = "€";
        }
        String str3 = str2;
        if (num != null) {
            currencyInstance.setMaximumFractionDigits(num.intValue());
        }
        if (num2 != null) {
            currencyInstance.setMinimumFractionDigits(num2.intValue());
        }
        try {
            String format = currencyInstance.format(obj);
            if (symbol != null) {
                Intrinsics.checkNotNull(format);
                if (StringsKt.contains$default((CharSequence) format, (CharSequence) "¤", false, 2, (Object) null) && str != null) {
                    Intrinsics.checkNotNull(str3);
                    replace$default = StringsKt.replace$default(format, "¤", str3, false, 4, (Object) null);
                } else if (StringsKt.contains$default((CharSequence) format, (CharSequence) symbol, false, 2, (Object) null) && str != null) {
                    Intrinsics.checkNotNull(str3);
                    replace$default = StringsKt.replace$default(format, symbol, str3, false, 4, (Object) null);
                } else if (StringsKt.contains$default((CharSequence) format, (CharSequence) "¤", false, 2, (Object) null) && str == null) {
                    replace$default = StringsKt.replace$default(format, "¤", "", false, 4, (Object) null);
                } else {
                    if (StringsKt.contains$default((CharSequence) format, (CharSequence) symbol, false, 2, (Object) null) && str == null) {
                        replace$default = StringsKt.replace$default(format, symbol, "", false, 4, (Object) null);
                    }
                    Intrinsics.checkNotNull(format);
                }
                format = replace$default;
                Intrinsics.checkNotNull(format);
            } else {
                Intrinsics.checkNotNull(format);
            }
            return format;
        } catch (Exception e) {
            Timber.Forest.e(e);
            return "";
        }
    }

    public static final String formatNumberByLocale(Object number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (!(number instanceof Number)) {
            throw new IllegalArgumentException("ожидается число, а получено иное");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(new BigDecimal(number.toString()).doubleValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
        return format;
    }
}
