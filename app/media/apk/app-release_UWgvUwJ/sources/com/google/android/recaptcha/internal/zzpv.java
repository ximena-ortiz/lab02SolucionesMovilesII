package com.google.android.recaptcha.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzpv {
    static {
        if (zzps.zzx() && zzps.zzy()) {
            int i3 = zzks.zza;
        }
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i3, int i4) {
        int i5 = i4 - i3;
        byte b3 = bArr[i3 - 1];
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    byte b4 = bArr[i3];
                    byte b5 = bArr[i3 + 1];
                    if (b3 <= -12 && b4 <= -65 && b5 <= -65) {
                        return (b5 << 16) ^ ((b4 << 8) ^ b3);
                    }
                    return -1;
                }
                throw new AssertionError();
            }
            byte b6 = bArr[i3];
            if (b3 <= -12 && b6 <= -65) {
                return (b6 << 8) ^ b3;
            }
            return -1;
        } else if (b3 <= -12) {
            return b3;
        } else {
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fe, code lost:
        return r10 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int zzb(java.lang.String r8, byte[] r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzpv.zzb(java.lang.String, byte[], int, int):int");
    }

    public static int zzc(String str) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length && str.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (true) {
            if (i4 >= length) {
                break;
            }
            char charAt = str.charAt(i4);
            if (charAt < 2048) {
                i5 += (127 - charAt) >>> 31;
                i4++;
            } else {
                int length2 = str.length();
                while (i4 < length2) {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 < 2048) {
                        i3 += (127 - charAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i4) >= 65536) {
                                i4++;
                            } else {
                                throw new zzpu(i4, length2);
                            }
                        }
                    }
                    i4++;
                }
                i5 += i3;
            }
        }
        if (i5 >= length) {
            return i5;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i5 + 4294967296L));
    }

    public static String zzd(byte[] bArr, int i3, int i4) {
        int i5;
        int length = bArr.length;
        if ((((length - i3) - i4) | i3 | i4) >= 0) {
            int i6 = i3 + i4;
            char[] cArr = new char[i4];
            int i7 = 0;
            while (i3 < i6) {
                byte b3 = bArr[i3];
                if (!zzpt.zzd(b3)) {
                    break;
                }
                i3++;
                cArr[i7] = (char) b3;
                i7++;
            }
            int i8 = i7;
            while (i3 < i6) {
                int i9 = i3 + 1;
                byte b4 = bArr[i3];
                if (zzpt.zzd(b4)) {
                    cArr[i8] = (char) b4;
                    i8++;
                    i3 = i9;
                    while (i3 < i6) {
                        byte b5 = bArr[i3];
                        if (zzpt.zzd(b5)) {
                            i3++;
                            cArr[i8] = (char) b5;
                            i8++;
                        }
                    }
                } else {
                    if (b4 < -32) {
                        if (i9 < i6) {
                            i5 = i8 + 1;
                            i3 += 2;
                            zzpt.zzc(b4, bArr[i9], cArr, i8);
                        } else {
                            throw new zznn("Protocol message had invalid UTF-8.");
                        }
                    } else if (b4 < -16) {
                        if (i9 < i6 - 1) {
                            i5 = i8 + 1;
                            int i10 = i3 + 2;
                            i3 += 3;
                            zzpt.zzb(b4, bArr[i9], bArr[i10], cArr, i8);
                        } else {
                            throw new zznn("Protocol message had invalid UTF-8.");
                        }
                    } else if (i9 < i6 - 2) {
                        byte b6 = bArr[i9];
                        int i11 = i3 + 3;
                        i3 += 4;
                        zzpt.zza(b4, b6, bArr[i3 + 2], bArr[i11], cArr, i8);
                        i8 += 2;
                    } else {
                        throw new zznn("Protocol message had invalid UTF-8.");
                    }
                    i8 = i5;
                }
            }
            return new String(cArr, 0, i8);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i3), Integer.valueOf(i4)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007a A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean zze(byte[] r6, int r7, int r8) {
        /*
        L0:
            if (r7 >= r8) goto L9
            r0 = r6[r7]
            if (r0 < 0) goto L9
            int r7 = r7 + 1
            goto L0
        L9:
            if (r7 < r8) goto Ld
            goto L7a
        Ld:
            if (r7 >= r8) goto L7a
            int r0 = r7 + 1
            r1 = r6[r7]
            if (r1 >= 0) goto L78
            r2 = -32
            r3 = -65
            if (r1 >= r2) goto L29
            if (r0 < r8) goto L1e
            goto L57
        L1e:
            r2 = -62
            if (r1 < r2) goto L76
            int r7 = r7 + 2
            r0 = r6[r0]
            if (r0 <= r3) goto Ld
            goto L76
        L29:
            r4 = -16
            if (r1 >= r4) goto L4f
            int r4 = r8 + (-1)
            if (r0 < r4) goto L36
            int r1 = zza(r6, r0, r8)
            goto L57
        L36:
            int r4 = r7 + 2
            r0 = r6[r0]
            if (r0 > r3) goto L76
            r5 = -96
            if (r1 != r2) goto L42
            if (r0 < r5) goto L76
        L42:
            r2 = -19
            if (r1 != r2) goto L48
            if (r0 >= r5) goto L76
        L48:
            int r7 = r7 + 3
            r0 = r6[r4]
            if (r0 <= r3) goto Ld
            goto L76
        L4f:
            int r2 = r8 + (-2)
            if (r0 < r2) goto L5a
            int r1 = zza(r6, r0, r8)
        L57:
            if (r1 == 0) goto L7a
            goto L76
        L5a:
            int r2 = r7 + 2
            r0 = r6[r0]
            if (r0 > r3) goto L76
            int r1 = r1 << 28
            int r0 = r0 + 112
            int r0 = r0 + r1
            int r0 = r0 >> 30
            if (r0 != 0) goto L76
            int r0 = r7 + 3
            r1 = r6[r2]
            if (r1 > r3) goto L76
            int r7 = r7 + 4
            r0 = r6[r0]
            if (r0 > r3) goto L76
            goto Ld
        L76:
            r6 = 0
            return r6
        L78:
            r7 = r0
            goto Ld
        L7a:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzpv.zze(byte[], int, int):boolean");
    }
}
