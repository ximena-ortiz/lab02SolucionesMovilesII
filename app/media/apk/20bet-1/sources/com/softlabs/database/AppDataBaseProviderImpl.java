package com.softlabs.database;

import android.content.Context;
import androidx.room.Room;
import com.softlabs.database.migrations.AppDataBaseMigrationsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppDataBaseProviderImpl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/softlabs/database/AppDataBaseProviderImpl;", "Lcom/softlabs/database/AppDataBaseProvider;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "db", "Lcom/softlabs/database/AppDataBase;", "getDb", "()Lcom/softlabs/database/AppDataBase;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AppDataBaseProviderImpl implements AppDataBaseProvider {
    private final AppDataBase db;

    public AppDataBaseProviderImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.db = (AppDataBase) Room.databaseBuilder(context, AppDataBase.class, com.softlabs.bet20.BuildConfig.APPLICATION_ID).addMigrations(AppDataBaseMigrationsKt.getMIGRATION_11_12()).build();
    }

    @Override // com.softlabs.database.AppDataBaseProvider
    public AppDataBase getDb() {
        return this.db;
    }
}
