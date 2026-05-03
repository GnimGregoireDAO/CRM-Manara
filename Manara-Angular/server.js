const express = require('express');
const mysql = require('mysql2');
const cors = require('cors');
const session = require('express-session'); 

const app = express();

// 1. Middleware
app.use(cors({
  origin: 'http://localhost:4200', // Allows Angular to connect (prevents CORS errors)
  credentials: true                // Allow sessions/cookies
}));
app.use(express.json());  // Allows the server to read JSON data sent from Angular
app.use(session({
  secret: 'votre_secret_tres_long_et_aleatoire', // A random key to sign the session
  resave: false,
  saveUninitialized: false,
  cookie: { 
    secure: false, // Set to true only if using HTTPS
    httpOnly: true, // Prevents JavaScript from stealing the cookie
    maxAge: 1000 * 60 * 60 * 24 // Cookie stays valid for 1 day
    //maxAge: 1000 
  }
}));

// 2. Database Connection (Replace with your Workbench details)
const db = mysql.createConnection({
  host: 'localhost',
  user: 'root',           // Your MySQL username
  password: '',   // Your MySQL password
  database: 'manaradb' // Your actual Database name
});

db.connect((err) => {
  if (err) {
    console.error('Error connecting to MySQL:', err);
    return;
  }
  console.log('Connected to MySQL Workbench Database!');
});

// 3. API Routes (The endpoints Angular will call)

// Example: Get all data from a table named "communication"
app.get('/api/messages', (req, res) => {
  const query = 'SELECT * FROM utilisateur';
  db.query(query, (err, results) => {
    if (err) return res.status(500).send(err);
    res.json(results);
  });
});

// Example: Save data sent from your Angular form
app.post('/api/messages', (req, res) => {
  const { title, content } = req.body;
  const query = 'INSERT INTO communication (title, content) VALUES (?, ?)';
  db.query(query, [title, content], (err, result) => {
    if (err) return res.status(500).send(err);
    res.json({ message: 'Saved successfully!', id: result.insertId });
  });
});

// 4. Start the Server
const PORT = 3000;
app.listen(PORT, () => {
  console.log(`Server is running on http://localhost:${PORT}`);
});

app.get('/utilisateur', (req, res) => {
  const sqlQuery = "SELECT * FROM utilisateur"; // The command for SQL

  db.query(sqlQuery, (err, results) => {
    if (err) {
      console.error("Error fetching data:", err);
      res.status(500).json({ error: "Database query failed" });
      return;
    }
    // 'results' is an array of objects representing your rows
    res.json(results); 
  });
});

app.post('/utilisateur', (req, res) => {
  // 1. Destructure the data coming from Angular (req.body)
  const { nom, prenom, courriel, mot_de_passe, role } = req.body;

  // 2. Format the date for MariaDB/MySQL (removes the 'T' and 'Z')
  // This turns "2026-04-13T00:05:11Z" into "2026-04-13 00:05:11"
  const sqlDate = new Date().toISOString().slice(0, 19).replace('T', ' ');

  // 2. The SQL query with placeholders (?) for security
  const sql = "INSERT INTO utilisateur (nom, prenom, courriel, mot_de_passe, compte_verifie, compte_actif, date_de_creation, date_de_modification, role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

  const values = [
    nom, 
    prenom, 
    courriel, 
    mot_de_passe,
    false,      // compte_verifie (default to false)
    false,      // compte_actif (default to false)
    sqlDate,    // date_de_creation
    sqlDate,    // date_de_modification
    role
  ];

  db.query(sql, values, (err, result) => {
    if (err) {
      console.error("Database error:", err);
      return res.status(500).json({ error: "Could not save data" });
    }
    // 3. Send back a success message
    res.json({ message: "Client added successfully!", id: result.insertId });
  });
});

// login sql
app.post('/api/login', (req, res) => {
  const { courriel, mot_de_passe } = req.body;

  const sql = "SELECT * FROM utilisateur WHERE courriel = ? AND mot_de_passe = ?";
  db.query(sql, [courriel, mot_de_passe], (err, results) => {
    if (err) return res.status(500).json({ error: "Erreur serveur" });

    if (results.length > 0) {
      const dbUser = results[0];
      
      // ✅ CREATE THE 'user' OBJECT IN THE SESSION
      req.session.user = { 
        id: dbUser.id, 
        nom: dbUser.nom, 
        courriel: dbUser.courriel, // Added email
        role: dbUser.role 
      };

      res.json({ message: "Connecté !", user: req.session.user });
    } else {
      res.status(401).json({ message: "Identifiants invalides" });
    }
  });
});

// logout sql
app.post('/api/logout', (req, res) => {
    // This destroys the session on the server side
    req.session.destroy((err) => {
        if (err) {
            return res.status(500).json({ message: "Erreur lors de la déconnexion" });
        }
        
        // This clears the cookie in the user's browser
        // 2. Clear the cookie with matching options
        // We add { path: '/' } to ensure the browser finds the right one
        
        res.clearCookie('connect.sid', { 
            path: '/', 
            httpOnly: true
        });
        
        return res.json({ message: "Déconnexion réussie" });
    });
});

// fonctionne comme anyRequest().authenticated()
const verifierAuthentification = (req, res, next) => {
  if (req.session.userId) {
    next(); // Everything is fine, proceed to the data
  } else {
    res.status(401).json({ error: "Vous n'êtes pas connecté" });
  }
};
// ???
app.get('/utilisateur', verifierAuthentification, (req, res) => {
  const sqlQuery = "SELECT * FROM utilisateur";
  db.query(sqlQuery, (err, results) => {
    if (err) return res.status(500).json({ error: "Database error" });
    res.json(results);
  });
});

// donnée du cookie
app.get('/api/me', (req, res) => {
  if (req.session && req.session.user) {
    res.json(req.session.user); // This now exists!
  } else {
    res.status(401).json({ message: "Non authentifié" });
  }
});
