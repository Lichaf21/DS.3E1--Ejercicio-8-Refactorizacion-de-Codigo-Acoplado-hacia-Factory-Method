public class Main {
    public static void main(String[] args) {
        new GestorCompresion(new FabricaCompresorZIP()).comprimir("documentos");
        new GestorCompresion(new FabricaCompresorTAR()).comprimir("imagenes");
        new GestorCompresion(new FabricaCompresorGZ()).comprimir("logs");
    }
}
