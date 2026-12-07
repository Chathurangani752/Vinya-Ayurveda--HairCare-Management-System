const profileForm = document.getElementById('profileForm');
const notice = document.getElementById('notice');
const recommendationBox = document.getElementById('recommendations');

const suggestionText = {
  'Hair fall': 'Keep a simple hair-care diary and avoid tight hairstyles or rough brushing. If hair fall is sudden or persistent, speak with a qualified health professional.',
  'Dandruff': 'Use a suitable anti-dandruff product and avoid scratching the scalp. Seek advice if irritation continues.',
  'Dryness': 'Try a gentle shampoo, conditioner on hair lengths, and reduce frequent heat styling.',
  'Itchy scalp': 'Avoid scratching and stop products that seem to irritate your scalp. Get professional advice if itching persists.',
  'Hair thinning': 'Record changes over time and handle hair gently. A clinician can help identify possible causes of ongoing thinning.',
  'Slow growth': 'Record hair length monthly under similar conditions and focus on gentle handling and a balanced routine.'
};

function selectedConcerns() {
  return [...document.querySelectorAll('input[name="concern"]:checked')].map(el => el.value);
}
function renderRecommendations() {
  const concerns = selectedConcerns();
  recommendationBox.replaceChildren();
  if (!concerns.length) {
    const item = document.createElement('div');
    item.className = 'suggestion';
    const n = document.createElement('span'); n.textContent = '01';
    const p = document.createElement('p'); p.textContent = 'Choose your hair concerns to see simple care suggestions.';
    item.append(n,p); recommendationBox.append(item); return;
  }
  concerns.forEach((concern, index) => {
    const item = document.createElement('div'); item.className = 'suggestion';
    const n = document.createElement('span'); n.textContent = String(index + 1).padStart(2,'0');
    const p = document.createElement('p'); p.textContent = suggestionText[concern];
    item.append(n,p); recommendationBox.append(item);
  });
}
function showNotice(message, success = true) {
  notice.className = `alert ${success ? 'alert-success' : 'alert-warning'}`;
  notice.textContent = message;
}
document.querySelectorAll('input[name="concern"]').forEach(el => el.addEventListener('change', renderRecommendations));

async function loadProfile() {
  try {
    const response = await fetch('/api/haircare/profile');
    if (!response.ok) throw new Error(response.status === 401 ? 'Please sign in first using your group project login.' : 'Could not load profile.');
    const p = await response.json();
    document.getElementById('displayName').value = p.displayName || '';
    document.getElementById('hairType').value = p.hairType || '';
    document.getElementById('scalpType').value = p.scalpType || '';
    document.getElementById('notes').value = p.notes || '';
    const saved = (p.concerns || '').split(',').map(x => x.trim()).filter(Boolean);
    document.querySelectorAll('input[name="concern"]').forEach(el => el.checked = saved.includes(el.value));
    renderRecommendations();
  } catch (error) { showNotice(error.message, false); }
}
profileForm.addEventListener('submit', async event => {
  event.preventDefault();
  const payload = {
    displayName: document.getElementById('displayName').value.trim(),
    hairType: document.getElementById('hairType').value,
    scalpType: document.getElementById('scalpType').value,
    concerns: selectedConcerns().join(', '),
    notes: document.getElementById('notes').value.trim()
  };
  try {
    const response = await fetch('/api/haircare/profile', {
      method: 'PUT', headers: {'Content-Type':'application/json'}, body: JSON.stringify(payload)
    });
    if (!response.ok) throw new Error(response.status === 401 ? 'Please sign in first using your group project login.' : 'Could not save. Please check your backend and database.');
    showNotice('Your hair profile was saved successfully.');
  } catch (error) { showNotice(error.message, false); }
});
renderRecommendations();
loadProfile();
