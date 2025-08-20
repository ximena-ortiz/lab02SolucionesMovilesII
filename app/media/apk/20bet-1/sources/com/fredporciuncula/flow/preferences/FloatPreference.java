package com.fredporciuncula.flow.preferences;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
/* compiled from: FloatPreference.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007j\u0002`\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\r\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\u0019\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/fredporciuncula/flow/preferences/FloatPreference;", "Lcom/fredporciuncula/flow/preferences/BasePreference;", "", "key", "", "defaultValue", "keyFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/fredporciuncula/flow/preferences/KeyFlow;", "sharedPreferences", "Landroid/content/SharedPreferences;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Ljava/lang/String;FLkotlinx/coroutines/flow/Flow;Landroid/content/SharedPreferences;Lkotlin/coroutines/CoroutineContext;)V", "getDefaultValue", "()Ljava/lang/Float;", "getKey", "()Ljava/lang/String;", "get", "set", "", "value", "setAndCommit", "", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flow-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FloatPreference extends BasePreference<Float> {
    private final CoroutineContext coroutineContext;
    private final float defaultValue;
    private final String key;
    private final SharedPreferences sharedPreferences;

    @Override // com.fredporciuncula.flow.preferences.Preference
    public /* bridge */ /* synthetic */ void set(Object obj) {
        set(((Number) obj).floatValue());
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public /* bridge */ /* synthetic */ Object setAndCommit(Object obj, Continuation continuation) {
        return setAndCommit(((Number) obj).floatValue(), continuation);
    }

    @Override // com.fredporciuncula.flow.preferences.BasePreference, com.fredporciuncula.flow.preferences.Preference
    public String getKey() {
        return this.key;
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public Float getDefaultValue() {
        return Float.valueOf(this.defaultValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatPreference(String key, float f, Flow<String> keyFlow, SharedPreferences sharedPreferences, CoroutineContext coroutineContext) {
        super(key, keyFlow, sharedPreferences, coroutineContext);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(keyFlow, "keyFlow");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.key = key;
        this.defaultValue = f;
        this.sharedPreferences = sharedPreferences;
        this.coroutineContext = coroutineContext;
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public Float get() {
        return Float.valueOf(this.sharedPreferences.getFloat(getKey(), getDefaultValue().floatValue()));
    }

    public void set(float f) {
        this.sharedPreferences.edit().putFloat(getKey(), f).apply();
    }

    public Object setAndCommit(float f, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(this.coroutineContext, new FloatPreference$setAndCommit$2(this, f, null), continuation);
    }
}
