// Product data
const products = [
    {
        id: 1,
        name: "Wireless Headphones",
        price: 99.99,
        image: "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500",
        description: "Premium wireless headphones with noise cancellation"
    },
    {
        id: 2,
        name: "Smart Watch",
        price: 249.99,
        image: "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=500",
        description: "Feature-rich smartwatch with health tracking"
    },
    {
        id: 3,
        name: "Laptop Stand",
        price: 49.99,
        image: "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=500",
        description: "Ergonomic aluminum laptop stand"
    },
    {
        id: 4,
        name: "Mechanical Keyboard",
        price: 129.99,
        image: "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=500",
        description: "RGB mechanical keyboard with cherry switches"
    },
    {
        id: 5,
        name: "Wireless Mouse",
        price: 39.99,
        image: "https://images.unsplash.com/photo-1527814050087-3793815479db?w=500",
        description: "Ergonomic wireless mouse with precision tracking"
    },
    {
        id: 6,
        name: "USB-C Hub",
        price: 59.99,
        image: "https://images.unsplash.com/photo-1587825140358-66805b9984ff?w=500",
        description: "Multi-port USB-C hub with HDMI and SD card reader"
    },
    {
        id: 7,
        name: "Desk Lamp",
        price: 34.99,
        image: "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=500",
        description: "LED desk lamp with adjustable brightness"
    },
    {
        id: 8,
        name: "Webcam HD",
        price: 79.99,
        image: "https://images.unsplash.com/photo-1587825140358-66805b9984ff?w=500",
        description: "1080p HD webcam with auto-focus"
    }
];

// Cart management
class Cart {
    constructor() {
        this.items = this.loadCart();
        this.updateCartCount();
    }

    loadCart() {
        const savedCart = localStorage.getItem('cart');
        return savedCart ? JSON.parse(savedCart) : [];
    }

    saveCart() {
        localStorage.setItem('cart', JSON.stringify(this.items));
        this.updateCartCount();
    }

    addItem(product, quantity = 1) {
        const existingItem = this.items.find(item => item.id === product.id);
        
        if (existingItem) {
            existingItem.quantity += quantity;
        } else {
            this.items.push({
                id: product.id,
                name: product.name,
                price: product.price,
                image: product.image,
                quantity: quantity
            });
        }
        
        this.saveCart();
        this.showNotification(`${product.name} added to cart!`);
    }

    removeItem(productId) {
        this.items = this.items.filter(item => item.id !== productId);
        this.saveCart();
        if (window.location.pathname.includes('cart.html')) {
            this.renderCart();
        }
    }

    updateQuantity(productId, quantity) {
        const item = this.items.find(item => item.id === productId);
        if (item) {
            if (quantity <= 0) {
                this.removeItem(productId);
            } else {
                item.quantity = quantity;
                this.saveCart();
                if (window.location.pathname.includes('cart.html')) {
                    this.renderCart();
                }
            }
        }
    }

    getTotal() {
        return this.items.reduce((total, item) => total + (item.price * item.quantity), 0);
    }

    getItemCount() {
        return this.items.reduce((count, item) => count + item.quantity, 0);
    }

    updateCartCount() {
        const cartCountElements = document.querySelectorAll('#cart-count');
        const count = this.getItemCount();
        cartCountElements.forEach(el => {
            el.textContent = count;
            el.style.display = count > 0 ? 'flex' : 'none';
        });
    }

    showNotification(message) {
        // Create notification element
        const notification = document.createElement('div');
        notification.className = 'fixed top-20 right-4 bg-green-500 text-white px-6 py-3 rounded-lg shadow-lg z-50 transform transition-all duration-300';
        notification.textContent = message;
        document.body.appendChild(notification);

        // Remove after 3 seconds
        setTimeout(() => {
            notification.style.opacity = '0';
            notification.style.transform = 'translateX(100%)';
            setTimeout(() => notification.remove(), 300);
        }, 3000);
    }
}

// Initialize cart
const cart = new Cart();

// Render products on homepage
function renderProducts() {
    const container = document.getElementById('products-container');
    if (!container) return;

    container.innerHTML = products.map(product => `
        <div class="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-xl transition-shadow">
            <div class="relative h-64 bg-gray-200 overflow-hidden">
                <img src="${product.image}" alt="${product.name}" class="w-full h-full object-cover hover:scale-110 transition-transform duration-300">
            </div>
            <div class="p-4">
                <h3 class="text-xl font-semibold mb-2 text-gray-800">${product.name}</h3>
                <p class="text-gray-600 text-sm mb-3">${product.description}</p>
                <div class="flex items-center justify-between">
                    <span class="text-2xl font-bold text-indigo-600">$${product.price.toFixed(2)}</span>
                    <button onclick="addToCart(${product.id})" class="bg-indigo-600 text-white px-4 py-2 rounded-lg hover:bg-indigo-700 transition font-semibold">
                        Add to Cart
                    </button>
                </div>
            </div>
        </div>
    `).join('');
}

// Add to cart function
function addToCart(productId) {
    const product = products.find(p => p.id === productId);
    if (product) {
        cart.addItem(product);
    }
}

// Initialize on page load
document.addEventListener('DOMContentLoaded', () => {
    renderProducts();
    cart.updateCartCount();
});
