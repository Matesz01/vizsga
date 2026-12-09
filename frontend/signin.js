document.addEventListener('DOMContentLoaded', () => {
  const toggleBtn = document.getElementById('togglePassword');
  const passwordInput = document.getElementById('password');
  const form = document.getElementById('loginForm');

  if (!form || !passwordInput) {
    console.error('Hiányzik a loginForm vagy a password elem a HTML-ből.');
    return;
  }

  toggleBtn?.addEventListener('click', () => {
    const isHidden = passwordInput.type === 'password';
    passwordInput.type = isHidden ? 'text' : 'password';

    if (toggleBtn) {
      toggleBtn.textContent = isHidden ? 'Hide' : 'Show';
    }
  });

  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const identifierInput = document.getElementById('identifier');
    if (!identifierInput) {
      alert('Nem találom az azonosító mezőt. Ellenőrizd, hogy az id értéke „identifier”.');
      return;
    }

    try {
      const response = await fetch('http://192.168.11.158:8080/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          identifier: identifierInput.value.trim(),
          password: passwordInput.value
        })
      });

      const body = await response.json().catch(() => null);

      if (!response.ok) {
        alert(body?.message || `Sikertelen bejelentkezés (${response.status}).`);
        return;
      }const userId = body?.userId ?? body?.id ?? body?.user?.id;

if (userId != null) {
    localStorage.setItem("userId", String(userId));
}

      localStorage.setItem('loggedIn', 'true');
      window.location.href = 'lumi-home2.html';
    } catch (error) {
      console.error('Bejelentkezési hiba:', error);
      alert('Nem sikerült elérni a szervert. Ellenőrizd, hogy fut-e a backend, és engedélyezett-e a CORS.');
    }
  });
});