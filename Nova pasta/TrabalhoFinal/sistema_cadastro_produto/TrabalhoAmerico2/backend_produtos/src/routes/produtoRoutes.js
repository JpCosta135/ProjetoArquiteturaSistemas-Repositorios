const express = require('express');
const router = express.Router();
const produtoController = require('../controllers/ProdutoController');

router.post('/produtos', (req, res) => produtoController.criar(req, res));
router.get('/produtos', (req, res) => produtoController.listar(req, res));

module.exports = router;