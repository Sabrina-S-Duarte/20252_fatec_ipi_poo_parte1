public class LivroDeNotas {
    private String disciplina;

    //construtor (n existe "metodo construtor")
    public LivroDeNotas(String d){
        setDisciplina(disciplina);
    }

    public void setDisciplina(String disciplina) {
        if(disciplina.length() >= 3)
        this.disciplina = disciplina;
    }

    public String getDisciplina(){
        return disciplina;
    }

    // public void exibirMensagem(){
    //     System.out.println(
    //         "Bem-vindo ao livro de " + disciplina
    //     );
    

    //variavel de instancia:
    
    public void exibirMensagem(){
        System.out.println("Bem vindo ao livro de :" + disciplina);
    }


}