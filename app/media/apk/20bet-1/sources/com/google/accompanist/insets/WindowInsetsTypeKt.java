package com.google.accompanist.insets;

import com.google.accompanist.insets.WindowInsets;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: WindowInsetsType.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"derivedWindowInsetsTypeOf", "Lcom/google/accompanist/insets/WindowInsets$Type;", "types", "", "([Lcom/google/accompanist/insets/WindowInsets$Type;)Lcom/google/accompanist/insets/WindowInsets$Type;", "insets_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WindowInsetsTypeKt {
    @Deprecated(message = "\naccompanist/insets is deprecated.\nThe androidx.compose equivalent is WindowInsets.union.\nFor more migration information, please visit https://google.github.io/accompanist/insets/#migration\n")
    public static final WindowInsets.Type derivedWindowInsetsTypeOf(WindowInsets.Type... types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return new CalculatedWindowInsetsType((WindowInsets.Type[]) Arrays.copyOf(types, types.length));
    }
}
