package com.lambdaworks.jni;

import com.lambdaworks.jni.Platform;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.CodeSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
/* loaded from: classes5.dex */
public class JarLibraryLoader implements LibraryLoader {
    private final CodeSource codeSource;
    private final String libraryPath;

    public JarLibraryLoader() {
        this(JarLibraryLoader.class.getProtectionDomain().getCodeSource(), "lib");
    }

    public JarLibraryLoader(CodeSource codeSource, String str) {
        this.codeSource = codeSource;
        this.libraryPath = str;
    }

    @Override // com.lambdaworks.jni.LibraryLoader
    public boolean load(String str, boolean z) {
        boolean z2;
        boolean z3 = false;
        try {
            Platform detect = Platform.detect();
            JarFile jarFile = new JarFile(this.codeSource.getLocation().getPath(), z);
            Iterator<String> it = libCandidates(detect, str).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                JarEntry jarEntry = jarFile.getJarEntry(it.next());
                if (jarEntry != null) {
                    File extract = extract(str, jarFile.getInputStream(jarEntry));
                    System.load(extract.getAbsolutePath());
                    extract.delete();
                    z2 = true;
                    break;
                }
            }
            jarFile.close();
            z3 = z2;
            return z3;
        } catch (Throwable unused) {
            return z3;
        }
    }

    private static File extract(String str, InputStream inputStream) throws IOException {
        byte[] bArr = new byte[4096];
        File createTempFile = File.createTempFile(str, "lib");
        FileOutputStream create = SentryFileOutputStream.Factory.create(new FileOutputStream(createTempFile), createTempFile);
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        return createTempFile;
                    }
                    create.write(bArr, 0, read);
                } catch (IOException e) {
                    createTempFile.delete();
                    throw e;
                }
            } finally {
                create.close();
                inputStream.close();
            }
        }
    }

    private List<String> libCandidates(Platform platform, String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(this.libraryPath);
        sb.append("/");
        sb.append(platform.arch);
        sb.append("/");
        sb.append(platform.os);
        sb.append("/lib");
        sb.append(str);
        int i = AnonymousClass1.$SwitchMap$com$lambdaworks$jni$Platform$OS[platform.os.ordinal()];
        if (i == 1) {
            arrayList.add(((Object) sb) + ".dylib");
            arrayList.add(((Object) sb) + ".jnilib");
        } else if (i == 2 || i == 3) {
            arrayList.add(((Object) sb) + ".so");
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lambdaworks.jni.JarLibraryLoader$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$lambdaworks$jni$Platform$OS;

        static {
            int[] iArr = new int[Platform.OS.values().length];
            $SwitchMap$com$lambdaworks$jni$Platform$OS = iArr;
            try {
                iArr[Platform.OS.darwin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lambdaworks$jni$Platform$OS[Platform.OS.linux.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lambdaworks$jni$Platform$OS[Platform.OS.freebsd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
