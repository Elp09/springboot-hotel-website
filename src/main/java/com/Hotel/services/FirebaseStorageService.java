package com.Hotel.services;

import org.springframework.web.multipart.MultipartFile;

public interface FirebaseStorageService {
    
     public String cargaImagen(MultipartFile archivoLocalCliente, String carpeta, Long id);

    //CAMBIAR ACORDE A EL FIREBASE DE NOSTROS
    final String BucketName = "hotel-5beae.firebasestorage.app";

    //Esta es la ruta básica de este proyecto Hotel
    final String rutaSuperiorStorage = "hotel";

    //Ubicación donde se encuentra el archivo de configuración Json
    final String rutaJsonFile = "firebase";
    
    //El nombre del archivo Json
    final String archivoJsonFile = "firebase.json";
}
