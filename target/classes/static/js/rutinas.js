document.addEventListener("DOMContentLoaded", function () {

    const confirmModal = document.getElementById("confirmModal");
    if (confirmModal) {
        confirmModal.addEventListener("show.bs.modal", function (event) {

            const button = event.relatedTarget;
            if (!button) return;

            const id = button.getAttribute("data-bs-id") || button.getAttribute("data-id");
            const desc = button.getAttribute("data-bs-descripcion") || button.getAttribute("data-descripcion");

            const modalId = document.getElementById("modalId");
            const modalDescripcion = document.getElementById("modalDescripcion");

            if (modalId) modalId.value = id || "";
            if (modalDescripcion) modalDescripcion.textContent = desc || "";
        });
    }

    const toasts = document.querySelectorAll(".toast.show");
    if (toasts && toasts.length > 0) {
        setTimeout(function () {
            toasts.forEach(function (t) {
                try {

                    if (window.bootstrap && bootstrap.Toast) {
                        const toast = bootstrap.Toast.getOrCreateInstance(t);
                        toast.hide();
                    } else {
                        t.classList.remove("show");
                    }
                } catch (e) {
                    t.classList.remove("show");
                }
            });
        }, 3500);
    }
});