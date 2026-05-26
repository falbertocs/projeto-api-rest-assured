package br.com.fabiocruz.model;

import java.util.ArrayList;
import java.util.List;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepsUsuariosApi {

    // Simulando a lista que o RestAssured capturaria da API
    private List<Usuario> listaUsuariosResponse = new ArrayList<>();
    
    @Given("Dado que eu realizei uma requisição GET para o endpoint de listagem de usuários")
    public void Listausuarios() {
        System.out.println("Enviando GET /usuarios...");
    }
    @When("a API retornar a lista de usuários cadastrados")
    public void Retornadadosdaapi() {
        // Populando a lista com dados simulados da API
        // Note que o "Usuario 3" quebrou as duas regras (tem senha e está inativo)
        listaUsuariosResponse.add(new Usuario("Fabio QA", "ativo", null));
        listaUsuariosResponse.add(new Usuario("Ana Dev", "ativo", ""));
        listaUsuariosResponse.add(new Usuario("Usuario Malicioso", "inativo", "123456")); 
    }
    @Then ("eu valido que nenhum usuário possui o campo senha exposto")
    public void entaoEuValidoQueNenhumUsuarioPossuiOCampoSenhaExposto() {
        System.out.println("\n--- [START] Validando exposição de senhas ---");
        
        // TODO: Crie um foreach para passar por cada 'Usuario user' dentro da 'listaUsuariosResponse'
        // TODO: Dentro do loop, faça um 'if' para checar se a senha NÃO está nula E NÃO está vazia
        // Dica: para checar se não é nula: user.senha != null
        // Dica: para checar se não está vazia: !user.senha.isEmpty()
        
        // Exemplo do print de erro dentro do IF:
        // System.out.println("❌ ALERTA DE SEGURANÇA: Usuário " + user.nome + " está expondo a senha!");
        listaUsuariosResponse.forEach(null);
        if(listaUsuariosResponse == null && listaUsuariosResponse.isEmpty()) {
        	System.out.println("❌ ALERTA DE SEGURANÇA: Usuário " + listaUsuariosResponse + " está expondo a senha!");
        }
    }
    @And ("valido que todos os usuários retornados possuem o status como 'ativo'")
    public void eValidoQueTodosOsUsuariosRetornadosPossuemOStatusComoAtivo() {
        System.out.println("\n--- [START] Validando status dos usuários ---");
        
        // TODO: Crie um foreach para passar por cada 'Usuario user' dentro da 'listaUsuariosResponse'
        // TODO: Dentro do loop, faça um 'if' para verificar se o status é DIFERENTE de "ativo"
        // Dica: em Java, para comparar Strings use: !user.status.equals("ativo")
        
        // Exemplo do print de erro dentro do IF:
        // System.out.println("❌ ERRO DE NEGÓCIO: Usuário " + user.nome + " está com status inválido: " + user.status);
        
    

	// Método principal apenas para rodar o fluxo e testar sua lógica
    public static void main(String[] args) {
        StepsUsuariosApi steps = new StepsUsuariosApi();
        steps.Listausuarios();
        steps.Retornadadosdaapi();
        
        // Executando as suas validações com foreach
        steps.entaoEuValidoQueNenhumUsuarioPossuiOCampoSenhaExposto();
        steps.eValidoQueTodosOsUsuariosRetornadosPossuemOStatusComoAtivo();
    }
}
