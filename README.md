Projeto criado, com as seguintes tecnologias.
Java na versão 11 com spring boot como framework principal, utilizando também Srping Web(para criação de API REST), Spring Data JPA(para persistência de dados) e o 
H2 Database(como banco de dados em memória).
Estrutura do projeto - Entidade Transferencia: representa os dados da transferência(contas, valor, taxa, datas)
Repositório JPA: interface para acessar e salvar transferências no banco.
Serviço de negócios: contem a lógica para calcular a taxa ccom base na diferença de dias entre agendamento e transferência.
Controller REST: POST /transferências: agenda uma nova transferência e calcula a taxa.
GET /transferências: retorna o extrato de todas as transferências agendadas.
Regras de negócios
A taxa é calculada conforme a quantidade de dias entre a data de agendamento e a data de transferência, seguindo uma tabela específica.
Se não houver taxa aplicável, a API retorna erro e não permitindo o agendamento.
