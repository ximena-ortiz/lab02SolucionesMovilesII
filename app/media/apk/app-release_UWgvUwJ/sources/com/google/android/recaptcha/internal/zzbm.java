package com.google.android.recaptcha.internal;

import A2.i;
import android.content.Context;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import k2.AbstractC0604g;
import k2.AbstractC0606i;
import x2.a;
import x2.b;
/* loaded from: classes.dex */
public final class zzbm implements zzaq {
    private final Context zza;
    private final String zzb = "rce_";

    public zzbm(Context context) {
        this.zza = context;
        new zzcd(context);
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final String zza(String str) {
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str)));
        if (file.exists()) {
            return new String(zzcd.zza(file), StandardCharsets.UTF_8);
        }
        return null;
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzb() {
        try {
            File[] listFiles = this.zza.getCacheDir().listFiles();
            if (listFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    if (i.S(file.getName(), this.zzb)) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final void zzc(String str, String str2) {
        a aVar = new a('A', 'z');
        ArrayList arrayList = new ArrayList(AbstractC0606i.S(aVar));
        Iterator it = aVar.iterator();
        while (((b) it).f5954c) {
            b bVar = (b) it;
            int i3 = bVar.d;
            if (i3 == bVar.f5953b) {
                if (bVar.f5954c) {
                    bVar.f5954c = false;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                bVar.d = bVar.f5952a + i3;
            }
            arrayList.add(Character.valueOf((char) i3));
        }
        ArrayList b02 = AbstractC0604g.b0(arrayList);
        Collections.shuffle(b02);
        String U2 = AbstractC0604g.U(b02.subList(0, 8), "", null, null, null, 62);
        File file = new File(this.zza.getCacheDir(), this.zzb.concat(U2));
        zzcd.zzb(file, String.valueOf(str2).getBytes(StandardCharsets.UTF_8));
        file.renameTo(new File(this.zza.getCacheDir(), this.zzb.concat(String.valueOf(str))));
    }

    @Override // com.google.android.recaptcha.internal.zzaq
    public final boolean zzd(String str) {
        try {
            File[] listFiles = this.zza.getCacheDir().listFiles();
            File file = null;
            if (listFiles != null) {
                int length = listFiles.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    File file2 = listFiles[i3];
                    if (kotlin.jvm.internal.i.a(file2.getName(), this.zzb + str)) {
                        file = file2;
                        break;
                    }
                    i3++;
                }
            }
            if (file == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
