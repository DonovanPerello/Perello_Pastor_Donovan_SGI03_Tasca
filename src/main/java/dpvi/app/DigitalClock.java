/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package dpvi.app;

import dpvi.app.event_sistem.AlarmListener;
import dpvi.app.event_sistem.EventAlarm;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 *
 * @author donih
 */
public class DigitalClock extends JLabel implements Serializable{

    private boolean formato24h = true;
    private boolean alarmaActivada = false;
    private int hora;
    private int minuto;
    private String mensajeAlarma;
    private Timer timer;
    private boolean alarmaYaSonada;
    private AlarmListener alarmListener;
    
    public DigitalClock(){
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarReloj();
            }
        } 
        );
        timer.start();
        this.setFont(new Font("SansSerif", Font.PLAIN, 18));
        
    }

    public boolean isFormato24h() {
        return formato24h;
    }

    public void setFormato24h(boolean formato24h) {
        this.formato24h = formato24h;
    }

    public boolean isAlarmaActivada() {
        return alarmaActivada;
    }

    public void setAlarmaActivada(boolean alarmaActivada) {
        this.alarmaActivada = alarmaActivada;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public String getMensajeAlarma() {
        return mensajeAlarma;
    }

    public void setMensajeAlarma(String mensajeAlarma) {
        this.mensajeAlarma = mensajeAlarma;
    }
    
    public void addAlarmListener (AlarmListener al){
        
        this.alarmListener = al;
    }
    
    public void actualizarReloj(){
        
       String formatoHora;
       DateTimeFormatter tipo24h = DateTimeFormatter.ofPattern("HH:mm:ss");
       DateTimeFormatter tipo12h = DateTimeFormatter.ofPattern("hh:mm:ss a");
       LocalTime lc = LocalTime.now();
       if(isFormato24h()){
           formatoHora = lc.format(tipo24h);
       }else{
           formatoHora = lc.format(tipo12h);
       }
       
       this.setText(formatoHora);
       
       if(isAlarmaActivada() && hora == lc.getHour() && minuto == lc.getMinute()){
           if(alarmaYaSonada == false && alarmListener != null){
               
               alarmaYaSonada = true;
               
              EventAlarm ea =  new EventAlarm(this);
              
              alarmListener.sonarAlarma(ea);
           }
       } else{
           alarmaYaSonada = false;
       }
       
      
       
      
    }
    
    
}
