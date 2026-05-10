const express = require('express');
const router = express.Router();
const admin = require('../firebase/firebaseAdmin');

// POST /match/join
router.post('/join', async (req, res) => {
    const { uid, displayName } = req.body;
    const db = admin.database();
    const queueRef = db.ref('matchmaking_queue');

    try {
        // Simple matchmaking logic: find first waiting player
        const snapshot = await queueRef.limitToFirst(1).once('value');
        const queueData = snapshot.val();

        if (!queueData) {
            // No one in queue, join queue
            await queueRef.child(uid).set({ uid, displayName, joinedAt: Date.now() });
            return res.json({ status: 'waiting', queueId: uid });
        }

        const opponentUid = Object.keys(queueData)[0];
        if (opponentUid === uid) {
            return res.json({ status: 'waiting', queueId: uid });
        }

        const opponent = queueData[opponentUid];
        // Remove opponent from queue and create match
        await queueRef.child(opponentUid).remove();

        const matchId = `match_${Math.random().toString(36).substr(2, 9)}`;
        const matchRef = db.ref(`matches/${matchId}`);
        await matchRef.set({
            player1: { uid: opponentUid, displayName: opponent.displayName, isAlive: true, score: 0, level: 1, lines: 0 },
            player2: { uid, displayName, isAlive: true, score: 0, level: 1, lines: 0 },
            status: 'playing',
            startedAt: Date.now()
        });

        res.json({ status: 'matched', matchId, playerSlot: 'player2', opponentName: opponent.displayName });
    } catch (error) {
        console.error(error);
        res.status(500).json({ error: 'Matchmaking failed' });
    }
});

// GET /match/status/:uid
router.get('/status/:uid', async (req, res) => {
    const { uid } = req.params;
    const db = admin.database();
    
    // Check if player is in a match
    const matchesSnapshot = await db.ref('matches').once('value');
    const matches = matchesSnapshot.val();
    
    if (matches) {
        for (const matchId in matches) {
            const match = matches[matchId];
            if (match.status === 'playing') {
                if (match.player1.uid === uid) return res.json({ status: 'matched', matchId, playerSlot: 'player1', opponentName: match.player2.displayName });
                if (match.player2.uid === uid) return res.json({ status: 'matched', matchId, playerSlot: 'player2', opponentName: match.player1.displayName });
            }
        }
    }

    res.json({ status: 'waiting' });
});

module.exports = router;
