package com.softlabs.database.migrations;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppDataBaseMigrations.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"MIGRATION_11_12", "Landroidx/room/migration/Migration;", "getMIGRATION_11_12", "()Landroidx/room/migration/Migration;", "database_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AppDataBaseMigrationsKt {
    private static final Migration MIGRATION_11_12 = new Migration() { // from class: com.softlabs.database.migrations.AppDataBaseMigrationsKt$MIGRATION_11_12$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS UserConfigurationEntity (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, 'isRacingEnabled' INTEGER NOT NULL, 'latrobetSessionApiUrl' TEXT NOT NULL, 'companyName' TEXT NOT NULL, 'isBetSharingEnabled' INTEGER NOT NULL, 'responsibleGamingTools' INTEGER NOT NULL, 'isCasinoEnabled' INTEGER NOT NULL, 'oddsFormatTypeId' INTEGER NOT NULL, 'oddsFormatTypeName' TEXT NOT NULL, 'isBroadcastEnabled' INTEGER NOT NULL, 'isTaxEnabled' INTEGER NOT NULL, 'strategyTypeTax' INTEGER NOT NULL, 'winTaxPercent' FLOAT NOT NULL, 'exciseTaxPercent' FLOAT NOT NULL, 'minOddWhenTaxApplied' FLOAT NOT NULL, 'fastAmounts' TEXT NOT NULL)");
        }
    };

    public static final Migration getMIGRATION_11_12() {
        return MIGRATION_11_12;
    }
}
