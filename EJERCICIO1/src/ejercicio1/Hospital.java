
package ejercicio1;

public class Hospital {
    private String nombreHos;
    private String ciudadHos;
    private int numCam;
    private int numDoc;
    private double presuAnual;
    
    //opc1
    public Hospital(String nombreHos, int numCam, int numDoc, double presuAnual) {
        this.nombreHos = nombreHos;
        this.ciudadHos = "Quito";
        this.numCam = numCam;
        this.numDoc = numDoc;
        this.presuAnual = presuAnual;
    }

    //opc 2
    public Hospital(String nombreHos, int numCam, int numDoc) {
        this.nombreHos = nombreHos;
        this.ciudadHos = "Quito";
        this.numCam = numCam;
        this.numDoc = numDoc;
        this.presuAnual = 250000.10;
    }
    
    //opc 3
    public Hospital(String nombreHos, String ciudadHos, int numCam, int numDoc, double presuAnual) {
        this.nombreHos = nombreHos;
        this.ciudadHos = ciudadHos;
        this.numCam = numCam;
        this.numDoc = numDoc;
        this.presuAnual = presuAnual;
    }

    public void setNombreHos(String nombreHos) {
        this.nombreHos = nombreHos;
    }

    public void setCiudadHos(String ciudadHos) {
        this.ciudadHos = ciudadHos;
    }

    public void setNumCam(int numCam) {
        this.numCam = numCam;
    }

    public void setNumDoc(int numDoc) {
        this.numDoc = numDoc;
    }

    public void setPresuAnual(double presuAnual) {
        this.presuAnual = presuAnual;
    }

    public String getNombreHos() {
        return nombreHos;
    }

    public String getCiudadHos() {
        return ciudadHos;
    }

    public int getNumCam() {
        return numCam;
    }

    public int getNumDoc() {
        return numDoc;
    }

    public double getPresuAnual() {
        return presuAnual;
    }
    
    
   
}
