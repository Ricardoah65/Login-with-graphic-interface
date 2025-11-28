let nombreInput = document.getElementById("nombre");
let apellidoInput = document.getElementById("apellido");
let emailInput = document.getElementById("email");
let paisInput =document.getElementById("pais");
let edadInput = document.getElementById("edad");
let contraseñaInput =document.getElementById("cobtraseña");
let btnResgistro = document.getElementById("btnRegistro");

//get
btnResgistro.addEventListener("click", async (e) => {
    e.preventDefault();
    
    let user = {
        nombre : nombreInput.value,
        apellido : apellidoInput.value,
        email : emailInput.value,
        pais : paisInput.value,
        edad : edadInput.value,
        cobtraseña : contraseñaInput.value
    };
    
    let respuesta  = await fetch("http://localhost:8080/user/create", {
        method: "POST",
        headers: {"Content-Type":"application/json"},
        body : JSON.stringify(user)
    });

    if(respuesta.ok){
        alert("Usuario creado correctamente")
    }else{alert("Hubo un errore")}
});