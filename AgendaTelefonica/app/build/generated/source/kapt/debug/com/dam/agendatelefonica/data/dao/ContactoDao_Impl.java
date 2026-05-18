package com.dam.agendatelefonica.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.dam.agendatelefonica.data.entity.ContactoEntity;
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
public final class ContactoDao_Impl implements ContactoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ContactoEntity> __insertionAdapterOfContactoEntity;

  private final EntityDeletionOrUpdateAdapter<ContactoEntity> __deletionAdapterOfContactoEntity;

  private final EntityDeletionOrUpdateAdapter<ContactoEntity> __updateAdapterOfContactoEntity;

  public ContactoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfContactoEntity = new EntityInsertionAdapter<ContactoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `contactos` (`id`,`nombre`,`apellidos`,`telefono_movil`,`telefono_secundario`,`grupo`,`direccion`,`foto_uri`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ContactoEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getApellidos() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getApellidos());
        }
        if (entity.getTelefonoMovil() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTelefonoMovil());
        }
        if (entity.getTelefonoSecundario() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getTelefonoSecundario());
        }
        if (entity.getGrupo() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getGrupo());
        }
        if (entity.getDireccion() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDireccion());
        }
        if (entity.getFotoUri() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFotoUri());
        }
      }
    };
    this.__deletionAdapterOfContactoEntity = new EntityDeletionOrUpdateAdapter<ContactoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `contactos` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ContactoEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfContactoEntity = new EntityDeletionOrUpdateAdapter<ContactoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `contactos` SET `id` = ?,`nombre` = ?,`apellidos` = ?,`telefono_movil` = ?,`telefono_secundario` = ?,`grupo` = ?,`direccion` = ?,`foto_uri` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ContactoEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getApellidos() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getApellidos());
        }
        if (entity.getTelefonoMovil() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTelefonoMovil());
        }
        if (entity.getTelefonoSecundario() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getTelefonoSecundario());
        }
        if (entity.getGrupo() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getGrupo());
        }
        if (entity.getDireccion() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDireccion());
        }
        if (entity.getFotoUri() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFotoUri());
        }
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insertarContacto(final ContactoEntity contacto,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfContactoEntity.insert(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminarContacto(final ContactoEntity contacto,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfContactoEntity.handle(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizarContacto(final ContactoEntity contacto,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfContactoEntity.handle(contacto);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object obtenerTodosContactos(
      final Continuation<? super List<ContactoEntity>> $completion) {
    final String _sql = "SELECT * FROM contactos ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ContactoEntity>>() {
      @Override
      @NonNull
      public List<ContactoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfApellidos = CursorUtil.getColumnIndexOrThrow(_cursor, "apellidos");
          final int _cursorIndexOfTelefonoMovil = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_movil");
          final int _cursorIndexOfTelefonoSecundario = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_secundario");
          final int _cursorIndexOfGrupo = CursorUtil.getColumnIndexOrThrow(_cursor, "grupo");
          final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
          final int _cursorIndexOfFotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "foto_uri");
          final List<ContactoEntity> _result = new ArrayList<ContactoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContactoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final String _tmpApellidos;
            if (_cursor.isNull(_cursorIndexOfApellidos)) {
              _tmpApellidos = null;
            } else {
              _tmpApellidos = _cursor.getString(_cursorIndexOfApellidos);
            }
            final String _tmpTelefonoMovil;
            if (_cursor.isNull(_cursorIndexOfTelefonoMovil)) {
              _tmpTelefonoMovil = null;
            } else {
              _tmpTelefonoMovil = _cursor.getString(_cursorIndexOfTelefonoMovil);
            }
            final String _tmpTelefonoSecundario;
            if (_cursor.isNull(_cursorIndexOfTelefonoSecundario)) {
              _tmpTelefonoSecundario = null;
            } else {
              _tmpTelefonoSecundario = _cursor.getString(_cursorIndexOfTelefonoSecundario);
            }
            final String _tmpGrupo;
            if (_cursor.isNull(_cursorIndexOfGrupo)) {
              _tmpGrupo = null;
            } else {
              _tmpGrupo = _cursor.getString(_cursorIndexOfGrupo);
            }
            final String _tmpDireccion;
            if (_cursor.isNull(_cursorIndexOfDireccion)) {
              _tmpDireccion = null;
            } else {
              _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
            }
            final String _tmpFotoUri;
            if (_cursor.isNull(_cursorIndexOfFotoUri)) {
              _tmpFotoUri = null;
            } else {
              _tmpFotoUri = _cursor.getString(_cursorIndexOfFotoUri);
            }
            _item = new ContactoEntity(_tmpId,_tmpNombre,_tmpApellidos,_tmpTelefonoMovil,_tmpTelefonoSecundario,_tmpGrupo,_tmpDireccion,_tmpFotoUri);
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
  public Object obtenerContactoPorId(final int id,
      final Continuation<? super ContactoEntity> $completion) {
    final String _sql = "SELECT * FROM contactos WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ContactoEntity>() {
      @Override
      @Nullable
      public ContactoEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfApellidos = CursorUtil.getColumnIndexOrThrow(_cursor, "apellidos");
          final int _cursorIndexOfTelefonoMovil = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_movil");
          final int _cursorIndexOfTelefonoSecundario = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_secundario");
          final int _cursorIndexOfGrupo = CursorUtil.getColumnIndexOrThrow(_cursor, "grupo");
          final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
          final int _cursorIndexOfFotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "foto_uri");
          final ContactoEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final String _tmpApellidos;
            if (_cursor.isNull(_cursorIndexOfApellidos)) {
              _tmpApellidos = null;
            } else {
              _tmpApellidos = _cursor.getString(_cursorIndexOfApellidos);
            }
            final String _tmpTelefonoMovil;
            if (_cursor.isNull(_cursorIndexOfTelefonoMovil)) {
              _tmpTelefonoMovil = null;
            } else {
              _tmpTelefonoMovil = _cursor.getString(_cursorIndexOfTelefonoMovil);
            }
            final String _tmpTelefonoSecundario;
            if (_cursor.isNull(_cursorIndexOfTelefonoSecundario)) {
              _tmpTelefonoSecundario = null;
            } else {
              _tmpTelefonoSecundario = _cursor.getString(_cursorIndexOfTelefonoSecundario);
            }
            final String _tmpGrupo;
            if (_cursor.isNull(_cursorIndexOfGrupo)) {
              _tmpGrupo = null;
            } else {
              _tmpGrupo = _cursor.getString(_cursorIndexOfGrupo);
            }
            final String _tmpDireccion;
            if (_cursor.isNull(_cursorIndexOfDireccion)) {
              _tmpDireccion = null;
            } else {
              _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
            }
            final String _tmpFotoUri;
            if (_cursor.isNull(_cursorIndexOfFotoUri)) {
              _tmpFotoUri = null;
            } else {
              _tmpFotoUri = _cursor.getString(_cursorIndexOfFotoUri);
            }
            _result = new ContactoEntity(_tmpId,_tmpNombre,_tmpApellidos,_tmpTelefonoMovil,_tmpTelefonoSecundario,_tmpGrupo,_tmpDireccion,_tmpFotoUri);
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

  @Override
  public Object obtenerContactosPorGrupo(final String grupo,
      final Continuation<? super List<ContactoEntity>> $completion) {
    final String _sql = "SELECT * FROM contactos WHERE grupo = ? ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (grupo == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, grupo);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ContactoEntity>>() {
      @Override
      @NonNull
      public List<ContactoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfApellidos = CursorUtil.getColumnIndexOrThrow(_cursor, "apellidos");
          final int _cursorIndexOfTelefonoMovil = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_movil");
          final int _cursorIndexOfTelefonoSecundario = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_secundario");
          final int _cursorIndexOfGrupo = CursorUtil.getColumnIndexOrThrow(_cursor, "grupo");
          final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
          final int _cursorIndexOfFotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "foto_uri");
          final List<ContactoEntity> _result = new ArrayList<ContactoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContactoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final String _tmpApellidos;
            if (_cursor.isNull(_cursorIndexOfApellidos)) {
              _tmpApellidos = null;
            } else {
              _tmpApellidos = _cursor.getString(_cursorIndexOfApellidos);
            }
            final String _tmpTelefonoMovil;
            if (_cursor.isNull(_cursorIndexOfTelefonoMovil)) {
              _tmpTelefonoMovil = null;
            } else {
              _tmpTelefonoMovil = _cursor.getString(_cursorIndexOfTelefonoMovil);
            }
            final String _tmpTelefonoSecundario;
            if (_cursor.isNull(_cursorIndexOfTelefonoSecundario)) {
              _tmpTelefonoSecundario = null;
            } else {
              _tmpTelefonoSecundario = _cursor.getString(_cursorIndexOfTelefonoSecundario);
            }
            final String _tmpGrupo;
            if (_cursor.isNull(_cursorIndexOfGrupo)) {
              _tmpGrupo = null;
            } else {
              _tmpGrupo = _cursor.getString(_cursorIndexOfGrupo);
            }
            final String _tmpDireccion;
            if (_cursor.isNull(_cursorIndexOfDireccion)) {
              _tmpDireccion = null;
            } else {
              _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
            }
            final String _tmpFotoUri;
            if (_cursor.isNull(_cursorIndexOfFotoUri)) {
              _tmpFotoUri = null;
            } else {
              _tmpFotoUri = _cursor.getString(_cursorIndexOfFotoUri);
            }
            _item = new ContactoEntity(_tmpId,_tmpNombre,_tmpApellidos,_tmpTelefonoMovil,_tmpTelefonoSecundario,_tmpGrupo,_tmpDireccion,_tmpFotoUri);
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
  public Object obtenerGrupos(final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT DISTINCT grupo FROM contactos ORDER BY grupo ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getString(0);
            }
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
  public Object buscarContactos(final String texto,
      final Continuation<? super List<ContactoEntity>> $completion) {
    final String _sql = "SELECT * FROM contactos WHERE nombre LIKE '%' || ? || '%' OR apellidos LIKE '%' || ? || '%' ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (texto == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, texto);
    }
    _argIndex = 2;
    if (texto == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, texto);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ContactoEntity>>() {
      @Override
      @NonNull
      public List<ContactoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
          final int _cursorIndexOfApellidos = CursorUtil.getColumnIndexOrThrow(_cursor, "apellidos");
          final int _cursorIndexOfTelefonoMovil = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_movil");
          final int _cursorIndexOfTelefonoSecundario = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono_secundario");
          final int _cursorIndexOfGrupo = CursorUtil.getColumnIndexOrThrow(_cursor, "grupo");
          final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
          final int _cursorIndexOfFotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "foto_uri");
          final List<ContactoEntity> _result = new ArrayList<ContactoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ContactoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            if (_cursor.isNull(_cursorIndexOfNombre)) {
              _tmpNombre = null;
            } else {
              _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            }
            final String _tmpApellidos;
            if (_cursor.isNull(_cursorIndexOfApellidos)) {
              _tmpApellidos = null;
            } else {
              _tmpApellidos = _cursor.getString(_cursorIndexOfApellidos);
            }
            final String _tmpTelefonoMovil;
            if (_cursor.isNull(_cursorIndexOfTelefonoMovil)) {
              _tmpTelefonoMovil = null;
            } else {
              _tmpTelefonoMovil = _cursor.getString(_cursorIndexOfTelefonoMovil);
            }
            final String _tmpTelefonoSecundario;
            if (_cursor.isNull(_cursorIndexOfTelefonoSecundario)) {
              _tmpTelefonoSecundario = null;
            } else {
              _tmpTelefonoSecundario = _cursor.getString(_cursorIndexOfTelefonoSecundario);
            }
            final String _tmpGrupo;
            if (_cursor.isNull(_cursorIndexOfGrupo)) {
              _tmpGrupo = null;
            } else {
              _tmpGrupo = _cursor.getString(_cursorIndexOfGrupo);
            }
            final String _tmpDireccion;
            if (_cursor.isNull(_cursorIndexOfDireccion)) {
              _tmpDireccion = null;
            } else {
              _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
            }
            final String _tmpFotoUri;
            if (_cursor.isNull(_cursorIndexOfFotoUri)) {
              _tmpFotoUri = null;
            } else {
              _tmpFotoUri = _cursor.getString(_cursorIndexOfFotoUri);
            }
            _item = new ContactoEntity(_tmpId,_tmpNombre,_tmpApellidos,_tmpTelefonoMovil,_tmpTelefonoSecundario,_tmpGrupo,_tmpDireccion,_tmpFotoUri);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
