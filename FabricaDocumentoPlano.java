public class FabricaDocumentoPlano extends FabricaDocumento {
    protected Documento crearDocumento() { return new DocumentoPlano(); }
}
