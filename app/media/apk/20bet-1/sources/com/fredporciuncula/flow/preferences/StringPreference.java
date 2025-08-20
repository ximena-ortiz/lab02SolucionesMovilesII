package com.fredporciuncula.flow.preferences;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
/* compiled from: StringPreference.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006j\u0002`\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0010\u001a\u00020\u0002H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/fredporciuncula/flow/preferences/StringPreference;", "Lcom/fredporciuncula/flow/preferences/BasePreference;", "", "key", "defaultValue", "keyFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/fredporciuncula/flow/preferences/KeyFlow;", "sharedPreferences", "Landroid/content/SharedPreferences;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;Landroid/content/SharedPreferences;Lkotlin/coroutines/CoroutineContext;)V", "getDefaultValue", "()Ljava/lang/String;", "getKey", "get", "set", "", "value", "setAndCommit", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flow-preferences_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StringPreference extends BasePreference<String> {
    private final CoroutineContext coroutineContext;
    private final String defaultValue;
    private final String key;
    private final SharedPreferences sharedPreferences;

    @Override // com.fredporciuncula.flow.preferences.Preference
    public /* bridge */ /* synthetic */ Object setAndCommit(Object obj, Continuation continuation) {
        return setAndCommit((String) obj, (Continuation<? super Boolean>) continuation);
    }

    @Override // com.fredporciuncula.flow.preferences.BasePreference, com.fredporciuncula.flow.preferences.Preference
    public String getKey() {
        return this.key;
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public String getDefaultValue() {
        return this.defaultValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringPreference(String key, String defaultValue, Flow<String> keyFlow, SharedPreferences sharedPreferences, CoroutineContext coroutineContext) {
        super(key, keyFlow, sharedPreferences, coroutineContext);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(keyFlow, "keyFlow");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.key = key;
        this.defaultValue = defaultValue;
        this.sharedPreferences = sharedPreferences;
        this.coroutineContext = coroutineContext;
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public String get() {
        String string = this.sharedPreferences.getString(getKey(), getDefaultValue());
        if (string != null) {
            Intrinsics.checkNotNullExpressionValue(string, "checkNotNull(sharedPrefe…tring(key, defaultValue))");
            return string;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // com.fredporciuncula.flow.preferences.Preference
    public void set(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.sharedPreferences.edit().putString(getKey(), value).apply();
    }

    public Object setAndCommit(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(this.coroutineContext, new StringPreference$setAndCommit$2(this, str, null), continuation);
    }
}
