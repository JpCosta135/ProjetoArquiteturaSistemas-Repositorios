const produtoService = require('../services/ProdutoService');

class ProdutoController {
  async criar(req, res) {
    try {
      const { nome, preco } = req.body;
      const produtoCriado = await produtoService.cadastrarProduto(nome, Number(preco));
      return res.status(201).json(produtoCriado);
    } catch (erro) {
      return res.status(400).json({ erro: erro.message });
    }
  }

  async listar(req, res) {
    try {
    const lista = await produtoService.obterTodos();
    return res.status(200).json(lista);
  } catch (erro) {
    return res.status(500).json({ erro: erro.message });}
  }
}

module.exports = new ProdutoController();