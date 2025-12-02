package com.alberti.actividad2tema4

data class Tienda(
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    val foto: String
)

val listaTiendas = listOf(
    Tienda("Freiduría Las Flores",
        "Plaza de las Flores",
        "Pescado frito",
        36.5298, -6.2945,
        "La freiduría más famosa de Cádiz.",
        true,
        "https://planesconhijos.com/wp-content/uploads/2015/07/Freidur%C3%ADa-Las-Flores-de-C%C3%A1diz.jpg"
    ),
    Tienda("Ultramarinos El Veedor",
        "Calle Veedor",
        "Charcutería",
        36.5330, -6.2970,
        "Tienda clásica con bar integrado.",
        false,
        "https://www.codigotravel.com/wp-content/uploads/2022/11/ultramarinos-bar-el-veedor.jpg"
    ),
    Tienda(
        "Taberna Casa Manteca",
        "C. Corralón de los Carros, 66",
        "Chicharrones",
        36.5292, -6.3031,
        "Decoración taurina y los mejores chicharrones especiales de Cádiz. Un clásico del barrio de la Viña.",
        true,
        "https://lh3.googleusercontent.com/p/AF1QipP5U5_558QHTZ4PbMewC_gNe3uAjTyBmBBMHijh"
    ),
    Tienda(
        "Confitería El Pópulo",
        "C. Pelota, 16",
        "Pan de Cádiz",
        36.5285, -6.2930,
        "Dulces tradicionales gaditanos. Su especialidad es el Pan de Cádiz y los turrones artesanales.",
        false,
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSLU2a39z7-AmCjB4N_JsqV5z-Tbedd7pttqw&s"
    ),
    Tienda(
        "Mercado Central (Puesto 45)",
        "Plaza de la Libertad",
        "Atún Rojo",
        36.5305, -6.2960,
        "Puesto especializado en atún rojo de almadraba, fresco y ronqueado en la provincia.",
        true,
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRKbtWxJfS3l1LvEcZxMe4fpx7C5T2G3MfyDw&s"
    ),
    Tienda(
        "Cervezas Maier",
        "C. Cuna Vieja, 3",
        "Cerveza Artesanal",
        36.5310, -6.2920,
        "Pequeña fábrica de cerveza artesanal en el corazón de Cádiz. Visitas y catas disponibles.",
        false,
        "https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEg10F-e3PaRt9lUe2LU4AdFRI8-j4OOOF0amYB8dVjsphfd081X4Do7IQXcKLEkimvUoqneO5xbzz9CAe1rR7YaF4mdO95RbXtrqraLVue-Jviq_sVgvZnzFO6W7J8dtjxsnQBTpZg2D9Q/s1600/966977_484218481646945_1363250193_o.jpg"
    )
)