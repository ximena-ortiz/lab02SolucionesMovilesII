package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFb1aSDK;
import com.appsflyer.internal.AFc1uSDK;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* loaded from: classes4.dex */
public final class AFa1cSDK implements AFc1ySDK {
    private final AFb1bSDK AFInAppEventType;

    public AFa1cSDK() {
    }

    public static boolean AFInAppEventParameterName(Context context, Intent intent) {
        return context.getPackageManager().queryIntentServices(intent, 0).size() > 0;
    }

    public static boolean AFInAppEventType(Context context, String str) {
        int checkPermission = context.checkPermission(str, Process.myPid(), Process.myUid());
        StringBuilder sb = new StringBuilder("is Permission Available: ");
        sb.append(str);
        sb.append("; res: ");
        sb.append(checkPermission);
        AFLogger.afRDLog(sb.toString());
        return checkPermission == 0;
    }

    public static boolean valueOf() {
        return Build.BRAND.equals("OPPO");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        if (r2.equals("c") != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.lang.String> values(android.content.Context r11, java.util.Map<java.lang.String, java.lang.String> r12, android.net.Uri r13) {
        /*
            java.lang.String r0 = "install_time"
            java.util.Set r1 = r13.getQueryParameterNames()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r2 = r1.hasNext()
            r3 = 0
            java.lang.String r4 = "media_source"
            java.lang.String r5 = "agency"
            if (r2 == 0) goto L69
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r6 = r13.getQueryParameter(r2)
            boolean r7 = r12.containsKey(r2)
            if (r7 != 0) goto L64
            int r7 = r2.hashCode()
            r8 = -1420799080(0xffffffffab505398, float:-7.4012454E-13)
            r9 = 2
            r10 = 1
            if (r7 == r8) goto L4d
            r8 = 99
            if (r7 == r8) goto L44
            r3 = 110987(0x1b18b, float:1.55526E-40)
            if (r7 == r3) goto L3a
            goto L57
        L3a:
            java.lang.String r3 = "pid"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L57
            r3 = r10
            goto L58
        L44:
            java.lang.String r7 = "c"
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L57
            goto L58
        L4d:
            java.lang.String r3 = "af_prt"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L57
            r3 = r9
            goto L58
        L57:
            r3 = -1
        L58:
            if (r3 == 0) goto L61
            if (r3 == r10) goto L65
            if (r3 == r9) goto L5f
            goto L64
        L5f:
            r4 = r5
            goto L65
        L61:
            java.lang.String r4 = "campaign"
            goto L65
        L64:
            r4 = r2
        L65:
            r12.put(r4, r6)
            goto La
        L69:
            boolean r1 = r12.containsKey(r0)     // Catch: java.lang.Exception -> L9d
            if (r1 != 0) goto La3
            java.lang.String r1 = "yyyy-MM-dd HH:mm:ss"
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> L9d
            java.util.Locale r6 = java.util.Locale.US     // Catch: java.lang.Exception -> L9d
            r2.<init>(r1, r6)     // Catch: java.lang.Exception -> L9d
            android.content.pm.PackageManager r1 = r11.getPackageManager()     // Catch: java.lang.Exception -> L9d
            java.lang.String r11 = r11.getPackageName()     // Catch: java.lang.Exception -> L9d
            android.content.pm.PackageInfo r11 = r1.getPackageInfo(r11, r3)     // Catch: java.lang.Exception -> L9d
            long r6 = r11.firstInstallTime     // Catch: java.lang.Exception -> L9d
            java.lang.String r11 = "UTC"
            java.util.TimeZone r11 = java.util.TimeZone.getTimeZone(r11)     // Catch: java.lang.Exception -> L9d
            r2.setTimeZone(r11)     // Catch: java.lang.Exception -> L9d
            java.util.Date r11 = new java.util.Date     // Catch: java.lang.Exception -> L9d
            r11.<init>(r6)     // Catch: java.lang.Exception -> L9d
            java.lang.String r11 = r2.format(r11)     // Catch: java.lang.Exception -> L9d
            r12.put(r0, r11)     // Catch: java.lang.Exception -> L9d
            goto La3
        L9d:
            r11 = move-exception
            java.lang.String r0 = "Could not fetch install time. "
            com.appsflyer.AFLogger.afErrorLog(r0, r11)
        La3:
            java.lang.String r11 = "af_deeplink"
            boolean r11 = r12.containsKey(r11)
            if (r11 == 0) goto Lb8
            java.lang.String r11 = "af_status"
            boolean r0 = r12.containsKey(r11)
            if (r0 != 0) goto Lb8
            java.lang.String r0 = "Non-organic"
            r12.put(r11, r0)
        Lb8:
            boolean r11 = r12.containsKey(r5)
            if (r11 == 0) goto Lc1
            r12.remove(r4)
        Lc1:
            java.lang.String r11 = r13.getPath()
            if (r11 == 0) goto Lcc
            java.lang.String r0 = "path"
            r12.put(r0, r11)
        Lcc:
            java.lang.String r11 = r13.getScheme()
            if (r11 == 0) goto Ld7
            java.lang.String r0 = "scheme"
            r12.put(r0, r11)
        Ld7:
            java.lang.String r11 = r13.getHost()
            if (r11 == 0) goto Le2
            java.lang.String r13 = "host"
            r12.put(r13, r11)
        Le2:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1cSDK.values(android.content.Context, java.util.Map, android.net.Uri):java.util.Map");
    }

    public static String AFInAppEventType(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException, CertificateException, NoSuchAlgorithmException {
        Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
        if (signatureArr == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
        messageDigest.update(((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getEncoded());
        return String.format("%032X", new BigInteger(1, messageDigest.digest()));
    }

    public static long valueOf(Context context, String str) {
        long longVersionCode;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
                return longVersionCode;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.afErrorLog(e.getMessage(), e);
            return 0L;
        }
    }

    public static String AFInAppEventParameterName(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            AFLogger.afErrorLog(e.getMessage(), e);
            return "";
        }
    }

    public AFa1cSDK(AFb1bSDK aFb1bSDK) {
        Intrinsics.checkNotNullParameter(aFb1bSDK, "");
        this.AFInAppEventType = aFb1bSDK;
    }

    private File AFInAppEventParameterName() {
        Context context = this.AFInAppEventType.AFInAppEventParameterName;
        if (context != null) {
            File file = new File(context.getFilesDir(), "AFExceptionsCache");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
        return null;
    }

    private File afErrorLog() {
        File AFInAppEventParameterName = AFInAppEventParameterName();
        if (AFInAppEventParameterName != null) {
            File file = new File(AFInAppEventParameterName, "6.12.1");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
        return null;
    }

    @Override // com.appsflyer.internal.AFc1ySDK
    public final String AFKeystoreWrapper(Throwable th, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        synchronized (this) {
            File afErrorLog = afErrorLog();
            str2 = null;
            if (afErrorLog != null) {
                try {
                    Intrinsics.checkNotNullParameter(th, "");
                    Intrinsics.checkNotNullParameter(str, "");
                    StringBuilder sb = new StringBuilder();
                    Intrinsics.checkNotNullParameter(th, "");
                    String name = th.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    sb.append(name);
                    sb.append(": ");
                    sb.append(str);
                    String obj = sb.toString();
                    Intrinsics.checkNotNullParameter(th, "");
                    Intrinsics.checkNotNullParameter(th, "");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(th);
                    sb2.append('\n');
                    sb2.append(CollectionsKt.joinToString$default(AFc1pSDK.valueOf(th), "\n", null, null, 0, null, new Function1<StackTraceElement, CharSequence>() { // from class: com.appsflyer.internal.AFc1pSDK.1
                        @Override // kotlin.jvm.functions.Function1
                        /* renamed from: AFInAppEventType */
                        public final CharSequence invoke(StackTraceElement stackTraceElement) {
                            Intrinsics.checkNotNullParameter(stackTraceElement, "");
                            return "at ".concat(String.valueOf(stackTraceElement));
                        }
                    }, 30, null));
                    AFb1aSDK aFb1aSDK = new AFb1aSDK(obj, AFc1uSDK.AFa1wSDK.values(sb2.toString()), ExceptionsKt.stackTraceToString(th), 0, 8, null);
                    String str3 = aFb1aSDK.AFInAppEventType;
                    File file = new File(afErrorLog, str3);
                    if (file.exists()) {
                        AFb1aSDK.AFa1xSDK aFa1xSDK = AFb1aSDK.AFa1xSDK;
                        AFb1aSDK AFKeystoreWrapper = AFb1aSDK.AFa1xSDK.AFKeystoreWrapper(FilesKt.readText$default(file, null, 1, null));
                        if (AFKeystoreWrapper != null) {
                            AFKeystoreWrapper.AFKeystoreWrapper++;
                            aFb1aSDK = AFKeystoreWrapper;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder("label=");
                    sb3.append(AFc1uSDK.AFa1wSDK.AFInAppEventType(aFb1aSDK.values));
                    sb3.append("\nhashName=");
                    sb3.append(AFc1uSDK.AFa1wSDK.AFInAppEventType(aFb1aSDK.AFInAppEventType));
                    sb3.append("\nstackTrace=");
                    sb3.append(AFc1uSDK.AFa1wSDK.AFInAppEventType(aFb1aSDK.AFInAppEventParameterName));
                    sb3.append("\nc=");
                    sb3.append(aFb1aSDK.AFKeystoreWrapper);
                    FilesKt.writeText$default(file, sb3.toString(), null, 2, null);
                    str2 = str3;
                } catch (Exception e) {
                    StringBuilder sb4 = new StringBuilder("Could not cache exception\n");
                    StringBuilder sb5 = new StringBuilder(" ");
                    sb5.append(e.getMessage());
                    String obj2 = sb5.toString();
                    Intrinsics.checkNotNullParameter(obj2, "");
                    sb4.append("[Exception Manager]: ".concat(String.valueOf(obj2)));
                    AFLogger.afRDLog(sb4.toString());
                    String str4 = null;
                }
            }
        }
        return str2;
    }

    @Override // com.appsflyer.internal.AFc1ySDK
    public final List<AFb1aSDK> values() {
        List<AFb1aSDK> list;
        File[] listFiles;
        synchronized (this) {
            File afErrorLog = afErrorLog();
            list = null;
            if (afErrorLog != null && (listFiles = afErrorLog.listFiles()) != null) {
                Intrinsics.checkNotNullExpressionValue(listFiles, "");
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    AFb1aSDK.AFa1xSDK aFa1xSDK = AFb1aSDK.AFa1xSDK;
                    Intrinsics.checkNotNullExpressionValue(file, "");
                    AFb1aSDK AFKeystoreWrapper = AFb1aSDK.AFa1xSDK.AFKeystoreWrapper(FilesKt.readText$default(file, null, 1, null));
                    if (AFKeystoreWrapper != null) {
                        arrayList.add(AFKeystoreWrapper);
                    }
                }
                list = arrayList;
            }
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    @Override // com.appsflyer.internal.AFc1ySDK
    public final int AFInAppEventType() {
        int i = 0;
        for (AFb1aSDK aFb1aSDK : values()) {
            i += aFb1aSDK.AFKeystoreWrapper;
        }
        return i;
    }

    @Override // com.appsflyer.internal.AFc1ySDK
    public final boolean AFKeystoreWrapper() {
        return AFInAppEventParameterName(new String[0]);
    }

    @Override // com.appsflyer.internal.AFc1ySDK
    public final boolean AFInAppEventParameterName(String... strArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(strArr, "");
        synchronized (this) {
            File AFInAppEventParameterName = AFInAppEventParameterName();
            z = true;
            if (AFInAppEventParameterName != null) {
                if (strArr.length == 0) {
                    Intrinsics.checkNotNullParameter("delete all exceptions", "");
                    AFLogger.afRDLog("[Exception Manager]: ".concat("delete all exceptions"));
                    z = FilesKt.deleteRecursively(AFInAppEventParameterName);
                } else {
                    StringBuilder sb = new StringBuilder("delete all exceptions except for: ");
                    sb.append(ArraysKt.joinToString$default(strArr, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                    String obj = sb.toString();
                    Intrinsics.checkNotNullParameter(obj, "");
                    AFLogger.afRDLog("[Exception Manager]: ".concat(String.valueOf(obj)));
                    File[] listFiles = AFInAppEventParameterName.listFiles();
                    if (listFiles != null) {
                        Intrinsics.checkNotNullExpressionValue(listFiles, "");
                        ArrayList arrayList = new ArrayList();
                        for (File file : listFiles) {
                            if (!ArraysKt.contains(strArr, file.getName())) {
                                arrayList.add(file);
                            }
                        }
                        ArrayList<File> arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        for (File file2 : arrayList2) {
                            Intrinsics.checkNotNullExpressionValue(file2, "");
                            arrayList3.add(Boolean.valueOf(FilesKt.deleteRecursively(file2)));
                        }
                        Set set = CollectionsKt.toSet(arrayList3);
                        if (set.isEmpty()) {
                            set = SetsKt.setOf(Boolean.TRUE);
                        }
                        Set set2 = set;
                        if (set2.size() != 1 || !((Boolean) CollectionsKt.first(set2)).booleanValue()) {
                            z = false;
                        }
                    }
                }
            }
        }
        return z;
    }
}
