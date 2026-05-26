# language: pt
Funcionalidade: Consulta de CEP
  Como um usuário do sistema
  Quero consultar um CEP
  Para validar os dados de endereço e o tempo de resposta

  Cenário: Validar tempo de resposta da consulta
    Given que informo o CEP "09715000"
    When realizo a consulta
    Then o tempo de respota deve ser menor que 1000ms