
const API_URL = "api/chamados";

const listaChamados = document.getElementById("listaChamados");
const totalChamados = document.getElementById("totalChamados");
const mensagem = document.getElementById("mensagem");
const btnAtualizar = document.getElementById("btnAtualizar");

// Carregar chamados da API
async function carregarChamados() {

    listaChamados.innerHTML = "";
    mensagem.textContent = "Carregando...";

    try {
        const resposta = await fetch(API_URL);

        if (!resposta.ok) {
            throw new Error("Erro ao consultar a API.");
        }

        const chamados = await resposta.json();

        totalChamados.textContent =
            `Total de chamados: ${chamados.length}`;

        if (chamados.length === 0) {
            const linha = document.createElement("tr");
            const coluna = document.createElement("td");

            coluna.colSpan = 5;
            coluna.textContent = "Nenhum chamado cadastrado.";

            linha.appendChild(coluna);
            listaChamados.appendChild(linha);

            mensagem.textContent = "";
            return;
        }

        chamados.forEach(chamado => {

            const linha = document.createElement("tr");

            // ID
            adicionarColuna(linha, chamado.id);

            // Título
            adicionarColuna(linha, chamado.titulo);

            // Solicitante
            adicionarColuna(linha, chamado.solicitante);

            // Status
            const colunaStatus = document.createElement("td");
            const etiqueta = document.createElement("span");

            etiqueta.classList.add("status");

            if (chamado.status === "ABERTO") {
                etiqueta.classList.add("aberto");
            } else if (chamado.status === "EM_ANDAMENTO") {
                etiqueta.classList.add("em-andamento");
            } else if (chamado.status === "CONCLUIDO") {
                etiqueta.classList.add("concluido");
            }

            etiqueta.textContent = chamado.status;

            colunaStatus.appendChild(etiqueta);
            linha.appendChild(colunaStatus);

            // Data de abertura
            const data = chamado.dataAbertura
                ? new Date(chamado.dataAbertura).toLocaleString("pt-BR")
                : "-";

            adicionarColuna(linha, data);

            listaChamados.appendChild(linha);
        });

        mensagem.textContent = "";

    } catch (erro) {
        console.error(erro);

        mensagem.textContent = "Não foi possível carregar os chamados.";

        listaChamados.innerHTML = "";

        const linha = document.createElement("tr");
        const coluna = document.createElement("td");

        coluna.colSpan = 5;
        coluna.textContent = "Erro ao consultar o servidor.";

        linha.appendChild(coluna);
        listaChamados.appendChild(linha);
    }
}

// Criar uma célula da tabela
function adicionarColuna(linha, valor) {
    const coluna = document.createElement("td");
    coluna.textContent = valor ?? "-";
    linha.appendChild(coluna);
}

// Botão de atualização
btnAtualizar.addEventListener("click", carregarChamados);

// Carregar ao abrir a página
carregarChamados();
