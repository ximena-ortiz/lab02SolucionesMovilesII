package com.google.android.gms.internal.p002firebaseauthapi;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzanf  reason: invalid package */
/* loaded from: classes.dex */
final class zzanf extends zzanc {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        return r10 + r0;
     */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zza(java.lang.String r8, byte[] r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzanf.zza(java.lang.String, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final int zza(int i3, byte[] bArr, int i4, int i5) {
        while (i4 < i5 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i5) {
            return 0;
        }
        while (i4 < i5) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 < 0) {
                if (b3 < -32) {
                    if (i6 >= i5) {
                        return b3;
                    }
                    if (b3 >= -62) {
                        i4 += 2;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                } else if (b3 < -16) {
                    if (i6 >= i5 - 1) {
                        return zzanb.zza(bArr, i6, i5);
                    }
                    int i7 = i4 + 2;
                    byte b4 = bArr[i6];
                    if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                        i4 += 3;
                        if (bArr[i7] > -65) {
                        }
                    }
                    return -1;
                } else if (i6 >= i5 - 2) {
                    return zzanb.zza(bArr, i6, i5);
                } else {
                    int i8 = i4 + 2;
                    byte b5 = bArr[i6];
                    if (b5 <= -65) {
                        if ((((b5 + 112) + (b3 << 28)) >> 30) == 0) {
                            int i9 = i4 + 3;
                            if (bArr[i8] <= -65) {
                                i4 += 4;
                                if (bArr[i9] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
            }
            i4 = i6;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanc
    public final String zza(byte[] bArr, int i3, int i4) {
        if ((i3 | i4 | ((bArr.length - i3) - i4)) >= 0) {
            int i5 = i3 + i4;
            char[] cArr = new char[i4];
            int i6 = 0;
            while (i3 < i5) {
                byte b3 = bArr[i3];
                if (b3 < 0) {
                    break;
                }
                i3++;
                zzand.zza(b3, cArr, i6);
                i6++;
            }
            int i7 = i6;
            while (i3 < i5) {
                int i8 = i3 + 1;
                byte b4 = bArr[i3];
                if (b4 >= 0) {
                    int i9 = i7 + 1;
                    zzand.zza(b4, cArr, i7);
                    while (i8 < i5) {
                        byte b5 = bArr[i8];
                        if (b5 < 0) {
                            break;
                        }
                        i8++;
                        zzand.zza(b5, cArr, i9);
                        i9++;
                    }
                    i7 = i9;
                    i3 = i8;
                } else if (b4 < -32) {
                    if (i8 < i5) {
                        i3 += 2;
                        zzand.zza(b4, bArr[i8], cArr, i7);
                        i7++;
                    } else {
                        throw zzakm.zzd();
                    }
                } else if (b4 < -16) {
                    if (i8 < i5 - 1) {
                        int i10 = i3 + 2;
                        i3 += 3;
                        zzand.zza(b4, bArr[i8], bArr[i10], cArr, i7);
                        i7++;
                    } else {
                        throw zzakm.zzd();
                    }
                } else if (i8 < i5 - 2) {
                    byte b6 = bArr[i8];
                    int i11 = i3 + 3;
                    i3 += 4;
                    zzand.zza(b4, b6, bArr[i3 + 2], bArr[i11], cArr, i7);
                    i7 += 2;
                } else {
                    throw zzakm.zzd();
                }
            }
            return new String(cArr, 0, i7);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
    }
}
