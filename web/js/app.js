/* ==========================================================================
   PayFlow Application JavaScript - Interactive Dashboard & Modals
   ========================================================================== */

document.addEventListener('DOMContentLoaded', () => {
    console.log('PayFlow Portal Initialized.');

    // Initialize Chart Heights dynamically with animation
    const bars = document.querySelectorAll('.chart-bar');
    bars.forEach(bar => {
        const targetHeight = bar.getAttribute('data-height') || '50%';
        setTimeout(() => {
            bar.style.height = targetHeight;
        }, 150);
    });

    // Preset Amount Clickers for Modals
    const presetBtns = document.querySelectorAll('.preset-btn');
    presetBtns.forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            const targetInputId = btn.getAttribute('data-target');
            const amount = btn.getAttribute('data-amount');
            const targetInput = document.getElementById(targetInputId);
            if (targetInput) {
                targetInput.value = amount;
                targetInput.focus();
            }
        });
    });
});

// Modal Open Helper
function openModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.add('active');
        document.body.style.overflow = 'hidden';
    }
}

// Modal Close Helper
function closeModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.remove('active');
        document.body.style.overflow = '';
    }
}

// Close Modal on background click
window.addEventListener('click', (e) => {
    if (e.target.classList.contains('modal-overlay')) {
        e.target.classList.remove('active');
        document.body.style.overflow = '';
    }
});
