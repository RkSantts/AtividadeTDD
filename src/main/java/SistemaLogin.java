public class SistemaLogin {

    public boolean autenticar(String usuario, String senha) {
        if (usuario.equals("admin") && senha.equals("senha123")){
            return true;
        }
        return false;
    }

    public boolean cadastrar(String email) {
        if (email.equals("aluno@senai.com")){
            return true;
        }
        return false;
    }
}
