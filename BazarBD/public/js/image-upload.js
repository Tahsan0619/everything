/**
 * BazarBD - Image Upload
 * Drag-drop upload, preview, reorder, delete, primary image selection
 */

(function () {
    document.addEventListener('DOMContentLoaded', function () {
        document.querySelectorAll('[data-image-upload]').forEach(initImageUploader);
    });

    function initImageUploader(container) {
        var dropzone = container.querySelector('[data-dropzone]');
        var fileInput = container.querySelector('input[type="file"]');
        var previewList = container.querySelector('[data-preview-list]');
        var maxFiles = parseInt(container.getAttribute('data-max-files') || '10', 10);
        var maxSizeBytes = parseInt(container.getAttribute('data-max-size') || '5242880', 10); // 5MB default
        var uploadUrl = container.getAttribute('data-upload-url') || '';
        var images = [];

        if (!dropzone || !fileInput || !previewList) return;

        // Click to upload
        dropzone.addEventListener('click', function () {
            fileInput.click();
        });

        fileInput.addEventListener('change', function () {
            handleFiles(fileInput.files);
            fileInput.value = '';
        });

        // Drag and drop
        dropzone.addEventListener('dragover', function (e) {
            e.preventDefault();
            dropzone.classList.add('border-[var(--division-primary)]', 'bg-gray-50');
        });

        dropzone.addEventListener('dragleave', function (e) {
            e.preventDefault();
            dropzone.classList.remove('border-[var(--division-primary)]', 'bg-gray-50');
        });

        dropzone.addEventListener('drop', function (e) {
            e.preventDefault();
            dropzone.classList.remove('border-[var(--division-primary)]', 'bg-gray-50');
            handleFiles(e.dataTransfer.files);
        });

        function handleFiles(fileList) {
            var files = Array.from(fileList);

            files.forEach(function (file) {
                if (images.length >= maxFiles) {
                    window.showToast('Maximum ' + maxFiles + ' images allowed.', 'error');
                    return;
                }

                if (file.size > maxSizeBytes) {
                    window.showToast(file.name + ' exceeds max size (' + (maxSizeBytes / 1048576) + 'MB).', 'error');
                    return;
                }

                if (!file.type.startsWith('image/')) {
                    window.showToast(file.name + ' is not an image.', 'error');
                    return;
                }

                var reader = new FileReader();
                reader.onload = function (e) {
                    var imageData = {
                        id: 'img_' + Date.now() + '_' + Math.random().toString(36).substring(2, 8),
                        file: file,
                        dataUrl: e.target.result,
                        isPrimary: images.length === 0,
                        uploaded: false,
                        serverPath: null,
                    };
                    images.push(imageData);
                    renderPreview(imageData);
                    syncHiddenInputs();
                };
                reader.readAsDataURL(file);
            });
        }

        function renderPreview(imageData) {
            var div = document.createElement('div');
            div.setAttribute('data-image-id', imageData.id);
            div.setAttribute('draggable', 'true');
            div.className = 'relative group w-24 h-24 rounded-lg overflow-hidden border-2 cursor-move ' +
                (imageData.isPrimary ? 'border-[var(--division-primary)]' : 'border-gray-200');

            div.innerHTML =
                '<img src="' + imageData.dataUrl + '" class="w-full h-full object-cover" alt="Preview">' +
                '<div class="absolute inset-0 bg-black bg-opacity-0 group-hover:bg-opacity-40 transition-all flex items-center justify-center gap-1">' +
                    '<button type="button" data-set-primary title="Set as primary" class="hidden group-hover:block text-white hover:text-yellow-400 p-1"><svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20"><path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z"/></svg></button>' +
                    '<button type="button" data-remove-image title="Remove" class="hidden group-hover:block text-white hover:text-red-400 p-1"><svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16"/></svg></button>' +
                '</div>' +
                (imageData.isPrimary ? '<span class="absolute top-0 left-0 bg-[var(--division-primary)] text-white text-[10px] px-1.5 py-0.5 rounded-br">Primary</span>' : '');

            // Remove handler
            div.querySelector('[data-remove-image]').addEventListener('click', function (e) {
                e.stopPropagation();
                images = images.filter(function (img) { return img.id !== imageData.id; });
                div.remove();
                // If removed image was primary, make first remaining image primary
                if (imageData.isPrimary && images.length > 0) {
                    images[0].isPrimary = true;
                    refreshAllPreviews();
                }
                syncHiddenInputs();
            });

            // Set primary handler
            var primaryBtn = div.querySelector('[data-set-primary]');
            if (primaryBtn) {
                primaryBtn.addEventListener('click', function (e) {
                    e.stopPropagation();
                    images.forEach(function (img) { img.isPrimary = false; });
                    imageData.isPrimary = true;
                    refreshAllPreviews();
                    syncHiddenInputs();
                });
            }

            // Drag reorder
            div.addEventListener('dragstart', function (e) {
                e.dataTransfer.setData('text/plain', imageData.id);
                div.classList.add('opacity-50');
            });

            div.addEventListener('dragend', function () {
                div.classList.remove('opacity-50');
            });

            div.addEventListener('dragover', function (e) {
                e.preventDefault();
                div.classList.add('border-dashed');
            });

            div.addEventListener('dragleave', function () {
                div.classList.remove('border-dashed');
            });

            div.addEventListener('drop', function (e) {
                e.preventDefault();
                div.classList.remove('border-dashed');
                var draggedId = e.dataTransfer.getData('text/plain');
                reorderImages(draggedId, imageData.id);
            });

            previewList.appendChild(div);
        }

        function reorderImages(draggedId, targetId) {
            var draggedIdx = images.findIndex(function (img) { return img.id === draggedId; });
            var targetIdx = images.findIndex(function (img) { return img.id === targetId; });

            if (draggedIdx === -1 || targetIdx === -1 || draggedIdx === targetIdx) return;

            var dragged = images.splice(draggedIdx, 1)[0];
            images.splice(targetIdx, 0, dragged);

            refreshAllPreviews();
            syncHiddenInputs();
        }

        function refreshAllPreviews() {
            previewList.innerHTML = '';
            images.forEach(function (img) {
                renderPreview(img);
            });
        }

        function syncHiddenInputs() {
            // Remove existing hidden inputs
            container.querySelectorAll('input[data-image-order]').forEach(function (inp) { inp.remove(); });

            images.forEach(function (img, index) {
                var inp = document.createElement('input');
                inp.type = 'hidden';
                inp.name = 'image_order[]';
                inp.value = img.serverPath || img.id;
                inp.setAttribute('data-image-order', '');
                container.appendChild(inp);

                if (img.isPrimary) {
                    var primaryInp = container.querySelector('input[name="primary_image"]');
                    if (!primaryInp) {
                        primaryInp = document.createElement('input');
                        primaryInp.type = 'hidden';
                        primaryInp.name = 'primary_image';
                        container.appendChild(primaryInp);
                    }
                    primaryInp.value = img.serverPath || img.id;
                }
            });

            // Update counter
            var counter = container.querySelector('[data-image-count]');
            if (counter) {
                counter.textContent = images.length + '/' + maxFiles;
            }
        }
    }
})();
