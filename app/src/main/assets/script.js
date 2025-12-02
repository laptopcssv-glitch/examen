function enviar() {
    console.log("JS FUNCIONA"); // <-- Prueba

    let nombre = document.getElementById("nombre").value;
    let edad = document.getElementById("edad").value;
    let estado = document.getElementById("estado").value;
    let ciudad = document.getElementById("ciudad").value;

    let datos = {
        nombre,
        edad,
        estado,
        ciudad,
        fecha: new Date().toLocaleString()
    };

    // Guardar en localStorage
    localStorage.setItem("cuestionario", JSON.stringify(datos));

    mostrarDatos();
}

function mostrarDatos() {
    let datosGuardados = localStorage.getItem("cuestionario");

    if (!datosGuardados) {
        document.getElementById("resultado").innerHTML =
            "<p>No hay datos guardados aún</p>";
        return;
    }

    let datos = JSON.parse(datosGuardados);

    document.getElementById("resultado").innerHTML = `
        <h3>Datos guardados:</h3>
        <p><strong>Nombre:</strong> ${datos.nombre}</p>
        <p><strong>Edad:</strong> ${datos.edad}</p>
        <p><strong>Estado:</strong> ${datos.estado}</p>
        <p><strong>Ciudad:</strong> ${datos.ciudad}</p>
        <p><strong>Fecha:</strong> ${datos.fecha}</p>
    `;
}

