package com.google.android.recaptcha.internal;

import B2.C0;
import B2.C0027s;
import B2.E;
import B2.r;
import android.app.Application;
import android.webkit.WebView;
import j2.c;
import j2.g;
import java.util.LinkedHashMap;
import java.util.Map;
import k2.AbstractC0604g;
import kotlin.jvm.internal.i;
import l2.InterfaceC0625d;
import m2.EnumC0635a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzja extends zze {
    public r zza;
    public zzfo zzb;
    private final zzek zzc;
    private zzsc zzf;
    private final zzek zzj;
    private final c zzk;
    private final c zzl;
    private final c zzm;
    private final c zzn;
    private final c zzo;
    private zzen zzp;
    private final zzbi zzq;
    private final Map zzd = zzjb.zza();
    private final Map zze = new LinkedHashMap();
    private final zzcb zzg = new zzcb(zzje.zza);
    private final zzjh zzh = zzjh.zzc();
    private final zzij zzi = new zzij(this);

    public zzja(zzek zzekVar, zzbi zzbiVar) {
        this.zzc = zzekVar;
        this.zzq = zzbiVar;
        zzek zza = zzekVar.zza();
        zza.zzc(zzekVar.zzd());
        this.zzj = zza;
        int i3 = zzav.zza;
        this.zzk = AbstractC0822g.o(zzis.zza);
        this.zzl = AbstractC0822g.o(zzit.zza);
        this.zzm = AbstractC0822g.o(zziu.zza);
        this.zzn = AbstractC0822g.o(zziv.zza);
        this.zzo = AbstractC0822g.o(zziw.zza);
    }

    private final Application zzD() {
        return (Application) ((g) this.zzo).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzE(com.google.android.recaptcha.internal.zzsc r5, l2.InterfaceC0625d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.zzim
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.recaptcha.internal.zzim r0 = (com.google.android.recaptcha.internal.zzim) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzim r0 = new com.google.android.recaptcha.internal.zzim
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.zza
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.zzc
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            com.google.android.recaptcha.internal.zzja r5 = r0.zzd
            x0.AbstractC0832d.B(r6)     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            goto L4e
        L29:
            r6 = move-exception
            goto L63
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            x0.AbstractC0832d.B(r6)
            j2.c r6 = r4.zzn     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            j2.g r6 = (j2.g) r6     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            java.lang.Object r6 = r6.a()     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            com.google.android.recaptcha.internal.zzff r6 = (com.google.android.recaptcha.internal.zzff) r6     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            com.google.android.recaptcha.internal.zzek r2 = r4.zzj     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            r0.zzd = r4     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            r0.zzc = r3     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            java.lang.Object r6 = r6.zzd(r5, r2, r0)     // Catch: com.google.android.recaptcha.internal.zzbd -> L60
            if (r6 != r1) goto L4d
            return r1
        L4d:
            r5 = r4
        L4e:
            java.lang.String r6 = (java.lang.String) r6     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            com.google.android.recaptcha.internal.zzbi r0 = r5.zzq     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            B2.C r0 = r0.zzb()     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            com.google.android.recaptcha.internal.zzin r1 = new com.google.android.recaptcha.internal.zzin     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            r2 = 0
            r1.<init>(r5, r6, r2)     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            B2.E.p(r0, r1)     // Catch: com.google.android.recaptcha.internal.zzbd -> L29
            goto L6c
        L60:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L63:
            B2.r r5 = r5.zzA()
            B2.s r5 = (B2.C0027s) r5
            r5.N(r6)
        L6c:
            j2.i r5 = j2.i.f5311a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzE(com.google.android.recaptcha.internal.zzsc, l2.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzF(java.lang.String r9, l2.InterfaceC0625d r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.google.android.recaptcha.internal.zzio
            if (r0 == 0) goto L13
            r0 = r10
            com.google.android.recaptcha.internal.zzio r0 = (com.google.android.recaptcha.internal.zzio) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzio r0 = new com.google.android.recaptcha.internal.zzio
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.zza
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.zzc
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.String r9 = r0.zzf
            java.lang.String r1 = r0.zze
            com.google.android.recaptcha.internal.zzja r0 = r0.zzd
            x0.AbstractC0832d.B(r10)     // Catch: java.lang.Exception -> L2f
            r3 = r9
            r4 = r1
            goto L66
        L2f:
            r9 = move-exception
            goto L75
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            x0.AbstractC0832d.B(r10)
            com.google.android.recaptcha.internal.zzek r10 = r8.zzj
            r2 = 26
            com.google.android.recaptcha.internal.zzen r10 = r10.zzf(r2)
            r8.zzp = r10
            j2.c r10 = r8.zzl     // Catch: java.lang.Exception -> L73
            j2.g r10 = (j2.g) r10     // Catch: java.lang.Exception -> L73
            java.lang.Object r10 = r10.a()     // Catch: java.lang.Exception -> L73
            com.google.android.recaptcha.internal.zzbr r10 = (com.google.android.recaptcha.internal.zzbr) r10     // Catch: java.lang.Exception -> L73
            java.lang.String r10 = r10.zza()     // Catch: java.lang.Exception -> L73
            r0.zzd = r8     // Catch: java.lang.Exception -> L73
            r0.zze = r9     // Catch: java.lang.Exception -> L73
            r0.zzf = r10     // Catch: java.lang.Exception -> L73
            r0.zzc = r3     // Catch: java.lang.Exception -> L73
            java.lang.Object r0 = r8.zzw(r0)     // Catch: java.lang.Exception -> L73
            if (r0 == r1) goto L72
            r4 = r9
            r3 = r10
            r10 = r0
            r0 = r8
        L66:
            r2 = r10
            android.webkit.WebView r2 = (android.webkit.WebView) r2     // Catch: java.lang.Exception -> L2f
            java.lang.String r5 = "text/html"
            java.lang.String r6 = "utf-8"
            r7 = 0
            r2.loadDataWithBaseURL(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L2f
            goto L95
        L72:
            return r1
        L73:
            r9 = move-exception
            r0 = r8
        L75:
            com.google.android.recaptcha.internal.zzbd r10 = new com.google.android.recaptcha.internal.zzbd
            com.google.android.recaptcha.internal.zzbb r1 = com.google.android.recaptcha.internal.zzbb.zzb
            com.google.android.recaptcha.internal.zzba r2 = com.google.android.recaptcha.internal.zzba.zzU
            java.lang.String r9 = r9.getMessage()
            r10.<init>(r1, r2, r9)
            com.google.android.recaptcha.internal.zzen r9 = r0.zzp
            if (r9 == 0) goto L89
            r9.zzb(r10)
        L89:
            r9 = 0
            r0.zzp = r9
            B2.r r9 = r0.zzA()
            B2.s r9 = (B2.C0027s) r9
            r9.N(r10)
        L95:
            j2.i r9 = j2.i.f5311a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzF(java.lang.String, l2.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
        if (r10.zzc(r4, r2) == r3) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzG(java.lang.String r9, l2.InterfaceC0625d r10) {
        /*
            r8 = this;
            r0 = 1
            r1 = 2
            boolean r2 = r10 instanceof com.google.android.recaptcha.internal.zzix
            if (r2 == 0) goto L15
            r2 = r10
            com.google.android.recaptcha.internal.zzix r2 = (com.google.android.recaptcha.internal.zzix) r2
            int r3 = r2.zzc
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.zzc = r3
            goto L1a
        L15:
            com.google.android.recaptcha.internal.zzix r2 = new com.google.android.recaptcha.internal.zzix
            r2.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r2.zza
            m2.a r3 = m2.EnumC0635a.f5431a
            int r4 = r2.zzc
            j2.i r5 = j2.i.f5311a
            if (r4 == 0) goto L40
            if (r4 == r0) goto L38
            if (r4 != r1) goto L30
            java.lang.String r9 = r2.zze
            com.google.android.recaptcha.internal.zzja r0 = r2.zzd
            x0.AbstractC0832d.B(r10)
            goto L7c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            java.lang.String r9 = r2.zze
            com.google.android.recaptcha.internal.zzja r0 = r2.zzd
            x0.AbstractC0832d.B(r10)
            goto L62
        L40:
            x0.AbstractC0832d.B(r10)
            com.google.android.recaptcha.internal.zzcb r10 = r8.zzg
            r4 = 3
            com.google.android.recaptcha.internal.zzje[] r4 = new com.google.android.recaptcha.internal.zzje[r4]
            com.google.android.recaptcha.internal.zzje r6 = com.google.android.recaptcha.internal.zzje.zzd
            r7 = 0
            r4[r7] = r6
            com.google.android.recaptcha.internal.zzje r6 = com.google.android.recaptcha.internal.zzje.zzc
            r4[r0] = r6
            com.google.android.recaptcha.internal.zzje r6 = com.google.android.recaptcha.internal.zzje.zzb
            r4[r1] = r6
            r2.zzd = r8
            r2.zze = r9
            r2.zzc = r0
            java.lang.Object r10 = r10.zzb(r4, r2)
            if (r10 == r3) goto L9d
            r0 = r8
        L62:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6b
            return r5
        L6b:
            com.google.android.recaptcha.internal.zzcb r10 = r0.zzg
            com.google.android.recaptcha.internal.zzje r4 = com.google.android.recaptcha.internal.zzje.zzb
            r2.zzd = r0
            r2.zze = r9
            r2.zzc = r1
            java.lang.Object r10 = r10.zzc(r4, r2)
            if (r10 != r3) goto L7c
            goto L9d
        L7c:
            B2.s r10 = B2.E.a()
            r0.zza = r10
            com.google.android.recaptcha.internal.zzek r10 = r0.zzj
            r10.zzc(r9)
            r9 = 42
            com.google.android.recaptcha.internal.zzen r9 = r10.zzf(r9)
            com.google.android.recaptcha.internal.zzbi r10 = r0.zzq
            B2.C r10 = r10.zza()
            com.google.android.recaptcha.internal.zziz r1 = new com.google.android.recaptcha.internal.zziz
            r2 = 0
            r1.<init>(r0, r9, r2)
            B2.E.p(r10, r1)
            return r5
        L9d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzG(java.lang.String, l2.d):java.lang.Object");
    }

    public static final /* synthetic */ zzfk zzp(zzja zzjaVar) {
        return (zzfk) ((g) zzjaVar.zzm).a();
    }

    public final r zzA() {
        r rVar = this.zza;
        if (rVar != null) {
            return rVar;
        }
        return null;
    }

    public final zzft zzC(zzsc zzscVar, zzcg zzcgVar, WebView webView) {
        zzfw zzfwVar = new zzfw(webView, this.zzq.zzb());
        zzhy zzhyVar = new zzhy();
        zzhyVar.zzb(AbstractC0604g.a0(zzscVar.zzP()));
        zzgf zzgfVar = new zzgf(zzfwVar, zzcgVar, new zzbo());
        zzhz zzhzVar = new zzhz(zzhyVar, new zzhw());
        zzgfVar.zze(3, zzD());
        zzgfVar.zze(5, zzig.zza());
        zzgfVar.zze(6, new zzia(zzD()));
        zzgfVar.zze(7, new zzic());
        zzgfVar.zze(8, new zzii(zzD()));
        zzgfVar.zze(9, new zzid(zzD()));
        zzgfVar.zze(10, new zzib(zzD()));
        return new zzft(this.zzq.zzd(), zzgfVar, zzhzVar, zzfn.zza());
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zza(String str) {
        zzek zzekVar = this.zzc;
        zzekVar.zzc(str);
        return zzekVar.zzf(33);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final zzen zzb() {
        zzek zzekVar = this.zzc;
        zzekVar.zzc(zzekVar.zzd());
        return zzekVar.zzf(32);
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzd(String str, InterfaceC0625d interfaceC0625d) {
        zzsh zzf = zzsi.zzf();
        zzf.zze(str);
        return zzf.zzk();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:
        if (r11 != r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c9, code lost:
        if (((B2.C0027s) r11).i(r0) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.recaptcha.internal.zzja] */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzf(java.lang.String r10, l2.InterfaceC0625d r11) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzf(java.lang.String, l2.d):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzg(zzbd zzbdVar, InterfaceC0625d interfaceC0625d) {
        if (i.a(zzbdVar.zza(), zzba.zzb)) {
            zzen zzenVar = this.zzp;
            if (zzenVar != null) {
                zzenVar.zzb(zzbdVar);
            }
            this.zzp = null;
        }
        return j2.i.f5311a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
        if (zzG(r6, r0) != r1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        if (r6.zzc(r7, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    @Override // com.google.android.recaptcha.internal.zze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object zzh(com.google.android.recaptcha.internal.zzsc r6, l2.InterfaceC0625d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.google.android.recaptcha.internal.zzir
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.recaptcha.internal.zzir r0 = (com.google.android.recaptcha.internal.zzir) r0
            int r1 = r0.zzc
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zzc = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.zzir r0 = new com.google.android.recaptcha.internal.zzir
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.zza
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.zzc
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            x0.AbstractC0832d.B(r7)
            goto L5c
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            x0.AbstractC0832d.B(r7)
            goto L6c
        L36:
            x0.AbstractC0832d.B(r7)
            boolean r7 = r6.zzT()
            if (r7 == 0) goto L5f
            boolean r7 = r6.zzR()
            if (r7 == 0) goto L5f
            boolean r7 = r6.zzQ()
            if (r7 != 0) goto L4c
            goto L5f
        L4c:
            r5.zzf = r6
            com.google.android.recaptcha.internal.zzek r6 = r5.zzc
            java.lang.String r6 = r6.zzd()
            r0.zzc = r3
            java.lang.Object r6 = r5.zzG(r6, r0)
            if (r6 == r1) goto L6b
        L5c:
            j2.i r6 = j2.i.f5311a
            return r6
        L5f:
            com.google.android.recaptcha.internal.zzcb r6 = r5.zzg
            com.google.android.recaptcha.internal.zzje r7 = com.google.android.recaptcha.internal.zzje.zzd
            r0.zzc = r4
            java.lang.Object r6 = r6.zzc(r7, r0)
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            com.google.android.recaptcha.internal.zzbd r6 = new com.google.android.recaptcha.internal.zzbd
            com.google.android.recaptcha.internal.zzbb r7 = com.google.android.recaptcha.internal.zzbb.zzb
            com.google.android.recaptcha.internal.zzba r0 = com.google.android.recaptcha.internal.zzba.zzav
            r1 = 0
            r6.<init>(r7, r0, r1)
            j2.e r6 = x0.AbstractC0832d.n(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzja.zzh(com.google.android.recaptcha.internal.zzsc, l2.d):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzi(String str, long j3, Exception exc, InterfaceC0625d interfaceC0625d) {
        exc.getMessage();
        r rVar = (r) this.zze.remove(str);
        if (rVar != null) {
            ((C0027s) rVar).N(exc);
        }
        return j2.i.f5311a;
    }

    @Override // com.google.android.recaptcha.internal.zze
    public final Object zzj(Exception exc, InterfaceC0625d interfaceC0625d) {
        Long zza = this.zzi.zza();
        if ((exc instanceof C0) && zza == null) {
            return new zzbd(zzbb.zzc, zzba.zzH, null);
        }
        return zzf.zza(exc, new zzbd(zzbb.zzb, zzba.zzV, exc.getMessage()));
    }

    public final zzcb zzm() {
        return this.zzg;
    }

    public final zzij zzq() {
        return this.zzi;
    }

    public final Object zzw(InterfaceC0625d interfaceC0625d) {
        return E.w(this.zzq.zzb().d(), new zzjc((zzjd) ((g) this.zzk).a(), zzD(), null), interfaceC0625d);
    }

    public final Object zzx(InterfaceC0625d interfaceC0625d) {
        Object w3 = E.w(this.zzq.zzb().d(), new zzil(this, null), interfaceC0625d);
        if (w3 == EnumC0635a.f5431a) {
            return w3;
        }
        return j2.i.f5311a;
    }
}
