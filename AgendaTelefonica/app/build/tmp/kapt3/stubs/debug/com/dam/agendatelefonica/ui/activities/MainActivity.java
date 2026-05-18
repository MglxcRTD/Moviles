package com.dam.agendatelefonica.ui.activities;

/**
 * Activity principal que muestra la lista de contactos.
 * Permite buscar, filtrar por grupo, añadir, editar y eliminar contactos.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0018H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/dam/agendatelefonica/ui/activities/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapter", "Lcom/dam/agendatelefonica/ui/adapter/ContactoAdapter;", "contactoDao", "Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "getContactoDao", "()Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "contactoDao$delegate", "Lkotlin/Lazy;", "fabAnadir", "Lcom/google/android/material/floatingactionbutton/FloatingActionButton;", "grupoSeleccionado", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "searchView", "Landroid/widget/SearchView;", "spinnerGrupo", "Landroid/widget/Spinner;", "tvVacio", "Landroid/widget/TextView;", "buscarContactos", "", "texto", "cargarContactos", "configurarSpinnerGrupos", "mostrarDialogoEliminar", "contacto", "Lcom/dam/agendatelefonica/data/entity/ContactoEntity;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "app_debug"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private androidx.recyclerview.widget.RecyclerView recyclerView;
    private com.dam.agendatelefonica.ui.adapter.ContactoAdapter adapter;
    private com.google.android.material.floatingactionbutton.FloatingActionButton fabAnadir;
    private android.widget.Spinner spinnerGrupo;
    private android.widget.SearchView searchView;
    private android.widget.TextView tvVacio;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy contactoDao$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String grupoSeleccionado = "Todos";
    
    public MainActivity() {
        super();
    }
    
    private final com.dam.agendatelefonica.data.dao.ContactoDao getContactoDao() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    /**
     * Carga los contactos desde la base de datos usando corrutinas.
     * Filtra por grupo si hay uno seleccionado.
     */
    private final void cargarContactos() {
    }
    
    /**
     * Busca contactos por nombre o apellido.
     */
    private final void buscarContactos(java.lang.String texto) {
    }
    
    /**
     * Configura el Spinner con los grupos disponibles.
     */
    private final void configurarSpinnerGrupos() {
    }
    
    /**
     * Muestra un diálogo de confirmación para eliminar un contacto.
     */
    private final void mostrarDialogoEliminar(com.dam.agendatelefonica.data.entity.ContactoEntity contacto) {
    }
}