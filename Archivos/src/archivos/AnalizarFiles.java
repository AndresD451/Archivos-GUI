/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivos;

import java.io.File;
import java.util.List;

/**
 *
 * @author user
 */
public class AnalizarFiles {
    
    
    
    
    public void analisis (File file, ContadorFiles contar){
       for (File fileCant : file.listFiles()){
           if (fileCant.isFile()){
           int indexExtension = fileCant.getName().lastIndexOf(".");
           if (indexExtension != -1){
               String extension = fileCant.getName().substring(indexExtension);
               contar.sumarTipoFile(extension);
           }else{
               contar.sumarTipoFile("otros");
           }
           }else {
               analisis(fileCant,contar);
           }
               
       } 
    }
    
    
    
    
    public void buscar (File file, String textoBusqueda, List<String> resultados){
        
        String textoLower = textoBusqueda.toLowerCase();
        
        for (File fileCant : file.listFiles()){
        if (fileCant.isFile()){
            if(fileCant.getName().toLowerCase().contains(textoLower))
                resultados.add(fileCant.getAbsolutePath());
            
        } else {
            buscar(fileCant, textoBusqueda, resultados);
        }
        
    }
   
}
    
    
    public boolean Valido (String ruta){
        File f = new File (ruta);
        return f.exists() && f.isDirectory();
    }
    
    
    
}