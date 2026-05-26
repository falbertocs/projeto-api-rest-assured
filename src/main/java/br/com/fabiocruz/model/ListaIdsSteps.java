package br.com.fabiocruz.model;

import io.restassured.RestAssured;
import java.util.List;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class ListaIdsSteps {
	private List<String> idUsusarios;
	
	@Given("que eu recebi uma lista de IDs da API")
	public void Recebilista() {
		String endpoint = ("https://serverest.dev/usuarios");
		idUsusarios = RestAssured.get(endpoint).path("usuarios._id");
		
	}
	
	@Then("eu exibo cada ID no console do sistema")
	public void validarlista() {
		for(String idsRecebidos: idUsusarios) {
			System.out.println("ID do Usuário:" + idUsusarios);
		}
	}

}
