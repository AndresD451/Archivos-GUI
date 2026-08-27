/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivos;

/**
 *
 * @author user
 */
public class ContadorFiles {
    private int contadorTxt, contadorPdf, contadorJava, contadorOtros;
    
    public ContadorFiles(){
    contadorTxt = 0;
    contadorPdf = 0;
    contadorJava = 0;
    contadorOtros = 0;
    
}
    
    public void sumarTipoFile (String extension){
        if (extension.equals(".txt"))
            contadorTxt++;
        else if (extension.equals(".java"))
            contadorJava++;
        else if (extension.equals(".pdf"))
            contadorPdf++;
        else
            contadorOtros++;
    }

    public int getContadorTxt() {
        return contadorTxt;
    }

    public int getContadorPdf() {
        return contadorPdf;
    }

    public int getContadorJava() {
        return contadorJava;
    }

    public int getContadorOtros() {
        return contadorOtros;
    }
    
    
}
