package com.softlabs.database.entities;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import io.sentry.ISpan;
import io.sentry.Sentry;
import io.sentry.SpanStatus;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;
/* loaded from: classes6.dex */
public final class PromoBlockersDao_Impl implements PromoBlockersDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<PromoBlockers> __insertionAdapterOfPromoBlockers;

    public PromoBlockersDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfPromoBlockers = new EntityInsertionAdapter<PromoBlockers>(__db) { // from class: com.softlabs.database.entities.PromoBlockersDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `PromoBlockers` (`id`,`isBlockedCasino`,`isBlockedPromotions`,`isBlockedVip`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final PromoBlockers entity) {
                statement.bindLong(1, entity.getId());
                statement.bindLong(2, entity.isBlockedCasino() ? 1L : 0L);
                statement.bindLong(3, entity.isBlockedPromotions() ? 1L : 0L);
                statement.bindLong(4, entity.isBlockedVip() ? 1L : 0L);
            }
        };
    }

    @Override // com.softlabs.database.entities.PromoBlockersDao
    public Object setPromo(final PromoBlockers preferences, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>() { // from class: com.softlabs.database.entities.PromoBlockersDao_Impl.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                ISpan span = Sentry.getSpan();
                ISpan startChild = span != null ? span.startChild("db", "com.softlabs.database.entities.PromoBlockersDao") : null;
                PromoBlockersDao_Impl.this.__db.beginTransaction();
                try {
                    try {
                        Long valueOf = Long.valueOf(PromoBlockersDao_Impl.this.__insertionAdapterOfPromoBlockers.insertAndReturnId(preferences));
                        PromoBlockersDao_Impl.this.__db.setTransactionSuccessful();
                        if (startChild != null) {
                            startChild.setStatus(SpanStatus.OK);
                        }
                        return valueOf;
                    } catch (Exception e) {
                        if (startChild != null) {
                            startChild.setStatus(SpanStatus.INTERNAL_ERROR);
                            startChild.setThrowable(e);
                        }
                        throw e;
                    }
                } finally {
                    PromoBlockersDao_Impl.this.__db.endTransaction();
                    if (startChild != null) {
                        startChild.finish();
                    }
                }
            }
        }, $completion);
    }

    @Override // com.softlabs.database.entities.PromoBlockersDao
    public Object getPromo(final long id, final Continuation<? super PromoBlockers> $completion) {
        final RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM PromoBlockers WHERE id = ?", 1);
        acquire.bindLong(1, id);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<PromoBlockers>() { // from class: com.softlabs.database.entities.PromoBlockersDao_Impl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public PromoBlockers call() throws Exception {
                ISpan span = Sentry.getSpan();
                PromoBlockers promoBlockers = null;
                ISpan startChild = span != null ? span.startChild("db", "com.softlabs.database.entities.PromoBlockersDao") : null;
                Cursor query = DBUtil.query(PromoBlockersDao_Impl.this.__db, acquire, false, null);
                try {
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "id");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "isBlockedCasino");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "isBlockedPromotions");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "isBlockedVip");
                        if (query.moveToFirst()) {
                            promoBlockers = new PromoBlockers(query.getLong(columnIndexOrThrow), query.getInt(columnIndexOrThrow2) != 0, query.getInt(columnIndexOrThrow3) != 0, query.getInt(columnIndexOrThrow4) != 0);
                        }
                        query.close();
                        if (startChild != null) {
                            startChild.finish(SpanStatus.OK);
                        }
                        acquire.release();
                        return promoBlockers;
                    } catch (Exception e) {
                        if (startChild != null) {
                            startChild.setStatus(SpanStatus.INTERNAL_ERROR);
                            startChild.setThrowable(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    query.close();
                    if (startChild != null) {
                        startChild.finish();
                    }
                    acquire.release();
                    throw th;
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
