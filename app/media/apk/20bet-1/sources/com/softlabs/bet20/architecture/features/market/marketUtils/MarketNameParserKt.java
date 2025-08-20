package com.softlabs.bet20.architecture.features.market.marketUtils;

import android.util.Log;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.network.model.response.events.Player;
import com.softlabs.network.model.response.market.MarketDescription;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
/* compiled from: MarketNameParser.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u0018\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001ad\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0001\u001aÅ\u0001\u0010\u0017\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000f2\"\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010!j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001`\"2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010\u0016\u001a\u00020\u0001¢\u0006\u0002\u0010$\u001a\u0010\u0010%\u001a\u00020\u00012\b\u0010&\u001a\u0004\u0018\u00010\u0001\u001a3\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u001b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0002\u0010*\u001a6\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0001H\u0002\u001a(\u0010-\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\nH\u0002\u001a:\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010!j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001`\"2\u0006\u0010(\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"TAG", "", "TRANSLATED_NR", "addSuffix", "c", "", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "getMarketNameById", "marketId", "", "specifiers", "competitor1", "competitor2", "players", "", "Lcom/softlabs/network/model/response/events/Player;", "marketDescriptionMap", "", "Lcom/softlabs/network/model/response/market/MarketDescription;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "currentLeagueName", "getOutcomeNameById", "outcomeId", "type", "isPlayer", "", "playerId", "isBet", "isEventList", "variants", "outcomeTypes", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "forFullEvent", "(JJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/Long;ZZLjava/util/List;Ljava/util/HashMap;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;ZLjava/lang/String;)Ljava/lang/String;", "getRightValue", GlobalKt.EXPIRATION_TIME, "getSpecifierValue", "specifier", "needRemovePrefix", "(Ljava/lang/String;ZLjava/lang/Long;J)Ljava/lang/String;", "parseName", "name", "parsePlayer", "parseSpecifier", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketNameParserKt {
    private static final String TAG = "MarketDescriptionHelper";
    private static final String TRANSLATED_NR = "translated nr_._option_._";

    public static /* synthetic */ String getMarketNameById$default(long j, String str, String str2, String str3, List list, Map map, AppTranslationsManager appTranslationsManager, ResourceProvider resourceProvider, String str4, int i, Object obj) {
        return getMarketNameById(j, str, str2, str3, list, map, appTranslationsManager, resourceProvider, (i & 256) != 0 ? "" : str4);
    }

    public static final String getMarketNameById(long j, String str, String competitor1, String competitor2, List<Player> players, Map<Long, MarketDescription> marketDescriptionMap, AppTranslationsManager appTranslationsManager, ResourceProvider resourceProvider, String currentLeagueName) {
        Intrinsics.checkNotNullParameter(competitor1, "competitor1");
        Intrinsics.checkNotNullParameter(competitor2, "competitor2");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(marketDescriptionMap, "marketDescriptionMap");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(currentLeagueName, "currentLeagueName");
        if (j == BetRadarFactorTypes.OUTCOMES.getId()) {
            return resourceProvider.getString(R.string.winner) + resourceProvider.getString(R.string.colon);
        }
        MarketDescription marketDescription = marketDescriptionMap.get(Long.valueOf(j));
        boolean z = false;
        String replace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default((marketDescription == null || (r2 = marketDescription.getName()) == null) ? "" : "", "{%player} ", "", false, 4, (Object) null), "{$competitor1}", competitor1, false, 4, (Object) null), "{$competitor2}", competitor2, false, 4, (Object) null), "[{score}]", getRightValue(str), false, 4, (Object) null), "{hcp}", getRightValue(str), false, 4, (Object) null);
        if (StringsKt.contains$default((CharSequence) replace$default, (CharSequence) "{", false, 2, (Object) null)) {
            if (str != null) {
                if (str.length() > 0) {
                    z = true;
                }
            }
            return z ? parseName(replace$default, str, players, appTranslationsManager, currentLeagueName) : replace$default;
        }
        return replace$default;
    }

    public static /* synthetic */ String getOutcomeNameById$default(long j, long j2, int i, String str, String str2, String str3, boolean z, List list, Long l, boolean z2, boolean z3, List list2, HashMap hashMap, AppTranslationsManager appTranslationsManager, boolean z4, String str4, int i2, Object obj) {
        return getOutcomeNameById(j, j2, i, str, str2, str3, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list, (i2 & 256) != 0 ? null : l, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? false : z3, list2, hashMap, appTranslationsManager, z4, (i2 & 32768) != 0 ? "" : str4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:408:0x02de, code lost:
        if (r0 != null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x02ed, code lost:
        if (r0 == null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x02f0, code lost:
        r8 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0265 A[Catch: Exception -> 0x0062, TryCatch #1 {Exception -> 0x0062, blocks: (B:292:0x00c3, B:298:0x00dd, B:305:0x011b, B:312:0x014a, B:318:0x0170, B:320:0x0181, B:323:0x0188, B:324:0x0194, B:330:0x01ae, B:332:0x01bf, B:337:0x01e5, B:333:0x01d2, B:336:0x01d9, B:341:0x01f9, B:368:0x024f, B:376:0x0265, B:380:0x0275, B:385:0x0283, B:390:0x0291, B:392:0x02a7, B:395:0x02b1, B:396:0x02b9, B:398:0x02bf, B:405:0x02d6, B:407:0x02da, B:410:0x02e3, B:371:0x0259, B:349:0x0215, B:350:0x021a, B:351:0x0221, B:353:0x0227, B:363:0x0244, B:365:0x0248, B:356:0x0235), top: B:457:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x02a7 A[Catch: Exception -> 0x0062, TryCatch #1 {Exception -> 0x0062, blocks: (B:292:0x00c3, B:298:0x00dd, B:305:0x011b, B:312:0x014a, B:318:0x0170, B:320:0x0181, B:323:0x0188, B:324:0x0194, B:330:0x01ae, B:332:0x01bf, B:337:0x01e5, B:333:0x01d2, B:336:0x01d9, B:341:0x01f9, B:368:0x024f, B:376:0x0265, B:380:0x0275, B:385:0x0283, B:390:0x0291, B:392:0x02a7, B:395:0x02b1, B:396:0x02b9, B:398:0x02bf, B:405:0x02d6, B:407:0x02da, B:410:0x02e3, B:371:0x0259, B:349:0x0215, B:350:0x021a, B:351:0x0221, B:353:0x0227, B:363:0x0244, B:365:0x0248, B:356:0x0235), top: B:457:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:415:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x034e A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:416:0x02f7, B:427:0x030e, B:431:0x031e, B:434:0x033a, B:443:0x034e, B:444:0x0352, B:446:0x0365, B:448:0x036d), top: B:455:0x02f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0365 A[Catch: Exception -> 0x02ff, TryCatch #0 {Exception -> 0x02ff, blocks: (B:416:0x02f7, B:427:0x030e, B:431:0x031e, B:434:0x033a, B:443:0x034e, B:444:0x0352, B:446:0x0365, B:448:0x036d), top: B:455:0x02f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String getOutcomeNameById(long r27, long r29, int r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, boolean r35, java.util.List<com.softlabs.network.model.response.events.Player> r36, java.lang.Long r37, boolean r38, boolean r39, java.util.List<com.softlabs.network.model.response.market.MarketDescription> r40, java.util.HashMap<java.lang.Long, java.lang.String> r41, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager r42, boolean r43, java.lang.String r44) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.marketUtils.MarketNameParserKt.getOutcomeNameById(long, long, int, java.lang.String, java.lang.String, java.lang.String, boolean, java.util.List, java.lang.Long, boolean, boolean, java.util.List, java.util.HashMap, com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager, boolean, java.lang.String):java.lang.String");
    }

    static /* synthetic */ String getSpecifierValue$default(String str, boolean z, Long l, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return getSpecifierValue(str, z, l, j);
    }

    private static final String getSpecifierValue(String str, boolean z, Long l, long j) {
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        if (split$default.size() > 1) {
            if (j == 1714 || j == 1715) {
                str = (String) CollectionsKt.last((List<? extends Object>) split$default);
            } else {
                str = (String) CollectionsKt.first((List<? extends Object>) split$default);
            }
        }
        String str2 = str;
        String str3 = StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) null) ? (String) CollectionsKt.last((List<? extends Object>) StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null)) : null;
        if (z) {
            String removePrefix = str3 != null ? StringsKt.removePrefix(str3, (CharSequence) "-") : null;
            str3 = removePrefix != null ? StringsKt.removePrefix(removePrefix, (CharSequence) "+") : null;
        }
        return str3 == null ? "" : str3;
    }

    public static final String getRightValue(String str) {
        if (str == null) {
            return "";
        }
        String str2 = str;
        boolean z = false;
        List list = null;
        if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) null)) {
            list = StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null);
        } else if (StringsKt.contains$default((CharSequence) str2, (CharSequence) ":", false, 2, (Object) null)) {
            list = StringsKt.split$default((CharSequence) str2, new String[]{":"}, false, 0, 6, (Object) null);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        }
        return (z || list.size() <= 1) ? "" : (String) list.get(list.size() - 1);
    }

    private static final String parsePlayer(String str, List<Player> list, long j) {
        Long longOrNull;
        Object obj;
        Object obj2;
        boolean z;
        boolean z2;
        String substringAfter$default = str != null ? StringsKt.substringAfter$default(str, "player:", (String) null, 2, (Object) null) : null;
        boolean z3 = true;
        long j2 = 0;
        if (substringAfter$default != null && StringsKt.contains$default((CharSequence) substringAfter$default, (CharSequence) "|", false, 2, (Object) null)) {
            Long longOrNull2 = StringsKt.toLongOrNull(StringsKt.substringBefore$default(substringAfter$default, "|", (String) null, 2, (Object) null));
            if (longOrNull2 != null) {
                j2 = longOrNull2.longValue();
            }
        } else if (substringAfter$default != null && (longOrNull = StringsKt.toLongOrNull(substringAfter$default)) != null) {
            j2 = longOrNull.longValue();
        }
        List<Player> list2 = list;
        Iterator<T> it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Player) obj).getId() == j2) {
                z2 = true;
                continue;
            } else {
                z2 = false;
                continue;
            }
            if (z2) {
                break;
            }
        }
        Player player = (Player) obj;
        String name = player != null ? player.getName() : null;
        String str2 = name;
        if (str2 == null || str2.length() == 0) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (((Player) obj2).getId() == j) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            Player player2 = (Player) obj2;
            name = player2 != null ? player2.getName() : null;
        }
        String str3 = name;
        if (str3 != null && str3.length() != 0) {
            z3 = false;
        }
        return z3 ? "" : name;
    }

    private static final String parseName(String str, String str2, List<Player> list, AppTranslationsManager appTranslationsManager, String str3) {
        String str4;
        List list2 = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("(\\{(.*?)\\})"), str, 0, 2, null), new Function1<MatchResult, String>() { // from class: com.softlabs.bet20.architecture.features.market.marketUtils.MarketNameParserKt$parseName$subs$1
            @Override // kotlin.jvm.functions.Function1
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getGroupValues().get(1);
            }
        }));
        HashMap<String, String> parseSpecifier = parseSpecifier(str2, list);
        int size = list2.size();
        String str5 = str;
        for (int i = 0; i < size; i++) {
            String substring = ((String) list2.get(i)).substring(1, ((String) list2.get(i)).length() - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int lastIndex = StringsKt.getLastIndex(substring);
            while (true) {
                if (-1 >= lastIndex) {
                    str4 = substring;
                    break;
                } else if (!Character.isLetter(substring.charAt(lastIndex))) {
                    str4 = substring.substring(lastIndex + 1);
                    Intrinsics.checkNotNullExpressionValue(str4, "this as java.lang.String).substring(startIndex)");
                    break;
                } else {
                    lastIndex--;
                }
            }
            String str6 = parseSpecifier.get(str4);
            if (str6 == null) {
                str6 = "";
            }
            if (StringsKt.startsWith$default(substring, "+", false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(str6, "-", false, 2, (Object) null)) {
                    String substring2 = str6.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "-" + substring2, false, 4, (Object) null);
                } else if (StringsKt.startsWith$default(str6, "+", false, 2, (Object) null)) {
                    String substring3 = str6.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String).substring(startIndex)");
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "+" + substring3, false, 4, (Object) null);
                } else {
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "+" + str6, false, 4, (Object) null);
                }
            } else if (StringsKt.startsWith$default(substring, "-", false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(str6, "-", false, 2, (Object) null)) {
                    String substring4 = str6.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring4, "this as java.lang.String).substring(startIndex)");
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "+" + substring4, false, 4, (Object) null);
                } else if (StringsKt.startsWith$default(str6, "+", false, 2, (Object) null)) {
                    String substring5 = str6.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring5, "this as java.lang.String).substring(startIndex)");
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "-" + substring5, false, 4, (Object) null);
                } else {
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), "-" + str6, false, 4, (Object) null);
                }
            } else if (StringsKt.startsWith$default(substring, "(", false, 2, (Object) null)) {
                Integer intOrNull = StringsKt.toIntOrNull(str6);
                if (intOrNull != null) {
                    String str7 = str5;
                    if (StringsKt.contains$default((CharSequence) str7, (CharSequence) "+", false, 2, (Object) null)) {
                        intOrNull = Integer.valueOf(intOrNull.intValue() + 1);
                    } else if (StringsKt.contains$default((CharSequence) str7, (CharSequence) "-", false, 2, (Object) null)) {
                        intOrNull = Integer.valueOf(intOrNull.intValue() - 1);
                    }
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), addSuffix(intOrNull.intValue(), appTranslationsManager), false, 4, (Object) null);
                }
            } else if (StringsKt.startsWith$default(substring, "$event", false, 2, (Object) null)) {
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "tournament", false, 2, (Object) null)) {
                    if (StringsKt.toLongOrNull(str6) != null) {
                        str5 = StringsKt.replace$default(str5, (String) list2.get(i), str3, false, 4, (Object) null);
                    }
                } else {
                    str5 = StringsKt.replace$default(str5, (String) list2.get(i), str6, false, 4, (Object) null);
                }
            } else if (StringsKt.startsWith$default(substring, "hcp", false, 2, (Object) null)) {
                str5 = StringsKt.replace$default(str5, (String) list2.get(i), getRightValue(str2), false, 4, (Object) null);
            } else if (StringsKt.contains$default((CharSequence) list2.get(i), (CharSequence) "inning", false, 2, (Object) null) && StringsKt.toIntOrNull(str6) != null) {
                str5 = StringsKt.replace$default(str5, (String) list2.get(i), addSuffix(Integer.parseInt(str6), appTranslationsManager), false, 4, (Object) null);
            } else {
                str5 = StringsKt.replace$default(str5, (String) list2.get(i), str6, false, 4, (Object) null);
            }
        }
        if (StringsKt.contains$default((CharSequence) str5, (CharSequence) "{", false, 2, (Object) null)) {
            Log.i("ParseName error", str5);
        }
        return str5;
    }

    private static final String addSuffix(int i, AppTranslationsManager appTranslationsManager) {
        if (i == 1) {
            String translate$default = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "translated nr_._option_._st", false, 2, null);
            return i + translate$default;
        } else if (i == 2) {
            String translate$default2 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "translated nr_._option_._nd", false, 2, null);
            return i + translate$default2;
        } else if (i == 3) {
            String translate$default3 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "translated nr_._option_._rd", false, 2, null);
            return i + translate$default3;
        } else {
            String translate$default4 = AppTranslationsManager.DefaultImpls.translate$default(appTranslationsManager, "translated nr_._option_._th", false, 2, null);
            return i + translate$default4;
        }
    }

    private static final HashMap<String, String> parseSpecifier(String str, List<Player> list) {
        boolean z;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null)) {
            List emptyList = CollectionsKt.emptyList();
            Object obj = null;
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) null)) {
                emptyList = StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null);
            }
            if (emptyList.size() >= 2) {
                if (StringsKt.contains$default((CharSequence) emptyList.get(1), (CharSequence) ":", false, 2, (Object) null)) {
                    List split$default = StringsKt.split$default((CharSequence) emptyList.get(1), new String[]{":"}, false, 0, 6, (Object) null);
                    if (!split$default.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            long id = ((Player) next).getId();
                            Long longOrNull = StringsKt.toLongOrNull((String) split$default.get(split$default.size() - 1));
                            if (id == (longOrNull != null ? longOrNull.longValue() : 0L)) {
                                z = true;
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                            if (z) {
                                obj = next;
                                break;
                            }
                        }
                        Player player = (Player) obj;
                        hashMap.put(emptyList.get(0), (player == null || (r2 = player.getName()) == null) ? "" : "");
                    }
                } else {
                    hashMap.put(emptyList.get(0), emptyList.get(emptyList.size() - 1));
                }
            }
        }
        return hashMap;
    }
}
