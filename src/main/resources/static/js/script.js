let carrito = JSON.parse(localStorage.getItem('carrito')) || [];

function guardarCarrito() {
    localStorage.setItem('carrito', JSON.stringify(carrito));
}

function agregarAlCarrito(id, nombre, precio) {
    const existente = carrito.find(item => item.id === id);
    if (existente) {
        existente.cantidad++;
    } else {
        carrito.push({ id, nombre, precio, cantidad: 1 });
    }
    guardarCarrito();
    actualizarCarrito();
}

function eliminarDelCarrito(nombre) {
    carrito = carrito.filter(item => item.nombre !== nombre);
    guardarCarrito();
    actualizarCarrito();
}

function vaciarCarrito() {
    carrito = [];
    guardarCarrito();
    actualizarCarrito();
}

function actualizarCarrito() {
    const lista = document.getElementById('lista-carrito');
    const totalEl = document.getElementById('total');
    if (!lista || !totalEl) return;

    lista.innerHTML = '';
    let total = 0;

    carrito.forEach(item => {
        const li = document.createElement('li');
        li.innerHTML = `
            <span>${item.nombre} x${item.cantidad}</span>
            <span>$${(item.precio * item.cantidad).toLocaleString('es-CO')} COP
                <button onclick="eliminarDelCarrito('${item.nombre}')" style="background:red;color:white;border:none;border-radius:4px;padding:2px 8px;margin-left:5px;cursor:pointer;">X</button>
            </span>
        `;
        lista.appendChild(li);
        total += item.precio * item.cantidad;
    });

    totalEl.textContent = `Total: $${total.toLocaleString('es-CO')} COP`;
}

function comprarAhora() {
    if (carrito.length === 0) {
        alert('El carrito está vacío.');
        return;
    }

    const items = carrito.map(item => ({
        id: item.id,
        cantidad: item.cantidad
    }));

    const form = document.createElement('form');
    form.method = 'POST';
    form.action = '/pedido/crear';

    const input = document.createElement('input');
    input.type = 'hidden';
    input.name = 'itemsJson';
    input.value = JSON.stringify(items);

    form.appendChild(input);
    document.body.appendChild(form);

    const btnEnviar = document.createElement('button');
    btnEnviar.type = 'submit';
    form.appendChild(btnEnviar);
    btnEnviar.click();
}

document.addEventListener('click', function(e) {
    if (e.target.classList.contains('btn-agregar')) {
        const id = parseInt(e.target.getAttribute('data-id'));
        const nombre = e.target.getAttribute('data-nombre');
        const precio = parseFloat(e.target.getAttribute('data-precio'));
        agregarAlCarrito(id, nombre, precio);
    }
});

document.addEventListener('DOMContentLoaded', function() {
    const vaciarBtn = document.getElementById('vaciar-carrito');
    const comprarBtn = document.getElementById('comprar-ahora');

    if (vaciarBtn) vaciarBtn.addEventListener('click', vaciarCarrito);
    if (comprarBtn) comprarBtn.addEventListener('click', comprarAhora);

    actualizarCarrito();
});
