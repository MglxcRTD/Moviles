package com.dam.agendatelefonica.ui.adapter;

/**
 * Adapter para mostrar la lista de contactos en un RecyclerView.
 * Recibe un listener para manejar clicks y long clicks.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0018B;\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u001c\u0010\u0012\u001a\u00020\b2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u001c\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2 = {"Lcom/dam/agendatelefonica/ui/adapter/ContactoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/dam/agendatelefonica/ui/adapter/ContactoAdapter$ContactoViewHolder;", "listaContactos", "", "Lcom/dam/agendatelefonica/data/entity/ContactoEntity;", "onContactoClick", "Lkotlin/Function1;", "", "onContactoLongClick", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "actualizarLista", "nuevaLista", "getItemCount", "", "mostrarInicial", "holder", "contacto", "onBindViewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ContactoViewHolder", "app_debug"})
public final class ContactoAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.dam.agendatelefonica.ui.adapter.ContactoAdapter.ContactoViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity> listaContactos;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.dam.agendatelefonica.data.entity.ContactoEntity, kotlin.Unit> onContactoClick = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.dam.agendatelefonica.data.entity.ContactoEntity, kotlin.Unit> onContactoLongClick = null;
    
    public ContactoAdapter(@org.jetbrains.annotations.NotNull()
    java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity> listaContactos, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.dam.agendatelefonica.data.entity.ContactoEntity, kotlin.Unit> onContactoClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.dam.agendatelefonica.data.entity.ContactoEntity, kotlin.Unit> onContactoLongClick) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.dam.agendatelefonica.ui.adapter.ContactoAdapter.ContactoViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.dam.agendatelefonica.ui.adapter.ContactoAdapter.ContactoViewHolder holder, int position) {
    }
    
    /**
     * Muestra la inicial del contacto cuando no tiene foto.
     */
    private final void mostrarInicial(com.dam.agendatelefonica.ui.adapter.ContactoAdapter.ContactoViewHolder holder, com.dam.agendatelefonica.data.entity.ContactoEntity contacto) {
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    /**
     * Actualiza la lista de contactos y refresca el RecyclerView.
     */
    public final void actualizarLista(@org.jetbrains.annotations.NotNull()
    java.util.List<com.dam.agendatelefonica.data.entity.ContactoEntity> nuevaLista) {
    }
    
    /**
     * ViewHolder que contiene las referencias a las vistas de cada item.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u0013"}, d2 = {"Lcom/dam/agendatelefonica/ui/adapter/ContactoAdapter$ContactoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/dam/agendatelefonica/ui/adapter/ContactoAdapter;Landroid/view/View;)V", "imgFoto", "Landroid/widget/ImageView;", "getImgFoto", "()Landroid/widget/ImageView;", "tvGrupo", "Landroid/widget/TextView;", "getTvGrupo", "()Landroid/widget/TextView;", "tvInicial", "getTvInicial", "tvNombre", "getTvNombre", "tvTelefono", "getTvTelefono", "app_debug"})
    public final class ContactoViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final android.widget.ImageView imgFoto = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvNombre = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvTelefono = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvGrupo = null;
        @org.jetbrains.annotations.NotNull()
        private final android.widget.TextView tvInicial = null;
        
        public ContactoViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.View itemView) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.ImageView getImgFoto() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvNombre() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvTelefono() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvGrupo() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final android.widget.TextView getTvInicial() {
            return null;
        }
    }
}