package com.dam.agendatelefonica.ui.activities;

/**
 * Activity que muestra los detalles completos de un contacto.
 * Permite editar, eliminar o llamar al contacto.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0012\u0010!\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\u001bH\u0014J\b\u0010%\u001a\u00020&H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/dam/agendatelefonica/ui/activities/ContactDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "btnEditar", "Landroid/widget/Button;", "btnEliminar", "btnLlamar", "contactoDao", "Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "getContactoDao", "()Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "contactoDao$delegate", "Lkotlin/Lazy;", "contactoId", "", "imgFoto", "Lde/hdodenhof/circleimageview/CircleImageView;", "labelDireccion", "Landroid/widget/TextView;", "labelTelSecundario", "tvDireccion", "tvGrupo", "tvInicial", "tvNombre", "tvTelefonoMovil", "tvTelefonoSecundario", "cargarContacto", "", "mostrarDialogoEliminar", "mostrarInicial", "nombre", "", "grupo", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onSupportNavigateUp", "", "app_debug"})
public final class ContactDetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private de.hdodenhof.circleimageview.CircleImageView imgFoto;
    private android.widget.TextView tvInicial;
    private android.widget.TextView tvNombre;
    private android.widget.TextView tvGrupo;
    private android.widget.TextView tvTelefonoMovil;
    private android.widget.TextView tvTelefonoSecundario;
    private android.widget.TextView labelTelSecundario;
    private android.widget.TextView tvDireccion;
    private android.widget.TextView labelDireccion;
    private android.widget.Button btnEditar;
    private android.widget.Button btnEliminar;
    private android.widget.Button btnLlamar;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy contactoDao$delegate = null;
    private int contactoId = -1;
    
    public ContactDetailActivity() {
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
     * Carga los datos del contacto y los muestra en la pantalla.
     */
    private final void cargarContacto() {
    }
    
    /**
     * Muestra la inicial del contacto cuando no hay foto.
     */
    private final void mostrarInicial(java.lang.String nombre, java.lang.String grupo) {
    }
    
    /**
     * Diálogo de confirmación para eliminar el contacto.
     */
    private final void mostrarDialogoEliminar() {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}