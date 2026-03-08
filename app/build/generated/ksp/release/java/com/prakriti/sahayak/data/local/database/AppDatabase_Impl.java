package com.prakriti.sahayak.data.local.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile TimelineDao _timelineDao;

  private volatile CalculationDao _calculationDao;

  private volatile DailyTaskDao _dailyTaskDao;

  private volatile AchievementDao _achievementDao;

  private volatile FarmerProgressDao _farmerProgressDao;

  private volatile FarmerProfileDao _farmerProfileDao;

  private volatile AIInsightDao _aIInsightDao;

  private volatile ReminderDao _reminderDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `timeline` (`id` INTEGER NOT NULL, `currentYear` INTEGER NOT NULL, `startDate` INTEGER NOT NULL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `calculations` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cowCount` INTEGER NOT NULL, `buffaloCount` INTEGER NOT NULL, `landSizeAcres` REAL NOT NULL, `cowDungKg` REAL NOT NULL, `cowUrineLiters` REAL NOT NULL, `jaggeryKg` REAL NOT NULL, `pulseFlourKg` REAL NOT NULL, `soilKg` REAL NOT NULL, `waterLiters` REAL NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `daily_tasks` (`id` TEXT NOT NULL, `date` INTEGER NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `category` TEXT NOT NULL, `phase` TEXT NOT NULL, `points` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, `completedAt` INTEGER, `priority` TEXT NOT NULL, `language` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_daily_tasks_date` ON `daily_tasks` (`date`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_daily_tasks_isCompleted` ON `daily_tasks` (`isCompleted`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `achievements` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `iconName` TEXT NOT NULL, `points` INTEGER NOT NULL, `unlockedAt` INTEGER, `requirementType` TEXT NOT NULL, `requirementValue` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `farmer_progress` (`id` TEXT NOT NULL, `totalPoints` INTEGER NOT NULL, `currentStreak` INTEGER NOT NULL, `longestStreak` INTEGER NOT NULL, `lastCompletionDate` INTEGER, `currentPhase` TEXT NOT NULL, `journeyStartDate` INTEGER NOT NULL, `tasksCompleted` INTEGER NOT NULL, `achievementsUnlocked` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `farmer_profile` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `language` TEXT NOT NULL, `village` TEXT NOT NULL, `district` TEXT NOT NULL, `state` TEXT NOT NULL, `latitude` REAL, `longitude` REAL, `totalLandAcres` REAL NOT NULL, `cowCount` INTEGER NOT NULL, `buffaloCount` INTEGER NOT NULL, `transitionStartDate` INTEGER NOT NULL, `onboardingCompleted` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `ai_insights` (`id` TEXT NOT NULL, `generatedAt` INTEGER NOT NULL, `insightType` TEXT NOT NULL, `content` TEXT NOT NULL, `language` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `scheduled_reminders` (`id` TEXT NOT NULL, `taskId` TEXT NOT NULL, `reminderTime` INTEGER NOT NULL, `isDismissed` INTEGER NOT NULL, `notificationType` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd290873523db0999dacc476b0571375a')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `timeline`");
        db.execSQL("DROP TABLE IF EXISTS `calculations`");
        db.execSQL("DROP TABLE IF EXISTS `daily_tasks`");
        db.execSQL("DROP TABLE IF EXISTS `achievements`");
        db.execSQL("DROP TABLE IF EXISTS `farmer_progress`");
        db.execSQL("DROP TABLE IF EXISTS `farmer_profile`");
        db.execSQL("DROP TABLE IF EXISTS `ai_insights`");
        db.execSQL("DROP TABLE IF EXISTS `scheduled_reminders`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTimeline = new HashMap<String, TableInfo.Column>(4);
        _columnsTimeline.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTimeline.put("currentYear", new TableInfo.Column("currentYear", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTimeline.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTimeline.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTimeline = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTimeline = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTimeline = new TableInfo("timeline", _columnsTimeline, _foreignKeysTimeline, _indicesTimeline);
        final TableInfo _existingTimeline = TableInfo.read(db, "timeline");
        if (!_infoTimeline.equals(_existingTimeline)) {
          return new RoomOpenHelper.ValidationResult(false, "timeline(com.prakriti.sahayak.data.local.entities.TimelineEntity).\n"
                  + " Expected:\n" + _infoTimeline + "\n"
                  + " Found:\n" + _existingTimeline);
        }
        final HashMap<String, TableInfo.Column> _columnsCalculations = new HashMap<String, TableInfo.Column>(11);
        _columnsCalculations.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("cowCount", new TableInfo.Column("cowCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("buffaloCount", new TableInfo.Column("buffaloCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("landSizeAcres", new TableInfo.Column("landSizeAcres", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("cowDungKg", new TableInfo.Column("cowDungKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("cowUrineLiters", new TableInfo.Column("cowUrineLiters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("jaggeryKg", new TableInfo.Column("jaggeryKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("pulseFlourKg", new TableInfo.Column("pulseFlourKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("soilKg", new TableInfo.Column("soilKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("waterLiters", new TableInfo.Column("waterLiters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalculations.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCalculations = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCalculations = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCalculations = new TableInfo("calculations", _columnsCalculations, _foreignKeysCalculations, _indicesCalculations);
        final TableInfo _existingCalculations = TableInfo.read(db, "calculations");
        if (!_infoCalculations.equals(_existingCalculations)) {
          return new RoomOpenHelper.ValidationResult(false, "calculations(com.prakriti.sahayak.data.local.entities.CalculationEntity).\n"
                  + " Expected:\n" + _infoCalculations + "\n"
                  + " Found:\n" + _existingCalculations);
        }
        final HashMap<String, TableInfo.Column> _columnsDailyTasks = new HashMap<String, TableInfo.Column>(11);
        _columnsDailyTasks.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("phase", new TableInfo.Column("phase", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("points", new TableInfo.Column("points", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("completedAt", new TableInfo.Column("completedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("priority", new TableInfo.Column("priority", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyTasks.put("language", new TableInfo.Column("language", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDailyTasks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDailyTasks = new HashSet<TableInfo.Index>(2);
        _indicesDailyTasks.add(new TableInfo.Index("index_daily_tasks_date", false, Arrays.asList("date"), Arrays.asList("ASC")));
        _indicesDailyTasks.add(new TableInfo.Index("index_daily_tasks_isCompleted", false, Arrays.asList("isCompleted"), Arrays.asList("ASC")));
        final TableInfo _infoDailyTasks = new TableInfo("daily_tasks", _columnsDailyTasks, _foreignKeysDailyTasks, _indicesDailyTasks);
        final TableInfo _existingDailyTasks = TableInfo.read(db, "daily_tasks");
        if (!_infoDailyTasks.equals(_existingDailyTasks)) {
          return new RoomOpenHelper.ValidationResult(false, "daily_tasks(com.prakriti.sahayak.data.local.entities.DailyTaskEntity).\n"
                  + " Expected:\n" + _infoDailyTasks + "\n"
                  + " Found:\n" + _existingDailyTasks);
        }
        final HashMap<String, TableInfo.Column> _columnsAchievements = new HashMap<String, TableInfo.Column>(8);
        _columnsAchievements.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("iconName", new TableInfo.Column("iconName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("points", new TableInfo.Column("points", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("unlockedAt", new TableInfo.Column("unlockedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("requirementType", new TableInfo.Column("requirementType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAchievements.put("requirementValue", new TableInfo.Column("requirementValue", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAchievements = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAchievements = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAchievements = new TableInfo("achievements", _columnsAchievements, _foreignKeysAchievements, _indicesAchievements);
        final TableInfo _existingAchievements = TableInfo.read(db, "achievements");
        if (!_infoAchievements.equals(_existingAchievements)) {
          return new RoomOpenHelper.ValidationResult(false, "achievements(com.prakriti.sahayak.data.local.entities.AchievementEntity).\n"
                  + " Expected:\n" + _infoAchievements + "\n"
                  + " Found:\n" + _existingAchievements);
        }
        final HashMap<String, TableInfo.Column> _columnsFarmerProgress = new HashMap<String, TableInfo.Column>(9);
        _columnsFarmerProgress.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("totalPoints", new TableInfo.Column("totalPoints", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("currentStreak", new TableInfo.Column("currentStreak", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("longestStreak", new TableInfo.Column("longestStreak", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("lastCompletionDate", new TableInfo.Column("lastCompletionDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("currentPhase", new TableInfo.Column("currentPhase", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("journeyStartDate", new TableInfo.Column("journeyStartDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("tasksCompleted", new TableInfo.Column("tasksCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProgress.put("achievementsUnlocked", new TableInfo.Column("achievementsUnlocked", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFarmerProgress = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFarmerProgress = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFarmerProgress = new TableInfo("farmer_progress", _columnsFarmerProgress, _foreignKeysFarmerProgress, _indicesFarmerProgress);
        final TableInfo _existingFarmerProgress = TableInfo.read(db, "farmer_progress");
        if (!_infoFarmerProgress.equals(_existingFarmerProgress)) {
          return new RoomOpenHelper.ValidationResult(false, "farmer_progress(com.prakriti.sahayak.data.local.entities.FarmerProgressEntity).\n"
                  + " Expected:\n" + _infoFarmerProgress + "\n"
                  + " Found:\n" + _existingFarmerProgress);
        }
        final HashMap<String, TableInfo.Column> _columnsFarmerProfile = new HashMap<String, TableInfo.Column>(15);
        _columnsFarmerProfile.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("language", new TableInfo.Column("language", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("village", new TableInfo.Column("village", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("district", new TableInfo.Column("district", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("latitude", new TableInfo.Column("latitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("longitude", new TableInfo.Column("longitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("totalLandAcres", new TableInfo.Column("totalLandAcres", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("cowCount", new TableInfo.Column("cowCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("buffaloCount", new TableInfo.Column("buffaloCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("transitionStartDate", new TableInfo.Column("transitionStartDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("onboardingCompleted", new TableInfo.Column("onboardingCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFarmerProfile.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFarmerProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFarmerProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFarmerProfile = new TableInfo("farmer_profile", _columnsFarmerProfile, _foreignKeysFarmerProfile, _indicesFarmerProfile);
        final TableInfo _existingFarmerProfile = TableInfo.read(db, "farmer_profile");
        if (!_infoFarmerProfile.equals(_existingFarmerProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "farmer_profile(com.prakriti.sahayak.data.local.entities.FarmerProfileEntity).\n"
                  + " Expected:\n" + _infoFarmerProfile + "\n"
                  + " Found:\n" + _existingFarmerProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsAiInsights = new HashMap<String, TableInfo.Column>(5);
        _columnsAiInsights.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiInsights.put("generatedAt", new TableInfo.Column("generatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiInsights.put("insightType", new TableInfo.Column("insightType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiInsights.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAiInsights.put("language", new TableInfo.Column("language", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysAiInsights = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesAiInsights = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoAiInsights = new TableInfo("ai_insights", _columnsAiInsights, _foreignKeysAiInsights, _indicesAiInsights);
        final TableInfo _existingAiInsights = TableInfo.read(db, "ai_insights");
        if (!_infoAiInsights.equals(_existingAiInsights)) {
          return new RoomOpenHelper.ValidationResult(false, "ai_insights(com.prakriti.sahayak.data.local.entities.AIInsightEntity).\n"
                  + " Expected:\n" + _infoAiInsights + "\n"
                  + " Found:\n" + _existingAiInsights);
        }
        final HashMap<String, TableInfo.Column> _columnsScheduledReminders = new HashMap<String, TableInfo.Column>(5);
        _columnsScheduledReminders.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScheduledReminders.put("taskId", new TableInfo.Column("taskId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScheduledReminders.put("reminderTime", new TableInfo.Column("reminderTime", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScheduledReminders.put("isDismissed", new TableInfo.Column("isDismissed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsScheduledReminders.put("notificationType", new TableInfo.Column("notificationType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysScheduledReminders = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesScheduledReminders = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoScheduledReminders = new TableInfo("scheduled_reminders", _columnsScheduledReminders, _foreignKeysScheduledReminders, _indicesScheduledReminders);
        final TableInfo _existingScheduledReminders = TableInfo.read(db, "scheduled_reminders");
        if (!_infoScheduledReminders.equals(_existingScheduledReminders)) {
          return new RoomOpenHelper.ValidationResult(false, "scheduled_reminders(com.prakriti.sahayak.data.local.entities.ReminderEntity).\n"
                  + " Expected:\n" + _infoScheduledReminders + "\n"
                  + " Found:\n" + _existingScheduledReminders);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "d290873523db0999dacc476b0571375a", "39e411e94317d97e0e6248d7b41c31d7");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "timeline","calculations","daily_tasks","achievements","farmer_progress","farmer_profile","ai_insights","scheduled_reminders");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `timeline`");
      _db.execSQL("DELETE FROM `calculations`");
      _db.execSQL("DELETE FROM `daily_tasks`");
      _db.execSQL("DELETE FROM `achievements`");
      _db.execSQL("DELETE FROM `farmer_progress`");
      _db.execSQL("DELETE FROM `farmer_profile`");
      _db.execSQL("DELETE FROM `ai_insights`");
      _db.execSQL("DELETE FROM `scheduled_reminders`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TimelineDao.class, TimelineDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CalculationDao.class, CalculationDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DailyTaskDao.class, DailyTaskDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AchievementDao.class, AchievementDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FarmerProgressDao.class, FarmerProgressDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FarmerProfileDao.class, FarmerProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AIInsightDao.class, AIInsightDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ReminderDao.class, ReminderDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TimelineDao timelineDao() {
    if (_timelineDao != null) {
      return _timelineDao;
    } else {
      synchronized(this) {
        if(_timelineDao == null) {
          _timelineDao = new TimelineDao_Impl(this);
        }
        return _timelineDao;
      }
    }
  }

  @Override
  public CalculationDao calculationDao() {
    if (_calculationDao != null) {
      return _calculationDao;
    } else {
      synchronized(this) {
        if(_calculationDao == null) {
          _calculationDao = new CalculationDao_Impl(this);
        }
        return _calculationDao;
      }
    }
  }

  @Override
  public DailyTaskDao dailyTaskDao() {
    if (_dailyTaskDao != null) {
      return _dailyTaskDao;
    } else {
      synchronized(this) {
        if(_dailyTaskDao == null) {
          _dailyTaskDao = new DailyTaskDao_Impl(this);
        }
        return _dailyTaskDao;
      }
    }
  }

  @Override
  public AchievementDao achievementDao() {
    if (_achievementDao != null) {
      return _achievementDao;
    } else {
      synchronized(this) {
        if(_achievementDao == null) {
          _achievementDao = new AchievementDao_Impl(this);
        }
        return _achievementDao;
      }
    }
  }

  @Override
  public FarmerProgressDao farmerProgressDao() {
    if (_farmerProgressDao != null) {
      return _farmerProgressDao;
    } else {
      synchronized(this) {
        if(_farmerProgressDao == null) {
          _farmerProgressDao = new FarmerProgressDao_Impl(this);
        }
        return _farmerProgressDao;
      }
    }
  }

  @Override
  public FarmerProfileDao farmerProfileDao() {
    if (_farmerProfileDao != null) {
      return _farmerProfileDao;
    } else {
      synchronized(this) {
        if(_farmerProfileDao == null) {
          _farmerProfileDao = new FarmerProfileDao_Impl(this);
        }
        return _farmerProfileDao;
      }
    }
  }

  @Override
  public AIInsightDao aiInsightDao() {
    if (_aIInsightDao != null) {
      return _aIInsightDao;
    } else {
      synchronized(this) {
        if(_aIInsightDao == null) {
          _aIInsightDao = new AIInsightDao_Impl(this);
        }
        return _aIInsightDao;
      }
    }
  }

  @Override
  public ReminderDao reminderDao() {
    if (_reminderDao != null) {
      return _reminderDao;
    } else {
      synchronized(this) {
        if(_reminderDao == null) {
          _reminderDao = new ReminderDao_Impl(this);
        }
        return _reminderDao;
      }
    }
  }
}
