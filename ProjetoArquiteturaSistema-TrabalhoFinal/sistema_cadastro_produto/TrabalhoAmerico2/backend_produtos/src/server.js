const express = require('express');
const cors = require('cors');
const produtoRoutes = require('./routes/produtoRoutes');

const app = express();
app.use(cors()); // Libera acesso para o Front-end separado
app.use(express.json());

app.use('/api', produtoRoutes);

app.listen(3000, () => {
  console.log('Back-end Principal (Node.js) rodando na porta 3000...');
});