package com.dam.agendatelefonica.data.dao;

/**
 * DAO (Data Access Object) para realizar operaciones CRUD
 * sobre la tabla de contactos.
 * Se usan funciones suspend para ejecutarlas en corrutinas.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0013\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a7@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0017"}, d2 = {"Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "", "actualizarContacto", "", "contacto", "Lcom/dam/agendatelefonica/data/entity/ContactoEntity;", "(Lcom/dam/agendatelefonica/data/entity/ContactoEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarContactos", "", "texto", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminarContacto", "insertarContacto", "obtenerContactoPorId", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerContactosPorGrupo", "grupo", "obtenerGrupos", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerTodosContactos", "app_debug"})
@androidx.room.Dao()
public abstract interface ContactoDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarContacto(@org.jetbrains.annotations.NotNull()
    com.dam.agendatelefonica.data.entity.ContactoEntity contacto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM contactos ORDER BY nombre ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTodosContactos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM contactos WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerContactoPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.dam.agendatelefonica.data.entity.ContactoEntity> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarContacto(@org.jetbrains.annotations.NotNull()
    com.dam.agendatelefonica.data.entity.ContactoEntity contacto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminarContacto(@org.jetbrains.annotations.NotNull()
    com.dam.agendatelefonica.data.entity.ContactoEntity contacto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM contactos WHERE grupo = :grupo ORDER BY nombre ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerContactosPorGrupo(@org.jetbrains.annotations.NotNull()
    java.lang.String grupo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity>> $completion);
    
    @androidx.room.Query(value = "SELECT DISTINCT grupo FROM contactos ORDER BY grupo ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerGrupos(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM contactos WHERE nombre LIKE \'%\' || :texto || \'%\' OR apellidos LIKE \'%\' || :texto || \'%\' ORDER BY nombre ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object buscarContactos(@org.jetbrains.annotations.NotNull()
    java.lang.String texto, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity>> $completion);
}