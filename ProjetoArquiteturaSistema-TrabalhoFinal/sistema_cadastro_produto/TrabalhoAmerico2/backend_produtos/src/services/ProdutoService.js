const Produto = require('../models/Produto');
const produtoRepository = require('../repositories/ProdutoRepository');

class ProdutoService {
  async cadastrarProduto(nome, precoBase) {
    // 1. Regra de negócio na camada Service
    if (!nome || precoBase <= 0) {
      throw new Error('Nome é obrigatório e o preço deve ser maior que zero.');
    }

    // 2. Comunicação entre Microsserviços (Node.js -> Python)
    const resposta = await fetch(`http://localhost:5000/api/calcular-taxa?valor=${precoBase}`);
    if (!resposta.ok) {
      throw new Error('Falha ao consultar o microsserviço de taxas.');
    }
    const dadosTaxa = await resposta.json();

    // 3. Instancia o Model com os dados processados
    const novoProduto = new Produto(
      null,
      nome,
      dadosTaxa.valorOriginal,
      dadosTaxa.taxaAplicada,
      dadosTaxa.valorFinal
    );

    // 4. Delega a gravação para a camada Repository
    return produtoRepository.salvar(novoProduto);
  }

  async obterTodos() {
    return produtoRepository.listarTodos();
  }
}

module.exports = new ProdutoService();