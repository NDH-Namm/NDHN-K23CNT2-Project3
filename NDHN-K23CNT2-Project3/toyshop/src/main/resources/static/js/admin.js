// ============================================
// TOYSTORE ADMIN JAVASCRIPT
// ============================================

document.addEventListener('DOMContentLoaded', function() {
    // Sidebar Toggle
    const sidebarToggle = document.querySelector('.sidebar-toggle');
    const sidebar = document.querySelector('.admin-sidebar');
    const mainContent = document.querySelector('.admin-main');

    if (sidebarToggle && sidebar) {
        sidebarToggle.addEventListener('click', function() {
            sidebar.classList.toggle('active');
            mainContent.classList.toggle('sidebar-active');

            // Save state to localStorage
            const isCollapsed = sidebar.classList.contains('active');
            localStorage.setItem('sidebarCollapsed', isCollapsed);
        });

        // Load saved state
        const savedState = localStorage.getItem('sidebarCollapsed');
        if (savedState === 'true') {
            sidebar.classList.add('active');
            mainContent.classList.add('sidebar-active');
        }
    }

    // Initialize DataTables
    initDataTables();

    // Initialize Charts
    initCharts();

    // Form Validation
    initFormValidation();

    // Confirm Delete
    initDeleteConfirmations();

    // File Upload Preview
    initFileUploadPreview();

    // Toggle Status
    initStatusToggles();

    // Search Functionality
    initSearch();

    // Bulk Actions
    initBulkActions();
});

// DataTables Initialization
function initDataTables() {
    const dataTables = document.querySelectorAll('.data-table');

    dataTables.forEach(table => {
        // Simple table sorting
        const headers = table.querySelectorAll('th[data-sortable]');
        headers.forEach(header => {
            header.style.cursor = 'pointer';
            header.addEventListener('click', function() {
                const column = this.cellIndex;
                const isAsc = this.classList.contains('sort-asc');

                // Remove sort classes from all headers
                headers.forEach(h => {
                    h.classList.remove('sort-asc', 'sort-desc');
                });

                // Set sort direction
                if (isAsc) {
                    this.classList.add('sort-desc');
                    sortTable(table, column, false);
                } else {
                    this.classList.add('sort-asc');
                    sortTable(table, column, true);
                }
            });
        });
    });
}

function sortTable(table, column, ascending = true) {
    const tbody = table.querySelector('tbody');
    const rows = Array.from(tbody.querySelectorAll('tr'));

    rows.sort((a, b) => {
        const aValue = a.cells[column].textContent.trim();
        const bValue = b.cells[column].textContent.trim();

        // Try to parse as number
        const aNum = parseFloat(aValue.replace(/[^\d.-]/g, ''));
        const bNum = parseFloat(bValue.replace(/[^\d.-]/g, ''));

        if (!isNaN(aNum) && !isNaN(bNum)) {
            return ascending ? aNum - bNum : bNum - aNum;
        }

        // Compare as string
        return ascending
            ? aValue.localeCompare(bValue)
            : bValue.localeCompare(aValue);
    });

    // Reorder rows
    rows.forEach(row => tbody.appendChild(row));
}

// Charts Initialization
function initCharts() {
    // Revenue Chart
    const revenueCtx = document.getElementById('revenueChart');
    if (revenueCtx) {
        const revenueChart = new Chart(revenueCtx, {
            type: 'line',
            data: {
                labels: ['T1', 'T2', 'T3', 'T4', 'T5', 'T6', 'T7', 'T8', 'T9', 'T10', 'T11', 'T12'],
                datasets: [{
                    label: 'Doanh thu (triệu VND)',
                    data: [12, 19, 15, 25, 22, 30, 28, 35, 32, 40, 38, 45],
                    borderColor: '#667eea',
                    backgroundColor: 'rgba(102, 126, 234, 0.1)',
                    borderWidth: 2,
                    fill: true,
                    tension: 0.4
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    },
                    tooltip: {
                        callbacks: {
                            label: function(context) {
                                return `Doanh thu: ${context.parsed.y} triệu VND`;
                            }
                        }
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: {
                            callback: function(value) {
                                return value + ' tr';
                            }
                        }
                    }
                }
            }
        });
    }

    // Sales Chart
    const salesCtx = document.getElementById('salesChart');
    if (salesCtx) {
        const salesChart = new Chart(salesCtx, {
            type: 'bar',
            data: {
                labels: ['Robot AI', 'Lego', 'Búp bê', 'Xe đạp', 'Đồ chơi bác sĩ', 'Đất nặn'],
                datasets: [{
                    label: 'Số lượng bán',
                    data: [65, 59, 80, 81, 56, 55],
                    backgroundColor: [
                        'rgba(102, 126, 234, 0.7)',
                        'rgba(72, 187, 120, 0.7)',
                        'rgba(237, 137, 54, 0.7)',
                        'rgba(66, 153, 225, 0.7)',
                        'rgba(159, 122, 234, 0.7)',
                        'rgba(245, 101, 101, 0.7)'
                    ],
                    borderColor: [
                        '#667eea',
                        '#48bb78',
                        '#ed8936',
                        '#4299e1',
                        '#9f7aea',
                        '#f56565'
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true
                    }
                }
            }
        });
    }

    // Orders Chart
    const ordersCtx = document.getElementById('ordersChart');
    if (ordersCtx) {
        const ordersChart = new Chart(ordersCtx, {
            type: 'doughnut',
            data: {
                labels: ['Đang xử lý', 'Đã giao', 'Đang vận chuyển', 'Đã hủy'],
                datasets: [{
                    data: [30, 45, 15, 10],
                    backgroundColor: [
                        '#4299e1',
                        '#48bb78',
                        '#ed8936',
                        '#f56565'
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        position: 'top',
                    },
                    tooltip: {
                        callbacks: {
                            label: function(context) {
                                const label = context.label || '';
                                const value = context.parsed || 0;
                                const total = context.dataset.data.reduce((a, b) => a + b, 0);
                                const percentage = Math.round((value / total) * 100);
                                return `${label}: ${value} đơn (${percentage}%)`;
                            }
                        }
                    }
                }
            }
        });
    }
}

// Form Validation
function initFormValidation() {
    const forms = document.querySelectorAll('.needs-validation');

    forms.forEach(form => {
        form.addEventListener('submit', function(event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();

                // Show validation errors
                const invalidInputs = form.querySelectorAll(':invalid');
                invalidInputs.forEach(input => {
                    input.classList.add('is-invalid');

                    // Add error message
                    const formGroup = input.closest('.form-group');
                    if (formGroup) {
                        let errorDiv = formGroup.querySelector('.invalid-feedback');
                        if (!errorDiv) {
                            errorDiv = document.createElement('div');
                            errorDiv.className = 'invalid-feedback';
                            formGroup.appendChild(errorDiv);
                        }

                        if (input.validity.valueMissing) {
                            errorDiv.textContent = 'Vui lòng điền thông tin này';
                        } else if (input.validity.typeMismatch) {
                            errorDiv.textContent = 'Giá trị không đúng định dạng';
                        } else if (input.validity.patternMismatch) {
                            errorDiv.textContent = 'Giá trị không hợp lệ';
                        } else if (input.validity.tooShort) {
                            errorDiv.textContent = `Cần ít nhất ${input.minLength} ký tự`;
                        } else if (input.validity.tooLong) {
                            errorDiv.textContent = `Tối đa ${input.maxLength} ký tự`;
                        }
                    }
                });
            }

            form.classList.add('was-validated');
        }, false);

        // Clear validation on input
        const inputs = form.querySelectorAll('input, select, textarea');
        inputs.forEach(input => {
            input.addEventListener('input', function() {
                this.classList.remove('is-invalid');
                const formGroup = this.closest('.form-group');
                if (formGroup) {
                    const errorDiv = formGroup.querySelector('.invalid-feedback');
                    if (errorDiv) {
                        errorDiv.remove();
                    }
                }
            });
        });
    });
}

// Delete Confirmation
function initDeleteConfirmations() {
    const deleteButtons = document.querySelectorAll('.btn-delete');

    deleteButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();

            const url = this.href || this.dataset.url;
            const itemName = this.dataset.itemName || 'mục này';

            Swal.fire({
                title: 'Xác nhận xóa?',
                text: `Bạn có chắc chắn muốn xóa ${itemName}? Hành động này không thể hoàn tác.`,
                icon: 'warning',
                showCancelButton: true,
                confirmButtonColor: '#f56565',
                cancelButtonColor: '#718096',
                confirmButtonText: 'Xóa',
                cancelButtonText: 'Hủy'
            }).then((result) => {
                if (result.isConfirmed) {
                    if (url) {
                        // Submit delete request
                        const form = document.createElement('form');
                        form.method = 'POST';
                        form.action = url;

                        // Add CSRF token if exists
                        const csrfToken = document.querySelector('meta[name="_csrf"]');
                        if (csrfToken) {
                            const csrfInput = document.createElement('input');
                            csrfInput.type = 'hidden';
                            csrfInput.name = '_csrf';
                            csrfInput.value = csrfToken.content;
                            form.appendChild(csrfInput);
                        }

                        document.body.appendChild(form);
                        form.submit();
                    } else {
                        // Just remove the row for demo
                        const row = this.closest('tr');
                        if (row) {
                            row.style.opacity = '0';
                            setTimeout(() => {
                                row.remove();
                                showToast('Xóa thành công!', 'success');
                            }, 300);
                        }
                    }
                }
            });
        });
    });
}

// File Upload Preview
function initFileUploadPreview() {
    const fileInputs = document.querySelectorAll('input[type="file"][data-preview]');

    fileInputs.forEach(input => {
        const previewId = input.dataset.preview;
        const preview = document.getElementById(previewId);

        if (preview) {
            input.addEventListener('change', function() {
                const file = this.files[0];
                if (file) {
                    const reader = new FileReader();

                    reader.onload = function(e) {
                        if (preview.tagName === 'IMG') {
                            preview.src = e.target.result;
                        } else {
                            preview.innerHTML = `
                                <div class="file-preview">
                                    <img src="${e.target.result}" alt="Preview">
                                    <div class="file-info">
                                        <span>${file.name}</span>
                                        <small>${(file.size / 1024).toFixed(2)} KB</small>
                                    </div>
                                </div>
                            `;
                        }
                        preview.style.display = 'block';
                    };

                    reader.readAsDataURL(file);
                }
            });
        }
    });
}

// Status Toggle
function initStatusToggles() {
    const statusToggles = document.querySelectorAll('.status-toggle');

    statusToggles.forEach(toggle => {
        toggle.addEventListener('change', function() {
            const itemId = this.dataset.itemId;
            const newStatus = this.checked;
            const url = this.dataset.url;

            // Show loading
            const originalText = toggle.parentElement.querySelector('.toggle-label');
            const originalTextContent = originalText.textContent;
            originalText.textContent = 'Đang cập nhật...';

            // Simulate API call
            setTimeout(() => {
                if (newStatus) {
                    toggle.parentElement.classList.add('active');
                    showToast('Đã kích hoạt!', 'success');
                } else {
                    toggle.parentElement.classList.remove('active');
                    showToast('Đã vô hiệu hóa!', 'info');
                }
                originalText.textContent = originalTextContent;
            }, 500);
        });
    });
}

// Search Functionality
function initSearch() {
    const searchInput = document.querySelector('.table-search');
    if (searchInput) {
        searchInput.addEventListener('input', function() {
            const searchTerm = this.value.toLowerCase();
            const table = this.closest('.data-table-container').querySelector('table');
            const rows = table.querySelectorAll('tbody tr');

            rows.forEach(row => {
                const text = row.textContent.toLowerCase();
                row.style.display = text.includes(searchTerm) ? '' : 'none';
            });
        });
    }
}

// Bulk Actions
function initBulkActions() {
    const selectAllCheckbox = document.querySelector('.select-all');
    if (selectAllCheckbox) {
        selectAllCheckbox.addEventListener('change', function() {
            const checkboxes = document.querySelectorAll('.item-checkbox');
            checkboxes.forEach(checkbox => {
                checkbox.checked = this.checked;
            });
        });
    }

    const bulkActionSelect = document.querySelector('.bulk-action-select');
    if (bulkActionSelect) {
        bulkActionSelect.addEventListener('change', function() {
            if (this.value) {
                const selectedItems = document.querySelectorAll('.item-checkbox:checked');
                if (selectedItems.length === 0) {
                    showToast('Vui lòng chọn ít nhất một mục', 'warning');
                    this.value = '';
                    return;
                }

                Swal.fire({
                    title: 'Xác nhận thao tác?',
                    text: `Bạn sẽ áp dụng "${this.options[this.selectedIndex].text}" cho ${selectedItems.length} mục`,
                    icon: 'question',
                    showCancelButton: true,
                    confirmButtonText: 'Xác nhận',
                    cancelButtonText: 'Hủy'
                }).then((result) => {
                    if (result.isConfirmed) {
                        // Process bulk action
                        const itemIds = Array.from(selectedItems).map(cb => cb.value);
                        console.log(`Applying ${this.value} to:`, itemIds);
                        showToast('Đã xử lý thành công!', 'success');
                    }
                    this.value = '';
                });
            }
        });
    }
}

// Toast Notification
function showToast(message, type = 'info') {
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.innerHTML = `
        <div class="toast-content">
            <i class="fas fa-${getToastIcon(type)}"></i>
            <span>${message}</span>
        </div>
        <div class="toast-progress"></div>
    `;

    document.body.appendChild(toast);

    // Show toast
    setTimeout(() => {
        toast.classList.add('show');
    }, 10);

    // Auto remove
    setTimeout(() => {
        toast.classList.remove('show');
        setTimeout(() => {
            toast.remove();
        }, 300);
    }, 3000);
}

function getToastIcon(type) {
    switch(type) {
        case 'success': return 'check-circle';
        case 'error': return 'exclamation-circle';
        case 'warning': return 'exclamation-triangle';
        default: return 'info-circle';
    }
}

// Export Data
function exportTableToCSV(tableId, filename) {
    const table = document.getElementById(tableId);
    const rows = table.querySelectorAll('tr');
    const csv = [];

    rows.forEach(row => {
        const rowData = [];
        const cells = row.querySelectorAll('th, td');

        cells.forEach(cell => {
            // Skip action columns
            if (!cell.classList.contains('no-export')) {
                let text = cell.textContent.trim();
                // Handle commas in text
                if (text.includes(',')) {
                    text = `"${text}"`;
                }
                rowData.push(text);
            }
        });

        csv.push(rowData.join(','));
    });

    const csvContent = csv.join('\n');
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');

    if (link.download !== undefined) {
        const url = URL.createObjectURL(blob);
        link.setAttribute('href', url);
        link.setAttribute('download', filename);
        link.style.visibility = 'hidden';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    }
}

// Print Table
function printTable(tableId) {
    const table = document.getElementById(tableId);
    const printWindow = window.open('', '', 'height=600,width=800');

    printWindow.document.write('<html><head><title>In bảng dữ liệu</title>');
    printWindow.document.write('<style>');
    printWindow.document.write(`
        body { font-family: Arial, sans-serif; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .no-print { display: none; }
    `);
    printWindow.document.write('</style></head><body>');
    printWindow.document.write('<h2>Báo cáo dữ liệu</h2>');
    printWindow.document.write(table.outerHTML);
    printWindow.document.write('</body></html>');

    printWindow.document.close();
    printWindow.focus();
    printWindow.print();
    printWindow.close();
}