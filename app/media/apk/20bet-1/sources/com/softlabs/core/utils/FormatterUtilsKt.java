package com.softlabs.core.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.extensions.NumberKt;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
/* compiled from: FormatterUtils.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002\u001a\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\bH\u0002\u001a\u001d\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0002\u0010\u001b\u001a\u001d\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0002\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0002\u0010\u001d\u001a\u0012\u0010\u0019\u001a\u00020\u0007*\u00020\b2\u0006\u0010\f\u001a\u00020\u001c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001f"}, d2 = {"EXAMPLE_VALUE", "", "formatSymbols", "Ljava/text/DecimalFormatSymbols;", "getFormatSymbols", "()Ljava/text/DecimalFormatSymbols;", "exampleOddString", "", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "getExampleOddString", "(Lcom/softlabs/core/domain/enums/OddsFormatType;)Ljava/lang/String;", "americanFormat", FullLeagueRepositoryKt.RELATION_ODDS, "decimalFormat", "fractionalFormat", "precision", "gcdRecursiveEuclid", "", "val1", "val2", "hongkongFormat", "indonesianFormat", "malaysianFormat", "oddsStringFormat", "format", "oddsToString", "coeff", "(Ljava/lang/Double;Lcom/softlabs/core/domain/enums/OddsFormatType;)Ljava/lang/String;", "", "(Ljava/lang/Float;Lcom/softlabs/core/domain/enums/OddsFormatType;)Ljava/lang/String;", "oddsToStringOrNull", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FormatterUtilsKt {
    public static final double EXAMPLE_VALUE = 1.9d;

    /* compiled from: FormatterUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OddsFormatType.values().length];
            try {
                iArr[OddsFormatType.ODDS_FORMAT_DECIMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_AMERICAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_FRACTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_MALAYSIAN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_INDONESIAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OddsFormatType.ODDS_FORMAT_HONG_KONG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getExampleOddString(OddsFormatType oddsFormatType) {
        Intrinsics.checkNotNullParameter(oddsFormatType, "<this>");
        return oddsStringFormat(1.9d, oddsFormatType);
    }

    public static final String oddsToString(OddsFormatType oddsFormatType, float f) {
        Intrinsics.checkNotNullParameter(oddsFormatType, "<this>");
        return oddsStringFormat(f, oddsFormatType);
    }

    public static final String oddsToString(Float f, OddsFormatType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return f != null ? oddsStringFormat(f.floatValue(), format) : "—";
    }

    public static final String oddsToStringOrNull(Float f, OddsFormatType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (f != null) {
            return oddsStringFormat(f.floatValue(), format);
        }
        return null;
    }

    public static final String oddsToString(Double d, OddsFormatType format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return d == null ? "—" : oddsStringFormat(d.doubleValue(), format);
    }

    private static final String oddsStringFormat(double d, OddsFormatType oddsFormatType) {
        switch (WhenMappings.$EnumSwitchMapping$0[oddsFormatType.ordinal()]) {
            case 1:
                return decimalFormat(d);
            case 2:
                return americanFormat(d);
            case 3:
                return fractionalFormat$default(d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 2, null);
            case 4:
                return malaysianFormat(d);
            case 5:
                return indonesianFormat(d);
            case 6:
                return hongkongFormat(d);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final String decimalFormat(double d) {
        String format = new DecimalFormat("#0.00", getFormatSymbols()).format(NumberKt.toBigDecimalOrZero(d));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private static final String hongkongFormat(double d) {
        String format = new DecimalFormat("#0.00", getFormatSymbols()).format(NumberKt.toBigDecimalOrZero(d - 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private static final String indonesianFormat(double d) {
        double d2 = d < 2.0d ? (-1) / (d - 1) : d - 1;
        DecimalFormat decimalFormat = new DecimalFormat("#0.00", getFormatSymbols());
        String str = d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? "+" : "";
        String format = decimalFormat.format(NumberKt.toBigDecimalOrZero(d2));
        return str + format;
    }

    private static final String malaysianFormat(double d) {
        double d2 = d < 2.0d ? d - 1 : (-1) / (d - 1);
        DecimalFormat decimalFormat = new DecimalFormat("#0.000", getFormatSymbols());
        String str = d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? "+" : "";
        String format = decimalFormat.format(NumberKt.toBigDecimalOrZero(d2));
        return str + format;
    }

    private static final String americanFormat(double d) {
        double d2 = d < 2.0d ? (-100) / (d - 1) : (d - 1) * 100;
        DecimalFormat decimalFormat = new DecimalFormat("#0.00", getFormatSymbols());
        String str = d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? "+" : "";
        String format = decimalFormat.format(NumberKt.toBigDecimalOrZero(d2));
        return str + format;
    }

    static /* synthetic */ String fractionalFormat$default(double d, double d2, int i, Object obj) {
        if ((i & 2) != 0) {
            d2 = 3.0d;
        }
        return fractionalFormat(d, d2);
    }

    private static final String fractionalFormat(double d, double d2) {
        double pow = Math.pow(10.0d, d2) / 10;
        int roundToInt = MathKt.roundToInt(Math.abs((pow - (d * pow)) / pow) * pow);
        int i = (int) pow;
        int gcdRecursiveEuclid = gcdRecursiveEuclid(roundToInt, i);
        int i2 = roundToInt / gcdRecursiveEuclid;
        int i3 = i / gcdRecursiveEuclid;
        return i2 + "/" + i3;
    }

    private static final int gcdRecursiveEuclid(int i, int i2) {
        return i == 0 ? i2 : gcdRecursiveEuclid(i2 % i, i);
    }

    public static final DecimalFormatSymbols getFormatSymbols() {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        return decimalFormatSymbols;
    }
}
