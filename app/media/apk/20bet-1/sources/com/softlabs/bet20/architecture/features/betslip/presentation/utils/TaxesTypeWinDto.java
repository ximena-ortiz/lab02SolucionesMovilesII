package com.softlabs.bet20.architecture.features.betslip.presentation.utils;

import kotlin.Metadata;
/* compiled from: Utils.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/presentation/utils/TaxesTypeWinDto;", "", "possibleWinWithoutPayTax", "", "winTax", "possibleWinAfterTax", "(FFF)V", "getPossibleWinAfterTax", "()F", "getPossibleWinWithoutPayTax", "getWinTax", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class TaxesTypeWinDto {
    private final float possibleWinAfterTax;
    private final float possibleWinWithoutPayTax;
    private final float winTax;

    public TaxesTypeWinDto(float f, float f2, float f3) {
        this.possibleWinWithoutPayTax = f;
        this.winTax = f2;
        this.possibleWinAfterTax = f3;
    }

    public final float getPossibleWinWithoutPayTax() {
        return this.possibleWinWithoutPayTax;
    }

    public final float getWinTax() {
        return this.winTax;
    }

    public final float getPossibleWinAfterTax() {
        return this.possibleWinAfterTax;
    }
}
