# language: pt
Funcionalidade: Interação com banner promocional

  Cenário: Usuário clica no banner promocional
    Dado que o usuário está na página inicial da plataforma Iterasys LearnWorlds
    Quando o usuário visualiza o banner promocional
    E clica no banner
    Então o usuário deve ser redirecionado para a página ou oferta correspondente
    E o link do banner deve estar ativo e funcionando corretamente
