// Carga los datos de la categoría en el modal Agregar o Editar
document.addEventListener('DOMContentLoaded', function () {
    const modal =document.getElementById('usuarioModal');
    if (!modal) {
        return;
    }
    const form =document.getElementById('usuarioForm');
    const header =document.getElementById('usuarioModalHeader');
    const titulo =document.getElementById('usuarioModalTitulo');
    const id =document.getElementById('usuarioId');
    const username =document.getElementById('username');
    const nombre =document.getElementById('nombre');
    const apellidos =document.getElementById('apellidos');
    const telefono =document.getElementById('telefono');
    const correo =document.getElementById('correo');
    const activo =document.getElementById('activo');
    const rutaImagen =document.getElementById('rutaImagen');
    const imagenFile =document.getElementById('imagenFile');
    const preview =document.getElementById('usuarioPreview');

    function limpiarPreview() {
        preview.removeAttribute('src');
        preview.classList.add('d-none');
    }
    
    function mostrarPreviewActual(ruta) {
        if (ruta) {
            preview.src = ruta;
            preview.classList.remove('d-none');
        } else {
            limpiarPreview();
        }
    }
    
    imagenFile.addEventListener('change', function () {
        mostrarImagen(this,'usuarioPreview');
    });


    modal.addEventListener('show.bs.modal', function (event) {
        const button = event.relatedTarget;
        if (!button) {
            return;
        }
        const modo =button.getAttribute('data-modo');
        // Limpia información de una apertura anterior
        form.reset();
        id.value = '';
        rutaImagen.value = '';
        imagenFile.value = '';
        limpiarPreview();
        titulo.textContent =button.getAttribute('data-titulo') || '';
        header.classList.remove('bg-info','bg-warning','text-white');
        if (modo === 'editar') {
            id.value =button.getAttribute('data-id') || '';
            username.value =button.getAttribute('data-username') || '';
            nombre.value =button.getAttribute('data-nombre') || '';
            apellidos.value =button.getAttribute('data-apellidos') || '';
            correo.value =button.getAttribute('data-correo') || '';
            telefono.value =button.getAttribute('data-telefono') || '';
            activo.checked =button.getAttribute('data-activo') === 'true';
            rutaImagen.value =button.getAttribute('data-imagen') || '';
            mostrarPreviewActual(rutaImagen.value);
            header.classList.add('bg-warning');
        } else {
            // Producto nuevo inicia activo
            activo.checked = true;
            header.classList.add('bg-primary','text-white');
        }
    });
});