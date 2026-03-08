package com.prakriti.sahayak.data.local.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.prakriti.sahayak.data.local.entities.FarmerProgressEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FarmerProgressDao_Impl implements FarmerProgressDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FarmerProgressEntity> __insertionAdapterOfFarmerProgressEntity;

  public FarmerProgressDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFarmerProgressEntity = new EntityInsertionAdapter<FarmerProgressEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `farmer_progress` (`id`,`totalPoints`,`currentStreak`,`longestStreak`,`lastCompletionDate`,`currentPhase`,`journeyStartDate`,`tasksCompleted`,`achievementsUnlocked`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FarmerProgressEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindLong(2, entity.getTotalPoints());
        statement.bindLong(3, entity.getCurrentStreak());
        statement.bindLong(4, entity.getLongestStreak());
        if (entity.getLastCompletionDate() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getLastCompletionDate());
        }
        statement.bindString(6, entity.getCurrentPhase());
        statement.bindLong(7, entity.getJourneyStartDate());
        statement.bindLong(8, entity.getTasksCompleted());
        statement.bindString(9, entity.getAchievementsUnlocked());
      }
    };
  }

  @Override
  public Object insertOrUpdate(final FarmerProgressEntity progress,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFarmerProgressEntity.insert(progress);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object addPoints(final int points, final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> FarmerProgressDao.DefaultImpls.addPoints(FarmerProgressDao_Impl.this, points, __cont), $completion);
  }

  @Override
  public Object updateStreak(final int streak, final long date,
      final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> FarmerProgressDao.DefaultImpls.updateStreak(FarmerProgressDao_Impl.this, streak, date, __cont), $completion);
  }

  @Override
  public Object incrementTasksCompleted(final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> FarmerProgressDao.DefaultImpls.incrementTasksCompleted(FarmerProgressDao_Impl.this, __cont), $completion);
  }

  @Override
  public Object unlockAchievement(final String achievementId,
      final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> FarmerProgressDao.DefaultImpls.unlockAchievement(FarmerProgressDao_Impl.this, achievementId, __cont), $completion);
  }

  @Override
  public Object getProgress(final Continuation<? super FarmerProgressEntity> $completion) {
    final String _sql = "SELECT * FROM farmer_progress WHERE id = 'singleton'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<FarmerProgressEntity>() {
      @Override
      @Nullable
      public FarmerProgressEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTotalPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "totalPoints");
          final int _cursorIndexOfCurrentStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "currentStreak");
          final int _cursorIndexOfLongestStreak = CursorUtil.getColumnIndexOrThrow(_cursor, "longestStreak");
          final int _cursorIndexOfLastCompletionDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastCompletionDate");
          final int _cursorIndexOfCurrentPhase = CursorUtil.getColumnIndexOrThrow(_cursor, "currentPhase");
          final int _cursorIndexOfJourneyStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "journeyStartDate");
          final int _cursorIndexOfTasksCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "tasksCompleted");
          final int _cursorIndexOfAchievementsUnlocked = CursorUtil.getColumnIndexOrThrow(_cursor, "achievementsUnlocked");
          final FarmerProgressEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final int _tmpTotalPoints;
            _tmpTotalPoints = _cursor.getInt(_cursorIndexOfTotalPoints);
            final int _tmpCurrentStreak;
            _tmpCurrentStreak = _cursor.getInt(_cursorIndexOfCurrentStreak);
            final int _tmpLongestStreak;
            _tmpLongestStreak = _cursor.getInt(_cursorIndexOfLongestStreak);
            final Long _tmpLastCompletionDate;
            if (_cursor.isNull(_cursorIndexOfLastCompletionDate)) {
              _tmpLastCompletionDate = null;
            } else {
              _tmpLastCompletionDate = _cursor.getLong(_cursorIndexOfLastCompletionDate);
            }
            final String _tmpCurrentPhase;
            _tmpCurrentPhase = _cursor.getString(_cursorIndexOfCurrentPhase);
            final long _tmpJourneyStartDate;
            _tmpJourneyStartDate = _cursor.getLong(_cursorIndexOfJourneyStartDate);
            final int _tmpTasksCompleted;
            _tmpTasksCompleted = _cursor.getInt(_cursorIndexOfTasksCompleted);
            final String _tmpAchievementsUnlocked;
            _tmpAchievementsUnlocked = _cursor.getString(_cursorIndexOfAchievementsUnlocked);
            _result = new FarmerProgressEntity(_tmpId,_tmpTotalPoints,_tmpCurrentStreak,_tmpLongestStreak,_tmpLastCompletionDate,_tmpCurrentPhase,_tmpJourneyStartDate,_tmpTasksCompleted,_tmpAchievementsUnlocked);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
