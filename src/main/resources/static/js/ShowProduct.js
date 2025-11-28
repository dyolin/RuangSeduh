document.addEventListener('DOMContentLoaded', function() {
    const deleteModal = document.getElementById('deleteModal');
    deleteModal.addEventListener('show.bs.modal', function(event) {
        const button = event.relatedTarget;
        const productId = button.getAttribute('data-bs-product-id');
        const productName = button.getAttribute('data-bs-product-name');

        document.getElementById('deleteProductId').value = productId;
        document.getElementById('productNameToDelete').textContent = productName;
    });
});