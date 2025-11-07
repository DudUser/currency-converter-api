# 🪙 Conversor de Moedas — Projeto G20

![Java](https://img.shields.io/badge/Java-25-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.6-green?logo=spring)
![HTML5](https://img.shields.io/badge/HTML5-orange?logo=html5)
![CSS3](https://img.shields.io/badge/CSS3-blue?logo=css3)
![Build](https://img.shields.io/badge/build-passing-brightgreen)

---

## 📖 Descrição

Conversor de moedas online que permite:

- Converter moedas dos países do **G20**
- Mostrar histórico completo das conversões
- Exibir lista fixa das moedas do G20
- Interface moderna e responsiva
- Integração com API externa de câmbio

---

## ⚙️ Tecnologias Usadas

| Camada      | Tecnologia                    |
|------------|-------------------------------|
| Front-end  | HTML5, CSS3, JavaScript       |
| Back-end   | Java 25, Spring Boot          |
| API Externa| ExchangeRate API (ou similar) |
| Build Tool | Maven                         |

---

## 📂 Estrutura do Projeto

```text
/conversor-moedas
│
├── backend/
│   ├── src/main/java/dev/edu/currencyConverter/CurrencyController.java
│   ├── src/main/java/dev/edu/currencyConverter/CurrencyService.java
│   ├── src/main/resources/application.properties
│   └── pom.xml
│
├── frontend/
│   └── index.html
│
└── README.md
```
## 🛠️ Configuração do Back-end

### 1️⃣ Adicionando sua API Key

No arquivo `application.properties`:

```properties
api.key=SUA_API_KEY_AQUI
```
No arquivo `CurrencyService.java`
```java
@Value("${api.key}")
private String apiKey;

// Exemplo de uso no URL da API
String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + from;
```
> 🔐 **Atenção:** Não compartilhe sua chave em repositórios públicos.  
> Use variáveis de ambiente ou arquivos de configuração privados se possível.

---

### 2️⃣ Executando o Back-end

No terminal, dentro da pasta do projeto:

```bash
mvn spring-boot:run
```
O servidor estará rodando em:

```Arduino
http://localhost:8080
```
## 💻 Front-end

Abra o arquivo `frontend/index.html` no navegador.  
A interface inclui:

- **Campo de conversão**: De / Para / Quantidade
- **Botão Converter**
- **Tabela de resultados com histórico**
- **Lista fixa** com moedas do G20

---

## 🧭 Como Usar

1. Digite a moeda de origem (ex: `USD`)
2. Digite a moeda de destino (ex: `BRL`)
3. Informe a quantidade
4. Clique em **Converter**

O resultado aparecerá na tabela junto com o histórico.

---

## 🌍 Moedas do G20

A lista fixa inclui:

- Argentina - ARS (Peso argentino)
- Austrália - AUD (Dólar australiano)
- Brasil - BRL (Real brasileiro)
- Canadá - CAD (Dólar canadense)
- China - CNY (Yuan chinês)
- França - EUR (Euro)
- Alemanha - EUR (Euro)
- Índia - INR (Rupia indiana)
- Indonésia - IDR (Rupia indonésia)
- Itália - EUR (Euro)
- Japão - JPY (Iene japonês)
- México - MXN (Peso mexicano)
- Rússia - RUB (Rublo russo)
- Arábia Saudita - SAR (Riyal saudita)
- África do Sul - ZAR (Rand sul-africano)
- Coreia do Sul - KRW (Won sul-coreano)
- Turquia - TRY (Lira turca)
- Reino Unido - GBP (Libra esterlina)
- Estados Unidos - USD (Dólar americano)
- União Europeia - EUR (Euro)

---

## 🧩 Exemplo de Requisição à API

```http
GET /api/converter?from=USD&to=BRL&amount=10
```
Resposta JSON:
```JSON
{
  "from": "USD",
  "to": "BRL",
  "amount": 10,
  "result": 55.32
}
```
## 📝 Observações

- O histórico é **armazenado em memória local** — recarregar a página apaga os dados
- É necessária **conexão com a internet** para a API
- Certifique-se de que o **back-end está rodando** antes de usar o conversor

---

## 🧾 Licença

Este projeto é de uso educacional e pode ser adaptado livremente.  
Autor: **Eduardo Monteiro**






