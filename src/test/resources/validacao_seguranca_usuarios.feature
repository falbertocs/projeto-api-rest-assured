# language: pt
Funcionalidade: Validação de Segurança na Listagem de Usuários

  Cenário: Garantir privacidade de dados e integridade dos usuários retornados
    Given que eu realizei uma requisição GET para o endpoint de listagem de usuários
    When a API retornar a lista de usuários cadastrados
    Then eu valido que nenhum usuário possui o campo senha exposto
    And valido que todos os usuários retornados possuem o status como "ativo"