public class Cliente {
    private String CodCliente;
    private String NomCliente;
    private String CedCliente;

    //Creacion del costrucctor - público - sin parámetros
     //Creacion del costrucctor - público - sin parámetros comentario nueva
    public Cliente()
    {

    }

    //Creacion del constructor con parámetros - publico
    //Creacion del constructor con parámetros - publico ccomentario 2


    public Cliente(String CodCliente, String NomCliente, String CedCliente)
    {
        this.CodCliente=CodCliente;
        this.NomCliente=NomCliente;
        this.CedCliente=CedCliente;
    }


    // Metodo getter: Muestra el codigo cliente
    public String getCodCliente() {

        return CodCliente;
    }
    //Metodo setter Se carga el código cliente
    public void setCodCliente(String codCliente) {

        CodCliente = codCliente;
    }

    public String getNomCliente() {
        return NomCliente;
    }

    public void setNomCliente(String nomCliente) {
        NomCliente = nomCliente;
    }


    public String getCedCliente() {
        return CedCliente;
    }

    public void setCedCliente(String CedCliente) {
        CedCliente = CedCliente;
    }

    //Métodos lógica del negocio

    public void mostrarInformacion(){
        System.out.println("El código del cliente es: "+CodCliente);
        System.out.println("El nombre del cliente es: "+NomCliente);
        System.out.println("la cédula del cliente es: "+CedCliente);

    }

}
