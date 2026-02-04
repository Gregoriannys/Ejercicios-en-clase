public class EmpleadoPorHora extends Empleado {

    private double horas;
    private double pagoPorHora;

    public EmpleadoPorHora(double horas, double pagoPorHora){
        this.horas = horas;
        this.pagoPorHora = pagoPorHora;
    }
   
    @Override
    public double calcularSalario(){
        return horas * pagoPorHora;
    }
    
}
