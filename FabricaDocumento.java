    public abstract class FabricaDocumento {
        protected abstract Documento crearDocumento();
        public final Documento construir() { Documento d = crearDocumento(); if (d == null) throw new IllegalStateException("Documento nulo"); return d; }
    }
