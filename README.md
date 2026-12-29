# 🔐 Gerador de Senhas Seguras

Este projeto é a minha resolução prática para o desafio do **Gerador de Senhas Seguras**, desenvolvido durante o curso **[Java para Iniciantes com Projetos](https://www.udemy.com/course/curso-de-java-para-iniciantes-com-projetos/?couponCode=MT261228G1)**, ministrado por **[Arnaldo Gonçalves de Sousa](https://www.udemy.com/user/arnaldo-goncalves-de-sousa/)** na Udemy.

A proposta aqui foi ir além do console: mantendo a lógica principal intacta, construí uma interface gráfica (GUI) agradável, consistente com meus outros projetos de estudo, e adicionei camadas de segurança contra entradas inválidas.

---

## ✨ Destaques da Minha Resolução

* **Preservação do Core:** A classe principal `ProjetoGeradorDeSenhas` foi mantida **intocável**. Toda a lógica original de geração de senhas proposta no curso permanece exatamente como foi concebida, garantindo separação clara entre a regra de negócio e a interface.
* **Identidade Visual Reaproveitada (GUI):** Para criar a interface gráfica, aproveitei a estrutura de código que já havia desenvolvido no meu projeto da **Calculadora de IMC**, importando exatamente a mesma identidade CSS. Isso deu ao projeto um visual padronizado e agilizou o desenvolvimento.
* **Tratamento de Erros e Validações:** Implementei validações específicas para lidar com **erros de digitação** do usuário e **problemas de arredondamento**, garantindo que a aplicação continue funcionando de forma estável e amigável mesmo diante de entradas inesperadas.

---

## 🧠 Como o Projeto Funciona

Para facilitar o entendimento de quem está visitando o repositório, dividi o funcionamento em três pilares:

### 1. A Lógica Intocável (`ProjetoGeradorDeSenhas`)

Em vez de misturar código de interface gráfica com a regra de negócio, a classe `ProjetoGeradorDeSenhas` atua como o "motor" da aplicação. Quando o usuário solicita uma nova senha na tela, a interface apenas se comunica com essa classe e exibe o resultado retornado.

### 2. Interface Gráfica e CSS

Reutilizar o código e a folha de estilos CSS do projeto anterior (Calculadora de IMC) permitiu aplicar na prática um conceito fundamental na programação: o **reaproveitamento de código** e a manutenção de uma **identidade visual consistente** entre projetos do mesmo portfólio.

### 3. Tratamento de Erros (Digitação e Arredondamento)

Usuários podem digitar letras onde deveriam ir números, deixar campos em branco ou inserir valores quebrados. O tratamento de erros adicionado atua como um filtro antes que os dados cheguem à classe principal:

* **Erros de digitação:** Identifica e barra caracteres inválidos, evitando que o programa quebre com exceções em tempo de execução.
* **Arredondamento:** Garante que os valores numéricos informados sejam tratados corretamente antes de definir os parâmetros da senha gerada.

---

## 📂 Estrutura do Projeto

A organização dos arquivos do projeto segue o padrão abaixo (junto com este `README.md`):

```text
gerador-de-senhas-seguras/
├── ProjetoGeradorDeSenhas.java   # Classe principal (mantida intocável)
├── GeradorDeSenhasGUI.java       # Interface gráfica
├── style.css                     # Mesma identidade CSS da Calculadora de IMC
└── README.md                     # Documentação do projeto
```

---

## 🚀 Como Executar

1. Clone este repositório:

   ```bash
   git clone https://github.com/seu-usuario/nome-do-repositorio.git
   ```
2. Abra o projeto na sua IDE Java de preferência (IntelliJ IDEA, Eclipse, VS Code, etc.).
3. Certifique-se de que os arquivos CSS/recursos da interface estão no caminho esperado pela aplicação.
4. Execute a classe responsável por iniciar a interface gráfica (GUI).

---

## 📚 Créditos e Referências

* **Curso:** [Java para Iniciantes com Projetos - Udemy](https://www.udemy.com/course/curso-de-java-para-iniciantes-com-projetos/?couponCode=MT261228G1)
* **Instrutor:** [Arnaldo Gonçalves de Sousa](https://www.udemy.com/user/arnaldo-goncalves-de-sousa/)

---

Feito com ☕ e dedicação durante os estudos em Java!