class Produto {
  constructor(id, nome, precoBase, taxa, precoFinal) {
    this.id = id;
    this.nome = nome;
    this.precoBase = precoBase;
    this.taxa = taxa;
    this.precoFinal = precoFinal;
  }
}

module.exports = Produto;