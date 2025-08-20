package com.softlabs.database;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.database.entities.PromoBlockersDao;
import com.softlabs.database.entities.PromoBlockersDao_Impl;
import com.softlabs.database.entities.RegistrationIpDataDao;
import com.softlabs.database.entities.RegistrationIpDataDao_Impl;
import com.softlabs.database.entities.StoriesDao;
import com.softlabs.database.entities.StoriesDao_Impl;
import com.softlabs.database.entities.userConfiguration.UserConfigurationDao;
import com.softlabs.database.entities.userConfiguration.UserConfigurationDao_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes6.dex */
public final class AppDataBase_Impl extends AppDataBase {
    private volatile PromoBlockersDao _promoBlockersDao;
    private volatile RegistrationIpDataDao _registrationIpDataDao;
    private volatile StoriesDao _storiesDao;
    private volatile UserConfigurationDao _userConfigurationDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        return config.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(new RoomOpenHelper(config, new RoomOpenHelper.Delegate(12) { // from class: com.softlabs.database.AppDataBase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `PromoBlockers` (`id` INTEGER NOT NULL, `isBlockedCasino` INTEGER NOT NULL, `isBlockedPromotions` INTEGER NOT NULL, `isBlockedVip` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `RegistrationIpData` (`id` INTEGER NOT NULL, `countryCode` TEXT NOT NULL, `countryName` TEXT NOT NULL, `countryPhoneCode` TEXT NOT NULL, `currency` TEXT NOT NULL, `isBlockedCasino` INTEGER NOT NULL, `countryCodeIso3` TEXT NOT NULL, `countryOrProvinceBlocked` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `StoriesEntity` (`id` INTEGER NOT NULL, `isStoriesEmpty` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `UserConfigurationEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `isRacingEnabled` INTEGER NOT NULL, `latrobetSessionApiUrl` TEXT NOT NULL, `companyName` TEXT NOT NULL, `isBetSharingEnabled` INTEGER NOT NULL, `responsibleGamingTools` INTEGER NOT NULL, `isCasinoEnabled` INTEGER NOT NULL, `oddsFormatTypeId` INTEGER NOT NULL, `oddsFormatTypeName` TEXT NOT NULL, `isBroadcastEnabled` INTEGER NOT NULL, `isTaxEnabled` INTEGER NOT NULL, `strategyTypeTax` INTEGER NOT NULL, `winTaxPercent` REAL NOT NULL, `exciseTaxPercent` REAL NOT NULL, `minOddWhenTaxApplied` REAL NOT NULL, `fastAmounts` TEXT NOT NULL)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd3b555d54073caa1cf093d8d63d1de5e')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `PromoBlockers`");
                db.execSQL("DROP TABLE IF EXISTS `RegistrationIpData`");
                db.execSQL("DROP TABLE IF EXISTS `StoriesEntity`");
                db.execSQL("DROP TABLE IF EXISTS `UserConfigurationEntity`");
                List<RoomDatabase.Callback> list = AppDataBase_Impl.this.mCallbacks;
                if (list != null) {
                    for (RoomDatabase.Callback callback : list) {
                        callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<RoomDatabase.Callback> list = AppDataBase_Impl.this.mCallbacks;
                if (list != null) {
                    for (RoomDatabase.Callback callback : list) {
                        callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                AppDataBase_Impl.this.mDatabase = db;
                AppDataBase_Impl.this.internalInitInvalidationTracker(db);
                List<RoomDatabase.Callback> list = AppDataBase_Impl.this.mCallbacks;
                if (list != null) {
                    for (RoomDatabase.Callback callback : list) {
                        callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap hashMap = new HashMap(4);
                hashMap.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                hashMap.put("isBlockedCasino", new TableInfo.Column("isBlockedCasino", "INTEGER", true, 0, null, 1));
                hashMap.put("isBlockedPromotions", new TableInfo.Column("isBlockedPromotions", "INTEGER", true, 0, null, 1));
                hashMap.put("isBlockedVip", new TableInfo.Column("isBlockedVip", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("PromoBlockers", hashMap, new HashSet(0), new HashSet(0));
                TableInfo read = TableInfo.read(db, "PromoBlockers");
                if (!tableInfo.equals(read)) {
                    return new RoomOpenHelper.ValidationResult(false, "PromoBlockers(com.softlabs.database.entities.PromoBlockers).\n Expected:\n" + tableInfo + "\n Found:\n" + read);
                }
                HashMap hashMap2 = new HashMap(8);
                hashMap2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                hashMap2.put(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, new TableInfo.Column(RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "TEXT", true, 0, null, 1));
                hashMap2.put("countryName", new TableInfo.Column("countryName", "TEXT", true, 0, null, 1));
                hashMap2.put("countryPhoneCode", new TableInfo.Column("countryPhoneCode", "TEXT", true, 0, null, 1));
                hashMap2.put("currency", new TableInfo.Column("currency", "TEXT", true, 0, null, 1));
                hashMap2.put("isBlockedCasino", new TableInfo.Column("isBlockedCasino", "INTEGER", true, 0, null, 1));
                hashMap2.put("countryCodeIso3", new TableInfo.Column("countryCodeIso3", "TEXT", true, 0, null, 1));
                hashMap2.put("countryOrProvinceBlocked", new TableInfo.Column("countryOrProvinceBlocked", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo2 = new TableInfo("RegistrationIpData", hashMap2, new HashSet(0), new HashSet(0));
                TableInfo read2 = TableInfo.read(db, "RegistrationIpData");
                if (!tableInfo2.equals(read2)) {
                    return new RoomOpenHelper.ValidationResult(false, "RegistrationIpData(com.softlabs.database.entities.RegistrationIpData).\n Expected:\n" + tableInfo2 + "\n Found:\n" + read2);
                }
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                hashMap3.put("isStoriesEmpty", new TableInfo.Column("isStoriesEmpty", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("StoriesEntity", hashMap3, new HashSet(0), new HashSet(0));
                TableInfo read3 = TableInfo.read(db, "StoriesEntity");
                if (!tableInfo3.equals(read3)) {
                    return new RoomOpenHelper.ValidationResult(false, "StoriesEntity(com.softlabs.database.entities.StoriesEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + read3);
                }
                HashMap hashMap4 = new HashMap(16);
                hashMap4.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                hashMap4.put("isRacingEnabled", new TableInfo.Column("isRacingEnabled", "INTEGER", true, 0, null, 1));
                hashMap4.put("latrobetSessionApiUrl", new TableInfo.Column("latrobetSessionApiUrl", "TEXT", true, 0, null, 1));
                hashMap4.put("companyName", new TableInfo.Column("companyName", "TEXT", true, 0, null, 1));
                hashMap4.put("isBetSharingEnabled", new TableInfo.Column("isBetSharingEnabled", "INTEGER", true, 0, null, 1));
                hashMap4.put("responsibleGamingTools", new TableInfo.Column("responsibleGamingTools", "INTEGER", true, 0, null, 1));
                hashMap4.put("isCasinoEnabled", new TableInfo.Column("isCasinoEnabled", "INTEGER", true, 0, null, 1));
                hashMap4.put("oddsFormatTypeId", new TableInfo.Column("oddsFormatTypeId", "INTEGER", true, 0, null, 1));
                hashMap4.put("oddsFormatTypeName", new TableInfo.Column("oddsFormatTypeName", "TEXT", true, 0, null, 1));
                hashMap4.put("isBroadcastEnabled", new TableInfo.Column("isBroadcastEnabled", "INTEGER", true, 0, null, 1));
                hashMap4.put("isTaxEnabled", new TableInfo.Column("isTaxEnabled", "INTEGER", true, 0, null, 1));
                hashMap4.put("strategyTypeTax", new TableInfo.Column("strategyTypeTax", "INTEGER", true, 0, null, 1));
                hashMap4.put("winTaxPercent", new TableInfo.Column("winTaxPercent", "REAL", true, 0, null, 1));
                hashMap4.put("exciseTaxPercent", new TableInfo.Column("exciseTaxPercent", "REAL", true, 0, null, 1));
                hashMap4.put("minOddWhenTaxApplied", new TableInfo.Column("minOddWhenTaxApplied", "REAL", true, 0, null, 1));
                hashMap4.put("fastAmounts", new TableInfo.Column("fastAmounts", "TEXT", true, 0, null, 1));
                TableInfo tableInfo4 = new TableInfo("UserConfigurationEntity", hashMap4, new HashSet(0), new HashSet(0));
                TableInfo read4 = TableInfo.read(db, "UserConfigurationEntity");
                if (!tableInfo4.equals(read4)) {
                    return new RoomOpenHelper.ValidationResult(false, "UserConfigurationEntity(com.softlabs.database.entities.userConfiguration.UserConfigurationEntity).\n Expected:\n" + tableInfo4 + "\n Found:\n" + read4);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "d3b555d54073caa1cf093d8d63d1de5e", "d7ecd813043d7bd911f4c0cd1d963a40")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "PromoBlockers", "RegistrationIpData", "StoriesEntity", "UserConfigurationEntity");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `PromoBlockers`");
            writableDatabase.execSQL("DELETE FROM `RegistrationIpData`");
            writableDatabase.execSQL("DELETE FROM `StoriesEntity`");
            writableDatabase.execSQL("DELETE FROM `UserConfigurationEntity`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        hashMap.put(PromoBlockersDao.class, PromoBlockersDao_Impl.getRequiredConverters());
        hashMap.put(RegistrationIpDataDao.class, RegistrationIpDataDao_Impl.getRequiredConverters());
        hashMap.put(StoriesDao.class, StoriesDao_Impl.getRequiredConverters());
        hashMap.put(UserConfigurationDao.class, UserConfigurationDao_Impl.getRequiredConverters());
        return hashMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        return new ArrayList();
    }

    @Override // com.softlabs.database.AppDataBase
    public PromoBlockersDao promoDao() {
        PromoBlockersDao promoBlockersDao;
        if (this._promoBlockersDao != null) {
            return this._promoBlockersDao;
        }
        synchronized (this) {
            if (this._promoBlockersDao == null) {
                this._promoBlockersDao = new PromoBlockersDao_Impl(this);
            }
            promoBlockersDao = this._promoBlockersDao;
        }
        return promoBlockersDao;
    }

    @Override // com.softlabs.database.AppDataBase
    public RegistrationIpDataDao registrationIpDataDao() {
        RegistrationIpDataDao registrationIpDataDao;
        if (this._registrationIpDataDao != null) {
            return this._registrationIpDataDao;
        }
        synchronized (this) {
            if (this._registrationIpDataDao == null) {
                this._registrationIpDataDao = new RegistrationIpDataDao_Impl(this);
            }
            registrationIpDataDao = this._registrationIpDataDao;
        }
        return registrationIpDataDao;
    }

    @Override // com.softlabs.database.AppDataBase
    public StoriesDao storiesDao() {
        StoriesDao storiesDao;
        if (this._storiesDao != null) {
            return this._storiesDao;
        }
        synchronized (this) {
            if (this._storiesDao == null) {
                this._storiesDao = new StoriesDao_Impl(this);
            }
            storiesDao = this._storiesDao;
        }
        return storiesDao;
    }

    @Override // com.softlabs.database.AppDataBase
    public UserConfigurationDao userConfigurationDao() {
        UserConfigurationDao userConfigurationDao;
        if (this._userConfigurationDao != null) {
            return this._userConfigurationDao;
        }
        synchronized (this) {
            if (this._userConfigurationDao == null) {
                this._userConfigurationDao = new UserConfigurationDao_Impl(this);
            }
            userConfigurationDao = this._userConfigurationDao;
        }
        return userConfigurationDao;
    }
}
