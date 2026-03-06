// Paquete: com.globaldocs.services
package com.globaldocs.services;

import com.globaldocs.models.FileDocument;
import com.globaldocs.models.Country;
import com.globaldocs.factory.ProcessorCreator;
import com.globaldocs.factory.creators.ColombiaProcessorCreator;
import com.globaldocs.factory.creators.MexicoProcessorCreator;
import com.globaldocs.factory.creators.ArgentinaProcessorCreator;
import com.globaldocs.factory.creators.ChileProcessorCreator;
import com.globaldocs.utils.LoggerUtil;

import java.util.List;

public class BatchProcessor {

    public interface BatchCallback {
        void onProgress(String message);
    }

    public void processBatch(List<FileDocument> documents, BatchCallback callback) {
        int successCount = 0;
        int errorCount = 0;

        for (FileDocument doc : documents) {
            try {
                ProcessorCreator creator = getCreatorByCountry(doc.getOriginCountry());
                boolean result = creator.executeProcessing(doc);

                if (result) {
                    successCount++;
                    callback.onProgress("Exitoso: " + doc.getFileName());
                }
            } catch (Exception e) {
                errorCount++;
                LoggerUtil.logError(e.getMessage());
                callback.onProgress("Falló: " + doc.getFileName() + " - " + e.getMessage());
            }
        }
        callback.onProgress("--- Lote Finalizado --- Exitosos: " + successCount + " | Errores: " + errorCount);
    }

    // Método corregido con todos los países
    private ProcessorCreator getCreatorByCountry(Country country) {
        switch (country) {
            case COLOMBIA:
                return new ColombiaProcessorCreator();
            case MEXICO:
                return new MexicoProcessorCreator();
            case ARGENTINA:
                return new ArgentinaProcessorCreator();
            case CHILE:
                return new ChileProcessorCreator();
            default:
                throw new IllegalArgumentException("País no soportado: " + country);
        }
    }
}
