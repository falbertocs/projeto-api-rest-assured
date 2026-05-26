package steps;

import static io.restassured.RestAssured.get;
import static org.hamcrest.Matchers.lessThan;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class CepSteps {
	
	private String url;
	private Response resposta;

	@Given ("que informo o CEP {string}")
	public void que_informo_o_cep(String cep) {
		url = "https://viacep.com.br/ws/" + cep + "/json/";
	}
	@When("realizo a consulta")
	public void realizo_a_consulta() {
		resposta = get(url);
	}
	@Then("o tempo de respota deve ser menor que {long}ms")
    public void o_tempo_de_respota_deve_ser_menor_que_ms(Long tempoLimite) {
        // Aqui usamos o comando getTime() do Rest-Assured para validar a performance
        resposta.then().time(lessThan(tempoLimite));
        
        // Apenas para você visualizar no console do Eclipse enquanto aprende:
        System.out.println("O tempo de resposta foi: " + resposta.getTime() + "ms");
	}
	@Then("deve apresentar erro {int}")
		public void deve_apresentar_erro (int status){
			resposta.then().statusCode(status);
		}
		

}
