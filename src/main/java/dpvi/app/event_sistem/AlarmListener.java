/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dpvi.app.event_sistem;

import java.util.EventListener;

/**
 *
 * @author donih
 */
public interface  AlarmListener extends EventListener{
    
    public void sonarAlarma(EventAlarm ea);
    
    
}
