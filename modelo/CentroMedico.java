package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class CentroMedico {
private ArrayList<Medico> medicos;
private ArrayList<Cita> citas;
private ArrayList<Cita> pendientes;
private int numero;
    public CentroMedico() {
        this.medicos=new ArrayList<>();
        this.citas=new ArrayList<>();
      this.pendientes=new ArrayList<>();
        this.numero=0;
    }
    private Medico medicoRepite(String codigo){
        if(medicos.isEmpty()) return null;
        for(Medico m:medicos){
            if(m.getCodigo().equalsIgnoreCase(codigo)) return m;
        }
        return null;
    }

    // RF1. Medicos - boton "Registrar medico"
    public String registrarMedico(String codigo, String nombre, String especialidad, String jornada, int cupos) {
        if(codigo.trim().isEmpty()||nombre.trim().isEmpty()) return "ERROR: NO SE PUEDE DEJAR EN BLANCO NI EL CODIGO NI EL NOMBRE";
        if(medicoRepite(codigo)!=null) return "ERROR: EL CODIGO SE REPITE";
        if(cupos>10) return "ERROR: NUMERO NO VALIDO DE CUPOS VAN DEL UNO AL 10";
        if(cupos<1) return "ERROR: NUMERO NO VALIDO CUPOS VAN DEL UNO AL 10";
        Medico m= new Medico(codigo,nombre,especialidad,jornada,cupos);
        medicos.add(m);
        
        return "Medico: " +m.getCodigo()+" Registrado correctamente";
    }
    // RF1. Medicos - boton "Ver estado"
    public String verEstado() {
        String mensaje= "Medicos y sus citas: \n";
        if(medicos.isEmpty()) return "NO HAY NINGUN MEDICO REGISTRADO";
        for(Medico m:medicos){
            mensaje+= " "+m+ "\n";
        }
        mensaje+= "Citas existentes \n";
        for(Cita c:citas){
            mensaje+= " " +c+ "\n";
        }
        mensaje+= "Citas pendientes \n";
        for(Cita c:pendientes){
            mensaje+= " " +c+ "\n";
        }
        
        return mensaje;
    }
    private boolean comprobarCitas(String documento,String especialidad){
        if(citas.isEmpty()) return false;
        for(Cita c:citas){
            if(c.getDocumento().equalsIgnoreCase(documento)&&c.getEspecialidad().equalsIgnoreCase(especialidad)&&(c.getEstado().equalsIgnoreCase("PROGRAMADA")||c.getEstado().equalsIgnoreCase("REASIGNADA"))) return true;
        }return false;
    }
    private boolean comprobarEdad(int edad,String especialidad){
        if(citas.isEmpty()) return false;
        for(Cita c:citas){
            if(edad>=18&&especialidad.equalsIgnoreCase("PEDIATRIA")) return true;         
        }
        
        return false;
    }
    private Medico asignarMedico(String especialidad,String jornada){
        if(medicos.isEmpty())return null;
        Medico mejor=null;
        int citasM=100;
        for(Medico m:medicos){
            int cantidad=m.getProgramadas().size();
            if(m.getCupos()>=1&&m.getEspecialidad().equalsIgnoreCase(especialidad)&&m.getEstado().equalsIgnoreCase("ACTIVO")&&m.getJornada().equalsIgnoreCase(jornada)){
                if(cantidad<citasM){
                    citasM=cantidad;
                    mejor =m;
                   
                }
            }
        }
        return mejor;
    }
    // RF2. Agendar cita - boton "Agendar cita"
    public String agendarCita(String documento, String nombre, int edad, String especialidad, String jornada) {
        if(documento.isEmpty()||nombre.isEmpty()) return "ERROR: NO DEJE VACIO NI EL DOCUMENTO NI EL NOMBRE";
        if (edad<0|| edad>120) return "ERROR: EDAD INVALIDA";
        if(comprobarEdad(edad,especialidad)==true) return "ERROR: PEDIATRIA SOLO ATIENDE A MENORES DE 18";
        if (comprobarCitas(documento,especialidad)==true ) return"ERROR: YA TIENE UNA CITA EN ESA ESPECIALIDAD";
        if(medicos.isEmpty()) return "ERROR: NO HAY NINGUN MEDICO";
        Medico m=asignarMedico(especialidad,jornada);
        Cita c=new Cita(documento,nombre,edad,especialidad,jornada);
        if(m!=null){
            citas.add(c);
            m.getProgramadas().add(c);
            c.setEstado("PROGRAMADA");
            numero++;
            c.setNumero(numero);
            c.setMedico(m);
            return "La cita "+c.getDocumento()+ "del medico " +m.getNombre()+ " A sido programada";
            
        }
        else{
          return "ERROR: NO HAY MEDICOS QUE PUEDA SERVIRLE";
        }
       
    }
    private Medico medicoActivo(String codigo){
        if(medicos.isEmpty()) return null;
        for(Medico m:medicos){
            if(m.getCodigo().equalsIgnoreCase(codigo)&&m.getEstado().equalsIgnoreCase("ACTIVO")) return m;
        }
        return null;
    }
    private Medico reasignar(Medico m){
        if(medicos.isEmpty()) return null;
        Medico reasignado=null;
        for(Cita c:citas){
            if(c.equals(m.getProgramadas())){
                reasignado=asignarMedico(c.getEspecialidad(),c.getJornada());
                if (reasignado==null){
                    reasignado=asignarMedico(c.getEspecialidad(),"MAÑANA");
                    
                }
                if(reasignado==null){
                    reasignado=asignarMedico(c.getEspecialidad(),"TARDE");
                }
            }
        }
        return reasignado;
    }
    
    
    // RF3. Incapacidad de medico - boton "Registrar incapacidad"
    public String incapacitarMedico(String codigo) {
        if(medicoActivo(codigo)==null) return "ERROR: NO EXISTE ESTE MEDICO";
        Medico incapacitado=medicoActivo(codigo);
        incapacitado.setEstado("INCAPACITADO");
        if(reasignar(incapacitado)==null) return "ERROR: NO HAY MEDICOS";
        Medico reasignado=reasignar(incapacitado);
        
        if(reasignado!=null){
            reasignado.setProgramadas(incapacitado.getProgramadas());
            incapacitado.getProgramadas().clear();
            for(Cita c:citas){
                if(c.getMedico().equals(incapacitado)) c.setEstado("REASIGNADA");
            }
            return "Se ha incapacitado al medico" +incapacitado.getNombre()+ "Y se reasignaron sus citas a "+reasignado.getNombre();
            
        }
        else{
            for(Cita c:citas){
                if(c.getMedico().equals(incapacitado)){
                    pendientes.add(c);
                }
            }
            incapacitado.getProgramadas().clear();
            return "se incapacito al medico" +incapacitado.getNombre()+ "Sus citas quedaron pendientes";
            
        }
       
    }
}
