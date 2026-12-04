const pool = require('../config/database');
const Produto = require('../models/Produto');

class ProdutoRepository {
  async salvar(produto) {
    const [resultado] = await pool.execute(
        'INSERT INTO produtos (nome, preco_base, taxa, preco_final) VALUES (?, ?, ?, ?)',
        [produto.nome, produto.precoBase, produto.taxa, produto.precoFinal]
    );
    produto.id = resultado.insertId;
    return produto;
  }

  async listarTodos() {
    const [linhas] = await pool.query(
        'SELECT id, nome, preco_base, taxa, preco_final FROM produtos'
    );
    // DECIMAL volta como string no mysql2, então convertemos para número
    // (o front usa .toFixed(), que só existe em number)
    return linhas.map(l => new Produto(
        l.id,
        l.nome,
        Number(l.preco_base),
        Number(l.taxa),
        Number(l.preco_final)
    ));
  }
}

module.exports = new ProdutoRepository();