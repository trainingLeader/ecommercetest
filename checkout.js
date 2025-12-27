// Checkout page functionality
function renderOrderSummary() {
    const orderItemsContainer = document.getElementById('order-items');
    const orderSubtotal = document.getElementById('order-subtotal');
    const orderTotal = document.getElementById('order-total');
    
    if (!orderItemsContainer) return;

    if (cart.items.length === 0) {
        window.location.href = 'cart.html';
        return;
    }

    orderItemsContainer.innerHTML = cart.items.map(item => `
        <div class="flex items-center justify-between text-sm">
            <div class="flex items-center space-x-2">
                <img src="${item.image}" alt="${item.name}" class="w-12 h-12 object-cover rounded">
                <div>
                    <p class="font-medium">${item.name}</p>
                    <p class="text-gray-500">Qty: ${item.quantity}</p>
                </div>
            </div>
            <p class="font-semibold">$${(item.price * item.quantity).toFixed(2)}</p>
        </div>
    `).join('');

    const subtotal = cart.getTotal();
    const shipping = 10.00;
    const total = subtotal + shipping;

    orderSubtotal.textContent = `$${subtotal.toFixed(2)}`;
    orderTotal.textContent = `$${total.toFixed(2)}`;
}

// Form submission handler
document.addEventListener('DOMContentLoaded', () => {
    renderOrderSummary();
    
    const checkoutForm = document.getElementById('checkout-form');
    if (checkoutForm) {
        checkoutForm.addEventListener('submit', (e) => {
            e.preventDefault();
            
            // Show success message
            const successMessage = document.createElement('div');
            successMessage.className = 'fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center z-50';
            successMessage.innerHTML = `
                <div class="bg-white rounded-lg p-8 max-w-md mx-4 text-center">
                    <div class="w-16 h-16 bg-green-100 rounded-full flex items-center justify-center mx-auto mb-4">
                        <svg class="w-8 h-8 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                        </svg>
                    </div>
                    <h2 class="text-2xl font-bold mb-2">Order Placed Successfully!</h2>
                    <p class="text-gray-600 mb-6">Thank you for your purchase. Your order will be processed shortly.</p>
                    <button onclick="clearCartAndRedirect()" class="bg-indigo-600 text-white px-6 py-2 rounded-lg hover:bg-indigo-700 transition">
                        Continue Shopping
                    </button>
                </div>
            `;
            document.body.appendChild(successMessage);
        });
    }
});

function clearCartAndRedirect() {
    cart.items = [];
    cart.saveCart();
    window.location.href = 'index.html';
}
