# language: pt
Funcionalidade: Consulta de CEP invalido
  Como um usuário do sistema
  Quero consultar um CEP invalido
  Para validar os dados de endereço e o tempo de resposta

  Cenário: Validar a consulta de um CEP invalido
    Given que informo o CEP "00000000"
    When realizo a consulta
    Then deve apresentar erro