# 💱 Conversor de Moedas em Java

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![License](https://img.shields.io/badge/license-MIT-green?style=for-the-badge)
![Status](https://img.shields.io/badge/status-Em%20Desenvolvimento-blue?style=for-the-badge)
![API](https://img.shields.io/badge/API-ExchangeRate-blueviolet?style=for-the-badge)
![ExchangeRate API](https://img.shields.io/badge/API-ExchangeRate-blueviolet?style=for-the-badge)
![VS Code](https://img.shields.io/badge/IDE-VS%20Code-blue?style=for-the-badge&logo=visual-studio-code)


## 🖼️ Imagem do Projeto


![Print do Conversor de Moedas](captura%20de%20tela.png)



---

## 🧠 Sobre o Projeto

O **Conversor de Moedas** é um aplicativo desenvolvido em **Java** que realiza a conversão entre as principais moedas do mundo em tempo real.  
Ele utiliza a **API ExchangeRate** para buscar as cotações atualizadas e calcula automaticamente o valor convertido.

Esse projeto foi criado com o objetivo de **praticar conceitos de Java**, **integração com APIs REST** e **manipulação de JSON** com a biblioteca **Gson**.

---

## ⚙️ Funcionalidades

✅ Conversão entre as principais moedas:
- Dólar (USD) ↔ Real (BRL)
- Euro (EUR) ↔ Real (BRL)
- Libra (GBP) ↔ Real (BRL)

✅ Conexão com API de câmbio em tempo real  
✅ Tratamento de erros de conexão ou chaves inválidas  
✅ Interface via terminal simples e intuitiva  

---

## 🧩 Estrutura de Pastas

conversor-de-moedas/<br>
│<br>
├── lib/<br>
│ └── gson-2.10.1.jar # Biblioteca Gson para manipulação de JSON<br>
│<br>
├── src/<br>
│ └── ConversorDeMoedas.java # Código-fonte principal<br>
│<br>
├── imagens/<br>
│ └── conversor-de-moedas.png # Imagem ilustrativa (opcional)<br>
│<br>
└── README.md # Documentação do projeto<br>


---

## 🚀 Como Executar o Projeto

### 🔧 Pré-requisitos
- Java 21 ou superior instalado  
- Biblioteca **Gson** (arquivo `.jar` na pasta `/lib`)  
- Conexão com a internet (para consultar a API de câmbio)

---

### ▶️ Passo a passo

1. **Clonar ou baixar o repositório**
   ```bash
   git clone https://github.com/samirasfonseca/conversor-de-moedas.git
   cd conversor-de-moedas/src

---

## 🌐 API Utilizada

ExchangeRate API

Documentação: https://www.exchangerate-api.com/docs

Fornece taxas de câmbio atualizadas em tempo real.

---

## 🧰 Tecnologias Utilizadas
Tecnologia	Descrição
☕ Java 21	Linguagem principal do projeto
🧩 Gson	Biblioteca para manipulação de JSON
🌍 HTTP Client (java.net.http)	Requisições HTTP nativas do Java
🔗 ExchangeRate API	Fonte de dados de câmbio em tempo real

---

## 💡 Possíveis Melhorias Futuras

🔹 Criar interface gráfica com JavaFX ou Swing
🔹 Adicionar histórico de conversões
🔹 Permitir salvar resultados em arquivo .txt ou .json
🔹 Implementar suporte a mais moedas

👩‍💻 Autoria

Desenvolvido por Samira ❤️

💬 Projeto criado para estudo e aprimoramento em Java e integração com APIs.

---

## 🪪 Licença

Este projeto está licenciado sob a licença MIT — veja o arquivo LICENSE
 para mais detalhes.
