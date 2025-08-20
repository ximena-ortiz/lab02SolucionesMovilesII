package com.softlabs.network.utils;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.core.domain.enums.RiskFreeBetReturnType;
import com.softlabs.network.model.response.risk_free_bet.RiskFreeBetDetails;
import com.softlabs.network.model.response.risk_free_bet.RiskFreeBetRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
/* compiled from: RiskFreeBetDetailsAdapter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J,\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J!\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00120\u0011\"\u0006\b\u0000\u0010\u0012\u0018\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0082\bJ \u0010\u0013\u001a\u0004\u0018\u0001H\u0012\"\u0006\b\u0000\u0010\u0012\u0018\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0082\b¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/utils/RiskFreeBetDetailsAdapter;", "Lcom/google/gson/TypeAdapter;", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetDetails;", "()V", "read", "inReader", "Lcom/google/gson/stream/JsonReader;", "readHashMapStringBoolean", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "readListLong", "", "", "readListString", "readRiskFreeBetRule", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetRule;", ExifInterface.GPS_DIRECTION_TRUE, "readRiskFreeBetRuleValue", "(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;", "write", "", "out", "Lcom/google/gson/stream/JsonWriter;", "value", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetDetailsAdapter extends TypeAdapter<RiskFreeBetDetails> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter out, RiskFreeBetDetails riskFreeBetDetails) {
        Intrinsics.checkNotNullParameter(out, "out");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0f26  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x1054  */
    @Override // com.google.gson.TypeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.softlabs.network.model.response.risk_free_bet.RiskFreeBetDetails read(com.google.gson.stream.JsonReader r28) {
        /*
            Method dump skipped, instructions count: 4278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.network.utils.RiskFreeBetDetailsAdapter.read(com.google.gson.stream.JsonReader):com.softlabs.network.model.response.risk_free_bet.RiskFreeBetDetails");
    }

    private final List<Long> readListLong(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(Long.valueOf(jsonReader.nextLong()));
        }
        jsonReader.endArray();
        return arrayList;
    }

    private final /* synthetic */ <T> RiskFreeBetRule<T> readRiskFreeBetRule(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        List<String> list = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName != null) {
                int hashCode = nextName.hashCode();
                if (hashCode != 3575610) {
                    if (hashCode != 110371416) {
                        if (hashCode == 111972721 && nextName.equals("value")) {
                            if (jsonReader.peek() == JsonToken.NULL) {
                                jsonReader.nextNull();
                            } else {
                                try {
                                    Intrinsics.reifiedOperationMarker(4, "T?");
                                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                                        Boolean valueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = valueOf;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                        String nextString = jsonReader.nextString();
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = nextString;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        Long valueOf2 = Long.valueOf(jsonReader.nextLong());
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = valueOf2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        Integer valueOf3 = Integer.valueOf(jsonReader.nextInt());
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = valueOf3;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        Double valueOf4 = Double.valueOf(jsonReader.nextDouble());
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = valueOf4;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(RiskFreeBetReturnType.class))) {
                                        RiskFreeBetReturnType riskFreeBetReturnType = (RiskFreeBetReturnType) RiskFreeBetReturnType.IdMap.INSTANCE.get((Object) Integer.valueOf(jsonReader.nextInt()));
                                        if (riskFreeBetReturnType == null) {
                                            riskFreeBetReturnType = RiskFreeBetReturnType.UNKNOWN;
                                        }
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = riskFreeBetReturnType;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
                                        HashMap<String, Boolean> readHashMapStringBoolean = readHashMapStringBoolean(jsonReader);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = readHashMapStringBoolean;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(List.class))) {
                                        List<String> readListString = readListString(jsonReader);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        list = readListString;
                                    }
                                } catch (Exception unused) {
                                    jsonReader.skipValue();
                                }
                            }
                            list = null;
                        }
                    } else if (nextName.equals(GlobalKt.ARG_TITLE)) {
                        str = jsonReader.nextString();
                    }
                } else if (nextName.equals("type")) {
                    str2 = jsonReader.nextString();
                }
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        if (str == null) {
            str = "";
        }
        return new RiskFreeBetRule<>(str, list, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final /* synthetic */ <T> T readRiskFreeBetRuleValue(JsonReader jsonReader) {
        Object obj;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                Object valueOf = Boolean.valueOf(jsonReader.nextBoolean());
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = valueOf;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                Object nextString = jsonReader.nextString();
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = nextString;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                Object valueOf2 = Long.valueOf(jsonReader.nextLong());
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = valueOf2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                Object valueOf3 = Integer.valueOf(jsonReader.nextInt());
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = valueOf3;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                Object valueOf4 = Double.valueOf(jsonReader.nextDouble());
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = valueOf4;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(RiskFreeBetReturnType.class))) {
                Object obj2 = (RiskFreeBetReturnType) RiskFreeBetReturnType.IdMap.INSTANCE.get((Object) Integer.valueOf(jsonReader.nextInt()));
                if (obj2 == null) {
                    obj2 = RiskFreeBetReturnType.UNKNOWN;
                }
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = obj2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
                Object readHashMapStringBoolean = readHashMapStringBoolean(jsonReader);
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = readHashMapStringBoolean;
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(List.class))) {
                return null;
            } else {
                Object readListString = readListString(jsonReader);
                Intrinsics.reifiedOperationMarker(1, ExifInterface.GPS_DIRECTION_TRUE);
                obj = readListString;
            }
            return obj;
        } catch (Exception unused) {
            jsonReader.skipValue();
            return null;
        }
    }

    private final List<String> readListString(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String nextString = jsonReader.nextString();
            Intrinsics.checkNotNullExpressionValue(nextString, "nextString(...)");
            arrayList.add(nextString);
        }
        jsonReader.endArray();
        return arrayList;
    }

    private final HashMap<String, Boolean> readHashMapStringBoolean(JsonReader jsonReader) {
        HashMap<String, Boolean> hashMap = new HashMap<>();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            Boolean valueOf = Boolean.valueOf(jsonReader.nextBoolean());
            Intrinsics.checkNotNull(nextName);
            hashMap.put(nextName, valueOf);
        }
        jsonReader.endObject();
        return hashMap;
    }
}
