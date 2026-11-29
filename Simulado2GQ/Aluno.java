package Simulado2GQ;

public class Aluno extends Usuario implements GerenciaTreino{
    
    private int horas_totais;
    private int horas_diarias;
    private double calorias_diarias;

    public Aluno(int horas_totais, int horas_diarias, double calorias_diarias, String login, String senha, String plano){
        super(login, senha, plano);
        this.horas_diarias = horas_diarias;
        this.horas_totais = horas_totais;
        this.calorias_diarias = calorias_diarias;
    }
    
    public double calculo_mensalidade(){
        double mensalidade;

        if(getPlano().equals("Mensal")){
            mensalidade = 100;
        } else if(getPlano().equals("Anual")){
            mensalidade = 80;
        } else if(getPlano().equals("Especial")){
            mensalidade = 55;
        } else{
            System.out.println("Plano inválido");
            return 0;
        }
        System.out.println("Mensalidade do plano " + getPlano() + ": R$ " + mensalidade);
        return mensalidade;
    }

    public void tempo_de_treino(int hora_inicio, int hora_fim) throws HorarioException{
        if(hora_inicio < 5 || hora_inicio > 22){
            throw new HorarioException("Hora de início inválida: " + hora_inicio);
        }
        if(hora_fim < 5 || hora_fim > 22){
            throw new HorarioException("Hora de fim inválida: " + hora_fim);
        }
        if(hora_fim <= hora_inicio){
            throw new HorarioException("A hora de fim deve ser maior que a hora de início");
        }

        int diferenca = hora_fim - hora_inicio;
        horas_totais = horas_totais + diferenca;
        setHoras_diarias(diferenca);
    }

    public void calorias(){
        calorias_diarias = horas_totais * 500;
    }

    public int getHoras_totais() {
        return horas_totais;
    }
    public void setHoras_totais(int horas_totais) {
        this.horas_totais = horas_totais;
    }
    public int getHoras_diarias() {
        return horas_diarias;
    }
    public void setHoras_diarias(int horas_diarias) {
        this.horas_diarias = horas_diarias;
    }
    public double getCalorias_diarias() {
        return calorias_diarias;
    }
    public void setCalorias_diarias(double calorias_diarias) {
        this.calorias_diarias = calorias_diarias;
    }


}
