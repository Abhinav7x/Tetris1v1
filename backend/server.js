const express = require('express');
const app = express();
require('dotenv').config();

app.use(express.json());

// Health check
app.get('/health', (req, res) => res.json({ status: 'ok' }));

// Routes
app.use('/match', require('./routes/matchmaking'));
app.use('/webhooks', require('./routes/payments'));

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Tetris backend running on port ${PORT}`));
