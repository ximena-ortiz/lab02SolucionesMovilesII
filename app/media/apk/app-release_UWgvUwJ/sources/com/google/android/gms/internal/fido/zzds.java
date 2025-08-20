package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.io.InputStream;
import java.util.TreeMap;
/* loaded from: classes.dex */
final class zzds {
    public static final zzdr zza(InputStream inputStream, zzdu zzduVar) {
        try {
            return zzb(inputStream, zzduVar);
        } finally {
            try {
                zzduVar.close();
            } catch (IOException unused) {
            }
        }
    }

    private static final zzdr zzb(InputStream inputStream, zzdu zzduVar) {
        long j3;
        try {
            zzdt zzd = zzduVar.zzd();
            if (zzd != null) {
                try {
                    byte zza = zzd.zza();
                    byte zzb = zzd.zzb();
                    int i3 = 0;
                    if (zzb != Byte.MIN_VALUE) {
                        if (zzb != -96) {
                            if (zzb != -64) {
                                if (zzb != -32) {
                                    if (zzb != 0 && zzb != 32) {
                                        if (zzb != 64) {
                                            if (zzb == 96) {
                                                String zze = zzduVar.zze();
                                                zzc(zza, zze.length(), inputStream, zzduVar);
                                                return new zzdp(zze);
                                            }
                                            throw new zzdl("Unidentifiable major type: " + zzd.zzc());
                                        }
                                        byte[] zzg = zzduVar.zzg();
                                        int length = zzg.length;
                                        zzc(zza, length, inputStream, zzduVar);
                                        return new zzdk(zzcz.zzl(zzg, 0, length));
                                    }
                                    long zzb2 = zzduVar.zzb();
                                    if (zzb2 > 0) {
                                        j3 = zzb2;
                                    } else {
                                        j3 = ~zzb2;
                                    }
                                    zzc(zza, j3, inputStream, zzduVar);
                                    return new zzdm(zzb2);
                                }
                                return new zzdj(zzduVar.zzf());
                            }
                            throw new zzdl("Tags are currently unsupported");
                        }
                        long zzc = zzduVar.zzc();
                        if (zzc <= 1000) {
                            zzc(zza, zzc, inputStream, zzduVar);
                            int i4 = (int) zzc;
                            zzdn[] zzdnVarArr = new zzdn[i4];
                            zzdr zzdrVar = null;
                            int i5 = 0;
                            while (i5 < zzc) {
                                zzdr zzb3 = zzb(inputStream, zzduVar);
                                if (zzdrVar != null && zzb3.compareTo(zzdrVar) <= 0) {
                                    throw new zzdh("Keys in CBOR Map not in strictly ascending natural order:\nPrevious key: " + zzdrVar.toString() + "\nCurrent key: " + zzb3.toString());
                                }
                                zzdnVarArr[i5] = new zzdn(zzb3, zzb(inputStream, zzduVar));
                                i5++;
                                zzdrVar = zzb3;
                            }
                            TreeMap treeMap = new TreeMap();
                            while (i3 < i4) {
                                zzdn zzdnVar = zzdnVarArr[i3];
                                if (!treeMap.containsKey(zzdnVar.zza())) {
                                    treeMap.put(zzdnVar.zza(), zzdnVar.zzb());
                                    i3++;
                                } else {
                                    throw new zzdh("Attempted to add duplicate key to canonical CBOR Map.");
                                }
                            }
                            return new zzdo(zzbg.zzf(treeMap));
                        }
                        throw new zzdl("Parser being asked to read a large CBOR map");
                    }
                    long zza2 = zzduVar.zza();
                    if (zza2 <= 1000) {
                        zzc(zza, zza2, inputStream, zzduVar);
                        zzdr[] zzdrVarArr = new zzdr[(int) zza2];
                        while (i3 < zza2) {
                            zzdrVarArr[i3] = zzb(inputStream, zzduVar);
                            i3++;
                        }
                        return new zzdi(zzaz.zzi(zzdrVarArr));
                    }
                    throw new zzdl("Parser being asked to read a large CBOR array");
                } catch (IOException e3) {
                    e = e3;
                    throw new zzdl("Error in decoding CborValue from bytes", e);
                } catch (RuntimeException e4) {
                    e = e4;
                    throw new zzdl("Error in decoding CborValue from bytes", e);
                }
            }
            throw new zzdl("Parser being asked to parse an empty input stream");
        } catch (IOException e5) {
            throw new zzdl("Error in decoding CborValue from bytes", e5);
        }
    }

    private static final void zzc(byte b3, long j3, InputStream inputStream, zzdu zzduVar) {
        switch (b3) {
            case 24:
                if (j3 >= 24) {
                    return;
                }
                throw new zzdh("Integer value " + j3 + " after add info could have been represented in 0 additional bytes, but used 1");
            case 25:
                if (j3 < 256) {
                    throw new zzdh("Integer value " + j3 + " after add info could have been represented in 0-1 additional bytes, but used 2");
                }
                return;
            case 26:
                if (j3 < 65536) {
                    throw new zzdh("Integer value " + j3 + " after add info could have been represented in 0-2 additional bytes, but used 4");
                }
                return;
            case 27:
                if (j3 < 4294967296L) {
                    throw new zzdh("Integer value " + j3 + " after add info could have been represented in 0-4 additional bytes, but used 8");
                }
                return;
            default:
                return;
        }
    }
}
