package Clases;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DiasLluvia {

    private List<Dia> fechas = new ArrayList<>();

    public DiasLluvia() {
    }

    public boolean registroDia (int dia, int mes, boolean lluvia){
        try{
            LocalDate fecha= LocalDate.of(2026,mes,dia);
            Dia lluvioso= new Dia(fecha,lluvia);
            fechas.add(lluvioso);
        }catch (DateTimeException e){
            System.out.println("Error al instanciar la fecha: "+ e.getMessage());
        }
        return false;
    }

    public boolean consultaDia(int dia, int mes){
        try{
        LocalDate fecha= LocalDate.of(2026,mes,dia);
        for (Dia d : fechas){
            if(d.getFecha().equals(fecha)){
                return d.isLluvia();
            }
        }
        System.out.println("no se puede saber el tiempo del dia dado, no esta registrado");
        }catch (DateTimeException e){
            System.out.println("Error al instanciar la fecha: "+ e.getMessage());
        }
        return false;
    }

    public int contarDiasLluvia(){
        int contador=0;
        for (Dia d : fechas) {
            if (d.isLluvia()) {
                contador++;
            }
        }
        return contador;
    }

    public int trimestreLLuvioso(){
        int trimestre=0;
        int contador1=0;
        int contador2=0;
        int contador3=0;
        int contador4=0;
        int valorMax=Integer.MIN_VALUE;
        List<Integer> contadores= new ArrayList<>();
        for (Dia d : fechas) {
            if (d.getFecha().getMonthValue()<=3 && d.isLluvia()) {
                contador1++;
            }
            if (d.getFecha().getMonthValue()>=4 && d.getFecha().getMonthValue()<=6 && d.isLluvia()) {
                contador2++;
            }
            if (d.getFecha().getMonthValue()>=7 && d.getFecha().getMonthValue()<=9 && d.isLluvia()) {
                contador3++;
            }
            if (d.getFecha().getMonthValue()>=10 && d.isLluvia()) {
                contador4++;
            }
        }
        contadores.add(contador1);
        contadores.add(contador2);
        contadores.add(contador3);
        contadores.add(contador4);
        for (int i = 0; i < contadores.size(); i++) {
            if(contadores.get(i)>valorMax){
                valorMax=contadores.get(i);
                trimestre=i+1;
            }
        }
        return trimestre;
    }

    public int primerDiaLluvia(){
        int primerDia=0;
        fechas.sort(Comparator.comparing(Dia::getFecha));
        for (Dia d : fechas) {
            if (d.isLluvia()) {
                primerDia= d.getDayOfYear();
                break;
            }
        }
        return primerDia;
    }
}
