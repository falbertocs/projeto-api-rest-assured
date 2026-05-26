package br.com.fabiocruz.model;

public class TesteAPI {
	@Test
	public void validarDadosdoCEP() {
		baseURL = "https://viacep.com.br/ws";
		
		Given que informo o CEP ""
		When realizo a consulta
		Then o tempo de respota deve ser menor que 500ms
				}

}
