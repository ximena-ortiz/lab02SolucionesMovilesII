package l0;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.internal.F;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import n0.C0645b;
/* renamed from: l0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0614a {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f5397a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b  reason: collision with root package name */
    public static Boolean f5398b;

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f5399c;
    public static Boolean d;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f5400e;

    /* renamed from: f  reason: collision with root package name */
    public static String f5401f;

    /* renamed from: g  reason: collision with root package name */
    public static int f5402g;

    public static String a(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i3 = 0; i3 < length; i3++) {
            char[] cArr = f5397a;
            sb.append(cArr[(bArr[i3] & 240) >>> 4]);
            sb.append(cArr[bArr[i3] & 15]);
        }
        return sb.toString();
    }

    public static String b() {
        BufferedReader bufferedReader;
        String processName;
        if (f5401f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                f5401f = processName;
            } else {
                int i3 = f5402g;
                if (i3 == 0) {
                    i3 = Process.myPid();
                    f5402g = i3;
                }
                String str = null;
                str = null;
                str = null;
                BufferedReader bufferedReader2 = null;
                str = null;
                try {
                    if (i3 > 0) {
                        try {
                            String str2 = "/proc/" + i3 + "/cmdline";
                            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            bufferedReader = new BufferedReader(new FileReader(str2));
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                            try {
                                String readLine = bufferedReader.readLine();
                                F.h(readLine);
                                str = readLine.trim();
                                bufferedReader.close();
                            } catch (IOException unused) {
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                f5401f = str;
                                return f5401f;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                if (bufferedReader2 != null) {
                                    try {
                                        bufferedReader2.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException unused3) {
                            bufferedReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                } catch (IOException unused4) {
                }
                f5401f = str;
            }
        }
        return f5401f;
    }

    public static byte[] c(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo packageInfo = ((Context) C0645b.a(context).f4627b).getPackageManager().getPackageInfo(str, 64);
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            int i3 = 0;
            while (true) {
                if (i3 < 2) {
                    try {
                        messageDigest = MessageDigest.getInstance("SHA1");
                    } catch (NoSuchAlgorithmException unused) {
                    }
                    if (messageDigest != null) {
                        break;
                    }
                    i3++;
                } else {
                    messageDigest = null;
                    break;
                }
            }
            if (messageDigest != null) {
                return messageDigest.digest(packageInfo.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static boolean d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f5398b == null) {
            f5398b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (!f5398b.booleanValue() || Build.VERSION.SDK_INT >= 24) {
            if (f5399c == null) {
                f5399c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            }
            if (f5399c.booleanValue()) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 26 || i3 >= 30) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static void e(StringBuilder sb, HashMap hashMap) {
        sb.append("{");
        boolean z3 = true;
        for (String str : hashMap.keySet()) {
            if (!z3) {
                sb.append(",");
            }
            String str2 = (String) hashMap.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
            z3 = false;
        }
        sb.append("}");
    }
}
