/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cattycare.model;

import cattycare.model.Penitipan;
import java.util.List;

public interface PenitipanOperations {
    void insertPenitipan(Penitipan penitipan);
    void updatePenitipan(Penitipan penitipan, String oldNamaPemilik);
    void deletePenitipan(String namaPemilik);
    List<Penitipan> getAllPenitipan();
}

