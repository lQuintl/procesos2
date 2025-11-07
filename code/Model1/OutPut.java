//Program Assignment:  Program 2 - PSP 0.1                       
 //Name:  Rodriguez_Quintero_Luis_Rodolfo                              
 //Date:  6/Nov/2025                                              
 //Description: Contar Lineas de codigo y metodos 

import java.io.*;

public class OutPut {
    public void writeData(String outFile, String outText) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outFile))) {
            bw.write(outText);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
