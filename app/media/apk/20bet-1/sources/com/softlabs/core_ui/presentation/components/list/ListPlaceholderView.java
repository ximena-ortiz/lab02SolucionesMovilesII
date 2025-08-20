package com.softlabs.core_ui.presentation.components.list;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PagingLazyList.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JL\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006!"}, d2 = {"Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;", "", "placeholderAnimationRawFile", "", GlobalKt.ARG_TITLE, "", "subTitle", "buttonText", "buttonClickListener", "Lkotlin/Function0;", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getButtonClickListener", "()Lkotlin/jvm/functions/Function0;", "getButtonText", "()Ljava/lang/String;", "getPlaceholderAnimationRawFile", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSubTitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/softlabs/core_ui/presentation/components/list/ListPlaceholderView;", "equals", "", "other", "hashCode", "toString", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ListPlaceholderView {
    public static final int $stable = 0;
    private final Function0<Unit> buttonClickListener;
    private final String buttonText;
    private final Integer placeholderAnimationRawFile;
    private final String subTitle;
    private final String title;

    public ListPlaceholderView() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ListPlaceholderView copy$default(ListPlaceholderView listPlaceholderView, Integer num, String str, String str2, String str3, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            num = listPlaceholderView.placeholderAnimationRawFile;
        }
        if ((i & 2) != 0) {
            str = listPlaceholderView.title;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = listPlaceholderView.subTitle;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = listPlaceholderView.buttonText;
        }
        String str6 = str3;
        Function0<Unit> function02 = function0;
        if ((i & 16) != 0) {
            function02 = listPlaceholderView.buttonClickListener;
        }
        return listPlaceholderView.copy(num, str4, str5, str6, function02);
    }

    public final Integer component1() {
        return this.placeholderAnimationRawFile;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.subTitle;
    }

    public final String component4() {
        return this.buttonText;
    }

    public final Function0<Unit> component5() {
        return this.buttonClickListener;
    }

    public final ListPlaceholderView copy(Integer num, String title, String subTitle, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return new ListPlaceholderView(num, title, subTitle, str, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ListPlaceholderView) {
            ListPlaceholderView listPlaceholderView = (ListPlaceholderView) obj;
            return Intrinsics.areEqual(this.placeholderAnimationRawFile, listPlaceholderView.placeholderAnimationRawFile) && Intrinsics.areEqual(this.title, listPlaceholderView.title) && Intrinsics.areEqual(this.subTitle, listPlaceholderView.subTitle) && Intrinsics.areEqual(this.buttonText, listPlaceholderView.buttonText) && Intrinsics.areEqual(this.buttonClickListener, listPlaceholderView.buttonClickListener);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.placeholderAnimationRawFile;
        int hashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subTitle.hashCode()) * 31;
        String str = this.buttonText;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.buttonClickListener;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.placeholderAnimationRawFile;
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.buttonText;
        Function0<Unit> function0 = this.buttonClickListener;
        return "ListPlaceholderView(placeholderAnimationRawFile=" + num + ", title=" + str + ", subTitle=" + str2 + ", buttonText=" + str3 + ", buttonClickListener=" + function0 + ")";
    }

    public ListPlaceholderView(Integer num, String title, String subTitle, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        this.placeholderAnimationRawFile = num;
        this.title = title;
        this.subTitle = subTitle;
        this.buttonText = str;
        this.buttonClickListener = function0;
    }

    public /* synthetic */ ListPlaceholderView(Integer num, String str, String str2, String str3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? "" : str, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : function0);
    }

    public final Integer getPlaceholderAnimationRawFile() {
        return this.placeholderAnimationRawFile;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Function0<Unit> getButtonClickListener() {
        return this.buttonClickListener;
    }
}
