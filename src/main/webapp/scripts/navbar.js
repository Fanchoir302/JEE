/**
 * Ce script charge la navbar à partir du fichier navbar.html
 */

document.addEventListener('DOMContentLoaded', function() {
  const navbarContainer = document.getElementById('navbar');
  
  if (navbarContainer) {
    // Déterminer le chemin correct selon la localisation de la page
    const isInPages = window.location.pathname.includes('/pages/');
    const navbarPath = isInPages ? '../navbar.html' : 'navbar.html';
    
    fetch(navbarPath)
      .then(response => response.text())
      .then(data => {
        navbarContainer.innerHTML = data;
      })
      .catch(error => console.error('Erreur lors du chargement de la navbar:', error));
  } else {
    console.error('Élément navbar non trouvé (id="navbar")');
  }
});