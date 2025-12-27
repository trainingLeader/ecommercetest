// Cart page functionality
function renderCart() {
    const cartItemsContainer = document.getElementById('cart-items');
    const cartSummary = document.getElementById('cart-summary');
    const cartTotal = document.getElementById('cart-total');
    
    if (!cartItemsContainer) return;

    if (cart.items.length === 0) {
        cartItemsContainer.innerHTML = `
            <div class="text-center text-gray-500 py-8">
                <svg class="w-24 h-24 mx-auto mb-4 text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13l-2.293 2.293c-.63.63-.184 1.707.707 1.707H17m0 0a2 2 0 100 4 2 2 0 000-4zm-8 2a2 2 0 11-4 0 2 2 0 014 0z"></path>
                </svg>
                <p class="text-lg mb-2">Your cart is empty</p>
                <a href="index.html#products" class="text-indigo-600 hover:underline inline-block">Continue Shopping</a>
            </div>
        `;
        cartSummary.classList.add('hidden');
        return;
    }

    cartSummary.classList.remove('hidden');
    
    cartItemsContainer.innerHTML = cart.items.map(item => `
        <div class="flex items-center space-x-4 p-4 border border-gray-200 rounded-lg">
            <img src="${item.image}" alt="${item.name}" class="w-20 h-20 object-cover rounded">
            <div class="flex-1">
                <h3 class="font-semibold text-gray-800">${item.name}</h3>
                <p class="text-indigo-600 font-bold">$${item.price.toFixed(2)}</p>
            </div>
            <div class="flex items-center space-x-2">
                <button onclick="updateQuantity(${item.id}, ${item.quantity - 1})" class="bg-gray-200 hover:bg-gray-300 text-gray-700 w-8 h-8 rounded-full font-bold">
                    -
                </button>
                <span class="w-12 text-center font-semibold">${item.quantity}</span>
                <button onclick="updateQuantity(${item.id}, ${item.quantity + 1})" class="bg-gray-200 hover:bg-gray-300 text-gray-700 w-8 h-8 rounded-full font-bold">
                    +
                </button>
            </div>
            <div class="text-right">
                <p class="font-bold text-gray-800">$${(item.price * item.quantity).toFixed(2)}</p>
                <button onclick="removeFromCart(${item.id})" class="text-red-500 hover:text-red-700 text-sm mt-1">
                    Remove
                </button>
            </div>
        </div>
    `).join('');

    const total = cart.getTotal();
    cartTotal.textContent = `$${total.toFixed(2)}`;
}

function updateQuantity(productId, quantity) {
    cart.updateQuantity(productId, quantity);
}

function removeFromCart(productId) {
    cart.removeItem(productId);
}

// Checkout button handler
document.addEventListener('DOMContentLoaded', () => {
    const checkoutBtn = document.getElementById('checkout-btn');
    if (checkoutBtn) {
        checkoutBtn.addEventListener('click', () => {
            if (cart.items.length > 0) {
                window.location.href = 'checkout.html';
            }
        });
    }
    
    renderCart();
});
