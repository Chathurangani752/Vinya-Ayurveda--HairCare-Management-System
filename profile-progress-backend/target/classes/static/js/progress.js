const progressForm = document.getElementById('progressForm');
const historyBody = document.getElementById('historyBody');
const notice = document.getElementById('notice');
const dateInput = document.getElementById('recordDate');
let chart;
let records = [];
dateInput.value = new Date().toISOString().slice(0,10);

function showNotice(message, success = true) {
  notice.className = `alert ${success ? 'alert-success' : 'alert-warning'}`;
  notice.textContent = message;
}
function escapeText(value) { return value == null || value === '' ? '—' : String(value); }
function fallLabel(level) {
  return ({1:'Very low',2:'Low',3:'Medium',4:'High',5:'Very high'})[level] || '—';
}
function makeCell(value) {
  const td = document.createElement('td');
  td.textContent = escapeText(value);
  return td;
}
function renderHistory() {
  historyBody.replaceChildren();
  if (!records.length) {
    const tr = document.createElement('tr'); const td = document.createElement('td');
    td.colSpan = 6; td.className = 'empty-row'; td.textContent = 'No records yet. Add your first hair progress record above.';
    tr.append(td); historyBody.append(tr);
  } else {
    records.forEach(record => {
      const tr = document.createElement('tr');
      tr.append(makeCell(record.recordDate), makeCell(record.hairLengthCm == null ? '—' : `${record.hairLengthCm} cm`),
        makeCell(fallLabel(record.hairFallLevel)), makeCell(record.productOrTreatment), makeCell(record.notes));
      const action = document.createElement('td');
      const button = document.createElement('button'); button.className = 'delete-btn'; button.type = 'button'; button.textContent = 'Delete';
      button.addEventListener('click', () => deleteRecord(record.id));
      action.append(button); tr.append(action); historyBody.append(tr);
    });
  }
  document.getElementById('recordCount').textContent = records.length;
  const latest = records.find(r => r.hairLengthCm != null);
  document.getElementById('latestLength').textContent = latest ? `${latest.hairLengthCm} cm` : '—';
  const latestFall = records.find(r => r.hairFallLevel != null);
  document.getElementById('latestFall').textContent = latestFall ? fallLabel(latestFall.hairFallLevel) : '—';
  renderChart();
}
function renderChart() {
  const chronological = [...records].filter(r => r.hairLengthCm != null).sort((a,b) => a.recordDate.localeCompare(b.recordDate));
  const ctx = document.getElementById('progressChart');
  if (chart) chart.destroy();
  chart = new Chart(ctx, {
    type:'line',
    data:{labels:chronological.map(r=>r.recordDate), datasets:[{
      label:'Hair length (cm)', data:chronological.map(r=>r.hairLengthCm),
      borderColor:'#b18b00', backgroundColor:'rgba(244,201,40,.2)', fill:true, tension:.3,
      pointBackgroundColor:'#171815', pointRadius:4
    }]},
    options:{responsive:true, maintainAspectRatio:false, plugins:{legend:{display:false}},
      scales:{y:{beginAtZero:false,title:{display:true,text:'Length (cm)'},grid:{color:'#ecece6'}},
      x:{grid:{display:false}}}}
  });
}
async function loadRecords() {
  try {
    const response = await fetch('/api/haircare/progress');
    if (!response.ok) throw new Error(response.status === 401 ? 'Please sign in first using your group project login.' : 'Could not load records.');
    records = await response.json(); renderHistory();
  } catch (error) { showNotice(error.message, false); renderHistory(); }
}
progressForm.addEventListener('submit', async event => {
  event.preventDefault();
  const length = document.getElementById('hairLengthCm').value;
  const fall = document.getElementById('hairFallLevel').value;
  const payload = {
    recordDate: dateInput.value,
    hairLengthCm: length === '' ? null : Number(length),
    hairFallLevel: fall === '' ? null : Number(fall),
    productOrTreatment: document.getElementById('productOrTreatment').value.trim(),
    notes: document.getElementById('progressNotes').value.trim()
  };
  try {
    const response = await fetch('/api/haircare/progress', {
      method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(payload)
    });
    if (!response.ok) {
      let message = 'Could not save this record.';
      try { const data = await response.json(); message = data.message || message; } catch {}
      if (response.status === 401) message = 'Please sign in first using your group project login.';
      throw new Error(message);
    }
    progressForm.reset(); dateInput.value = new Date().toISOString().slice(0,10);
    showNotice('Your progress record was saved.'); await loadRecords();
  } catch (error) { showNotice(error.message, false); }
});
async function deleteRecord(id) {
  if (!confirm('Delete this progress record?')) return;
  try {
    const response = await fetch(`/api/haircare/progress/${id}`, {method:'DELETE'});
    if (!response.ok) throw new Error('Could not delete this record.');
    showNotice('Progress record deleted.'); await loadRecords();
  } catch (error) { showNotice(error.message, false); }
}
loadRecords();
