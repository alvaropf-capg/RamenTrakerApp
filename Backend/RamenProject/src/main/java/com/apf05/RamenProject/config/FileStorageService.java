package com.apf05.RamenProject.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${file.upload-dir}")
    private String uploadDir; // Ej: "uploads"

    private static final List<String> EXTENSIONES_PERMITIDAS =
            List.of(".jpg", ".jpeg", ".png", ".webp");

    // ============================================================
    // ✅ MÉTODO GENÉRICO (YA TENÍAS)
    // ============================================================

    public String storeFile(MultipartFile file, String subfolder) {

        if (file.isEmpty()) {
            throw new IllegalArgumentException("El archivo de imagen está vacío.");
        }

        // ✅ Validación MIME
        String mime = file.getContentType();
        if (mime == null || !mime.startsWith("image")) {
            throw new IllegalArgumentException("El archivo debe ser una imagen válida.");
        }

        // ✅ Validación de extensión
        String original = file.getOriginalFilename();
        String extension = getExtension(original);

        if (!EXTENSIONES_PERMITIDAS.contains(extension.toLowerCase())) {
            throw new IllegalArgumentException("Extensión no permitida. Extensiones válidas: " + EXTENSIONES_PERMITIDAS);
        }

        // ✅ Crear directorio si no existe
        Path uploadPath = Paths.get(uploadDir, subfolder);
        try {
            Files.createDirectories(uploadPath);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo crear el directorio de subida.", e);
        }

        // ✅ Nombre final
        String filename = UUID.randomUUID().toString() + extension;
        Path filePath = uploadPath.resolve(filename);

        try {
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Error guardando el archivo.", e);
        }

        // ✅ Devolver ruta relativa usable por Angular
        return uploadDir + "/" + subfolder + "/" + filename;
    }


    // ============================================================
    // ✅ NUEVO MÉTODO ESPECÍFICO PARA FOTOS DE CONSUMO
    // ============================================================
    public String saveFotoConsumo(Long consumoId, MultipartFile file) {
        return storeFile(file, "consumos");
    }


    // ============================================================
    // ✅ Obtener extensión de archivo
    // ============================================================
    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return ".jpg";
        }
        return filename.substring(filename.lastIndexOf(".")).toLowerCase();
    }
}