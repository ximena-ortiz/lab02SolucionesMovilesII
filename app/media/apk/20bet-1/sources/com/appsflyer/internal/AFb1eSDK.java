package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public final class AFb1eSDK {
    private static long AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 0;
    private static char AFKeystoreWrapper = 0;
    private static char afDebugLog = 0;
    private static int afErrorLog = 0;
    private static char afInfoLog = 0;
    private static int afRDLog = 1;
    private static char valueOf;
    private static char values;

    static {
        values();
        ExpandableListView.getPackedPositionForChild(0, 0);
        Process.getGidForName("");
        Process.getGidForName("");
        ViewConfiguration.getScrollBarFadeDuration();
        ViewConfiguration.getGlobalActionKeyTimeout();
        Color.green(0);
        Color.alpha(0);
        KeyEvent.getDeadChar(0, 0);
        KeyEvent.getMaxKeyCode();
        ViewConfiguration.getFadingEdgeLength();
        ViewConfiguration.getPressedStateDuration();
        Color.argb(0, 0, 0, 0);
        ExpandableListView.getPackedPositionForGroup(0);
        AndroidCharacter.getMirror('0');
        int i = afRDLog + 71;
        afErrorLog = i % 128;
        int i2 = i % 2;
    }

    static void values() {
        AFInAppEventType = 0;
        AFKeystoreWrapper = (char) 19325;
        AFInAppEventParameterName = 0L;
        values = (char) 55185;
        afDebugLog = (char) 62718;
        valueOf = (char) 51046;
        afInfoLog = (char) 53155;
    }

    public static String valueOf(Context context, long j) {
        String intern;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        Object[] objArr = new Object[1];
        valueOf((char) View.combineMeasuredStates(0, 0), "\u0000\u0000\u0000\u0000", "\ued0c妅\ue8d6⏡", "愜\u09b3㯓䚦\ud953\u0ec7똋㯲䵱ዀ邵画鏨쇌\ue21b똦軰瞹葈䚈ﰏ色㐃됂徍脎\uda6e覛ꆋꜣ\u0bad✣ﺢ㧗", TextUtils.indexOf("", "", 0, 0), objArr);
        if ((AFInAppEventParameterName(((String) objArr[0]).intern()) ? 'G' : (char) 20) != 20) {
            int i = afRDLog + 63;
            afErrorLog = i % 128;
            if ((i % 2 != 0 ? (char) 15 : 'D') != 'D') {
                Object[] objArr2 = new Object[1];
                valueOf((char) (54127 >>> (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (ViewConfiguration.getFadingEdgeLength() - 42) - 1420046501, objArr2);
                intern = ((String) objArr2[0]).intern();
            } else {
                Object[] objArr3 = new Object[1];
                valueOf((char) (54127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046501) - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr3);
                intern = ((String) objArr3[0]).intern();
            }
            int i2 = afErrorLog + 13;
            afRDLog = i2 % 128;
            int i3 = i2 % 2;
        } else {
            Object[] objArr4 = new Object[1];
            valueOf((char) (TextUtils.indexOf((CharSequence) "", '0') + 63595), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (-1250816197) - Color.argb(0, 0, 0, 0), objArr4);
            intern = ((String) objArr4[0]).intern();
        }
        sb2.append(intern);
        sb.append(AFKeystoreWrapper(context, sb2));
        try {
            long j2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
            Object[] objArr5 = new Object[1];
            AFInAppEventParameterName("ꁅ㈄ꁅ㈄\ud989柁ᯏ쟗謘飝퓥\uf3ee倠눞䜮撏콌\uf69f", 18 - View.combineMeasuredStates(0, 0), objArr5);
            sb.append(new SimpleDateFormat(((String) objArr5[0]).intern(), Locale.US).format(new Date(j2)));
            int i4 = afErrorLog + 67;
            afRDLog = i4 % 128;
            int i5 = i4 % 2;
            sb.append(j);
            valueOf(sb3);
            return AFInAppEventParameterName(AFKeystoreWrapper(AFKeystoreWrapper(AFInAppEventType(sb.toString()), sb2.toString(), 17), sb3.toString(), 27), Long.valueOf(j));
        } catch (PackageManager.NameNotFoundException e) {
            Object[] objArr6 = new Object[1];
            AFInAppEventParameterName("ꄗ鎜䰵븞ᬲ뱥\uebd7凣\u0c5d\udfe2핶羚䪤\u05fb⡁響㋶Ⱃ诶ᥛ닷驂⠚뾭矂璲원\ueb26", ImageFormat.getBitsPerPixel(0) + 29, objArr6);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr6[0]).intern(), e);
            Object[] objArr7 = new Object[1];
            AFInAppEventParameterName("\ude4bี늷뗪ᒓ\udb04휑翭䛢ﶇ\u1ae1솆貇漥룑쏩吐닁\udce1\u3d0e1\ud8b4葬氕߃\uf57e虶\uea14⸰떂ṡ\ue2e1", 32 - TextUtils.indexOf("", "", 0), objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    private static String AFInAppEventParameterName(String str, Long l) {
        int i = afErrorLog;
        int i2 = i + 109;
        afRDLog = i2 % 128;
        int i3 = i2 % 2;
        if (str != null) {
            int i4 = i + 11;
            afRDLog = i4 % 128;
            int i5 = i4 % 2;
            if (l != null && str.length() == 32) {
                StringBuilder sb = new StringBuilder(str);
                String obj = l.toString();
                int i6 = 0;
                for (int i7 = 0; i7 < obj.length(); i7++) {
                    i6 += Character.getNumericValue(obj.charAt(i7));
                }
                String hexString = Integer.toHexString(i6);
                sb.replace(7, hexString.length() + 7, hexString);
                long j = 0;
                int i8 = 0;
                while (true) {
                    if (!(i8 < sb.length())) {
                        break;
                    }
                    j += Character.getNumericValue(sb.charAt(i8));
                    i8++;
                    int i9 = afErrorLog + 53;
                    afRDLog = i9 % 128;
                    int i10 = i9 % 2;
                }
                while (true) {
                    if ((j > 100 ? (char) 31 : '\n') != 31) {
                        break;
                    }
                    j %= 100;
                }
                sb.insert(23, (int) j);
                if (j < 10) {
                    Object[] objArr = new Object[1];
                    valueOf((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 63594), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 1250816196, objArr);
                    sb.insert(23, ((String) objArr[0]).intern());
                }
                return sb.toString();
            }
        }
        Object[] objArr2 = new Object[1];
        AFInAppEventParameterName("\ude4bี늷뗪ᒓ\udb04휑翭䛢ﶇ\u1ae1솆貇漥룑쏩吐닁\udce1\u3d0e1\ud8b4葬氕߃\uf57e虶\uea14⸰떂ṡ\ue2e1", 32 - View.MeasureSpec.getMode(0), objArr2);
        String intern = ((String) objArr2[0]).intern();
        int i11 = afRDLog + 21;
        afErrorLog = i11 % 128;
        int i12 = i11 % 2;
        return intern;
    }

    private static boolean AFInAppEventParameterName(String str) {
        int i = afRDLog + 101;
        afErrorLog = i % 128;
        int i2 = i % 2;
        try {
            Class.forName(str);
            int i3 = afRDLog + 49;
            afErrorLog = i3 % 128;
            int i4 = i3 % 2;
            return true;
        } catch (ClassNotFoundException e) {
            Object[] objArr = new Object[1];
            valueOf((char) (34493 - (ViewConfiguration.getFadingEdgeLength() >> 16)), "\u0000\u0000\u0000\u0000", "塕\ue7cd봇隆", "\uf845돛⥴౿诣ጪ\ue769ᓃ史섓\ue5f2\ud9a8㪅\uf0f5껣⦴䬨訜ƚ", 132631895 - Process.getGidForName(""), objArr);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr[0]).intern(), e);
            return false;
        }
    }

    private static String AFKeystoreWrapper(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, values(str2).charAt(0));
        String obj = sb.toString();
        int i2 = afErrorLog + 71;
        afRDLog = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return obj;
        }
        Object obj2 = null;
        super.hashCode();
        throw null;
    }

    private static String values(String str) {
        int i = afErrorLog + 15;
        afRDLog = i % 128;
        int i2 = i % 2;
        String num = Integer.toString(Integer.parseInt(str, 2), 16);
        int i3 = afRDLog + 57;
        afErrorLog = i3 % 128;
        if (i3 % 2 == 0) {
            return num;
        }
        throw null;
    }

    private static void valueOf(StringBuilder sb) {
        String intern;
        Object obj;
        String intern2;
        Object obj2;
        Object[] objArr = new Object[1];
        valueOf((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "\u0000\u0000\u0000\u0000", "\ud919狮鈭㐗", "㽆꯵\ue38b\uf2ec蝇\ueaae떧\u1ac2尥漛䁶줸\ue5be⣤⚆ਃ▌\uecf7倮ፔ混독\u0ac6썴웣", Color.argb(0, 0, 0, 0) + 762506969, objArr);
        if (!(!AFInAppEventParameterName(((String) objArr[0]).intern()))) {
            Object[] objArr2 = new Object[1];
            valueOf((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 54127), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (ViewConfiguration.getTapTimeout() >> 16) - 1420046501, objArr2);
            intern = ((String) objArr2[0]).intern();
        } else {
            Object[] objArr3 = new Object[1];
            valueOf((char) (63594 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 1250816197, objArr3);
            intern = ((String) objArr3[0]).intern();
            int i = afRDLog + 97;
            afErrorLog = i % 128;
            int i2 = i % 2;
        }
        sb.append(intern);
        Object[] objArr4 = new Object[1];
        AFInAppEventParameterName("隢瀨㊈\uda5c谎鑨筆졪˩ཉꍀ즳凎㫫\ud888\uf85f꺻붿뜠ꎁﴗ\ue199ᙀ付", View.MeasureSpec.makeMeasureSpec(0, 0) + 23, objArr4);
        if ((AFInAppEventParameterName(((String) objArr4[0]).intern()) ? 'L' : '#') != 'L') {
            Object[] objArr5 = new Object[1];
            valueOf((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 63593), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (-1267593413) - Color.rgb(0, 0, 0), objArr5);
            obj = objArr5[0];
        } else {
            int i3 = afErrorLog + 21;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            Object[] objArr6 = new Object[1];
            valueOf((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 54126), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046500) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr6);
            obj = objArr6[0];
        }
        sb.append(((String) obj).intern());
        Object[] objArr7 = new Object[1];
        AFInAppEventParameterName("隢瀨㊈\uda5c谎鑨筆졪ᨓ릞錹\uf249咻彲㪜䙏㟠\uec6c譶ㆻ", (ViewConfiguration.getEdgeSlop() >> 16) + 20, objArr7);
        if (!(!AFInAppEventParameterName(((String) objArr7[0]).intern()))) {
            Object[] objArr8 = new Object[1];
            valueOf((char) (54127 - KeyEvent.normalizeMetaState(0)), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046501) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr8);
            intern2 = ((String) objArr8[0]).intern();
            int i5 = afErrorLog + 17;
            afRDLog = i5 % 128;
            int i6 = i5 % 2;
        } else {
            Object[] objArr9 = new Object[1];
            valueOf((char) (63594 - View.MeasureSpec.getMode(0)), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (-1250816197) - ExpandableListView.getPackedPositionGroup(0L), objArr9);
            intern2 = ((String) objArr9[0]).intern();
        }
        sb.append(intern2);
        Object[] objArr10 = new Object[1];
        valueOf((char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35003), "\u0000\u0000\u0000\u0000", "\ueed0㗙뭃ֈ", "윶剐㚑䮧뀑䬂꜆縵뜁Ḽ\ue7ce\uf366\uef0a\ude33䜋", 1127602670 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr10);
        if (AFInAppEventParameterName(((String) objArr10[0]).intern())) {
            int i7 = afRDLog + 7;
            afErrorLog = i7 % 128;
            int i8 = i7 % 2;
            Object[] objArr11 = new Object[1];
            valueOf((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 54126), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", KeyEvent.getDeadChar(0, 0) - 1420046501, objArr11);
            obj2 = objArr11[0];
        } else {
            Object[] objArr12 = new Object[1];
            valueOf((char) (63594 - (ViewConfiguration.getTapTimeout() >> 16)), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", (ViewConfiguration.getMinimumFlingVelocity() >> 16) - 1250816197, objArr12);
            obj2 = objArr12[0];
        }
        sb.append(((String) obj2).intern());
    }

    private static String AFInAppEventType(String str) {
        int i = afErrorLog + 81;
        afRDLog = i % 128;
        if (i % 2 != 0) {
            return AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.AFInAppEventParameterName(str));
        }
        int i2 = 8 / 0;
        return AFb1zSDK.AFKeystoreWrapper(AFb1zSDK.AFInAppEventParameterName(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
        if ((!r8.contains(((java.lang.String) r1[0]).intern()) ? 'V' : ')') != ')') goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
        r0 = com.appsflyer.internal.AFb1eSDK.afRDLog + 19;
        com.appsflyer.internal.AFb1eSDK.afErrorLog = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        if ((r0 % 2) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
        r1 = new java.lang.Object[1];
        AFInAppEventParameterName("㴛膲", android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 2, r1);
        r8 = r8.split(((java.lang.String) r1[0]).intern());
        r0 = r8.length;
        r1 = new java.lang.StringBuilder();
        r0 = r0 - 1;
        r1.append(r8[r0]);
        r3 = new java.lang.Object[1];
        AFInAppEventParameterName("\ue4bd疿", (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), r3);
        r1.append(((java.lang.String) r3[0]).intern());
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
        if (r2 >= r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
        r1.append(r8[r2]);
        r7 = new java.lang.Object[1];
        AFInAppEventParameterName("\ue4bd疿", 1 - (android.view.ViewConfiguration.getFadingEdgeLength() >> 16), r7);
        r1.append(((java.lang.String) r7[0]).intern());
        r2 = r2 + 1;
        r3 = com.appsflyer.internal.AFb1eSDK.afRDLog + 29;
        com.appsflyer.internal.AFb1eSDK.afErrorLog = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cf, code lost:
        r1.append(r8[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d8, code lost:
        return r1.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (r8.contains(((java.lang.String) r1[0]).intern()) == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String valueOf(java.lang.String r8) {
        /*
            int r0 = com.appsflyer.internal.AFb1eSDK.afRDLog
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1eSDK.afErrorLog = r1
            int r0 = r0 % 2
            r1 = 32
            if (r0 == 0) goto L10
            r0 = r1
            goto L12
        L10:
            r0 = 30
        L12:
            r2 = 0
            java.lang.String r4 = "\ue4bd疿"
            r5 = 0
            r6 = 1
            if (r0 == r1) goto L35
            long r0 = android.os.SystemClock.elapsedRealtime()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.Object[] r1 = new java.lang.Object[r6]
            AFInAppEventParameterName(r4, r0, r1)
            r0 = r1[r5]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r0 = r8.contains(r0)
            if (r0 != 0) goto L65
            goto L56
        L35:
            long r0 = android.os.SystemClock.elapsedRealtime()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            java.lang.Object[] r1 = new java.lang.Object[r6]
            AFInAppEventParameterName(r4, r0, r1)
            r0 = r1[r5]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            boolean r0 = r8.contains(r0)
            r1 = 41
            if (r0 != 0) goto L53
            r0 = 86
            goto L54
        L53:
            r0 = r1
        L54:
            if (r0 == r1) goto L65
        L56:
            int r0 = com.appsflyer.internal.AFb1eSDK.afRDLog
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.appsflyer.internal.AFb1eSDK.afErrorLog = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L63
            return r8
        L63:
            r8 = 0
            throw r8
        L65:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
            int r0 = r0 + 2
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r2 = "㴛膲"
            AFInAppEventParameterName(r2, r0, r1)
            r0 = r1[r5]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            java.lang.String[] r8 = r8.split(r0)
            int r0 = r8.length
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r0 = r0 - r6
            r2 = r8[r0]
            r1.append(r2)
            float r2 = android.view.ViewConfiguration.getScrollFriction()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            java.lang.Object[] r3 = new java.lang.Object[r6]
            AFInAppEventParameterName(r4, r2, r3)
            r2 = r3[r5]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r2 = r6
        La3:
            if (r2 >= r0) goto Lcf
            r3 = r8[r2]
            r1.append(r3)
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r3 = r3 >> 16
            int r3 = 1 - r3
            java.lang.Object[] r7 = new java.lang.Object[r6]
            AFInAppEventParameterName(r4, r3, r7)
            r3 = r7[r5]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            int r2 = r2 + 1
            int r3 = com.appsflyer.internal.AFb1eSDK.afRDLog
            int r3 = r3 + 29
            int r7 = r3 % 128
            com.appsflyer.internal.AFb1eSDK.afErrorLog = r7
            int r3 = r3 % 2
            goto La3
        Lcf:
            r8 = r8[r5]
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1eSDK.valueOf(java.lang.String):java.lang.String");
    }

    private static String valueOf(Context context) {
        int i = afRDLog + 107;
        afErrorLog = i % 128;
        int i2 = i % 2;
        Properties properties = System.getProperties();
        Object[] objArr = new Object[1];
        valueOf((char) (45561 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "\u0000\u0000\u0000\u0000", "ꌓ畟\uf85c抱", "鲜둓䡳䘒핕\uf4f3눬㠠‽嘧쟶諕塯㧮", View.combineMeasuredStates(0, 0), objArr);
        if (!properties.containsKey(((String) objArr[0]).intern())) {
            return null;
        }
        try {
            String path = context.getCacheDir().getPath();
            Object[] objArr2 = new Object[1];
            AFInAppEventParameterName("픂뷸랗\udcc1ᬲ뱥", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 6, objArr2);
            String replace = path.replace(((String) objArr2[0]).intern(), "");
            Object[] objArr3 = new Object[1];
            AFInAppEventParameterName("\u0992\uf00c뤏㐨混喘逥蘿㉇\u0bad", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 10, objArr3);
            Matcher matcher = Pattern.compile(((String) objArr3[0]).intern()).matcher(replace);
            if ((matcher.find() ? (char) 27 : 'B') != 'B') {
                int i3 = afErrorLog + 69;
                afRDLog = i3 % 128;
                int i4 = i3 % 2;
                return matcher.group(1);
            }
            return null;
        } catch (Exception e) {
            Object[] objArr4 = new Object[1];
            AFInAppEventParameterName("ჹⓊ釭쵘퓎ꭗ箯進佉ᨴꄗ鎜\uecb4쵤ಿ\ue2daస䙊屮掾㒪㖍ဴ杔", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 23, objArr4);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr4[0]).intern(), e);
            AFb1wSDK afErrorLogForExcManagerOnly = AFa1dSDK.valueOf().AFInAppEventParameterName().afErrorLogForExcManagerOnly();
            Object[] objArr5 = new Object[1];
            valueOf((char) ((ViewConfiguration.getEdgeSlop() >> 16) + 12695), "\u0000\u0000\u0000\u0000", "㾏ᯝ鞉ܱ", "梧歃狶\ue0d2䀖锺錘띸ᖳ甹\uebbc\ue8f3㹐哈ꘕ喲\ue6ed", (-1994662593) - View.MeasureSpec.getMode(0), objArr5);
            String intern = ((String) objArr5[0]).intern();
            StringBuilder sb = new StringBuilder();
            Object[] objArr6 = new Object[1];
            valueOf((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 45032), "\u0000\u0000\u0000\u0000", "◐\ufb0b\ue88e隯", "ᨍ୵ً艅㓘濾礞㧮ဗ䲔\uea71뒖糷㱼튢㟲붂⫩塄혻ܟ\uf7cc誚ἵ蝪糢儗⣓ᆌ锇蘶䍐硙쮶ᦜ뜣楿\ue96d㛽䫆\ud96b", (-1896150235) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr6);
            sb.append(((String) objArr6[0]).intern());
            sb.append(e);
            afErrorLogForExcManagerOnly.AFInAppEventType(intern, sb.toString());
            return null;
        }
    }

    private static String AFInAppEventType(Context context) {
        int i = afRDLog + 31;
        afErrorLog = i % 128;
        int i2 = i % 2;
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            int i3 = afErrorLog + 53;
            afRDLog = i3 % 128;
            int i4 = i3 % 2;
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            Object[] objArr = new Object[1];
            valueOf((char) (12412 - View.resolveSize(0, 0)), "\u0000\u0000\u0000\u0000", "\ue309泰籚㔰", "욶䄍ᔌῙ胕崿嗷ొ⤤ꆒ\uf1b6\udf3d肠勖ὦ댶蕕媕쓰赁\udf79嬬\uf130\ude19痼購恑\uf852\ueac0", 1517088995 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr[0]).intern(), e);
            return null;
        }
    }

    private static String AFKeystoreWrapper(Context context, StringBuilder sb) {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        String packageName = context.getPackageName();
        String valueOf2 = valueOf(packageName);
        Object[] objArr = new Object[1];
        valueOf((char) (TextUtils.lastIndexOf("", '0', 0) + 54128), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046501) - ExpandableListView.getPackedPositionGroup(0L), objArr);
        sb.append(((String) objArr[0]).intern());
        sb2.append(valueOf2);
        if (!(valueOf(context) == null)) {
            Object[] objArr2 = new Object[1];
            valueOf((char) (54127 - View.MeasureSpec.getMode(0)), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046501) - Color.argb(0, 0, 0, 0), objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb2.append(packageName);
        } else {
            int i = afErrorLog + 113;
            afRDLog = i % 128;
            if (i % 2 == 0) {
                Object[] objArr3 = new Object[1];
                valueOf((char) (63594 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", 3947 - AndroidCharacter.getMirror((char) 29), objArr3);
                obj = objArr3[0];
            } else {
                Object[] objArr4 = new Object[1];
                valueOf((char) (63594 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", 3947 - AndroidCharacter.getMirror('0'), objArr4);
                obj = objArr4[0];
            }
            sb.append(((String) obj).intern());
            sb2.append(packageName);
        }
        String AFInAppEventType2 = AFInAppEventType(context);
        if ((AFInAppEventType2 == null ? 'B' : '[') != 'B') {
            Object[] objArr5 = new Object[1];
            valueOf((char) (54127 - View.MeasureSpec.makeMeasureSpec(0, 0)), "\u0000\u0000\u0000\u0000", "嬤寏澫ồ", "뾌", (-1420046501) - KeyEvent.keyCodeFromString(""), objArr5);
            sb.append(((String) objArr5[0]).intern());
            sb2.append(AFInAppEventType2);
        } else {
            int i2 = afErrorLog + 31;
            afRDLog = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr6 = new Object[1];
            valueOf((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 63594), "\u0000\u0000\u0000\u0000", "㭫爏檵컸", "鄮", Drawable.resolveOpacity(0, 0) - 1250816197, objArr6);
            sb.append(((String) objArr6[0]).intern());
            sb2.append(packageName);
        }
        sb2.append(Boolean.TRUE.toString());
        String obj2 = sb2.toString();
        int i4 = afRDLog + 49;
        afErrorLog = i4 % 128;
        if (i4 % 2 == 0) {
            return obj2;
        }
        Object obj3 = null;
        super.hashCode();
        throw null;
    }

    /* loaded from: classes4.dex */
    public static class AFa1xSDK extends HashMap<String, Object> {
        private static char[] AFInAppEventType = null;
        private static int afDebugLog = 1;
        private static int afRDLog;
        private static char valueOf;
        private static int[] values;
        private final Map<String, Object> AFInAppEventParameterName;
        private final Context AFKeystoreWrapper;

        static {
            valueOf();
            Process.getThreadPriority(0);
            Color.red(0);
            View.resolveSizeAndState(0, 0, 0);
            TextUtils.indexOf((CharSequence) "", '0', 0);
            ViewConfiguration.getTouchSlop();
            TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            Color.blue(0);
            KeyEvent.getModifierMetaStateMask();
            ViewConfiguration.getEdgeSlop();
            MotionEvent.axisFromString("");
            ViewConfiguration.getScrollDefaultDelay();
            int i = afRDLog + 83;
            afDebugLog = i % 128;
            int i2 = i % 2;
        }

        static void valueOf() {
            values = new int[]{323477, -837362401, -1518965032, 1761212227, -1478818744, 1855273808, -1845241240, -1586645423, 2081753500, -1156207946, -933194515, 1757930608, -673555019, -1460093762, 1670218587, 382928275, 847721556, -1279575317};
            valueOf = (char) 7;
            AFInAppEventType = new char[]{13772, 13768, 13765, 13781, 13817, 13740, 13751, 13822, 13811, 13800, 13748, 13774, 13776, 13813, 13784, 13795, 13754, 13777, 13803, 13787, 13801, 13816, 13821, 13744, 13739, 13812, 13730, 13756, 13809, 13802, 13814, 13820, 13782, 13728, 13810, 13807, 13790, 13804, 13815, 13819, 13738, 13773, 13805, 13780, 13794, 13775, 13806, 13823, 13736};
        }

        public AFa1xSDK(Map<String, Object> map, Context context) {
            this.AFInAppEventParameterName = map;
            this.AFKeystoreWrapper = context;
            put(AFInAppEventParameterName(), AFInAppEventType());
        }

        private static StringBuilder values(String... strArr) throws Exception {
            char c;
            int i;
            ArrayList arrayList = new ArrayList();
            int length = strArr.length;
            for (int i2 = 0; i2 < 3; i2++) {
                arrayList.add(Integer.valueOf(strArr[i2].length()));
            }
            Collections.sort(arrayList);
            int intValue = ((Integer) arrayList.get(0)).intValue();
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (i3 < intValue) {
                int length2 = strArr.length;
                Integer num = null;
                int i4 = 0;
                while (true) {
                    if (!(i4 < 3)) {
                        break;
                    }
                    int i5 = afRDLog + 79;
                    afDebugLog = i5 % 128;
                    if (i5 % 2 == 0) {
                        i = strArr[i4].charAt(i3);
                        int i6 = 89 / 0;
                        c = i;
                        if (num == null) {
                            num = Integer.valueOf(i);
                            i4++;
                        }
                        i = c ^ num.intValue();
                        num = Integer.valueOf(i);
                        i4++;
                    } else {
                        char charAt = strArr[i4].charAt(i3);
                        if (num == null) {
                            i = charAt;
                            num = Integer.valueOf(i);
                            i4++;
                        } else {
                            c = charAt;
                            i = c ^ num.intValue();
                            num = Integer.valueOf(i);
                            i4++;
                        }
                    }
                }
                sb.append(Integer.toHexString(num.intValue()));
                i3++;
                int i7 = afDebugLog + 105;
                afRDLog = i7 % 128;
                int i8 = i7 % 2;
            }
            return sb;
        }

        private String AFInAppEventParameterName() {
            int i = afRDLog + 95;
            afDebugLog = i % 128;
            int i2 = i % 2;
            try {
                String num = Integer.toString(Build.VERSION.SDK_INT);
                Map<String, Object> map = this.AFInAppEventParameterName;
                Object[] objArr = new Object[1];
                AFInAppEventParameterName(new int[]{1778309776, -811727697, -2144580672, 291596461, -328504224, -511155222}, Drawable.resolveOpacity(0, 0) + 12, objArr);
                String obj = map.get(((String) objArr[0]).intern()).toString();
                Map<String, Object> map2 = this.AFInAppEventParameterName;
                Object[] objArr2 = new Object[1];
                AFInAppEventType((byte) ((Process.myPid() >> 22) + 95), "\u0017\u0007. 㙝", TextUtils.getCapsMode("", 0, 0) + 5, objArr2);
                String obj2 = map2.get(((String) objArr2[0]).intern()).toString();
                if ((obj2 == null ? '!' : (char) 28) != 28) {
                    int i3 = afRDLog + 57;
                    afDebugLog = i3 % 128;
                    int i4 = i3 % 2;
                    Object[] objArr3 = new Object[1];
                    AFInAppEventType((byte) (9 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), "-\u0001\u0000\u0010\u0005\u000f\u0001+", 8 - Color.argb(0, 0, 0, 0), objArr3);
                    obj2 = ((String) objArr3[0]).intern();
                }
                StringBuilder sb = new StringBuilder(obj);
                sb.reverse();
                StringBuilder values2 = values(num, obj2, sb.toString());
                int length = values2.length();
                if ((length <= 4 ? (char) 2 : '_') != 2) {
                    int i5 = afRDLog + 99;
                    afDebugLog = i5 % 128;
                    if (i5 % 2 == 0) {
                        values2.delete(3, length);
                    } else {
                        values2.delete(4, length);
                    }
                } else {
                    while (length < 4) {
                        length++;
                        values2.append('1');
                    }
                }
                Object[] objArr4 = new Object[1];
                AFInAppEventParameterName(new int[]{2088029896, 1668591072}, 3 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr4);
                values2.insert(0, ((String) objArr4[0]).intern());
                return values2.toString();
            } catch (Exception e) {
                Object[] objArr5 = new Object[1];
                AFInAppEventType((byte) (75 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "\u000f\u00170/\u0006*\u0013-\u0010\u0011 &\t\u001d*\f\u000f\u0017.\u001a,\f.\u0004\u000b\u0016\u0017\u000f!*\u001e\u0011!*\u0010\u0011+\u00070 ", 40 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr5);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e);
                StringBuilder sb2 = new StringBuilder();
                Object[] objArr6 = new Object[1];
                AFInAppEventType((byte) (38 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), " &\t\u001d*\f\u000f\u0017.\u001a,\f.\u0004\u000b\u0016\u0017\u000f!*\u001e\u0011!*\u0010\u0011+\u00070 \u0013,.\u0002+!+\u000b\u000b\u001b\u001e\u0013", 42 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr6);
                sb2.append(((String) objArr6[0]).intern());
                sb2.append(e);
                AFLogger.afRDLog(sb2.toString());
                Object[] objArr7 = new Object[1];
                AFInAppEventParameterName(new int[]{-1705480036, -41642021, -1744439853, -1046563467}, Process.getGidForName("") + 8, objArr7);
                return ((String) objArr7[0]).intern();
            }
        }

        private String AFInAppEventType() {
            String obj;
            int i;
            try {
                Map<String, Object> map = this.AFInAppEventParameterName;
                Object[] objArr = new Object[1];
                AFInAppEventParameterName(new int[]{1778309776, -811727697, -2144580672, 291596461, -328504224, -511155222}, Color.alpha(0) + 12, objArr);
                String obj2 = map.get(((String) objArr[0]).intern()).toString();
                Map<String, Object> map2 = this.AFInAppEventParameterName;
                Object[] objArr2 = new Object[1];
                AFInAppEventType((byte) (2 - (KeyEvent.getMaxKeyCode() >> 16)), "\u001d\n\r\u0010\u0004'($ \u000b\u001d).\u0004㘁", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 15, objArr2);
                String obj3 = map2.get(((String) objArr2[0]).intern()).toString();
                Object[] objArr3 = new Object[1];
                AFInAppEventParameterName(new int[]{-957037223, -48509119, -781409150, -1864855913}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 6, objArr3);
                String intern = ((String) objArr3[0]).intern();
                Object[] objArr4 = new Object[1];
                AFInAppEventType((byte) ((-16777094) - Color.rgb(0, 0, 0)), "\u0002\r\u0003\u000b㘪", MotionEvent.axisFromString("") + 6, objArr4);
                String replaceAll = intern.replaceAll(((String) objArr4[0]).intern(), "");
                StringBuilder sb = new StringBuilder();
                sb.append(obj2);
                sb.append(obj3);
                sb.append(replaceAll);
                String AFInAppEventParameterName = AFb1zSDK.AFInAppEventParameterName(sb.toString());
                StringBuilder sb2 = new StringBuilder("");
                sb2.append(AFInAppEventParameterName.substring(0, 16));
                obj = sb2.toString();
            } catch (Exception e) {
                Object[] objArr5 = new Object[1];
                AFInAppEventParameterName(new int[]{-416946030, 710826945, -721845652, -606805070, -656728386, -824473881, 2061236325, -373006266, -1963241931, 776244818, -1295737303, 1768028883, -1965365971, -1459769893, -1630881150, -1791863435, -1181216282, 1355290083, -1266044688, -1956450597}, 38 - (ViewConfiguration.getTouchSlop() >> 8), objArr5);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e);
                StringBuilder sb3 = new StringBuilder();
                Object[] objArr6 = new Object[1];
                AFInAppEventType((byte) (98 - Color.blue(0)), " &\t\u001d*\f\u000f\u0017.\u001a,\f.\u0004\u000b\u0016\u0017\u000f!*\u001e\u0011&(\u001c%,\u0013+\u00070 \u0013,.\u0002+!+\u000b\u000b\u001b\u001e\u0013", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 43, objArr6);
                sb3.append(((String) objArr6[0]).intern());
                sb3.append(e);
                AFLogger.afRDLog(sb3.toString());
                StringBuilder sb4 = new StringBuilder("");
                Object[] objArr7 = new Object[1];
                AFInAppEventParameterName(new int[]{-1151461714, 1565074594, -1850512278, 514834606, 1194055798, -1696618900, 1536878782, -1259306217, 1783200123, 1729847339}, 18 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr7);
                sb4.append(((String) objArr7[0]).intern());
                obj = sb4.toString();
            }
            String str = obj;
            try {
                Context context = this.AFKeystoreWrapper;
                Object[] objArr8 = new Object[1];
                AFInAppEventParameterName(new int[]{2044496534, 528388750, -1686629640, 1835117483, 1770770382, -1235532254, -714927166, 1500939199, -464379084, 560559935, 1727326430, -1030033190, -1619800523, 296789805, 1253235640, -1524000400, 193545974, -652606870, 828608735, -1376456997}, Color.alpha(0) + 37, objArr8);
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter(((String) objArr8[0]).intern()));
                int i2 = -2700;
                if (registerReceiver != null) {
                    int i3 = afDebugLog + 37;
                    afRDLog = i3 % 128;
                    if ((i3 % 2 != 0 ? 'Z' : ')') != 'Z') {
                        Object[] objArr9 = new Object[1];
                        AFInAppEventType((byte) (72 - ((byte) KeyEvent.getModifierMetaStateMask())), "/0$\u001f,\f.\u0004%\u0007㙈", Color.green(0) + 11, objArr9);
                        i2 = registerReceiver.getIntExtra(((String) objArr9[0]).intern(), -2700);
                    } else {
                        Object[] objArr10 = new Object[1];
                        AFInAppEventType((byte) (64 % ((byte) KeyEvent.getModifierMetaStateMask())), "/0$\u001f,\f.\u0004%\u0007㙈", 77 >>> Color.green(0), objArr10);
                        i2 = registerReceiver.getIntExtra(((String) objArr10[0]).intern(), 27046);
                    }
                }
                String str2 = this.AFKeystoreWrapper.getApplicationInfo().nativeLibraryDir;
                if (str2 != null) {
                    int i4 = afDebugLog + 33;
                    afRDLog = i4 % 128;
                    int i5 = i4 % 2;
                    Object[] objArr11 = new Object[1];
                    AFInAppEventType((byte) (((Process.getThreadPriority(0) + 20) >> 6) + 18), "/\u0017㖾", View.getDefaultSize(0, 0) + 3, objArr11);
                    if ((str2.contains(((String) objArr11[0]).intern()) ? 'M' : '_') == 'M') {
                        int i6 = afDebugLog;
                        int i7 = i6 + 115;
                        afRDLog = i7 % 128;
                        int i8 = i7 % 2;
                        int i9 = i6 + 45;
                        afRDLog = i9 % 128;
                        int i10 = i9 % 2;
                        i = 1;
                        Context context2 = this.AFKeystoreWrapper;
                        Object[] objArr12 = new Object[1];
                        AFInAppEventParameterName(new int[]{1742378786, 1923556584, -1407937301, 133347245}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 6, objArr12);
                        int size = ((SensorManager) context2.getSystemService(((String) objArr12[0]).intern())).getSensorList(-1).size();
                        StringBuilder sb5 = new StringBuilder();
                        Object[] objArr13 = new Object[1];
                        AFInAppEventParameterName(new int[]{1796820622, 951799376}, 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr13);
                        sb5.append(((String) objArr13[0]).intern());
                        sb5.append(i2);
                        Object[] objArr14 = new Object[1];
                        AFInAppEventType((byte) (66 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u00170", 1 - MotionEvent.axisFromString(""), objArr14);
                        sb5.append(((String) objArr14[0]).intern());
                        sb5.append(i);
                        Object[] objArr15 = new Object[1];
                        AFInAppEventType((byte) (AndroidCharacter.getMirror('0') + '\r'), "\"\u001b", Color.rgb(0, 0, 0) + 16777218, objArr15);
                        sb5.append(((String) objArr15[0]).intern());
                        sb5.append(size);
                        Object[] objArr16 = new Object[1];
                        AFInAppEventType((byte) (Color.argb(0, 0, 0, 0) + 125), "\u0016\"", 1 - MotionEvent.axisFromString(""), objArr16);
                        sb5.append(((String) objArr16[0]).intern());
                        sb5.append(this.AFInAppEventParameterName.size());
                        String obj4 = sb5.toString();
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(str);
                        sb6.append(AFa1ySDK.values(obj4));
                        return sb6.toString();
                    }
                }
                i = 0;
                Context context22 = this.AFKeystoreWrapper;
                Object[] objArr122 = new Object[1];
                AFInAppEventParameterName(new int[]{1742378786, 1923556584, -1407937301, 133347245}, (ViewConfiguration.getFadingEdgeLength() >> 16) + 6, objArr122);
                int size2 = ((SensorManager) context22.getSystemService(((String) objArr122[0]).intern())).getSensorList(-1).size();
                StringBuilder sb52 = new StringBuilder();
                Object[] objArr132 = new Object[1];
                AFInAppEventParameterName(new int[]{1796820622, 951799376}, 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr132);
                sb52.append(((String) objArr132[0]).intern());
                sb52.append(i2);
                Object[] objArr142 = new Object[1];
                AFInAppEventType((byte) (66 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u00170", 1 - MotionEvent.axisFromString(""), objArr142);
                sb52.append(((String) objArr142[0]).intern());
                sb52.append(i);
                Object[] objArr152 = new Object[1];
                AFInAppEventType((byte) (AndroidCharacter.getMirror('0') + '\r'), "\"\u001b", Color.rgb(0, 0, 0) + 16777218, objArr152);
                sb52.append(((String) objArr152[0]).intern());
                sb52.append(size2);
                Object[] objArr162 = new Object[1];
                AFInAppEventType((byte) (Color.argb(0, 0, 0, 0) + 125), "\u0016\"", 1 - MotionEvent.axisFromString(""), objArr162);
                sb52.append(((String) objArr162[0]).intern());
                sb52.append(this.AFInAppEventParameterName.size());
                String obj42 = sb52.toString();
                StringBuilder sb62 = new StringBuilder();
                sb62.append(str);
                sb62.append(AFa1ySDK.values(obj42));
                return sb62.toString();
            } catch (Exception e2) {
                Object[] objArr17 = new Object[1];
                AFInAppEventType((byte) (TextUtils.getCapsMode("", 0, 0) + 24), "\u001a+*\u0004*\u0006% (*\u0013,㘀㘀\u0007\n", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 16, objArr17);
                AFLogger.afErrorLogForExcManagerOnly(((String) objArr17[0]).intern(), e2);
                StringBuilder sb7 = new StringBuilder();
                Object[] objArr18 = new Object[1];
                AFInAppEventType((byte) (98 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), " &\t\u001d*\f\u000f\u0017.\u001a,\f.\u0004\u000b\u0016\u0017\u000f!*\u001e\u0011&(\u001c%,\u0013+\u00070 \u0013,.\u0002+!+\u000b\u000b\u001b\u001e\u0013", 44 - Color.argb(0, 0, 0, 0), objArr18);
                sb7.append(((String) objArr18[0]).intern());
                sb7.append(e2);
                AFLogger.afRDLog(sb7.toString());
                StringBuilder sb8 = new StringBuilder();
                sb8.append(str);
                Object[] objArr19 = new Object[1];
                AFInAppEventType((byte) (Gravity.getAbsoluteGravity(0, 0) + 15), "!&\u0013'\u0011\u0019\u001f\u0016\"+.\u0006 0('", '@' - AndroidCharacter.getMirror('0'), objArr19);
                sb8.append(((String) objArr19[0]).intern());
                return sb8.toString();
            }
        }

        /* loaded from: classes4.dex */
        public static class AFa1ySDK {
            private static int AFInAppEventParameterName = 78;
            private static int AFInAppEventType = 1;
            private static int valueOf;

            public static String values(String str) throws Exception {
                int i = valueOf + 67;
                AFInAppEventType = i % 128;
                boolean z = i % 2 != 0;
                byte[] AFInAppEventType2 = AFInAppEventType(str);
                if (!z) {
                    int i2 = 28 / 0;
                    return AFKeystoreWrapper(AFInAppEventParameterName(AFInAppEventType2));
                }
                return AFKeystoreWrapper(AFInAppEventParameterName(AFInAppEventType2));
            }

            private static byte[] AFInAppEventType(String str) throws Exception {
                int i = valueOf + 43;
                AFInAppEventType = i % 128;
                int i2 = i % 2;
                byte[] bytes = str.getBytes(Charset.defaultCharset());
                int i3 = valueOf + 57;
                AFInAppEventType = i3 % 128;
                if ((i3 % 2 == 0 ? '`' : (char) 7) == 7) {
                    return bytes;
                }
                throw null;
            }

            private static byte[] AFInAppEventParameterName(byte[] bArr) throws Exception {
                int i = valueOf + 117;
                AFInAppEventType = i % 128;
                int i2 = i % 2;
                int i3 = 0;
                while (true) {
                    if ((i3 < bArr.length ? '\'' : 'A') == 'A') {
                        return bArr;
                    }
                    int i4 = AFInAppEventType + 59;
                    valueOf = i4 % 128;
                    int i5 = i4 % 2;
                    bArr[i3] = (byte) (bArr[i3] ^ ((i3 % 2) + 42));
                    i3++;
                }
            }

            private static String AFKeystoreWrapper(byte[] bArr) throws Exception {
                StringBuilder sb = new StringBuilder();
                int length = bArr.length;
                int i = valueOf + 125;
                AFInAppEventType = i % 128;
                int i2 = i % 2;
                int i3 = 0;
                while (true) {
                    if ((i3 < length ? '[' : ']') != '[') {
                        return sb.toString();
                    }
                    String hexString = Integer.toHexString(bArr[i3]);
                    if (hexString.length() == 1) {
                        StringBuilder sb2 = new StringBuilder();
                        Object[] objArr = new Object[1];
                        AFInAppEventParameterName(false, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 125, "\u0000", -TextUtils.lastIndexOf("", '0', 0), 1 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
                        sb2.append(((String) objArr[0]).intern());
                        sb2.append(hexString);
                        hexString = sb2.toString();
                        int i4 = valueOf + 41;
                        AFInAppEventType = i4 % 128;
                        int i5 = i4 % 2;
                    }
                    sb.append(hexString);
                    i3++;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
                r8 = r8;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private static void AFInAppEventParameterName(boolean r6, int r7, java.lang.String r8, int r9, int r10, java.lang.Object[] r11) {
                /*
                    if (r8 == 0) goto L6
                    char[] r8 = r8.toCharArray()
                L6:
                    char[] r8 = (char[]) r8
                    java.lang.Object r0 = com.appsflyer.internal.AFg1lSDK.valueOf
                    monitor-enter(r0)
                    char[] r1 = new char[r9]     // Catch: java.lang.Throwable -> L75
                    r2 = 0
                    com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper = r2     // Catch: java.lang.Throwable -> L75
                L10:
                    int r3 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    if (r3 >= r9) goto L33
                    int r3 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    char r3 = r8[r3]     // Catch: java.lang.Throwable -> L75
                    com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName = r3     // Catch: java.lang.Throwable -> L75
                    int r3 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    int r4 = com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L75
                    int r4 = r4 + r7
                    char r4 = (char) r4     // Catch: java.lang.Throwable -> L75
                    r1[r3] = r4     // Catch: java.lang.Throwable -> L75
                    int r3 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    char r4 = r1[r3]     // Catch: java.lang.Throwable -> L75
                    int r5 = com.appsflyer.internal.AFb1eSDK.AFa1xSDK.AFa1ySDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L75
                    int r4 = r4 - r5
                    char r4 = (char) r4     // Catch: java.lang.Throwable -> L75
                    r1[r3] = r4     // Catch: java.lang.Throwable -> L75
                    int r3 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    int r3 = r3 + 1
                    com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper = r3     // Catch: java.lang.Throwable -> L75
                    goto L10
                L33:
                    if (r10 <= 0) goto L4e
                    com.appsflyer.internal.AFg1lSDK.AFInAppEventType = r10     // Catch: java.lang.Throwable -> L75
                    char[] r7 = new char[r9]     // Catch: java.lang.Throwable -> L75
                    java.lang.System.arraycopy(r1, r2, r7, r2, r9)     // Catch: java.lang.Throwable -> L75
                    int r8 = com.appsflyer.internal.AFg1lSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L75
                    int r8 = r9 - r8
                    int r10 = com.appsflyer.internal.AFg1lSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L75
                    java.lang.System.arraycopy(r7, r2, r1, r8, r10)     // Catch: java.lang.Throwable -> L75
                    int r8 = com.appsflyer.internal.AFg1lSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L75
                    int r10 = com.appsflyer.internal.AFg1lSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L75
                    int r10 = r9 - r10
                    java.lang.System.arraycopy(r7, r8, r1, r2, r10)     // Catch: java.lang.Throwable -> L75
                L4e:
                    if (r6 == 0) goto L6c
                    char[] r6 = new char[r9]     // Catch: java.lang.Throwable -> L75
                    com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper = r2     // Catch: java.lang.Throwable -> L75
                L54:
                    int r7 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    if (r7 >= r9) goto L6b
                    int r7 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    int r8 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    int r8 = r9 - r8
                    int r8 = r8 + (-1)
                    char r8 = r1[r8]     // Catch: java.lang.Throwable -> L75
                    r6[r7] = r8     // Catch: java.lang.Throwable -> L75
                    int r7 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L75
                    int r7 = r7 + 1
                    com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper = r7     // Catch: java.lang.Throwable -> L75
                    goto L54
                L6b:
                    r1 = r6
                L6c:
                    java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L75
                    r6.<init>(r1)     // Catch: java.lang.Throwable -> L75
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L75
                    r11[r2] = r6
                    return
                L75:
                    r6 = move-exception
                    monitor-exit(r0)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1eSDK.AFa1xSDK.AFa1ySDK.AFInAppEventParameterName(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
            }
        }

        private static void AFInAppEventParameterName(int[] iArr, int i, Object[] objArr) {
            String str;
            synchronized (AFg1jSDK.values) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) values.clone();
                AFg1jSDK.AFKeystoreWrapper = 0;
                while (AFg1jSDK.AFKeystoreWrapper < iArr.length) {
                    cArr[0] = (char) (iArr[AFg1jSDK.AFKeystoreWrapper] >> 16);
                    cArr[1] = (char) iArr[AFg1jSDK.AFKeystoreWrapper];
                    cArr[2] = (char) (iArr[AFg1jSDK.AFKeystoreWrapper + 1] >> 16);
                    cArr[3] = (char) iArr[AFg1jSDK.AFKeystoreWrapper + 1];
                    AFg1jSDK.valueOf = (cArr[0] << 16) + cArr[1];
                    AFg1jSDK.AFInAppEventType = (cArr[2] << 16) + cArr[3];
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    for (int i2 = 0; i2 < 16; i2++) {
                        int i3 = AFg1jSDK.valueOf ^ iArr2[i2];
                        AFg1jSDK.valueOf = i3;
                        AFg1jSDK.AFInAppEventType = AFg1jSDK.AFInAppEventParameterName(i3) ^ AFg1jSDK.AFInAppEventType;
                        int i4 = AFg1jSDK.valueOf;
                        AFg1jSDK.valueOf = AFg1jSDK.AFInAppEventType;
                        AFg1jSDK.AFInAppEventType = i4;
                    }
                    int i5 = AFg1jSDK.valueOf;
                    AFg1jSDK.valueOf = AFg1jSDK.AFInAppEventType;
                    AFg1jSDK.AFInAppEventType = i5;
                    AFg1jSDK.AFInAppEventType = i5 ^ iArr2[16];
                    AFg1jSDK.valueOf ^= iArr2[17];
                    int i6 = AFg1jSDK.valueOf;
                    int i7 = AFg1jSDK.AFInAppEventType;
                    cArr[0] = (char) (AFg1jSDK.valueOf >>> 16);
                    cArr[1] = (char) AFg1jSDK.valueOf;
                    cArr[2] = (char) (AFg1jSDK.AFInAppEventType >>> 16);
                    cArr[3] = (char) AFg1jSDK.AFInAppEventType;
                    AFg1jSDK.AFInAppEventParameterName(iArr2);
                    cArr2[AFg1jSDK.AFKeystoreWrapper << 1] = cArr[0];
                    cArr2[(AFg1jSDK.AFKeystoreWrapper << 1) + 1] = cArr[1];
                    cArr2[(AFg1jSDK.AFKeystoreWrapper << 1) + 2] = cArr[2];
                    cArr2[(AFg1jSDK.AFKeystoreWrapper << 1) + 3] = cArr[3];
                    AFg1jSDK.AFKeystoreWrapper += 2;
                }
                str = new String(cArr2, 0, i);
            }
            objArr[0] = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
            r11 = r11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static void AFInAppEventType(byte r10, java.lang.String r11, int r12, java.lang.Object[] r13) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1eSDK.AFa1xSDK.AFInAppEventType(byte, java.lang.String, int, java.lang.Object[]):void");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r11 = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void valueOf(char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.Object[] r13) {
        /*
            if (r11 == 0) goto L6
            char[] r11 = r11.toCharArray()
        L6:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto Le
            char[] r10 = r10.toCharArray()
        Le:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L16
            char[] r9 = r9.toCharArray()
        L16:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.appsflyer.internal.AFg1pSDK.valueOf
            monitor-enter(r0)
            java.lang.Object r10 = r10.clone()     // Catch: java.lang.Throwable -> L94
            char[] r10 = (char[]) r10     // Catch: java.lang.Throwable -> L94
            java.lang.Object r9 = r9.clone()     // Catch: java.lang.Throwable -> L94
            char[] r9 = (char[]) r9     // Catch: java.lang.Throwable -> L94
            r1 = 0
            char r2 = r10[r1]     // Catch: java.lang.Throwable -> L94
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch: java.lang.Throwable -> L94
            r10[r1] = r8     // Catch: java.lang.Throwable -> L94
            r8 = 2
            char r2 = r9[r8]     // Catch: java.lang.Throwable -> L94
            char r12 = (char) r12     // Catch: java.lang.Throwable -> L94
            int r2 = r2 + r12
            char r12 = (char) r2     // Catch: java.lang.Throwable -> L94
            r9[r8] = r12     // Catch: java.lang.Throwable -> L94
            int r12 = r11.length     // Catch: java.lang.Throwable -> L94
            char[] r2 = new char[r12]     // Catch: java.lang.Throwable -> L94
            com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName = r1     // Catch: java.lang.Throwable -> L94
        L3b:
            int r3 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            if (r3 >= r12) goto L8b
            int r3 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            int r3 = r3 + r8
            int r3 = r3 % 4
            int r4 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            int r4 = r4 + 3
            int r4 = r4 % 4
            int r5 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            int r5 = r5 % 4
            char r5 = r10[r5]     // Catch: java.lang.Throwable -> L94
            int r5 = r5 * 32718
            char r6 = r9[r3]     // Catch: java.lang.Throwable -> L94
            int r5 = r5 + r6
            r6 = 65535(0xffff, float:9.1834E-41)
            int r5 = r5 % r6
            char r5 = (char) r5     // Catch: java.lang.Throwable -> L94
            com.appsflyer.internal.AFg1pSDK.AFInAppEventType = r5     // Catch: java.lang.Throwable -> L94
            char r5 = r10[r4]     // Catch: java.lang.Throwable -> L94
            int r5 = r5 * 32718
            char r3 = r9[r3]     // Catch: java.lang.Throwable -> L94
            int r5 = r5 + r3
            int r5 = r5 / r6
            char r3 = (char) r5     // Catch: java.lang.Throwable -> L94
            r9[r4] = r3     // Catch: java.lang.Throwable -> L94
            char r3 = com.appsflyer.internal.AFg1pSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L94
            r10[r4] = r3     // Catch: java.lang.Throwable -> L94
            int r3 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            int r5 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            char r5 = r11[r5]     // Catch: java.lang.Throwable -> L94
            char r4 = r10[r4]     // Catch: java.lang.Throwable -> L94
            r4 = r4 ^ r5
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L94
            long r6 = com.appsflyer.internal.AFb1eSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            long r4 = r4 ^ r6
            int r6 = com.appsflyer.internal.AFb1eSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L94
            long r6 = (long) r6     // Catch: java.lang.Throwable -> L94
            long r4 = r4 ^ r6
            char r6 = com.appsflyer.internal.AFb1eSDK.AFKeystoreWrapper     // Catch: java.lang.Throwable -> L94
            long r6 = (long) r6     // Catch: java.lang.Throwable -> L94
            long r4 = r4 ^ r6
            int r4 = (int) r4     // Catch: java.lang.Throwable -> L94
            char r4 = (char) r4     // Catch: java.lang.Throwable -> L94
            r2[r3] = r4     // Catch: java.lang.Throwable -> L94
            int r3 = com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName     // Catch: java.lang.Throwable -> L94
            int r3 = r3 + 1
            com.appsflyer.internal.AFg1pSDK.AFInAppEventParameterName = r3     // Catch: java.lang.Throwable -> L94
            goto L3b
        L8b:
            java.lang.String r8 = new java.lang.String     // Catch: java.lang.Throwable -> L94
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L94
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L94
            r13[r1] = r8
            return
        L94:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1eSDK.valueOf(char, java.lang.String, java.lang.String, java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r13 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void AFInAppEventParameterName(java.lang.String r13, int r14, java.lang.Object[] r15) {
        /*
            if (r13 == 0) goto L6
            char[] r13 = r13.toCharArray()
        L6:
            char[] r13 = (char[]) r13
            java.lang.Object r0 = com.appsflyer.internal.AFg1kSDK.AFKeystoreWrapper
            monitor-enter(r0)
            int r1 = r13.length     // Catch: java.lang.Throwable -> L7a
            char[] r1 = new char[r1]     // Catch: java.lang.Throwable -> L7a
            r2 = 0
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r2     // Catch: java.lang.Throwable -> L7a
            r3 = 2
            char[] r4 = new char[r3]     // Catch: java.lang.Throwable -> L7a
        L14:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r6 = r13.length     // Catch: java.lang.Throwable -> L7a
            if (r5 >= r6) goto L71
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r5     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            r6 = 1
            int r5 = r5 + r6
            char r5 = r13[r5]     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r5     // Catch: java.lang.Throwable -> L7a
            r5 = 58224(0xe370, float:8.1589E-41)
            r7 = r2
        L2b:
            r8 = 16
            if (r7 >= r8) goto L5e
            char r8 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            char r9 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            int r10 = r9 + r5
            int r11 = r9 << 4
            char r12 = com.appsflyer.internal.AFb1eSDK.afInfoLog     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r11 = r9 >>> 5
            char r12 = com.appsflyer.internal.AFb1eSDK.afDebugLog     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 - r10
            char r8 = (char) r8     // Catch: java.lang.Throwable -> L7a
            r4[r6] = r8     // Catch: java.lang.Throwable -> L7a
            int r10 = r8 + r5
            int r11 = r8 << 4
            char r12 = com.appsflyer.internal.AFb1eSDK.values     // Catch: java.lang.Throwable -> L7a
            int r11 = r11 + r12
            r10 = r10 ^ r11
            int r8 = r8 >>> 5
            char r11 = com.appsflyer.internal.AFb1eSDK.valueOf     // Catch: java.lang.Throwable -> L7a
            int r8 = r8 + r11
            r8 = r8 ^ r10
            int r9 = r9 - r8
            char r8 = (char) r9     // Catch: java.lang.Throwable -> L7a
            r4[r2] = r8     // Catch: java.lang.Throwable -> L7a
            r8 = 40503(0x9e37, float:5.6757E-41)
            int r5 = r5 - r8
            int r7 = r7 + 1
            goto L2b
        L5e:
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            char r7 = r4[r2]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r7     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r6
            char r6 = r4[r6]     // Catch: java.lang.Throwable -> L7a
            r1[r5] = r6     // Catch: java.lang.Throwable -> L7a
            int r5 = com.appsflyer.internal.AFg1kSDK.AFInAppEventType     // Catch: java.lang.Throwable -> L7a
            int r5 = r5 + r3
            com.appsflyer.internal.AFg1kSDK.AFInAppEventType = r5     // Catch: java.lang.Throwable -> L7a
            goto L14
        L71:
            java.lang.String r13 = new java.lang.String     // Catch: java.lang.Throwable -> L7a
            r13.<init>(r1, r2, r14)     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7a
            r15[r2] = r13
            return
        L7a:
            r13 = move-exception
            monitor-exit(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFb1eSDK.AFInAppEventParameterName(java.lang.String, int, java.lang.Object[]):void");
    }
}
