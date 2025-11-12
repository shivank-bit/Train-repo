// app.js — client side logic
const searchBtn = document.getElementById('searchBtn');
const resetBtn = document.getElementById('resetBtn');
const sourceInput = document.getElementById('source');
const destInput = document.getElementById('destination');
const statusEl = document.getElementById('status');
const resultsEl = document.getElementById('results');

function normalize(code){
  return (code || '').trim().toUpperCase();
}

function buildUrl(source, dest){
  // Some APIs may use a misspelled param like 'destinatioCode' — try both
  const base = '/trains';
  const params1 = `?sourceCode=${encodeURIComponent(source)}&destinationCode=${encodeURIComponent(dest)}`;
  const params2 = `?sourceCode=${encodeURIComponent(source)}&destinatioCode=${encodeURIComponent(dest)}`;
  // Try one URL first; client will fetch and if response is empty try the alternate.
  return [base + params1, base + params2];
}

async function fetchTrains(source, dest){
  const urls = buildUrl(source, dest);
  let lastError = null;
  for(const url of urls){
    try{
      const res = await fetch(url);
      if(!res.ok) throw new Error(res.status + ' ' + res.statusText);
      const data = await res.json();
      // Expecting array
      if(!Array.isArray(data)) throw new Error('Unexpected response format');
      return data;
    }catch(err){
      lastError = err;
      // try next url
    }
  }
  throw lastError;
}

function filterTrains(allTrains, sourceCode, destCode){
  const s = normalize(sourceCode);
  const d = normalize(destCode);
  const matched = [];
  for(const train of allTrains){
    const matchedSchedules = (train.trainSchedule || []).filter(sch => {
      const a = sch.source?.stationCode?.toUpperCase();
      const b = sch.destination?.stationCode?.toUpperCase();
      // match either direction
      return (a === s && b === d) || (a === d && b === s);
    });
    if(matchedSchedules.length) matched.push({...train, trainSchedule: matchedSchedules});
  }
  return matched;
}

function renderEmpty(msg){
  resultsEl.innerHTML = `<div class="empty">${msg}</div>`;
}

function renderTrains(trains){
  resultsEl.innerHTML = '';
  if(!trains.length){
    renderEmpty('No trains found for that route.');
    return;
  }
  for(const train of trains){
    const card = document.createElement('article');
    card.className = 'card';
    card.innerHTML = `
      <h3>${train.trainName} <span style="float:right;font-size:13px;color:var(--muted)">${train.trainNumber}</span></h3>
      <div class="meta">
        <div class="badge">ID: ${train.id}</div>
        <div style="flex:1"></div>
        <div class="badge">Stops: ${train.trainSchedule?.length || 0}</div>
      </div>
      <div class="schedule">
        ${train.trainSchedule.map(sch => `
          <div class="stop">
            <div class="station">
              <div>
                <div style="font-size:13px;color:var(--muted)">${sch.source.stationName} <small>(${sch.source.stationCode})</small></div>
                <strong>${sch.destination.stationName} <small style="font-weight:600;color:var(--muted)">(${sch.destination.stationCode})</small></strong>
              </div>
            </div>
            <div class="times">
              <div>Dep: <strong>${sch.departureTime}</strong></div>
              <div>Arr: <strong>${sch.arrivalTime}</strong></div>
            </div>
          </div>
        `).join('')}
      </div>
    `;
    resultsEl.appendChild(card);
  }
}

searchBtn.addEventListener('click', async ()=>{
  const source = normalize(sourceInput.value);
  const dest = normalize(destInput.value);
  if(!source || !dest){
    statusEl.innerHTML = '<span style="color:#ffb4b4">Please fill both station codes.</span>';
    return;
  }
  statusEl.textContent = 'Searching — querying local API...';
  resultsEl.innerHTML = '';
  try{
    const data = await fetchTrains(source, dest);
    const matched = filterTrains(data, source, dest);
    statusEl.textContent = `Found ${matched.length} matching train(s)`;
    renderTrains(matched);
  }catch(err){
    console.error(err);
    statusEl.innerHTML = `<span style="color:#ffb4b4">Error: ${err.message || err}</span>`;
    renderEmpty('Could not fetch trains. Make sure your backend is running on the same origin (http://localhost:8080) and CORS allows requests.');
  }
});

resetBtn.addEventListener('click', ()=>{
  sourceInput.value = '';
  destInput.value = '';
  statusEl.textContent = 'Enter source & destination and click Find Trains.';
  resultsEl.innerHTML = '';
});

// Bonus: allow pressing Enter in destination field
[ sourceInput, destInput ].forEach(inp => {
  inp.addEventListener('keydown', (e) => { if(e.key === 'Enter') searchBtn.click(); });
});

// Example: prefill demo values for quick testing (comment out if unwanted)
sourceInput.value = 'NDLS';
destInput.value = 'CST';