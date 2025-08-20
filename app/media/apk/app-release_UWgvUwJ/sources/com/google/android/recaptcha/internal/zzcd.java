package com.google.android.recaptcha.internal;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import k2.AbstractC0603f;
import kotlin.jvm.internal.i;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzcd {
    public zzcd(Context context) {
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, M1.q] */
    public static final byte[] zza(File file) {
        i.e(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length <= 2147483647L) {
                int i3 = (int) length;
                byte[] bArr = new byte[i3];
                int i4 = i3;
                int i5 = 0;
                while (i4 > 0) {
                    int read = fileInputStream.read(bArr, i5, i4);
                    if (read < 0) {
                        break;
                    }
                    i4 -= read;
                    i5 += read;
                }
                if (i4 > 0) {
                    bArr = Arrays.copyOf(bArr, i5);
                    i.d(bArr, "copyOf(...)");
                } else {
                    int read2 = fileInputStream.read();
                    if (read2 != -1) {
                        ?? byteArrayOutputStream = new ByteArrayOutputStream(8193);
                        byteArrayOutputStream.write(read2);
                        AbstractC0708h.f(fileInputStream, byteArrayOutputStream);
                        int size = byteArrayOutputStream.size() + i3;
                        if (size >= 0) {
                            byte[] d = byteArrayOutputStream.d();
                            bArr = Arrays.copyOf(bArr, size);
                            i.d(bArr, "copyOf(...)");
                            AbstractC0603f.N(d, i3, bArr, 0, byteArrayOutputStream.size());
                        } else {
                            throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                        }
                    }
                }
                fileInputStream.close();
                return bArr;
            }
            throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0822g.b(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final void zzb(File file, byte[] array) {
        if (file.exists() && !file.delete()) {
            throw new IOException("Unable to delete existing encrypted file");
        }
        i.e(array, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(array);
            AbstractC0822g.b(fileOutputStream, null);
        } finally {
        }
    }
}
