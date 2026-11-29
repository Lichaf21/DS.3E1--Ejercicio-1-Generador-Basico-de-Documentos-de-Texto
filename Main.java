public class Main {
    public static void main(String[] args) {
        FabricaDocumento plano = new FabricaDocumentoPlano();
        FabricaDocumento enriquecida = new FabricaDocumentoEnriquecido();
        plano.construir().abrir();
        enriquecida.construir().abrir();
    }
}
