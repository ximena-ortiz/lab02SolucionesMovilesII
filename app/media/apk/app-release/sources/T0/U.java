package T0;

import M0.C0060j;
import a2.AbstractC0270h0;
import a2.d2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import n1.H0;
import p0.C0704d;
import p0.InterfaceC0703c;
import p0.InterfaceC0705e;
/* loaded from: classes.dex */
public final class U implements E.e, M1.m, Continuation, d2, InterfaceC0705e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1629a;

    public /* synthetic */ U(int i3) {
        this.f1629a = i3;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static B.d g(Context context, String[] strArr, String str, A1.b bVar) {
        String[] j3 = j(context);
        int length = j3.length;
        int i3 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i3 >= length) {
                return null;
            }
            String str2 = j3[i3];
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i4 = i5;
                }
            }
            if (zipFile != null) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c3 = File.separatorChar;
                            sb.append(c3);
                            sb.append(str3);
                            sb.append(c3);
                            sb.append(str);
                            String sb2 = sb.toString();
                            bVar.getClass();
                            A1.b.a0("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                B.d dVar = new B.d(25, false);
                                dVar.f59b = zipFile;
                                dVar.f60c = entry;
                                return dVar;
                            }
                        }
                        i6 = i7;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i3++;
        }
    }

    public static String[] h(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c3 = File.separatorChar;
        sb.append(c3);
        sb.append("([^\\");
        sb.append(c3);
        sb.append("]*)");
        sb.append(c3);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : j(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] j(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null && strArr.length != 0) {
            String[] strArr2 = new String[strArr.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
            return strArr2;
        }
        return new String[]{applicationInfo.sourceDir};
    }

    @Override // p0.InterfaceC0705e
    public C0704d a(Context context, String str, InterfaceC0703c interfaceC0703c) {
        C0704d c0704d = new C0704d();
        int b3 = interfaceC0703c.b(context, str, true);
        c0704d.f5554b = b3;
        if (b3 != 0) {
            c0704d.f5555c = 1;
        } else {
            int a3 = interfaceC0703c.a(context, str);
            c0704d.f5553a = a3;
            if (a3 != 0) {
                c0704d.f5555c = -1;
            }
        }
        return c0704d;
    }

    @Override // E.e
    public void c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                str = "";
                break;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 != 6 && i3 != 7 && i3 != 8) {
            Log.d("ProfileInstaller", str);
        } else {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        }
    }

    @Override // E.e
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // a2.d2
    public Object e() {
        return Executors.newCachedThreadPool(AbstractC0270h0.e("grpc-okhttp-%d"));
    }

    public boolean equals(Object obj) {
        switch (this.f1629a) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj != null && U.class == obj.getClass()) {
                    return true;
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // a2.d2
    public void f(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // M1.m
    public void i(B.d dVar, L1.i iVar) {
        iVar.c(null);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        if (!task.isSuccessful() && (task.getException() instanceof C0060j) && ((C0060j) task.getException()).f1016a.equals("ERROR_INTERNAL_SUCCESS_SIGN_OUT")) {
            return Tasks.forResult(null);
        }
        return task;
    }

    public String toString() {
        switch (this.f1629a) {
            case 0:
                return "MemoryEagerGcSettings{}";
            default:
                return super.toString();
        }
    }
}
