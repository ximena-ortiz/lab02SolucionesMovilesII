package com.appsflyer.internal;

import com.google.android.exoplayer2.C;
import com.google.android.material.internal.ViewUtils;
import org.objectweb.asm.Opcodes;
/* loaded from: classes4.dex */
public class AFb1pSDK {
    public static byte[] getOutOfStore = null;
    public static byte[] setAndroidIdData = null;
    private static int setAppInviteOneLink = 1;
    public static int setCustomerIdAndLogSession;
    public static final int setCustomerUserId = 0;
    private static Object setDebugLog;
    public static long setImeiData;
    private static Object setOaidData;
    public static int setPhoneNumber;
    private static int setUserEmails;
    public static byte[] updateServerUninstallToken;
    public static final byte[] waitForCustomerUserId = null;

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0050 -> B:8:0x003d). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String $$c(byte r8, int r9, byte r10) {
        /*
            int r0 = com.appsflyer.internal.AFb1pSDK.setUserEmails
            int r0 = r0 + 78
            r1 = 1
            int r0 = r0 - r1
            int r2 = r0 % 128
            com.appsflyer.internal.AFb1pSDK.setAppInviteOneLink = r2
            int r0 = r0 % 2
            int r9 = -r9
            r0 = r9 ^ 1135(0x46f, float:1.59E-42)
            r9 = r9 & 1135(0x46f, float:1.59E-42)
            int r9 = r9 << r1
            int r0 = r0 + r9
            byte[] r9 = com.appsflyer.internal.AFb1pSDK.waitForCustomerUserId
            int r8 = r8 + 22
            int r8 = r8 - r1
            r3 = r8 & (-20)
            r8 = r8 | (-20)
            int r3 = r3 + r8
            int r10 = r10 + 145
            int r10 = r10 - r1
            r8 = r10 | (-103(0xffffffffffffff99, float:NaN))
            int r8 = r8 << r1
            r10 = r10 ^ (-103(0xffffffffffffff99, float:NaN))
            int r8 = r8 - r10
            byte[] r10 = new byte[r3]
            r4 = r3 | 85
            int r4 = r4 << r1
            r3 = r3 ^ 85
            int r4 = r4 - r3
            r3 = r4 & (-86)
            r4 = r4 | (-86)
            int r3 = r3 + r4
            r4 = 0
            if (r9 != 0) goto L38
            r5 = r1
            goto L39
        L38:
            r5 = r4
        L39:
            if (r5 == r1) goto L3f
            r2 = r3
            r5 = r4
        L3d:
            r3 = r8
            goto L66
        L3f:
            int r2 = r2 + 77
            int r5 = r2 % 128
            com.appsflyer.internal.AFb1pSDK.setUserEmails = r5
            int r2 = r2 % 2
            if (r2 == 0) goto L4b
            r2 = r1
            goto L4c
        L4b:
            r2 = r4
        L4c:
            if (r2 != 0) goto L8e
            r2 = r3
            r5 = r4
        L50:
            int r8 = -r8
            int r3 = r3 + r8
            r8 = r3 & (-3)
            r3 = r3 | (-3)
            int r8 = r8 + r3
            int r3 = com.appsflyer.internal.AFb1pSDK.setUserEmails
            r6 = r3 | 81
            int r6 = r6 << r1
            r3 = r3 ^ 81
            int r6 = r6 - r3
            int r3 = r6 % 128
            com.appsflyer.internal.AFb1pSDK.setAppInviteOneLink = r3
            int r6 = r6 % 2
            goto L3d
        L66:
            byte r8 = (byte) r3
            r10[r5] = r8
            if (r5 != r2) goto L71
            java.lang.String r8 = new java.lang.String
            r8.<init>(r10, r4)
            return r8
        L71:
            r8 = r5 | 1
            int r8 = r8 << r1
            r5 = r5 ^ 1
            int r5 = r8 - r5
            r8 = r0 ^ 1
            r0 = r0 & r1
            int r0 = r0 << r1
            int r0 = r0 + r8
            r8 = r9[r0]
            int r6 = com.appsflyer.internal.AFb1pSDK.setUserEmails
            r7 = r6 ^ 75
            r6 = r6 & 75
            int r6 = r6 << r1
            int r7 = r7 + r6
            int r6 = r7 % 128
            com.appsflyer.internal.AFb1pSDK.setAppInviteOneLink = r6
            int r7 = r7 % 2
            goto L50
        L8e:
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1pSDK.$$c(byte, int, byte):java.lang.String");
    }

    public static int AFInAppEventParameterName(Object obj) {
        int i = (setAppInviteOneLink + 78) - 1;
        int i2 = i % 128;
        setUserEmails = i2;
        if (i % 2 == 0) {
            Object obj2 = setDebugLog;
            int i3 = (i2 + 14) - 1;
            setAppInviteOneLink = i3 % 128;
            int i4 = i3 % 2;
            try {
                Object[] objArr = {obj};
                byte[] bArr = waitForCustomerUserId;
                Class<?> cls = Class.forName($$c(bArr[226], (short) (setCustomerUserId | ViewUtils.EDGE_TO_EDGE_FLAGS), bArr[26]), true, (ClassLoader) setOaidData);
                byte b = bArr[44];
                return ((Integer) cls.getMethod($$c(b, (short) 614, b), Object.class).invoke(obj2, objArr)).intValue();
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

    static void init$0() {
        int i;
        int i2 = setAppInviteOneLink;
        int i3 = ((i2 | 43) << 1) - (i2 ^ 43);
        setUserEmails = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 29 : '5') != '5') {
            byte[] bArr = new byte[1154];
            System.arraycopy("\u0017eaoÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:È4\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ññÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.¾\u001a\fö$¼\nï\u0001\u0000ó\u000e\u0013Ü\fû÷òø\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.Á\u0017\fö$ýð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBÇï\u000eç\u0013üó\u00044çÏ\u000eç\u0013üó\u0004ð\u0007ï\u0000\u0003\u00023¼ùBÛÛ\u0000\tûïý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøá.Á\u0017\fö$ýö\bîú\u000bþ\u000fê\u0001òõ\bù\u0005ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øô\u0002\u0006ò\fÿî.ßûø\u0000\u001eØôæ\fó*Ñ\u0000ÿ\u0017Üÿ\u0006ø\u0004\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØô÷\b\b\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õøúØ*Îý(Ì\u000eô÷!ìì\u000eñ\u0005î\fð!êñ\u0005\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úö\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rïð\u0007ï\u0000\u0003\u00023¼ùBØ×\u0003ü\fõ'Ôú\tõ\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿ\föé\u0013ø÷ð\u0007ï\u0000\u0003\u00023µ\n\u0001ëFÞÛø\b÷þ&Ì\u000eô÷\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÿî\u001déó\n\u0001ú\u0011Û\u0006÷ú\u0006òøÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:É3\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0012òô\r\u0013æ\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004\u0012ú\u0010õÿî\u001dß\u0006ùý\u0005þ\u0015äô\u0004ð\të\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes(C.ISO88591_NAME), 0, bArr, 0, 1154);
            waitForCustomerUserId = bArr;
            i = 26897;
        } else {
            byte[] bArr2 = new byte[1154];
            System.arraycopy("\u0017eaoÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:È4\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ññÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.¾\u001a\fö$¼\nï\u0001\u0000ó\u000e\u0013Ü\fû÷òø\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:ëøá.Á\u0017\fö$ýð\u0007ï\u0000\u0003\u00023Äò\u000eî\u0005ü\u0003íBÇï\u000eç\u0013üó\u00044çÏ\u000eç\u0013üó\u0004ð\u0007ï\u0000\u0003\u00023¼ùBÛÛ\u0000\tûïý\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðñÿ<Êîýú\n÷ð\u0011ðAÂø÷\fð\u0001\nò;êøá.Á\u0017\fö$ýö\bîú\u000bþ\u000fê\u0001òõ\bù\u0005ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ñ\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\n\u0001ú\u001bÎ\u0006ýðÿî+Úú\u0004ï,Øô\u0002\u0006ò\fÿî.ßûø\u0000\u001eØôæ\fó*Ñ\u0000ÿ\u0017Üÿ\u0006ø\u0004\n\u0001ú\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ñ\bü\u0003ùÿûø\u0000\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüðÿî.Ñ\bü\u001fßûø\u0000\u001eØô÷\b\b\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\u0012÷\u0013õ\u0012ù\u0011õ\u0012õ\u0015õøúØ*Îý(Ì\u000eô÷!ìì\u000eñ\u0005î\fð!êñ\u0005\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî,Ê\u0001\fð\u0001\nò\u0016Ü\u0002ú\u000e÷ÿ\u001eØô\nÿì\u0002úö\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñú\u000bú\u001dÜê\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå'×þ\u0001øþ\u001eÜÿ\n\u0001ñð\u0007ï\u0000\u0003\u00023¼ùBæÔõ\nô\u0000þþ\u0005ô÷\u0012òô\rïð\u0007ï\u0000\u0003\u00023¼ùBØ×\u0003ü\fõ'Ôú\tõ\u0005ÿöÿî.Ô\bëý$Ú\u000búüðÈ\u0000ê\u0010/È\u0000ê\u0010/üö\u0004î\fÿî+ÿ\föé\u0013ø÷ð\u0007ï\u0000\u0003\u00023µ\n\u0001ëFÞÛø\b÷þ&Ì\u000eô÷\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þôúù\u000bÿî\u001déó\n\u0001ú\u0011Û\u0006÷ú\u0006òøÉñÿ;Ëîýú\n÷ð\u0011ð@Ãø÷\fð\u0001\nò:É3\u0006è\u00120Â÷>·\u0004ú\tøôÿî!Û\u0000ü\bðûøÿî0Üì\u0001\u0000ôþ\f\u0012ìê\tð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001ú\u0012òô\r\u0013æ\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñÿð\u0014â\u0006ò\f\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þð\u0007ï\u0000\u0003\u00023·\fê\u0001C×ìê\u0001\u001cÞ\búö\fê\t\u0019àóüÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þ\u0006è\u00120Â÷>åÚú\u0004\u0012ú\u0010õÿî\u001dß\u0006ùý\u0005þ\u0015äô\u0004ð\të\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú\u0002*Æ\u0002\f!Ìý\u000eåú\u000bú\u001eÔ\bëýñÿ<Êîýú\n÷ð\u0011ð\u0002\u000eî\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ".getBytes(C.ISO88591_NAME), 0, bArr2, 0, 1154);
            waitForCustomerUserId = bArr2;
            i = Opcodes.L2I;
        }
        setCustomerUserId = i;
    }

    public static int valueOf(int i) {
        Object obj;
        int i2 = setUserEmails;
        int i3 = i2 + 41;
        setAppInviteOneLink = i3 % 128;
        if (!(i3 % 2 == 0)) {
            obj = setDebugLog;
        } else {
            obj = setDebugLog;
            int i4 = 5 / 0;
        }
        int i5 = ((i2 | 65) << 1) - (i2 ^ 65);
        int i6 = i5 % 128;
        setAppInviteOneLink = i6;
        int i7 = i5 % 2;
        int i8 = ((i6 | 73) << 1) - (i6 ^ 73);
        setUserEmails = i8 % 128;
        int i9 = i8 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i)};
            byte[] bArr = waitForCustomerUserId;
            int i10 = setCustomerUserId;
            Class<?> cls = Class.forName($$c(bArr[226], (short) ((i10 & ViewUtils.EDGE_TO_EDGE_FLAGS) | (i10 ^ ViewUtils.EDGE_TO_EDGE_FLAGS)), bArr[26]), true, (ClassLoader) setOaidData);
            byte b = bArr[494];
            int intValue = ((Integer) cls.getMethod($$c(bArr[29], (short) 225, (byte) (((b | 1) << 1) - (b ^ 1))), Integer.TYPE).invoke(obj, objArr)).intValue();
            int i11 = setUserEmails + 5;
            setAppInviteOneLink = i11 % 128;
            if ((i11 % 2 == 0 ? '4' : '%') != '4') {
                return intValue;
            }
            throw null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static Object values(char c, int i, int i2) {
        int i3 = setAppInviteOneLink;
        int i4 = (i3 & 17) + (i3 | 17);
        setUserEmails = i4 % 128;
        int i5 = i4 % 2;
        Object obj = setDebugLog;
        int i6 = i3 + 19;
        int i7 = i6 % 128;
        setUserEmails = i7;
        int i8 = i6 % 2;
        int i9 = ((i7 | 49) << 1) - (i7 ^ 49);
        setAppInviteOneLink = i9 % 128;
        int i10 = i9 % 2;
        try {
            Object[] objArr = {Character.valueOf(c), Integer.valueOf(i), Integer.valueOf(i2)};
            byte[] bArr = waitForCustomerUserId;
            int i11 = setCustomerUserId;
            Object invoke = Class.forName($$c(bArr[226], (short) ((i11 ^ ViewUtils.EDGE_TO_EDGE_FLAGS) | (i11 & ViewUtils.EDGE_TO_EDGE_FLAGS)), bArr[26]), true, (ClassLoader) setOaidData).getMethod($$c(bArr[175], (short) ((i11 & 310) | (i11 ^ 310)), (byte) (bArr[494] + 1)), Character.TYPE, Integer.TYPE, Integer.TYPE).invoke(obj, objArr);
            int i12 = (setUserEmails + 44) - 1;
            setAppInviteOneLink = i12 % 128;
            int i13 = i12 % 2;
            return invoke;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private AFb1pSDK() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:412:0x0c4d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    static {
        /*
            Method dump skipped, instructions count: 7059
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1pSDK.<clinit>():void");
    }
}
