package com.prakriti.sahayak.data.local.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.prakriti.sahayak.data.local.entities.CalculationEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CalculationDao_Impl implements CalculationDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CalculationEntity> __insertionAdapterOfCalculationEntity;

  public CalculationDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCalculationEntity = new EntityInsertionAdapter<CalculationEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `calculations` (`id`,`cowCount`,`buffaloCount`,`landSizeAcres`,`cowDungKg`,`cowUrineLiters`,`jaggeryKg`,`pulseFlourKg`,`soilKg`,`waterLiters`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CalculationEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCowCount());
        statement.bindLong(3, entity.getBuffaloCount());
        statement.bindDouble(4, entity.getLandSizeAcres());
        statement.bindDouble(5, entity.getCowDungKg());
        statement.bindDouble(6, entity.getCowUrineLiters());
        statement.bindDouble(7, entity.getJaggeryKg());
        statement.bindDouble(8, entity.getPulseFlourKg());
        statement.bindDouble(9, entity.getSoilKg());
        statement.bindDouble(10, entity.getWaterLiters());
        statement.bindLong(11, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insertCalculation(final CalculationEntity calculation,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCalculationEntity.insert(calculation);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllCalculations(
      final Continuation<? super List<CalculationEntity>> $completion) {
    final String _sql = "SELECT * FROM calculations ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CalculationEntity>>() {
      @Override
      @NonNull
      public List<CalculationEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCowCount = CursorUtil.getColumnIndexOrThrow(_cursor, "cowCount");
          final int _cursorIndexOfBuffaloCount = CursorUtil.getColumnIndexOrThrow(_cursor, "buffaloCount");
          final int _cursorIndexOfLandSizeAcres = CursorUtil.getColumnIndexOrThrow(_cursor, "landSizeAcres");
          final int _cursorIndexOfCowDungKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cowDungKg");
          final int _cursorIndexOfCowUrineLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "cowUrineLiters");
          final int _cursorIndexOfJaggeryKg = CursorUtil.getColumnIndexOrThrow(_cursor, "jaggeryKg");
          final int _cursorIndexOfPulseFlourKg = CursorUtil.getColumnIndexOrThrow(_cursor, "pulseFlourKg");
          final int _cursorIndexOfSoilKg = CursorUtil.getColumnIndexOrThrow(_cursor, "soilKg");
          final int _cursorIndexOfWaterLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "waterLiters");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<CalculationEntity> _result = new ArrayList<CalculationEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CalculationEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpCowCount;
            _tmpCowCount = _cursor.getInt(_cursorIndexOfCowCount);
            final int _tmpBuffaloCount;
            _tmpBuffaloCount = _cursor.getInt(_cursorIndexOfBuffaloCount);
            final double _tmpLandSizeAcres;
            _tmpLandSizeAcres = _cursor.getDouble(_cursorIndexOfLandSizeAcres);
            final double _tmpCowDungKg;
            _tmpCowDungKg = _cursor.getDouble(_cursorIndexOfCowDungKg);
            final double _tmpCowUrineLiters;
            _tmpCowUrineLiters = _cursor.getDouble(_cursorIndexOfCowUrineLiters);
            final double _tmpJaggeryKg;
            _tmpJaggeryKg = _cursor.getDouble(_cursorIndexOfJaggeryKg);
            final double _tmpPulseFlourKg;
            _tmpPulseFlourKg = _cursor.getDouble(_cursorIndexOfPulseFlourKg);
            final double _tmpSoilKg;
            _tmpSoilKg = _cursor.getDouble(_cursorIndexOfSoilKg);
            final double _tmpWaterLiters;
            _tmpWaterLiters = _cursor.getDouble(_cursorIndexOfWaterLiters);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new CalculationEntity(_tmpId,_tmpCowCount,_tmpBuffaloCount,_tmpLandSizeAcres,_tmpCowDungKg,_tmpCowUrineLiters,_tmpJaggeryKg,_tmpPulseFlourKg,_tmpSoilKg,_tmpWaterLiters,_tmpTimestamp);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getLatestCalculation(final Continuation<? super CalculationEntity> $completion) {
    final String _sql = "SELECT * FROM calculations ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CalculationEntity>() {
      @Override
      @Nullable
      public CalculationEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCowCount = CursorUtil.getColumnIndexOrThrow(_cursor, "cowCount");
          final int _cursorIndexOfBuffaloCount = CursorUtil.getColumnIndexOrThrow(_cursor, "buffaloCount");
          final int _cursorIndexOfLandSizeAcres = CursorUtil.getColumnIndexOrThrow(_cursor, "landSizeAcres");
          final int _cursorIndexOfCowDungKg = CursorUtil.getColumnIndexOrThrow(_cursor, "cowDungKg");
          final int _cursorIndexOfCowUrineLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "cowUrineLiters");
          final int _cursorIndexOfJaggeryKg = CursorUtil.getColumnIndexOrThrow(_cursor, "jaggeryKg");
          final int _cursorIndexOfPulseFlourKg = CursorUtil.getColumnIndexOrThrow(_cursor, "pulseFlourKg");
          final int _cursorIndexOfSoilKg = CursorUtil.getColumnIndexOrThrow(_cursor, "soilKg");
          final int _cursorIndexOfWaterLiters = CursorUtil.getColumnIndexOrThrow(_cursor, "waterLiters");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final CalculationEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpCowCount;
            _tmpCowCount = _cursor.getInt(_cursorIndexOfCowCount);
            final int _tmpBuffaloCount;
            _tmpBuffaloCount = _cursor.getInt(_cursorIndexOfBuffaloCount);
            final double _tmpLandSizeAcres;
            _tmpLandSizeAcres = _cursor.getDouble(_cursorIndexOfLandSizeAcres);
            final double _tmpCowDungKg;
            _tmpCowDungKg = _cursor.getDouble(_cursorIndexOfCowDungKg);
            final double _tmpCowUrineLiters;
            _tmpCowUrineLiters = _cursor.getDouble(_cursorIndexOfCowUrineLiters);
            final double _tmpJaggeryKg;
            _tmpJaggeryKg = _cursor.getDouble(_cursorIndexOfJaggeryKg);
            final double _tmpPulseFlourKg;
            _tmpPulseFlourKg = _cursor.getDouble(_cursorIndexOfPulseFlourKg);
            final double _tmpSoilKg;
            _tmpSoilKg = _cursor.getDouble(_cursorIndexOfSoilKg);
            final double _tmpWaterLiters;
            _tmpWaterLiters = _cursor.getDouble(_cursorIndexOfWaterLiters);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result = new CalculationEntity(_tmpId,_tmpCowCount,_tmpBuffaloCount,_tmpLandSizeAcres,_tmpCowDungKg,_tmpCowUrineLiters,_tmpJaggeryKg,_tmpPulseFlourKg,_tmpSoilKg,_tmpWaterLiters,_tmpTimestamp);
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
