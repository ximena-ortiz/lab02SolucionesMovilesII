package w0;

import J0.k;
import J0.m;
import M0.AbstractC0054d;
import M0.C0060j;
import M0.C0062l;
import M0.C0063m;
import M0.C0064n;
import N0.C0076h;
import Q1.C0094k;
import Q1.G;
import Q1.r;
import W0.z;
import Z0.o;
import a.AbstractC0221a;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.internal.maps.zzi;
import com.google.firebase.auth.FirebaseAuth;
import com.google.protobuf.F0;
import e0.AbstractC0544h;
import e0.C0542f;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import n1.A0;
import n1.C0653d;
import n1.H0;
import n1.J;
import o0.BinderC0690b;
import p0.AbstractC0708h;
import p0.C0706f;
import x0.C0833e;
import y.V;
import y0.C0869b;
import z1.C0901b;
/* renamed from: w0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0822g {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f5916a = false;

    /* renamed from: b  reason: collision with root package name */
    public static int f5917b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static long f5918c;
    public static Method d;

    /* renamed from: e  reason: collision with root package name */
    public static Method f5919e;

    /* renamed from: f  reason: collision with root package name */
    public static Method f5920f;

    /* renamed from: g  reason: collision with root package name */
    public static Context f5921g;

    /* renamed from: h  reason: collision with root package name */
    public static C0833e f5922h;

    /* renamed from: i  reason: collision with root package name */
    public static zzi f5923i;

    public static void A(Parcel parcel, int i3, Long l3) {
        if (l3 == null) {
            return;
        }
        N(parcel, i3, 8);
        parcel.writeLong(l3.longValue());
    }

    public static void B(Parcel parcel, int i3, Parcelable parcelable, int i4, boolean z3) {
        if (parcelable == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcelable.writeToParcel(parcel, i4);
        L(H2, parcel);
    }

    public static void C(Parcel parcel, int i3, String str, boolean z3) {
        if (str == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeString(str);
        L(H2, parcel);
    }

    public static void D(Parcel parcel, int i3, String[] strArr, boolean z3) {
        if (strArr == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeStringArray(strArr);
        L(H2, parcel);
    }

    public static void E(Parcel parcel, int i3, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeStringList(arrayList);
        L(H2, parcel);
    }

    public static void F(Parcel parcel, int i3, Parcelable[] parcelableArr, int i4) {
        if (parcelableArr == null) {
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i4);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        L(H2, parcel);
    }

    public static void G(Parcel parcel, int i3, List list, boolean z3) {
        if (list == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i4 = 0; i4 < size; i4++) {
            Parcelable parcelable = (Parcelable) list.get(i4);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        L(H2, parcel);
    }

    public static int H(int i3, Parcel parcel) {
        parcel.writeInt(i3 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static Status I(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499, null, null, null);
        }
        String[] split = str.split(":", 2);
        split[0] = split[0].trim();
        if (split.length > 1 && (str2 = split[1]) != null) {
            split[1] = str2.trim();
        }
        List asList = Arrays.asList(split);
        if (asList.size() > 1) {
            return J((String) asList.get(0), (String) asList.get(1));
        }
        return J((String) asList.get(0), null);
    }

    public static Status J(String str, String str2) {
        int i3;
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -2130504259:
                if (str.equals("USER_CANCELLED")) {
                    c3 = 0;
                    break;
                }
                break;
            case -2065866930:
                if (str.equals("INVALID_RECIPIENT_EMAIL")) {
                    c3 = 1;
                    break;
                }
                break;
            case -2014808264:
                if (str.equals("WEB_CONTEXT_ALREADY_PRESENTED")) {
                    c3 = 2;
                    break;
                }
                break;
            case -2005236790:
                if (str.equals("INTERNAL_SUCCESS_SIGN_OUT")) {
                    c3 = 3;
                    break;
                }
                break;
            case -2001169389:
                if (str.equals("INVALID_IDP_RESPONSE")) {
                    c3 = 4;
                    break;
                }
                break;
            case -1944433728:
                if (str.equals("DYNAMIC_LINK_NOT_ACTIVATED")) {
                    c3 = 5;
                    break;
                }
                break;
            case -1800638118:
                if (str.equals("QUOTA_EXCEEDED")) {
                    c3 = 6;
                    break;
                }
                break;
            case -1774756919:
                if (str.equals("WEB_NETWORK_REQUEST_FAILED")) {
                    c3 = 7;
                    break;
                }
                break;
            case -1699246888:
                if (str.equals("INVALID_RECAPTCHA_VERSION")) {
                    c3 = '\b';
                    break;
                }
                break;
            case -1603818979:
                if (str.equals("RECAPTCHA_NOT_ENABLED")) {
                    c3 = '\t';
                    break;
                }
                break;
            case -1587614300:
                if (str.equals("EXPIRED_OOB_CODE")) {
                    c3 = '\n';
                    break;
                }
                break;
            case -1584641425:
                if (str.equals("UNAUTHORIZED_DOMAIN")) {
                    c3 = 11;
                    break;
                }
                break;
            case -1583894766:
                if (str.equals("INVALID_OOB_CODE")) {
                    c3 = '\f';
                    break;
                }
                break;
            case -1458751677:
                if (str.equals("MISSING_EMAIL")) {
                    c3 = '\r';
                    break;
                }
                break;
            case -1421414571:
                if (str.equals("INVALID_CODE")) {
                    c3 = 14;
                    break;
                }
                break;
            case -1368998244:
                if (str.equals("INVALID_HOSTING_LINK_DOMAIN")) {
                    c3 = 15;
                    break;
                }
                break;
            case -1345867105:
                if (str.equals("TOKEN_EXPIRED")) {
                    c3 = 16;
                    break;
                }
                break;
            case -1340100504:
                if (str.equals("INVALID_TENANT_ID")) {
                    c3 = 17;
                    break;
                }
                break;
            case -1242922234:
                if (str.equals("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED")) {
                    c3 = 18;
                    break;
                }
                break;
            case -1232010689:
                if (str.equals("INVALID_SESSION_INFO")) {
                    c3 = 19;
                    break;
                }
                break;
            case -1202691903:
                if (str.equals("SECOND_FACTOR_EXISTS")) {
                    c3 = 20;
                    break;
                }
                break;
            case -1112393964:
                if (str.equals("INVALID_EMAIL")) {
                    c3 = 21;
                    break;
                }
                break;
            case -1063710844:
                if (str.equals("ADMIN_ONLY_OPERATION")) {
                    c3 = 22;
                    break;
                }
                break;
            case -974503964:
                if (str.equals("MISSING_OR_INVALID_NONCE")) {
                    c3 = 23;
                    break;
                }
                break;
            case -863830559:
                if (str.equals("INVALID_CERT_HASH")) {
                    c3 = 24;
                    break;
                }
                break;
            case -828507413:
                if (str.equals("NO_SUCH_PROVIDER")) {
                    c3 = 25;
                    break;
                }
                break;
            case -749743758:
                if (str.equals("MFA_ENROLLMENT_NOT_FOUND")) {
                    c3 = 26;
                    break;
                }
                break;
            case -736207500:
                if (str.equals("MISSING_PASSWORD")) {
                    c3 = 27;
                    break;
                }
                break;
            case -646022241:
                if (str.equals("CREDENTIAL_TOO_OLD_LOGIN_AGAIN")) {
                    c3 = 28;
                    break;
                }
                break;
            case -595928767:
                if (str.equals("TIMEOUT")) {
                    c3 = 29;
                    break;
                }
                break;
            case -505579581:
                if (str.equals("INVALID_REQ_TYPE")) {
                    c3 = 30;
                    break;
                }
                break;
            case -406804866:
                if (str.equals("INVALID_LOGIN_CREDENTIALS")) {
                    c3 = 31;
                    break;
                }
                break;
            case -380728810:
                if (str.equals("INVALID_RECAPTCHA_ACTION")) {
                    c3 = ' ';
                    break;
                }
                break;
            case -333672188:
                if (str.equals("OPERATION_NOT_ALLOWED")) {
                    c3 = '!';
                    break;
                }
                break;
            case -294485423:
                if (str.equals("WEB_INTERNAL_ERROR")) {
                    c3 = '\"';
                    break;
                }
                break;
            case -217128228:
                if (str.equals("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                    c3 = '#';
                    break;
                }
                break;
            case -122667194:
                if (str.equals("MISSING_MFA_ENROLLMENT_ID")) {
                    c3 = '$';
                    break;
                }
                break;
            case -75433118:
                if (str.equals("USER_NOT_FOUND")) {
                    c3 = '%';
                    break;
                }
                break;
            case -52772551:
                if (str.equals("CAPTCHA_CHECK_FAILED")) {
                    c3 = '&';
                    break;
                }
                break;
            case -40686718:
                if (str.equals("WEAK_PASSWORD")) {
                    c3 = '\'';
                    break;
                }
                break;
            case 15352275:
                if (str.equals("EMAIL_NOT_FOUND")) {
                    c3 = '(';
                    break;
                }
                break;
            case 210308040:
                if (str.equals("UNSUPPORTED_FIRST_FACTOR")) {
                    c3 = ')';
                    break;
                }
                break;
            case 269327773:
                if (str.equals("INVALID_SENDER")) {
                    c3 = '*';
                    break;
                }
                break;
            case 278802867:
                if (str.equals("MISSING_PHONE_NUMBER")) {
                    c3 = '+';
                    break;
                }
                break;
            case 408411681:
                if (str.equals("INVALID_DYNAMIC_LINK_DOMAIN")) {
                    c3 = ',';
                    break;
                }
                break;
            case 423563023:
                if (str.equals("MISSING_MFA_PENDING_CREDENTIAL")) {
                    c3 = '-';
                    break;
                }
                break;
            case 429251986:
                if (str.equals("UNSUPPORTED_PASSTHROUGH_OPERATION")) {
                    c3 = '.';
                    break;
                }
                break;
            case 483847807:
                if (str.equals("EMAIL_EXISTS")) {
                    c3 = '/';
                    break;
                }
                break;
            case 491979549:
                if (str.equals("INVALID_ID_TOKEN")) {
                    c3 = '0';
                    break;
                }
                break;
            case 492072102:
                if (str.equals("WEB_STORAGE_UNSUPPORTED")) {
                    c3 = '1';
                    break;
                }
                break;
            case 492515765:
                if (str.equals("MISSING_CLIENT_TYPE")) {
                    c3 = '2';
                    break;
                }
                break;
            case 530628231:
                if (str.equals("MISSING_RECAPTCHA_VERSION")) {
                    c3 = '3';
                    break;
                }
                break;
            case 542728406:
                if (str.equals("PASSWORD_LOGIN_DISABLED")) {
                    c3 = '4';
                    break;
                }
                break;
            case 582457886:
                if (str.equals("UNVERIFIED_EMAIL")) {
                    c3 = '5';
                    break;
                }
                break;
            case 605031096:
                if (str.equals("REJECTED_CREDENTIAL")) {
                    c3 = '6';
                    break;
                }
                break;
            case 745638750:
                if (str.equals("INVALID_MFA_PENDING_CREDENTIAL")) {
                    c3 = '7';
                    break;
                }
                break;
            case 786916712:
                if (str.equals("INVALID_VERIFICATION_PROOF")) {
                    c3 = '8';
                    break;
                }
                break;
            case 799258561:
                if (str.equals("INVALID_PROVIDER_ID")) {
                    c3 = '9';
                    break;
                }
                break;
            case 819646646:
                if (str.equals("CREDENTIAL_MISMATCH")) {
                    c3 = ':';
                    break;
                }
                break;
            case 844240628:
                if (str.equals("WEB_CONTEXT_CANCELED")) {
                    c3 = ';';
                    break;
                }
                break;
            case 886186878:
                if (str.equals("REQUIRES_SECOND_FACTOR_AUTH")) {
                    c3 = '<';
                    break;
                }
                break;
            case 895302372:
                if (str.equals("MISSING_CLIENT_IDENTIFIER")) {
                    c3 = '=';
                    break;
                }
                break;
            case 922685102:
                if (str.equals("INVALID_MESSAGE_PAYLOAD")) {
                    c3 = '>';
                    break;
                }
                break;
            case 989000548:
                if (str.equals("RESET_PASSWORD_EXCEED_LIMIT")) {
                    c3 = '?';
                    break;
                }
                break;
            case 1034932393:
                if (str.equals("INVALID_PENDING_TOKEN")) {
                    c3 = '@';
                    break;
                }
                break;
            case 1072360691:
                if (str.equals("INVALID_CUSTOM_TOKEN")) {
                    c3 = 'A';
                    break;
                }
                break;
            case 1094975491:
                if (str.equals("INVALID_PASSWORD")) {
                    c3 = 'B';
                    break;
                }
                break;
            case 1107081238:
                if (str.equals("<<Network Error>>")) {
                    c3 = 'C';
                    break;
                }
                break;
            case 1113992697:
                if (str.equals("INVALID_RECAPTCHA_TOKEN")) {
                    c3 = 'D';
                    break;
                }
                break;
            case 1141576252:
                if (str.equals("SESSION_EXPIRED")) {
                    c3 = 'E';
                    break;
                }
                break;
            case 1199811910:
                if (str.equals("MISSING_CODE")) {
                    c3 = 'F';
                    break;
                }
                break;
            case 1226505451:
                if (str.equals("FEDERATED_USER_ID_ALREADY_LINKED")) {
                    c3 = 'G';
                    break;
                }
                break;
            case 1308491624:
                if (str.equals("MISSING_RECAPTCHA_TOKEN")) {
                    c3 = 'H';
                    break;
                }
                break;
            case 1388786705:
                if (str.equals("INVALID_IDENTIFIER")) {
                    c3 = 'I';
                    break;
                }
                break;
            case 1433767024:
                if (str.equals("USER_DISABLED")) {
                    c3 = 'J';
                    break;
                }
                break;
            case 1442968770:
                if (str.equals("INVALID_PHONE_NUMBER")) {
                    c3 = 'K';
                    break;
                }
                break;
            case 1494923453:
                if (str.equals("INVALID_APP_CREDENTIAL")) {
                    c3 = 'L';
                    break;
                }
                break;
            case 1497901284:
                if (str.equals("TOO_MANY_ATTEMPTS_TRY_LATER")) {
                    c3 = 'M';
                    break;
                }
                break;
            case 1803454477:
                if (str.equals("MISSING_CONTINUE_URI")) {
                    c3 = 'N';
                    break;
                }
                break;
            case 1898790704:
                if (str.equals("MISSING_SESSION_INFO")) {
                    c3 = 'O';
                    break;
                }
                break;
            case 2063209097:
                if (str.equals("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                    c3 = 'P';
                    break;
                }
                break;
            case 2082564316:
                if (str.equals("UNSUPPORTED_TENANT_OPERATION")) {
                    c3 = 'Q';
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                i3 = 18001;
                break;
            case 1:
                i3 = 17033;
                break;
            case 2:
                i3 = 17057;
                break;
            case 3:
                i3 = 17091;
                break;
            case 4:
            case 31:
            case '@':
                i3 = 17004;
                break;
            case 5:
                i3 = 17068;
                break;
            case 6:
                i3 = 17052;
                break;
            case 7:
                i3 = 17061;
                break;
            case '\b':
                i3 = 17206;
                break;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                i3 = 17200;
                break;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                i3 = 17029;
                break;
            case 11:
                i3 = 17038;
                break;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                i3 = 17030;
                break;
            case '\r':
                i3 = 17034;
                break;
            case 14:
                i3 = 17044;
                break;
            case 15:
                i3 = 17214;
                break;
            case 16:
                i3 = 17021;
                break;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                i3 = 17079;
                break;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                i3 = 18002;
                break;
            case 19:
                i3 = 17046;
                break;
            case 20:
                i3 = 17087;
                break;
            case 21:
            case 'I':
                i3 = 17008;
                break;
            case 22:
                i3 = 17085;
                break;
            case 23:
                i3 = 17094;
                break;
            case 24:
                i3 = 17064;
                break;
            case 25:
                i3 = 17016;
                break;
            case 26:
                i3 = 17084;
                break;
            case 27:
                i3 = 17035;
                break;
            case 28:
                i3 = 17014;
                break;
            case 29:
            case 'C':
                i3 = 17020;
                break;
            case 30:
                i3 = 17207;
                break;
            case ' ':
                i3 = 17203;
                break;
            case '!':
            case '4':
                i3 = 17006;
                break;
            case '\"':
                i3 = 17062;
                break;
            case '#':
                i3 = 17088;
                break;
            case '$':
                i3 = 17082;
                break;
            case '%':
            case '(':
                i3 = 17011;
                break;
            case '&':
                i3 = 17056;
                break;
            case '\'':
                i3 = 17026;
                break;
            case ')':
                i3 = 17089;
                break;
            case '*':
                i3 = 17032;
                break;
            case '+':
                i3 = 17041;
                break;
            case ',':
                i3 = 17074;
                break;
            case '-':
                i3 = 17081;
                break;
            case '.':
                i3 = 17095;
                break;
            case '/':
                i3 = 17007;
                break;
            case '0':
                i3 = 17017;
                break;
            case '1':
                i3 = 17065;
                break;
            case '2':
                i3 = 17204;
                break;
            case '3':
                i3 = 17205;
                break;
            case '5':
                i3 = 17086;
                break;
            case '6':
                i3 = 17075;
                break;
            case '7':
                i3 = 17083;
                break;
            case '8':
                i3 = 17049;
                break;
            case '9':
                i3 = 17071;
                break;
            case ':':
                i3 = 17002;
                break;
            case ';':
                i3 = 17058;
                break;
            case '<':
                i3 = 17078;
                break;
            case '=':
                i3 = 17093;
                break;
            case '>':
                i3 = 17031;
                break;
            case '?':
            case 'M':
                i3 = 17010;
                break;
            case 'A':
                i3 = 17000;
                break;
            case 'B':
                i3 = 17009;
                break;
            case 'D':
                i3 = 17202;
                break;
            case 'E':
                i3 = 17051;
                break;
            case 'F':
                i3 = 17043;
                break;
            case 'G':
                i3 = 17025;
                break;
            case 'H':
                i3 = 17201;
                break;
            case 'J':
                i3 = 17005;
                break;
            case 'K':
                i3 = 17042;
                break;
            case 'L':
                i3 = 17028;
                break;
            case 'N':
                i3 = 17040;
                break;
            case 'O':
                i3 = 17045;
                break;
            case 'P':
                i3 = 17090;
                break;
            case 'Q':
                i3 = 17073;
                break;
            default:
                i3 = 17499;
                break;
        }
        if (i3 == 17499) {
            if (str2 != null) {
                return new Status(i3, z.g(str, ":", str2), null, null);
            }
            return new Status(i3, str, null, null);
        }
        return new Status(i3, str2, null, null);
    }

    public static C0833e K(Context context, int i3) {
        F.h(context);
        Log.d("g", "preferredRenderer: ".concat(z.t(i3)));
        C0833e c0833e = f5922h;
        if (c0833e == null) {
            AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
            int a3 = AbstractC0544h.a(context, 13400000);
            if (a3 == 0) {
                C0833e O2 = O(context, i3);
                f5922h = O2;
                try {
                    Parcel zzJ = O2.zzJ(9, O2.zza());
                    int readInt = zzJ.readInt();
                    zzJ.recycle();
                    if (readInt == 2) {
                        try {
                            C0833e c0833e2 = f5922h;
                            BinderC0690b binderC0690b = new BinderC0690b(M(context, i3));
                            Parcel zza = c0833e2.zza();
                            zzc.zze(zza, binderC0690b);
                            c0833e2.zzc(11, zza);
                        } catch (RemoteException e3) {
                            throw new RuntimeException(e3);
                        } catch (UnsatisfiedLinkError unused) {
                            Log.w("g", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                            f5921g = null;
                            f5922h = O(context, 1);
                        }
                    }
                    try {
                        C0833e c0833e3 = f5922h;
                        Context M = M(context, i3);
                        M.getClass();
                        BinderC0690b binderC0690b2 = new BinderC0690b(M.getResources());
                        Parcel zza2 = c0833e3.zza();
                        zzc.zze(zza2, binderC0690b2);
                        zza2.writeInt(18020000);
                        c0833e3.zzc(6, zza2);
                        return f5922h;
                    } catch (RemoteException e4) {
                        throw new RuntimeException(e4);
                    }
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            }
            throw new C0542f(a3);
        }
        return c0833e;
    }

    public static void L(int i3, Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i3 - 4);
        parcel.writeInt(dataPosition - i3);
        parcel.setDataPosition(dataPosition);
    }

    public static Context M(Context context, int i3) {
        String str;
        Context context2;
        Context context3 = f5921g;
        if (context3 == null) {
            if (i3 == 1) {
                str = "com.google.android.gms.maps_legacy_dynamite";
            } else {
                str = "com.google.android.gms.maps_core_dynamite";
            }
            try {
                context2 = C0706f.b(context, C0706f.f5556b, str).f5567a;
            } catch (Exception e3) {
                try {
                    if (!str.equals("com.google.android.gms.maps_dynamite")) {
                        try {
                            Log.d("g", "Attempting to load maps_dynamite again.");
                            context2 = C0706f.b(context, C0706f.f5556b, "com.google.android.gms.maps_dynamite").f5567a;
                        } catch (Exception e4) {
                            Log.e("g", "Failed to load maps module, use pre-Chimera", e4);
                            AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
                            context2 = context.createPackageContext("com.google.android.gms", 3);
                        }
                    } else {
                        Log.e("g", "Failed to load maps module, use pre-Chimera", e3);
                        AtomicBoolean atomicBoolean2 = AbstractC0544h.f4753a;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
            }
            f5921g = context2;
            return context2;
        }
        return context3;
    }

    public static void N(Parcel parcel, int i3, int i4) {
        parcel.writeInt(i3 | (i4 << 16));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [x0.e, com.google.android.gms.internal.maps.zza] */
    public static C0833e O(Context context, int i3) {
        Class cls;
        Class cls2;
        Log.i("g", "Making Creator dynamically");
        ClassLoader classLoader = M(context, i3).getClassLoader();
        try {
            F.h(classLoader);
            try {
                try {
                    IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl").newInstance();
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                    if (queryLocalInterface instanceof C0833e) {
                        return (C0833e) queryLocalInterface;
                    }
                    return new zza(iBinder, "com.google.android.gms.maps.internal.ICreator");
                } catch (InstantiationException e3) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls2.getName()), e3);
                }
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()), e4);
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e5);
        }
    }

    public static int a(Context context, String str) {
        int c3;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String d3 = l.g.d(str);
        if (d3 != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
                if (Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager c4 = l.h.c(context);
                    c3 = l.h.a(c4, d3, Binder.getCallingUid(), packageName);
                    if (c3 == 0) {
                        c3 = l.h.a(c4, d3, myUid, l.h.b(context));
                    }
                } else {
                    c3 = l.g.c((AppOpsManager) l.g.a(context, AppOpsManager.class), d3, packageName);
                }
            } else {
                c3 = l.g.c((AppOpsManager) l.g.a(context, AppOpsManager.class), d3, packageName);
            }
            if (c3 != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            AbstractC0708h.a(th, th2);
        }
    }

    public static void c(File file) {
        Path path;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                path = file.toPath();
                Files.deleteIfExists(path);
            } catch (IOException e3) {
                throw new IOException("Failed to delete file " + file + ": " + e3);
            }
        } else if (!file.delete() && file.exists()) {
            throw new IOException("Failed to delete file " + file);
        }
    }

    public static L2.f d(String str) {
        kotlin.jvm.internal.i.e(str, "<this>");
        byte[] bytes = str.getBytes(A2.a.f47a);
        kotlin.jvm.internal.i.d(bytes, "this as java.lang.String).getBytes(charset)");
        L2.f fVar = new L2.f(bytes);
        fVar.f913c = str;
        return fVar;
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static C0869b f(String str) {
        F.i(str, "assetName must not be null");
        try {
            zzi zziVar = f5923i;
            F.i(zziVar, "IBitmapDescriptorFactory is not initialized");
            return new C0869b(zziVar.zzf(str));
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static C0869b g(Bitmap bitmap) {
        F.i(bitmap, "image must not be null");
        try {
            zzi zziVar = f5923i;
            F.i(zziVar, "IBitmapDescriptorFactory is not initialized");
            return new C0869b(zziVar.zzg(bitmap));
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static F0 h(H0 h02) {
        return h02.N().A("__local_write_time__").Q();
    }

    public static H0 i(H0 h02) {
        H0 z3 = h02.N().z("__previous_value__");
        if (n(z3)) {
            return i(z3);
        }
        return z3;
    }

    public static void j(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:13|14|(1:16)(1:39)|17|18|(10:20|(1:(1:23))|24|25|(1:27)|28|29|(1:31)|32|33)|38|24|25|(0)|28|29|(0)|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0094, code lost:
        android.util.Log.e("g", "Failed to retrieve renderer type or log initialization.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a A[Catch: all -> 0x0024, RemoteException -> 0x007d, TryCatch #0 {RemoteException -> 0x007d, blocks: (B:26:0x0067, B:28:0x007a, B:31:0x007f), top: B:48:0x0067, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:7:0x001e, B:13:0x0029, B:14:0x002d, B:19:0x0057, B:21:0x005c, B:26:0x0067, B:28:0x007a, B:31:0x007f, B:34:0x009b, B:36:0x00ae, B:33:0x0094, B:17:0x004f, B:40:0x00b6, B:41:0x00bb, B:43:0x00bd), top: B:50:0x0003, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int k(android.content.Context r6, int r7, B.b r8) {
        /*
            java.lang.Class<w0.g> r0 = w0.AbstractC0822g.class
            monitor-enter(r0)
            java.lang.String r1 = "Context is null"
            com.google.android.gms.common.internal.F.i(r6, r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = "g"
            java.lang.String r2 = W0.z.t(r7)     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = "preferredRenderer: "
            java.lang.String r2 = r3.concat(r2)     // Catch: java.lang.Throwable -> L24
            android.util.Log.d(r1, r2)     // Catch: java.lang.Throwable -> L24
            boolean r1 = w0.AbstractC0822g.f5916a     // Catch: java.lang.Throwable -> L24
            r2 = 0
            if (r1 == 0) goto L29
            if (r8 == 0) goto L27
            int r6 = w0.AbstractC0822g.f5917b     // Catch: java.lang.Throwable -> L24
            r8.b(r6)     // Catch: java.lang.Throwable -> L24
            goto L27
        L24:
            r6 = move-exception
            goto Lc1
        L27:
            monitor-exit(r0)
            return r2
        L29:
            x0.e r1 = K(r6, r7)     // Catch: java.lang.Throwable -> L24 e0.C0542f -> Lbc
            x0.a r3 = r1.a()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            com.google.android.gms.common.internal.F.h(r3)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            n1.C.f5475f = r3     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            android.os.Parcel r3 = r1.zza()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            r4 = 5
            android.os.Parcel r3 = r1.zzJ(r4, r3)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            android.os.IBinder r4 = r3.readStrongBinder()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            com.google.android.gms.internal.maps.zzi r4 = com.google.android.gms.internal.maps.zzh.zzb(r4)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            r3.recycle()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            com.google.android.gms.internal.maps.zzi r3 = w0.AbstractC0822g.f5923i     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            if (r3 == 0) goto L4f
            goto L56
        L4f:
            java.lang.String r3 = "delegate must not be null"
            com.google.android.gms.common.internal.F.i(r4, r3)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
            w0.AbstractC0822g.f5923i = r4     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> Lb5
        L56:
            r3 = 1
            w0.AbstractC0822g.f5916a = r3     // Catch: java.lang.Throwable -> L24
            r4 = 2
            if (r7 == 0) goto L64
            int r7 = y.V.g(r7)     // Catch: java.lang.Throwable -> L24
            if (r7 == 0) goto L67
            if (r7 == r3) goto L66
        L64:
            r3 = r2
            goto L67
        L66:
            r3 = r4
        L67:
            android.os.Parcel r7 = r1.zza()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            r5 = 9
            android.os.Parcel r7 = r1.zzJ(r5, r7)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            int r5 = r7.readInt()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            r7.recycle()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            if (r5 != r4) goto L7f
            w0.AbstractC0822g.f5917b = r4     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            goto L7f
        L7d:
            r6 = move-exception
            goto L94
        L7f:
            o0.b r7 = new o0.b     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            android.os.Parcel r6 = r1.zza()     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            com.google.android.gms.internal.maps.zzc.zze(r6, r7)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            r6.writeInt(r3)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            r7 = 10
            r1.zzc(r7, r6)     // Catch: java.lang.Throwable -> L24 android.os.RemoteException -> L7d
            goto L9b
        L94:
            java.lang.String r7 = "g"
            java.lang.String r1 = "Failed to retrieve renderer type or log initialization."
            android.util.Log.e(r7, r1, r6)     // Catch: java.lang.Throwable -> L24
        L9b:
            java.lang.String r6 = "g"
            int r7 = w0.AbstractC0822g.f5917b     // Catch: java.lang.Throwable -> L24
            java.lang.String r7 = W0.z.t(r7)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = "loadedRenderer: "
            java.lang.String r7 = r1.concat(r7)     // Catch: java.lang.Throwable -> L24
            android.util.Log.d(r6, r7)     // Catch: java.lang.Throwable -> L24
            if (r8 == 0) goto Lb3
            int r6 = w0.AbstractC0822g.f5917b     // Catch: java.lang.Throwable -> L24
            r8.b(r6)     // Catch: java.lang.Throwable -> L24
        Lb3:
            monitor-exit(r0)
            return r2
        Lb5:
            r6 = move-exception
            B2.w r7 = new B2.w     // Catch: java.lang.Throwable -> L24
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L24
            throw r7     // Catch: java.lang.Throwable -> L24
        Lbc:
            r6 = move-exception
            int r6 = r6.f4752a     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            return r6
        Lc1:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.AbstractC0822g.k(android.content.Context, int, B.b):int");
    }

    public static r l() {
        return new r("INVALID_CREDENTIAL", "The supplied auth credential is malformed, has expired or is not currently supported.", null);
    }

    public static boolean m() {
        if (Build.VERSION.SDK_INT >= 29) {
            return H.a.c();
        }
        try {
            if (d == null) {
                f5918c = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                d = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) d.invoke(null, Long.valueOf(f5918c))).booleanValue();
        } catch (Exception e3) {
            j("isTagEnabled", e3);
            return false;
        }
    }

    public static boolean n(H0 h02) {
        H0 z3;
        if (h02 == null) {
            z3 = null;
        } else {
            z3 = h02.N().z("__type__");
        }
        if (z3 != null && "server_timestamp".equals(z3.P())) {
            return true;
        }
        return false;
    }

    public static j2.g o(u2.a initializer) {
        kotlin.jvm.internal.i.e(initializer, "initializer");
        return new j2.g(initializer);
    }

    public static r p() {
        return new r("NO_CURRENT_USER", "No user currently signed in.", null);
    }

    public static r q(Exception exc) {
        String str = "UNKNOWN";
        if (exc == null) {
            return new r("UNKNOWN", null, null);
        }
        String message = exc.getMessage();
        HashMap hashMap = new HashMap();
        if (exc instanceof C0062l) {
            C0062l c0062l = (C0062l) exc;
            HashMap hashMap2 = new HashMap();
            C0076h c0076h = c0062l.f1017b;
            ArrayList h3 = c0076h.h();
            String uuid = UUID.randomUUID().toString();
            C0094k.f1434b.put(uuid, c0076h.f1158b);
            String uuid2 = UUID.randomUUID().toString();
            C0094k.f1435c.put(uuid2, c0076h);
            ArrayList arrayList = new ArrayList();
            Iterator it = AbstractC0221a.s(h3).iterator();
            while (it.hasNext()) {
                arrayList.add(((G) it.next()).b());
            }
            J0.h hVar = FirebaseAuth.getInstance(J0.h.e(c0076h.f1159c)).f4353a;
            hVar.a();
            hashMap2.put("appName", hVar.f763b);
            hashMap2.put("multiFactorHints", arrayList);
            hashMap2.put("multiFactorSessionId", uuid);
            hashMap2.put("multiFactorResolverId", uuid2);
            return new r(c0062l.f1016a, c0062l.getLocalizedMessage(), hashMap2);
        } else if (!(exc instanceof k) && (exc.getCause() == null || !(exc.getCause() instanceof k))) {
            if (!(exc instanceof J0.c) && (exc.getCause() == null || !(exc.getCause() instanceof J0.c))) {
                if (!(exc instanceof m) && (exc.getCause() == null || !(exc.getCause() instanceof m))) {
                    if (exc.getMessage() != null && exc.getMessage().startsWith("Cannot create PhoneAuthCredential without either verificationProof")) {
                        return new r("invalid-verification-code", "The verification ID used to create the phone auth credential is invalid.", null);
                    }
                    if (message != null && message.contains("User has already been linked to the given provider.")) {
                        return new r("PROVIDER_ALREADY_LINKED", "User has already been linked to the given provider.", null);
                    }
                    if (exc instanceof C0060j) {
                        str = ((C0060j) exc).f1016a;
                    }
                    if (exc instanceof C0064n) {
                        message = ((C0064n) exc).f1020b;
                    }
                    if (exc instanceof C0063m) {
                        C0063m c0063m = (C0063m) exc;
                        String str2 = c0063m.f1019c;
                        if (str2 != null) {
                            hashMap.put("email", str2);
                        }
                        AbstractC0054d abstractC0054d = c0063m.f1018b;
                        if (abstractC0054d != null) {
                            hashMap.put("authCredential", AbstractC0221a.t(abstractC0054d));
                        }
                    }
                    return new r(str, message, hashMap);
                }
                return new r("too-many-requests", "We have blocked all requests from this device due to unusual activity. Try again later.", null);
            }
            return new r("api-not-available", "The requested API is not available.", null);
        } else {
            return new r("network-request-failed", "A network error (such as timeout, interrupted connection or unreachable host) has occurred.", null);
        }
    }

    public static String r(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }

    public static void s(Parcel parcel, int i3, Bundle bundle, boolean z3) {
        if (bundle == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeBundle(bundle);
        L(H2, parcel);
    }

    public static void t(Parcel parcel, int i3, byte[] bArr, boolean z3) {
        if (bArr == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeByteArray(bArr);
        L(H2, parcel);
    }

    public static void u(Parcel parcel, int i3, Double d3) {
        if (d3 == null) {
            return;
        }
        N(parcel, i3, 8);
        parcel.writeDouble(d3.doubleValue());
    }

    public static void v(Parcel parcel, int i3, Float f3) {
        if (f3 == null) {
            return;
        }
        N(parcel, i3, 4);
        parcel.writeFloat(f3.floatValue());
    }

    public static void w(Parcel parcel, int i3, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeStrongBinder(iBinder);
        L(H2, parcel);
    }

    public static void x(H0 h02, AbstractC0708h abstractC0708h) {
        long j3;
        switch (V.g(h02.R())) {
            case 0:
                abstractC0708h.e0(5);
                return;
            case 1:
                abstractC0708h.e0(10);
                if (h02.H()) {
                    j3 = 1;
                } else {
                    j3 = 0;
                }
                abstractC0708h.e0(j3);
                return;
            case 2:
                abstractC0708h.e0(15);
                abstractC0708h.c0(h02.M());
                return;
            case 3:
                double K3 = h02.K();
                if (Double.isNaN(K3)) {
                    abstractC0708h.e0(13);
                    return;
                }
                abstractC0708h.e0(15);
                if (K3 == -0.0d) {
                    abstractC0708h.c0(0.0d);
                    return;
                } else {
                    abstractC0708h.c0(K3);
                    return;
                }
            case 4:
                F0 Q2 = h02.Q();
                abstractC0708h.e0(20);
                abstractC0708h.e0(Q2.z());
                abstractC0708h.e0(Q2.y());
                return;
            case 5:
                String P2 = h02.P();
                abstractC0708h.e0(25);
                abstractC0708h.f0(P2);
                abstractC0708h.e0(2L);
                return;
            case 6:
                abstractC0708h.e0(30);
                abstractC0708h.b0(h02.I());
                abstractC0708h.e0(2L);
                return;
            case 7:
                String O2 = h02.O();
                abstractC0708h.e0(37);
                Z0.m l3 = Z0.m.l(O2);
                int size = l3.f2642a.size();
                for (int i3 = 5; i3 < size; i3++) {
                    String g3 = l3.g(i3);
                    abstractC0708h.e0(60);
                    abstractC0708h.f0(g3);
                }
                return;
            case 8:
                C0901b L3 = h02.L();
                abstractC0708h.e0(45);
                abstractC0708h.c0(L3.y());
                abstractC0708h.c0(L3.z());
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                C0653d G3 = h02.G();
                abstractC0708h.e0(50);
                for (H0 h03 : G3.a()) {
                    x(h03, abstractC0708h);
                }
                abstractC0708h.e0(2L);
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                H0 h04 = o.f2663a;
                if (o.d.equals(h02.N().y().get("__type__"))) {
                    abstractC0708h.e0((long) com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
                    return;
                } else if (o.j(h02)) {
                    Map y3 = h02.N().y();
                    abstractC0708h.e0(53);
                    int A3 = ((H0) y3.get("value")).G().A();
                    abstractC0708h.e0(15);
                    abstractC0708h.e0(A3);
                    abstractC0708h.e0(25);
                    abstractC0708h.f0("value");
                    x((H0) y3.get("value"), abstractC0708h);
                    return;
                } else {
                    J N2 = h02.N();
                    abstractC0708h.e0(55);
                    for (Map.Entry entry : N2.y().entrySet()) {
                        abstractC0708h.e0(25);
                        abstractC0708h.f0((String) entry.getKey());
                        x((H0) entry.getValue(), abstractC0708h);
                    }
                    abstractC0708h.e0(2L);
                    return;
                }
            default:
                throw new IllegalArgumentException("unknown index value type ".concat(z.r(h02.R())));
        }
    }

    public static void y(Parcel parcel, int i3, int[] iArr, boolean z3) {
        if (iArr == null) {
            if (z3) {
                N(parcel, i3, 0);
                return;
            }
            return;
        }
        int H2 = H(i3, parcel);
        parcel.writeIntArray(iArr);
        L(H2, parcel);
    }

    public static void z(Parcel parcel, int i3, Integer num) {
        if (num == null) {
            return;
        }
        N(parcel, i3, 4);
        parcel.writeInt(num.intValue());
    }
}
