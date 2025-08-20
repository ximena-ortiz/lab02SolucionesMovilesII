package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.architecture.features.coupon.data.CouponRepository;
import com.softlabs.network.model.response.coupon.ReplaceBySharedCoupon;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponByShareCodeUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponByShareCodeUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponByShareCodeUseCase;", "couponRepository", "Lcom/softlabs/bet20/architecture/features/coupon/data/CouponRepository;", "(Lcom/softlabs/bet20/architecture/features/coupon/data/CouponRepository;)V", "execute", "Lcom/softlabs/network/retrofit/ApiResult;", "", "input", "Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponByShareCodeUseCaseImpl$ShareCode;", "(Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponByShareCodeUseCaseImpl$ShareCode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ShareCode", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponByShareCodeUseCaseImpl implements CouponByShareCodeUseCase {
    public static final int $stable = 8;
    private final CouponRepository couponRepository;

    public CouponByShareCodeUseCaseImpl(CouponRepository couponRepository) {
        Intrinsics.checkNotNullParameter(couponRepository, "couponRepository");
        this.couponRepository = couponRepository;
    }

    /* compiled from: CouponByShareCodeUseCase.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/CouponByShareCodeUseCaseImpl$ShareCode;", "", "code", "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ShareCode {
        public static final int $stable = 0;
        private final String code;

        public ShareCode(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public final String getCode() {
            return this.code;
        }
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(ShareCode shareCode, Continuation<? super ApiResult<? extends Object>> continuation) {
        return this.couponRepository.replaceByShared(new ReplaceBySharedCoupon(shareCode.getCode()), continuation);
    }
}
