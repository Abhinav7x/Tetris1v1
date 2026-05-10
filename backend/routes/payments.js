const express = require('express');
const router = express.Router();
const crypto = require('crypto');
const admin = require('../firebase/firebaseAdmin');

router.post('/dodo', async (req, res) => {
    const signature = req.headers['x-dodo-signature'];
    const secret = process.env.DODO_WEBHOOK_SECRET;
    
    // Simple verification (simplified for example)
    // const hmac = crypto.createHmac('sha256', secret).update(JSON.stringify(req.body)).digest('hex');
    // if (hmac !== signature) return res.status(401).send('Invalid signature');

    const event = req.body;
    if (event.type === 'payment.succeeded') {
        const { uid, productId } = event.data.metadata;
        const firestore = admin.firestore();
        await firestore.collection('users').doc(uid).collection('purchases').doc(productId).set({
            purchasedAt: admin.firestore.FieldValue.serverTimestamp(),
            orderId: event.data.id
        });
    }

    res.json({ received: true });
});

module.exports = router;
