package com.softlabs.database;

import androidx.room.RoomDatabase;
import com.softlabs.database.entities.PromoBlockersDao;
import com.softlabs.database.entities.RegistrationIpDataDao;
import com.softlabs.database.entities.StoriesDao;
import com.softlabs.database.entities.userConfiguration.UserConfigurationDao;
import kotlin.Metadata;
/* compiled from: AppDataBase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/softlabs/database/AppDataBase;", "Landroidx/room/RoomDatabase;", "()V", "promoDao", "Lcom/softlabs/database/entities/PromoBlockersDao;", "registrationIpDataDao", "Lcom/softlabs/database/entities/RegistrationIpDataDao;", "storiesDao", "Lcom/softlabs/database/entities/StoriesDao;", "userConfigurationDao", "Lcom/softlabs/database/entities/userConfiguration/UserConfigurationDao;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class AppDataBase extends RoomDatabase {
    public abstract PromoBlockersDao promoDao();

    public abstract RegistrationIpDataDao registrationIpDataDao();

    public abstract StoriesDao storiesDao();

    public abstract UserConfigurationDao userConfigurationDao();
}
