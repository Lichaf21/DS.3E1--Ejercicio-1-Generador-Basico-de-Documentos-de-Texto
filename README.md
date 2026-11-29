# DS.3E1--Ejercicio-1-Generador-Basico-de-Documentos-de-Texto

### **Explicación y Razonamiento de la Solución**

* **Interfaz de Producto (** **Documento** **):** Establece el contrato común (método `abrir()`) para que el código cliente opere únicamente sobre la abstracción sin importar el formato concreto.
* **Productos Concretos (** **DocumentoTextoPlano** **y** **DocumentoEnriquecido** **):** Implementan las variantes específicas de comportamiento para cada tipo de documento.
* **Creador Abstracto (** **FabricaDocumento** **):** Declara el método de fábrica `protected abstract Documento crearDocumento()` y proporciona el método de plantilla público `construir()`, el cual valida que la instancia generada no sea nula.
* **Creadores Concretos (** **FabricaDocumentoTextoPlano** **y** **FabricaDocumentoEnriquecido** **):** Encapsulan el uso del operador `new` dentro de sus respectivas subclases. De esta manera, **el cliente no instancia productos directamente**, sino que solicita la creación a la fábrica adecuada.

* <img width="1280" height="226" alt="captura" src="https://github.com/user-attachments/assets/3fd1597d-6800-47d8-9aa8-ecd2b23ac080" />
