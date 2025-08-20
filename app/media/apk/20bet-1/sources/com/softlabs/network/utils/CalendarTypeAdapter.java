package com.softlabs.network.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CalendarTypeAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\f\u0010\f\u001a\u00020\r*\u00020\u0002H\u0002J\u0014\u0010\u000e\u001a\u00020\u0002*\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¨\u0006\u0011"}, d2 = {"Lcom/softlabs/network/utils/CalendarTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Ljava/util/Calendar;", "()V", "read", "jsonReader", "Lcom/google/gson/stream/JsonReader;", "write", "", "writer", "Lcom/google/gson/stream/JsonWriter;", "value", "serverDateFormat", "", "toCalendar", "dateString", "Companion", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CalendarTypeAdapter extends TypeAdapter<Calendar> {
    public static final Companion Companion = new Companion(null);
    private static final String SERVER_FULL_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String[] PARSE_DATE_FORMATS = {SERVER_FULL_DATE_FORMAT};

    /* compiled from: CalendarTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/softlabs/network/utils/CalendarTypeAdapter$Companion;", "", "()V", "PARSE_DATE_FORMATS", "", "", "getPARSE_DATE_FORMATS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "SERVER_FULL_DATE_FORMAT", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String[] getPARSE_DATE_FORMATS() {
            return CalendarTypeAdapter.PARSE_DATE_FORMATS;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter writer, Calendar calendar) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (calendar == null) {
            writer.nullValue();
        } else {
            writer.value(serverDateFormat(calendar));
        }
    }

    @Override // com.google.gson.TypeAdapter
    public Calendar read(JsonReader jsonReader) throws IOException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(jsonReader, "jsonReader");
        Calendar calendar = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        if (jsonReader.peek() == JsonToken.STRING) {
            String nextString = jsonReader.nextString();
            for (String str : PARSE_DATE_FORMATS) {
                try {
                    Intrinsics.checkNotNull(nextString);
                    calendar = toCalendar(nextString, str);
                    break;
                } catch (Exception unused) {
                }
            }
        }
        return calendar;
    }

    private final Calendar toCalendar(String str, String str2) {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date parse = simpleDateFormat.parse(str);
        if (parse != null) {
            calendar.setTimeInMillis(parse.getTime());
        }
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

    private final String serverDateFormat(Calendar calendar) {
        String format = new SimpleDateFormat(SERVER_FULL_DATE_FORMAT).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
