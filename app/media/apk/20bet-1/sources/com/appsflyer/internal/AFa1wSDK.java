package com.appsflyer.internal;

import com.google.android.exoplayer2.C;
/* loaded from: classes4.dex */
public class AFa1wSDK {
    private static Object AppsFlyer2dXConversionCallback = null;
    public static byte[] afWarnLog = null;
    private static Object init = null;
    public static byte[] onAppOpenAttributionNative = null;
    public static final int onAttributionFailureNative = 0;
    public static byte[] onConversionDataSuccess = null;
    private static int onDeepLinking = 1;
    private static int onDeepLinkingNative;
    public static int onInstallConversionDataLoadedNative;
    public static long onInstallConversionFailureNative;
    public static final byte[] onResponseErrorNative = null;
    public static int onResponseNative;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:11:0x0058). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(short r7, short r8, int r9) {
        /*
            int r0 = com.appsflyer.internal.AFa1wSDK.onDeepLinkingNative
            int r0 = r0 + 42
            int r0 = r0 + (-1)
            int r1 = r0 % 128
            com.appsflyer.internal.AFa1wSDK.onDeepLinking = r1
            int r0 = r0 % 2
            r0 = r7 | 4
            int r0 = r0 << 1
            r7 = r7 ^ 4
            int r0 = r0 - r7
            int r8 = r8 + 1
            int r7 = -r9
            r9 = r7 ^ 119(0x77, float:1.67E-43)
            r7 = r7 & 119(0x77, float:1.67E-43)
            int r7 = r7 << 1
            int r9 = r9 + r7
            byte[] r7 = com.appsflyer.internal.AFa1wSDK.onResponseErrorNative
            byte[] r2 = new byte[r8]
            int r8 = r8 + (-1)
            r3 = 74
            if (r7 != 0) goto L29
            r4 = r3
            goto L2b
        L29:
            r4 = 94
        L2b:
            r5 = 0
            if (r4 == r3) goto L30
            r3 = r5
            goto L58
        L30:
            int r1 = r1 + 66
            int r1 = r1 + (-1)
            int r3 = r1 % 128
            com.appsflyer.internal.AFa1wSDK.onDeepLinkingNative = r3
            int r1 = r1 % 2
            r1 = r0
            r3 = r5
        L3c:
            int r0 = -r0
            int r0 = -r0
            int r0 = ~r0
            int r9 = r9 - r0
            int r9 = r9 + (-1)
            r0 = r9 & (-3)
            r9 = r9 | (-3)
            int r0 = r0 + r9
            int r9 = com.appsflyer.internal.AFa1wSDK.onDeepLinkingNative
            r4 = r9 ^ 83
            r9 = r9 & 83
            int r9 = r9 << 1
            int r4 = r4 + r9
            int r9 = r4 % 128
            com.appsflyer.internal.AFa1wSDK.onDeepLinking = r9
            int r4 = r4 % 2
            r9 = r0
            r0 = r1
        L58:
            byte r1 = (byte) r9
            r2[r3] = r1
            int r1 = r3 + 2
            int r1 = r1 + (-1)
            if (r3 != r8) goto L67
            java.lang.String r7 = new java.lang.String
            r7.<init>(r2, r5)
            return r7
        L67:
            int r0 = r0 + 1
            r3 = r7[r0]
            r6 = r1
            r1 = r0
            r0 = r3
            r3 = r6
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1wSDK.$$c(short, short, int):java.lang.String");
    }

    public static int AFInAppEventParameterName(int i) {
        int i2 = onDeepLinkingNative + 19;
        int i3 = i2 % 128;
        onDeepLinking = i3;
        if (i2 % 2 != 0) {
            Object obj = init;
            int i4 = (i3 + 76) - 1;
            onDeepLinkingNative = i4 % 128;
            int i5 = i4 % 2;
            try {
                Object[] objArr = {Integer.valueOf(i)};
                int i6 = onAttributionFailureNative;
                byte[] bArr = onResponseErrorNative;
                int intValue = ((Integer) Class.forName($$c((short) ((i6 ^ 674) | (i6 & 674)), bArr[1], bArr[416]), true, (ClassLoader) AppsFlyer2dXConversionCallback).getMethod($$c((short) (i6 | 390), bArr[18], bArr[25]), Integer.TYPE).invoke(obj, objArr)).intValue();
                int i7 = onDeepLinking;
                int i8 = (i7 ^ 119) + ((i7 & 119) << 1);
                onDeepLinkingNative = i8 % 128;
                if ((i8 % 2 != 0 ? ' ' : '\b') != ' ') {
                    return intValue;
                }
                int i9 = 39 / 0;
                return intValue;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        throw null;
    }

    public static int AFKeystoreWrapper(Object obj) {
        int i = onDeepLinking + 57;
        int i2 = i % 128;
        onDeepLinkingNative = i2;
        int i3 = i % 2;
        Object obj2 = init;
        int i4 = (i2 + 114) - 1;
        int i5 = i4 % 128;
        onDeepLinking = i5;
        int i6 = i4 % 2;
        int i7 = (i5 + 54) - 1;
        onDeepLinkingNative = i7 % 128;
        int i8 = i7 % 2;
        try {
            Object[] objArr = {obj};
            int i9 = onAttributionFailureNative;
            byte[] bArr = onResponseErrorNative;
            int intValue = ((Integer) Class.forName($$c((short) ((i9 ^ 674) | (i9 & 674)), bArr[1], bArr[416]), true, (ClassLoader) AppsFlyer2dXConversionCallback).getMethod($$c((short) ((i9 & 390) | (i9 ^ 390)), bArr[18], bArr[25]), Object.class).invoke(obj2, objArr)).intValue();
            int i10 = onDeepLinkingNative;
            int i11 = (i10 ^ 95) + ((i10 & 95) << 1);
            onDeepLinking = i11 % 128;
            if ((i11 % 2 == 0 ? 'D' : (char) 30) != 30) {
                int i12 = 16 / 0;
            }
            return intValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object AFKeystoreWrapper(int i, int i2, char c) {
        int i3 = onDeepLinking;
        int i4 = i3 + 85;
        onDeepLinkingNative = i4 % 128;
        if ((i4 % 2 != 0 ? ',' : 'Z') == ',') {
            Object obj = null;
            super.hashCode();
            throw null;
        }
        Object obj2 = init;
        int i5 = i3 + 31;
        onDeepLinkingNative = i5 % 128;
        int i6 = i5 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Character.valueOf(c)};
            int i7 = onAttributionFailureNative;
            byte[] bArr = onResponseErrorNative;
            Object invoke = Class.forName($$c((short) ((i7 & 674) | (i7 ^ 674)), bArr[1], bArr[416]), true, (ClassLoader) AppsFlyer2dXConversionCallback).getMethod($$c((short) 661, bArr[29], bArr[25]), Integer.TYPE, Integer.TYPE, Character.TYPE).invoke(obj2, objArr);
            int i8 = onDeepLinkingNative + 117;
            onDeepLinking = i8 % 128;
            int i9 = i8 % 2;
            return invoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i = onDeepLinkingNative + 1;
        onDeepLinking = i % 128;
        int i2 = i % 2;
        byte[] bArr = new byte[1090];
        System.arraycopy("p \u0005à\u000f\u0001\u0006ÿü\u0016ß\u001eÚ)\u0006õ\u0016ú\u0018îÐ>\tÂ\u00176ô\u0003\u0002\u0010ö\u0002è(\u0005\b\u0002â$\u0001öÿ\u000fú\u0018îÐAø\u0010üÊ()ý\u0004ô\u000b\u0015\u0000\u0003ö\f\tÐ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002\u0010ù\u0011\u0000ýþÍD\u0007¾%%\u0000÷\u0005\u0011\u0003ú\u0018îÐCþ\tÂ\u0017:þôà6ô\u0003\u0002\u0010\u0010ù\u0011\u0000ýþÍD\u0007¾\u00176÷\u0006ûÃ5ò\u0010\u0004ù\t\u0002ú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÓ(\u0005\b\u0002â$\u0001öÿ\u000f\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u001e(â\u001b\u000b\u0005\u0006\nÎ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010öÿ\u0006å2ú\u0003\u0010\u0010ù\u0011\u0000ýþÍKöÿ\u0015º+\u0016ÿ\u0015\u0001\u0012Õ&\u0006ü\u0011Ô(\fþú\u000eô\u0001\u0012Ò!\u0005\b\u0000â(\föÿ\u0006\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0019$\u0016Ñ&\u0006ü\u000fø\u0004ý\u0007\u0001\u0005\b\u0000\u0000\u000e\rö\u0005ÆH\tý\u0004ô\u000bÄ\u0017\"\u0015õâ$\u0016Î,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0001\u0012Ò/ø\u0004á!\u0005\b\u0000â(\f\b\u0006(Ö2\u0003Ø4ò\f\tã(úø\tøø\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b\u001eÓLÜô\nÜ\u0003î\nì\u000bI\u0004´Iþ\u000e\u0003ù\u0002\u0005\u000b\u000b°Oü\u0004\u0011¸î\tí\u000bî\u0007ï\u000bî\u000bë\u000b\b\u0006(Ö2\u0003Ø4ò\f\tß\u0014\u0014ò\u000fû\u0012ô\u0010ß\u0016\u000fûú\u0018îÐAø\u0010üÊ\u0018,ø\u0015\u0003Ü&õ\u0006\u0004\u0010\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u00162\u0003Ú(\u0006ö\u0002\u000e\n\u0001\u0012Ô6ÿô\u0010ÿö\u000eê$þ\u0006ò\t\u0001â(\fö\u0001\u0014þ\u0006\n7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ6Îú\u0018îÐ>\tÂ\u0019 \u0016ðë(\u0005\b\u0002â$\u0001öÿ\u000f\u0006õ\u0006ã$\u0016ö\u0011ÿ\u0000\ròñ\u0019\u0014îß0ùò$ð\u0016ôú\u0018îÐ>\tÂ\u0017:þôß4\u0003ò\u001bÙ)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0010ù\u0011\u0000ýþÍD\u0007¾\u001a,\u000bö\f\u0000\u0002\u0002û\f\t\u0001\u0012Ô*ø\u0012\u0006õ\u0002â0\bâ\u0018\u0007ûû\u0001\n\u0001\u0012Ò,ø\u0015\u0003Ü&õ\u0006\u0004\u00108\u0000\u0016ðÑ8\u0000\u0016ðÑ\u0004\nü\u0012ô\u0001\u0012Õ\u0001\b\b\u001d\u0017ý\u0004þ\u0006öõ\u001eò\u0012\u0003ø\u0010ô\n\u0017í\b\t\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010¿>\b\tô\u0010ÿö\u000eÅ\u0016\b\u001eÓLÜô\nÜ\u0003ö\u0016ø\u0010òê ü\u0013ò\u0014\nÚ\u0014\u0016÷à*ü\u000bû\f\t\u0002\f\u0006\u0007õ7\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ5Ïú\u0018îÐ>\tÂIü\u0006÷\b\f\u0001\u0012ß%\u0000\u0004ø\u0010\u0005\b\u0001\u0012Ð$\u0014ÿ\u0000\f\u0002ôî\u0014\u0016÷\u0010ù\u0011\u0000ýþÍ6\u0012\u0003Á\u0016%\u0014ø\u0010ö\u000e\bÞ\u0017\röÿ\u0006ú\u0018îÐ>\tÂ\u001b&\u0006üí)\u0002ÿ\b\u0002â$\u0001öÿ\u000f\u0001\u0010ì\u001eú\u000eôú\u0018îÐ>\tÂ\u001e\tù6î\u0005\u000e\u0007ø\t\u0002ô\u0016÷ç \r\u0004\u000f\u0001Å5\u0012\u0003\u0006ö\t\u0010ï\u0010À=\b\tô\u0010ÿö\u000eÆ\u0015\b\u001eÓIßô\nÜB\u0001\u0012Ø(þ\u000eøû\u000eØ2\u0003ÿ\u0000ý\u0001\u0016ø\t\u0002ú\u0018îÐ>\tÂ\u001b&\u0006üî\u0006ð\u000b\u0010ù\u0011\u0000ýþÍJ\u0002ø\u0006Å)(úø\u0002õ\u000e\u000e\fó\u0015\u0000\u0003ö\f\tã\u0018\u0007ûë\u001f\u0006\u0003\u0000\rú\u0018îÐ>\tÂ\u001b&\u0006üâ$\u0011ó\u0012ú\n\u0007þ\u0006þÖ:þôß4\u0003ò\u001b\u0006õ\u0006â,ø\u0015\u0003\u000f\u0001Ä6\u0012\u0003\u0006ö\t\u0010ï\u0010þò\u0012ö\u0016ø\u0010òê ü\u0013ò\u0014\nÎ(\fö\u0001\u0014þ\u0006úÿ\u0011ú\u0018îÐ>\tÂ\u001e(\u0005\b\u0002â$\u0001öÿ\u000f".getBytes(C.ISO88591_NAME), 0, bArr, 0, 1090);
        onResponseErrorNative = bArr;
        onAttributionFailureNative = 9;
        int i3 = onDeepLinkingNative;
        int i4 = ((i3 | 37) << 1) - (i3 ^ 37);
        onDeepLinking = i4 % 128;
        if ((i4 % 2 == 0 ? (char) 5 : (char) 26) != 26) {
            throw null;
        }
    }

    private AFa1wSDK() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(44:(3:899|900|901)|(1:11)(1:898)|(42:894|895|(0)|15|(0)|17|18|(0)|28|(0)|(0)(0)|36|(0)|47|48|49|50|51|52|(0)(0)|(0)|882|62|63|(0)(0)|66|(0)(0)|(0)(0)|71|(0)(0)|74|(0)(0)|77|78|79|(0)(0)|82|83|84|(0)|872|873)|13|(0)|15|(0)|17|18|(0)|28|(0)|(0)(0)|36|(0)|47|48|49|50|51|52|(0)(0)|(0)|882|62|63|(0)(0)|66|(0)(0)|(0)(0)|71|(0)(0)|74|(0)(0)|77|78|79|(0)(0)|82|83|84|(0)|872|873) */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0080, code lost:
        if (r5 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0566, code lost:
        if (r12 == null) goto L854;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0579, code lost:
        if (r12 == null) goto L854;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x057b, code lost:
        r15 = r15 + 51;
        com.appsflyer.internal.AFa1wSDK.onDeepLinking = r15 % 128;
        r15 = r15 % 2;
        r2 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0585, code lost:
        if (r13 != null) goto L851;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0587, code lost:
        r2 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0589, code lost:
        if (r14 != null) goto L853;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x058b, code lost:
        r2 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x058d, code lost:
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x10e5, code lost:
        r39 = r9;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x10e8, code lost:
        super.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x10eb, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x10ec, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x1500, code lost:
        if ((r5 == null) != false) goto L279;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:1012:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x142e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:1042:0x00bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1050:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x1977 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1097:0x15d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1102:0x1957 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x065f A[Catch: all -> 0x0661, TryCatch #88 {all -> 0x0661, blocks: (B:224:0x0659, B:226:0x065f, B:227:0x0660, B:243:0x06d7, B:233:0x066e), top: B:1069:0x06d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0660 A[Catch: all -> 0x0661, TRY_LEAVE, TryCatch #88 {all -> 0x0661, blocks: (B:224:0x0659, B:226:0x065f, B:227:0x0660, B:243:0x06d7, B:233:0x066e), top: B:1069:0x06d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x1458  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x146c  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1569 A[Catch: all -> 0x15c6, TryCatch #71 {all -> 0x15c6, blocks: (B:665:0x1536, B:669:0x1541, B:709:0x15da, B:720:0x1615, B:658:0x1526, B:678:0x1563, B:680:0x1569, B:681:0x156a, B:695:0x15bd, B:701:0x15ca, B:702:0x15d0), top: B:984:0x1536 }] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x156a A[Catch: all -> 0x15c6, TRY_LEAVE, TryCatch #71 {all -> 0x15c6, blocks: (B:665:0x1536, B:669:0x1541, B:709:0x15da, B:720:0x1615, B:658:0x1526, B:678:0x1563, B:680:0x1569, B:681:0x156a, B:695:0x15bd, B:701:0x15ca, B:702:0x15d0), top: B:984:0x1536 }] */
    /* JADX WARN: Removed duplicated region for block: B:689:0x1581  */
    /* JADX WARN: Removed duplicated region for block: B:705:0x15d4  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x15d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x1629  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x1893 A[Catch: all -> 0x18e3, TryCatch #86 {all -> 0x18e3, blocks: (B:740:0x1727, B:745:0x1742, B:747:0x1749, B:748:0x174a, B:772:0x1781, B:793:0x181a, B:795:0x1821, B:796:0x1822, B:831:0x1888, B:833:0x1893, B:834:0x1894, B:839:0x18ab, B:841:0x18b2, B:842:0x18b3, B:847:0x18c2, B:849:0x18cd, B:850:0x18ce, B:862:0x18f3, B:864:0x18fe, B:865:0x18ff, B:545:0x1166, B:735:0x16cb, B:543:0x1114, B:733:0x1688, B:365:0x0be1, B:326:0x09bc, B:774:0x17ba, B:775:0x17ee, B:607:0x136c, B:315:0x093c, B:313:0x08f5, B:578:0x1251, B:550:0x1187), top: B:998:0x1727 }] */
    /* JADX WARN: Removed duplicated region for block: B:834:0x1894 A[Catch: all -> 0x18e3, TryCatch #86 {all -> 0x18e3, blocks: (B:740:0x1727, B:745:0x1742, B:747:0x1749, B:748:0x174a, B:772:0x1781, B:793:0x181a, B:795:0x1821, B:796:0x1822, B:831:0x1888, B:833:0x1893, B:834:0x1894, B:839:0x18ab, B:841:0x18b2, B:842:0x18b3, B:847:0x18c2, B:849:0x18cd, B:850:0x18ce, B:862:0x18f3, B:864:0x18fe, B:865:0x18ff, B:545:0x1166, B:735:0x16cb, B:543:0x1114, B:733:0x1688, B:365:0x0be1, B:326:0x09bc, B:774:0x17ba, B:775:0x17ee, B:607:0x136c, B:315:0x093c, B:313:0x08f5, B:578:0x1251, B:550:0x1187), top: B:998:0x1727 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x194e A[Catch: Exception -> 0x19ff, TRY_ENTER, TryCatch #95 {Exception -> 0x19ff, blocks: (B:3:0x001d, B:5:0x0039, B:38:0x0154, B:45:0x01af, B:61:0x0236, B:66:0x02cb, B:68:0x0318, B:82:0x0371, B:87:0x0387, B:94:0x0395, B:103:0x03aa, B:109:0x03c0, B:118:0x03e2, B:891:0x195f, B:884:0x194e, B:890:0x195a, B:892:0x1977, B:887:0x1954, B:894:0x198d, B:895:0x19c1, B:64:0x0291, B:63:0x024e, B:47:0x01f3, B:46:0x01b9, B:40:0x0183), top: B:1056:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x195a A[Catch: Exception -> 0x19ff, TryCatch #95 {Exception -> 0x19ff, blocks: (B:3:0x001d, B:5:0x0039, B:38:0x0154, B:45:0x01af, B:61:0x0236, B:66:0x02cb, B:68:0x0318, B:82:0x0371, B:87:0x0387, B:94:0x0395, B:103:0x03aa, B:109:0x03c0, B:118:0x03e2, B:891:0x195f, B:884:0x194e, B:890:0x195a, B:892:0x1977, B:887:0x1954, B:894:0x198d, B:895:0x19c1, B:64:0x0291, B:63:0x024e, B:47:0x01f3, B:46:0x01b9, B:40:0x0183), top: B:1056:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x039f  */
    static {
        /*
            Method dump skipped, instructions count: 6710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1wSDK.<clinit>():void");
    }
}
