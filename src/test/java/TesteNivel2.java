import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TesteNivel2 {

    @Test
    void testeLoginValido(){
        SistemaLogin login = new SistemaLogin();
        boolean conseguiuLogar = login.autenticar("admin","senha123");
        assertTrue(conseguiuLogar);
    }

    @Test
    void testeLoginInvalido(){
        SistemaLogin login = new SistemaLogin();
        boolean conseguiuLogar = login.autenticar("admin","senha69");
        assertFalse(conseguiuLogar);
    }

    @Test
    void testeLoginUsuarioNull(){
        SistemaLogin login = new SistemaLogin();
        boolean conseguiuLogar = login.autenticar("","senha69");
        assertFalse(conseguiuLogar);
    }

    @Test
    void testeLoginSenhaNull(){
        SistemaLogin login = new SistemaLogin();
        boolean conseguiuLogar = login.autenticar("admin","");
        assertFalse(conseguiuLogar);
    }

    @Test
    void testCadastroComEmailValido() {

        SistemaLogin cadastro = new SistemaLogin();
        boolean sucesso = cadastro.cadastrar("aluno@senai.com");
        assertTrue(sucesso);
    }

    @Test
    void testCadastroComEmailInvalido() {

        SistemaLogin cadastro = new SistemaLogin();
        boolean sucesso = cadastro.cadastrar("aluno@escola.com");
        assertFalse(sucesso);
    }

}
