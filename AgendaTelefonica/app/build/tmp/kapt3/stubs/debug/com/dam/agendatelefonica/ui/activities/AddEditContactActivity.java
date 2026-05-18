package com.dam.agendatelefonica.ui.activities;

/**
 * Activity para añadir un nuevo contacto o editar uno existente.
 * Si recibe un CONTACTO_ID, entra en modo edición.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020\'H\u0002J\b\u0010(\u001a\u00020\'H\u0002J\b\u0010)\u001a\u00020\'H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010\"2\u0006\u0010+\u001a\u00020\"H\u0002J\b\u0010,\u001a\u00020\'H\u0002J\b\u0010-\u001a\u00020\'H\u0002J\u0012\u0010.\u001a\u00020\'2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u000202H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00150\u00150\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00150\u00150\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\"0\"0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2 = {"Lcom/dam/agendatelefonica/ui/activities/AddEditContactActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "btnFoto", "Landroid/widget/Button;", "btnGuardar", "contactoDao", "Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "getContactoDao", "()Lcom/dam/agendatelefonica/data/dao/ContactoDao;", "contactoDao$delegate", "Lkotlin/Lazy;", "contactoId", "", "etApellidos", "Landroid/widget/EditText;", "etDireccion", "etNombre", "etTelefonoMovil", "etTelefonoSecundario", "fotoUri", "", "grupos", "", "[Ljava/lang/String;", "imgFoto", "Lde/hdodenhof/circleimageview/CircleImageView;", "permisoLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "seleccionarImagenLauncher", "spinnerGrupo", "Landroid/widget/Spinner;", "tempCameraUri", "Landroid/net/Uri;", "tomarFotoLauncher", "tvTitulo", "Landroid/widget/TextView;", "abrirCamara", "", "cargarDatosContacto", "comprobarPermisosYSeleccionarFoto", "copiarImagenInterna", "uri", "guardarContacto", "mostrarOpcionesFoto", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "", "app_debug"})
public final class AddEditContactActivity extends androidx.appcompat.app.AppCompatActivity {
    private de.hdodenhof.circleimageview.CircleImageView imgFoto;
    private android.widget.Button btnFoto;
    private android.widget.EditText etNombre;
    private android.widget.EditText etApellidos;
    private android.widget.EditText etTelefonoMovil;
    private android.widget.EditText etTelefonoSecundario;
    private android.widget.Spinner spinnerGrupo;
    private android.widget.EditText etDireccion;
    private android.widget.Button btnGuardar;
    private android.widget.TextView tvTitulo;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy contactoDao$delegate = null;
    private int contactoId = -1;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String fotoUri;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri tempCameraUri;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String[] grupos = {"General", "Familia", "Amigos", "Trabajo", "Estudios"};
    
    /**
     * Launcher para seleccionar imagen de la galería.
     * Copia la imagen al almacenamiento interno para persistirla.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> seleccionarImagenLauncher = null;
    
    /**
     * Launcher para tomar foto con la cámara.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<android.net.Uri> tomarFotoLauncher = null;
    
    /**
     * Launcher para pedir permisos.
     */
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> permisoLauncher = null;
    
    public AddEditContactActivity() {
        super();
    }
    
    private final com.dam.agendatelefonica.data.dao.ContactoDao getContactoDao() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    /**
     * Carga los datos del contacto existente en los campos del formulario.
     */
    private final void cargarDatosContacto() {
    }
    
    /**
     * Valida los campos y guarda el contacto (inserción o actualización).
     */
    private final void guardarContacto() {
    }
    
    /**
     * Comprueba permisos y abre las opciones de foto.
     */
    private final void comprobarPermisosYSeleccionarFoto() {
    }
    
    /**
     * Muestra un diálogo para elegir entre cámara o galería.
     */
    private final void mostrarOpcionesFoto() {
    }
    
    /**
     * Abre la cámara para tomar una foto.
     */
    private final void abrirCamara() {
    }
    
    /**
     * Copia una imagen al almacenamiento interno para que persista.
     */
    private final android.net.Uri copiarImagenInterna(android.net.Uri uri) {
        return null;
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}