package com.softlabs.bet20.architecture.features.start.registration.utils;

import android.os.Build;
import android.util.Base64;
import com.softlabs.bet20.BuildConfig;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
/* compiled from: SignatureUtil.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J\n\u0010\b\u001a\u00020\u0004*\u00020\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/utils/SignatureUtil;", "", "()V", "getXSignature", "", "timestamp", "", "getXTimestamp", "toHexString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SignatureUtil {
    public static final int $stable = 0;
    public static final SignatureUtil INSTANCE = new SignatureUtil();

    private SignatureUtil() {
    }

    public final long getXTimestamp() {
        long currentTimeMillis;
        Instant now;
        if (Build.VERSION.SDK_INT >= 26) {
            now = Instant.now();
            currentTimeMillis = now.getEpochSecond();
        } else {
            currentTimeMillis = System.currentTimeMillis() / 1000;
        }
        return currentTimeMillis - 1;
    }

    public final String getXSignature(long j) {
        Signature signature = Signature.getInstance("SHA256withECDSA");
        PrivateKey generatePrivate = KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(BuildConfig.PRIVATE_KEY, 0)));
        Intrinsics.checkNotNullExpressionValue(generatePrivate, "generatePrivate(...)");
        byte[] bytes = String.valueOf(j).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        signature.initSign(generatePrivate);
        signature.update(bytes);
        byte[] sign = signature.sign();
        Intrinsics.checkNotNullExpressionValue(sign, "sign(...)");
        return toHexString(sign);
    }

    public final String toHexString(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.softlabs.bet20.architecture.features.start.registration.utils.SignatureUtil$toHexString$1
            public final CharSequence invoke(byte b) {
                String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(this, *args)");
                return format;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }, 30, (Object) null);
    }
}
