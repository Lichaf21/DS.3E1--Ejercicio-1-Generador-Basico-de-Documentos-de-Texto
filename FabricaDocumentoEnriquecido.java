public class FabricaDocumentoEnriquecido extends FabricaDocumento {
    protected Documento crearDocumento() { return new DocumentoEnriquecido(); }
}
