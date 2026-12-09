const API = 'http://192.168.11.158:8080';
let registeredEmail = '';

function wireToggle(btnId, inputId){
  const btn = document.getElementById(btnId);
  const input = document.getElementById(inputId);
  btn.addEventListener('click', () => {
    const isHidden = input.type === 'password';
    input.type = isHidden ? 'text' : 'password';
    btn.textContent = isHidden ? 'Hide' : 'Show';
  });
}
async function getResponseMessage(response, fallback){
  try{
    const data = await response.json();
    return data.message || fallback;
  } catch {
    return fallback;
  }
}

wireToggle('togglePassword', 'password');
wireToggle('toggleConfirm', 'passwordagain');

// ---- Kód-beviteli mezők ----
const codeInputs = document.querySelectorAll('#codeRow input');

codeInputs.forEach((input, i) => {
  input.addEventListener('input', () => {
    input.value = input.value.replace(/\D/g, '');
    if (input.value && i < codeInputs.length - 1) codeInputs[i + 1].focus();
  });
  input.addEventListener('keydown', (e) => {
    if (e.key === 'Backspace' && !input.value && i > 0) codeInputs[i - 1].focus();
  });
  input.addEventListener('paste', (e) => {
    e.preventDefault();
    const digits = e.clipboardData.getData('text').replace(/\D/g, '').slice(0, 6);
    digits.split('').forEach((d, j) => { codeInputs[j].value = d; });
  });
});

// ---- Regisztráció ----
const form = document.getElementById('signupForm');

form.addEventListener('submit', async (e) => {
  e.preventDefault();

 const firstName = document.getElementById('firstName').value.trim();
  const lastName = document.getElementById('lastName').value.trim();
  const nickName = document.getElementById('nickName').value.trim();
  const email = document.getElementById('email').value.trim();
  const phone = document.getElementById('phone').value.trim();
  const bornDate = document.getElementById('born_date').value;
  const gender = document.querySelector('input[name="gender"]:checked')?.value;
  const password = document.getElementById('password').value;
  const confirmPassword = document.getElementById('passwordagain').value;

  if (password !== confirmPassword) {
    alert('A két jelszó nem egyezik.');
    return;
  }
const registrationData = {
    firstName,
    lastName,
    username: nickName,
    email,
    phoneNumber: phone,
    bornDate,
    gender: gender.toUpperCase(),
    password
  };
 try {
    const response = await fetch(`${API}/api/users`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(registrationData)
    });

    if (!response.ok) {
      alert(await getResponseMessage(
        response,
        'Hiba történt a regisztráció során.'
      ));
      return;
    }

    registeredEmail = email;
    document.getElementById('verifyEmail').textContent = email;
    document.getElementById('verifyModal').classList.add('open');
    codeInputs[0]?.focus();
  } catch (error) {
    console.error('Regisztrációs hiba:', error);
    alert('Nem sikerült elérni a szervert.');
  }
});

// ---- Kód ellenőrzése ----
document.getElementById('verifyBtn').addEventListener('click', async () => {
  const code = [...codeInputs].map(i => i.value).join('');
  if (code.length < 6) {
    alert('Add meg a 6 jegyű kódot.');
    return;
  }

  const response = await fetch(`${API}/api/auth/verify-email`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email: registeredEmail, code })
  });

  if (response.ok) {
    window.location.href = 'signin.html';
  } else {
    alert('Hibás vagy lejárt kód.');
  }
});

// ---- Kód újraküldése ----
document.getElementById('resendBtn').addEventListener('click', async () => {
  await fetch(`${API}/api/auth/resend-code`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email: registeredEmail })
  });
  alert('Új kódot küldtünk.');
});