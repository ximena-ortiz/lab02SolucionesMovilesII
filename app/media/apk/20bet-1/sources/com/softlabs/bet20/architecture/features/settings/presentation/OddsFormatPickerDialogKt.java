package com.softlabs.bet20.architecture.features.settings.presentation;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.softlabs.bet20.R;
import com.softlabs.core.domain.enums.OddsFormatType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OddsFormatPickerDialog.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0005*\u00020\u0003H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"getStringId", "", "type", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "getStringByType", "", "Landroid/content/Context;", "oddFormatStringId", "(Lcom/softlabs/core/domain/enums/OddsFormatType;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OddsFormatPickerDialogKt {

    /* compiled from: OddsFormatPickerDialog.kt */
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

    public static final String getStringByType(Context context, OddsFormatType oddsFormatType) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (oddsFormatType != null) {
            String string = context.getString(getStringId(oddsFormatType));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return "";
    }

    public static final String oddFormatStringId(OddsFormatType oddsFormatType, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(oddsFormatType, "<this>");
        composer.startReplaceableGroup(1865435118);
        ComposerKt.sourceInformation(composer, "C(oddFormatStringId)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1865435118, i, -1, "com.softlabs.bet20.architecture.features.settings.presentation.oddFormatStringId (OddsFormatPickerDialog.kt:108)");
        }
        String stringResource = StringResources_androidKt.stringResource(getStringId(oddsFormatType), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stringResource;
    }

    public static final int getStringId(OddsFormatType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return R.string.decimal_format;
            case 2:
                return R.string.american_format;
            case 3:
                return R.string.fractional_format;
            case 4:
                return R.string.malaysian_odds;
            case 5:
                return R.string.indonesian_odds;
            case 6:
                return R.string.hong_kong_odds;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
