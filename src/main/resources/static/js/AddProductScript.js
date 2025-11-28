document.addEventListener('DOMContentLoaded', function() {
    const dropArea = document.getElementById('dropArea');
    const fileInput = document.getElementById('productImage');
    const imagePreview = document.getElementById('imagePreview');

    // Prevent default drag behaviors
    ['dragenter', 'dragover', 'dragleave', 'drop'].forEach(eventName => {
        dropArea.addEventListener(eventName, preventDefaults, false);
    });

    function preventDefaults(e) {
        e.preventDefault();
        e.stopPropagation();
    }

    // Highlight drop area when item is dragged over it
    ['dragenter', 'dragover'].forEach(eventName => {
        dropArea.addEventListener(eventName, highlight, false);
    });

    ['dragleave', 'drop'].forEach(eventName => {
        dropArea.addEventListener(eventName, unhighlight, false);
    });

    function highlight() {
        dropArea.classList.add('dragover');
    }

    function unhighlight() {
        dropArea.classList.remove('dragover');
    }

    // Handle dropped files
    dropArea.addEventListener('drop', handleDrop, false);

    function handleDrop(e) {
        const dt = e.dataTransfer;
        const files = dt.files;
        handleFiles(files);
    }

    // Handle file selection via browse button
    fileInput.addEventListener('change', function() {
        handleFiles(this.files);
    });

    function handleFiles(files) {
        if (files.length) {
            const file = files[0];
            if (file.type.startsWith('image/')) {
                const reader = new FileReader();
                reader.onload = function(e) {
                    imagePreview.src = e.target.result;
                    imagePreview.style.display = 'block';
                };
                reader.readAsDataURL(file);
                fileInput.files = files;
            }
        }
    }

    // Form validation
    const form = document.getElementById('productForm');
    form.addEventListener('submit', function(event) {
        let isValid = true;

        // Validate product name
        const productName = document.getElementById('productName');
        if (!productName.value.trim()) {
            productName.classList.add('is-invalid');
            document.getElementById('nameError').textContent = 'Product name is required';
            isValid = false;
        } else {
            productName.classList.remove('is-invalid');
        }

        // Validate price
        const productPrice = document.getElementById('productPrice');
        if (!productPrice.value || parseFloat(productPrice.value) <= 0) {
            productPrice.classList.add('is-invalid');
            document.getElementById('priceError').textContent = 'Please enter a valid price greater than 0';
            isValid = false;
        } else {
            productPrice.classList.remove('is-invalid');
        }

        if (!isValid) {
            event.preventDefault();
            event.stopPropagation();
        }
    }, false);
});