package com.softlabs.bet20.architecture.core.view.utils;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManagerKt;
import com.softlabs.bet20.architecture.features.preMatch.domain.PreMatchCalendar;
import com.softlabs.core.data.models.ApplicationLanguageData;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DateUtil.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/DateUtil;", "", "()V", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DateUtil {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static String dateFormat = GlobalKt.DATETIME_FORMAT_24;

    /* compiled from: DateUtil.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001c\u001a\u00020\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0018J\u000e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0018J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\u0006\u0010 \u001a\u00020\nJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010$\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010%\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u0018J!\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\b\u0010)\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010*J!\u0010+\u001a\u0004\u0018\u00010\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u00182\b\u0010)\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010*J\u0016\u0010,\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010-\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010/\u001a\u00020\u001aJ\u0010\u00100\u001a\u0002012\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\u0014J&\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u00108\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004J\u0016\u00109\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010:\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010;\u001a\u0002012\u0006\u0010\u0013\u001a\u00020\u0014J\u0012\u0010<\u001a\u0004\u0018\u00010\u00182\b\u0010=\u001a\u0004\u0018\u00010\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006>"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/DateUtil$Companion;", "", "()V", "dateFormat", "", "getDateFormat", "()Ljava/lang/String;", "setDateFormat", "(Ljava/lang/String;)V", "formatIs24", "", "getFormatIs24", "()Z", RemoteConfigConstants.RequestFieldKey.TIME_ZONE, "Ljava/util/TimeZone;", "getTimeZone", "()Ljava/util/TimeZone;", "changeDateFormat", GlobalKt.ARG_DATE, AppLanguageManagerKt.ARG_APPLICATION_LANGUAGE_DATA, "Lcom/softlabs/core/data/models/ApplicationLanguageData;", "changeTimeFormat", "inputDateTime", "datePlusHours", "Ljava/util/Date;", "hoursValue", "", "datePlusMinutes", "minutesValue", "dateTimeToString", "dateToEndDayHours", "dateToEndDayWithUtc", "isDateWithUtc", "dateToShortMonth", "Lcom/softlabs/bet20/architecture/core/view/utils/DateAndTimeCombo;", "dateString", "dateToString", "dateToSubTitle", "dateToTimestamp", "", "dateWithStartTime", "utcDevice", "(Ljava/util/Date;Ljava/lang/Integer;)Ljava/util/Date;", "dateWithUtc", "dropTimeFromDate", "getCurrentDateTime", "dateTimeString", "utcOffset", "getLocaleLang", "Ljava/util/Locale;", "getStringDate", "time", "getStringDateFromDataPicker", "year", "month", "day", "getTimeInHours", "localDateTime", "reformatTransactionTime", AppLanguageManagerKt.ARG_LANGUAGE_LOCALE, "stringToDateTime", "sdate", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getDateFormat() {
            return DateUtil.dateFormat;
        }

        public final void setDateFormat(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            DateUtil.dateFormat = str;
        }

        private final boolean getFormatIs24() {
            return Intrinsics.areEqual(getDateFormat(), GlobalKt.DATETIME_FORMAT_24);
        }

        private final TimeZone getTimeZone() {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
            return timeZone;
        }

        public final String getStringDate(long j, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            String format = new SimpleDateFormat("dd.MM.yy, ".concat(getFormatIs24() ? "HH:mm" : "HH:mm a"), getLocaleLang(applicationLanguageData)).format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String getStringDateFromDataPicker(int i, int i2, int i3, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            Date time = new GregorianCalendar(i, i2, i3).getTime();
            Intrinsics.checkNotNull(time);
            return dateToString(time, applicationLanguageData);
        }

        public final String dateToString(Date date, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            String format = new SimpleDateFormat("yyyy-MM-dd", getLocaleLang(applicationLanguageData)).format(date);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final long dateToTimestamp(Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTimeToString(date));
            return (parse != null ? parse.getTime() : 0L) / 1000;
        }

        public final String getCurrentDateTime(String str, int i) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date dateWithUtc = dateWithUtc(stringToDateTime(str), Integer.valueOf(-i));
                if (dateWithUtc == null) {
                    dateWithUtc = new Date();
                }
                String format = simpleDateFormat.format(dateWithUtc);
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            } catch (ParseException unused) {
                return "";
            }
        }

        public final String reformatTransactionTime(String dateString, Locale languageLocale, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(dateString, "dateString");
            Intrinsics.checkNotNullParameter(languageLocale, "languageLocale");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd HH:mm:ss", getLocaleLang(applicationLanguageData));
            simpleDateFormat.setTimeZone(getTimeZone());
            String format = new SimpleDateFormat("dd.MM.yy, HH:mm", languageLocale).format(simpleDateFormat.parse(dateString));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final DateAndTimeCombo dateToShortMonth(String dateString, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(dateString, "dateString");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", getLocaleLang(applicationLanguageData));
            simpleDateFormat.setTimeZone(getTimeZone());
            Date parse = simpleDateFormat.parse(dateString);
            String format = new SimpleDateFormat("dd MMM", getLocaleLang(applicationLanguageData)).format(parse);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm");
            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("hh:mm a");
            String format2 = simpleDateFormat2.format(parse);
            String format3 = simpleDateFormat3.format(simpleDateFormat2.parse(format2));
            if (!getFormatIs24()) {
                format2 = format3;
            }
            Intrinsics.checkNotNull(format);
            Intrinsics.checkNotNull(format2);
            return new DateAndTimeCombo(format, format2, parse.getTime());
        }

        public final String dateToSubTitle(Date date, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            String format = new SimpleDateFormat("MMMM dd", getLocaleLang(applicationLanguageData)).format(date);
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final String dateTimeToString(Date date) {
            if (date == null) {
                return null;
            }
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
        }

        public final Date stringToDateTime(String str) {
            if (str == null) {
                return null;
            }
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(str);
        }

        public final String dropTimeFromDate(String dateString, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(dateString, "dateString");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd HH:mm:ss", getLocaleLang(applicationLanguageData));
            simpleDateFormat.setTimeZone(getTimeZone());
            String format = new SimpleDateFormat("dd.MM.yy", getLocaleLang(applicationLanguageData)).format(simpleDateFormat.parse(dateString));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            return format;
        }

        public final Date dateWithUtc(Date date, Integer num) {
            if (date == null || num == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(10, num.intValue() * (-1));
            return calendar.getTime();
        }

        public final Date dateWithStartTime(Date date, Integer num) {
            if (date == null || num == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.add(10, num.intValue() * (-1));
            return calendar.getTime();
        }

        public final Date dateToEndDayHours(Date date) {
            Intrinsics.checkNotNullParameter(date, "date");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(11, 24);
            calendar.set(12, 0);
            calendar.set(13, 0);
            Date time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            return time;
        }

        public final Date dateToEndDayWithUtc(Date date, boolean z) {
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            if (z) {
                calendar.add(11, 23);
            } else {
                calendar.set(11, 23);
                calendar.add(10, new PreMatchCalendar().getOffset() * (-1));
            }
            calendar.set(12, 59);
            calendar.set(13, 59);
            return calendar.getTime();
        }

        public final Date datePlusMinutes(Date date, int i) {
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            Date dateToEndDayWithUtc = DateUtil.Companion.dateToEndDayWithUtc(calendar.getTime(), false);
            calendar.setTime(date);
            calendar.add(12, i);
            return (dateToEndDayWithUtc == null || calendar.getTime().compareTo(dateToEndDayWithUtc) <= 0) ? calendar.getTime() : dateToEndDayWithUtc;
        }

        public final Date datePlusHours(Date date, int i) {
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            Date dateToEndDayWithUtc = DateUtil.Companion.dateToEndDayWithUtc(calendar.getTime(), false);
            calendar.setTime(date);
            calendar.add(10, i);
            return (dateToEndDayWithUtc == null || calendar.getTime().compareTo(dateToEndDayWithUtc) <= 0) ? calendar.getTime() : dateToEndDayWithUtc;
        }

        public final String getTimeInHours(String inputDateTime) {
            Intrinsics.checkNotNullParameter(inputDateTime, "inputDateTime");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(GlobalKt.DATETIME_FORMAT_24);
                simpleDateFormat.setTimeZone(getTimeZone());
                Date parse = simpleDateFormat.parse(inputDateTime);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("h:mm");
                SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("h:mm a");
                String format = simpleDateFormat2.format(parse);
                String format2 = simpleDateFormat3.format(parse);
                if (getFormatIs24()) {
                    Intrinsics.checkNotNull(format);
                    inputDateTime = format;
                } else {
                    Intrinsics.checkNotNull(format2);
                    inputDateTime = format2;
                }
            } catch (Exception unused) {
            }
            return inputDateTime;
        }

        public final String changeTimeFormat(String inputDateTime, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(inputDateTime, "inputDateTime");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(GlobalKt.DATETIME_FORMAT_24);
                simpleDateFormat.setTimeZone(getTimeZone());
                Date parse = simpleDateFormat.parse(inputDateTime);
                if (parse == null) {
                    return inputDateTime;
                }
                String format = new SimpleDateFormat("dd MMM yyyy", getLocaleLang(applicationLanguageData)).format(parse);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("h:mm");
                SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("h:mm a");
                String format2 = simpleDateFormat2.format(parse);
                Object parse2 = simpleDateFormat2.parse(format2);
                if (parse2 == null) {
                    parse2 = inputDateTime;
                }
                String format3 = simpleDateFormat3.format(parse2);
                if (!getFormatIs24()) {
                    format2 = format3;
                }
                return format + ", " + format2;
            } catch (ParseException unused) {
                return changeDateFormat(inputDateTime, applicationLanguageData);
            } catch (Exception unused2) {
                return inputDateTime;
            }
        }

        private final String changeDateFormat(String str, ApplicationLanguageData applicationLanguageData) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                simpleDateFormat.setTimeZone(getTimeZone());
                Object parse = simpleDateFormat.parse(str);
                if (parse == null) {
                    parse = str;
                }
                String format = new SimpleDateFormat("dd MMM yyyy", getLocaleLang(applicationLanguageData)).format(parse);
                Intrinsics.checkNotNull(format);
                return format;
            } catch (Exception unused) {
                return str;
            }
        }

        public final String localDateTime(String inputDateTime, ApplicationLanguageData applicationLanguageData) {
            Intrinsics.checkNotNullParameter(inputDateTime, "inputDateTime");
            Intrinsics.checkNotNullParameter(applicationLanguageData, "applicationLanguageData");
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(GlobalKt.DATETIME_FORMAT_24, getLocaleLang(applicationLanguageData));
                simpleDateFormat.setTimeZone(getTimeZone());
                String format = new SimpleDateFormat(getDateFormat(), getLocaleLang(applicationLanguageData)).format(simpleDateFormat.parse(inputDateTime));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            } catch (Exception unused) {
                return inputDateTime;
            }
        }

        private final Locale getLocaleLang(ApplicationLanguageData applicationLanguageData) {
            return new Locale(applicationLanguageData.getLang());
        }
    }
}
