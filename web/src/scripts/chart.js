  
  var pacienteID = localStorage.getItem('pacienteID');
  const jwt = localStorage.getItem('jwtTokenMedico') || localStorage.getItem('jwtToken');
  const authHeaders = jwt ? { 'Authorization': `Bearer ${jwt}`, 'Content-Type': 'application/json' } : { 'Content-Type': 'application/json' };

  async function getGlicose(pacienteID) {
    try {
      const response = await fetch(`http://127.0.0.1:8080/glicose/paciente/${encodeURIComponent(pacienteID)}` , { headers: authHeaders });
      if (!response.ok) {
        const body = await response.text().catch(() => '');
        throw new Error(`Glicose ${response.status}: ${body || response.statusText}`);
      }
      const data = await response.json();
      return data;
    } catch (error) {
      console.error('Erro ao buscar glicose', error);
      return [];
    }
  }

  async function getBatimentos(pacienteID) {
    try {
      const response = await fetch(`http://127.0.0.1:8080/batimentos/paciente/${encodeURIComponent(pacienteID)}`, { headers: authHeaders });
      if (!response.ok) {
        const body = await response.text().catch(() => '');
        throw new Error(`Batimentos ${response.status}: ${body || response.statusText}`);
      }
      const data = await response.json();
      return data;
    } catch (error) {
      console.error('Erro ao buscar batimentos', error);
      return [];
    }
  }

  async function getPressao(pacienteID) {
    try {
      const response = await fetch(`http://127.0.0.1:8080/pressao/paciente/${encodeURIComponent(pacienteID)}`, { headers: authHeaders });
      if (!response.ok) {
        const body = await response.text().catch(() => '');
        throw new Error(`Pressao ${response.status}: ${body || response.statusText}`);
      }
      const data = await response.json();
      return data;
    } catch (error) {
      console.error('Erro ao buscar pressao', error);
      return [];
    }
  }
  
  const labels = Array.from({ length: 15 }, () => "");

  const commonOptions = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: { legend: { display: false } },
    scales: { y: { display: false }, x: { display: false } },
  };

  function createOrUpdateChart(id, config) {
    const ctx = document.getElementById(id);
    if (!ctx) return;
    const existing = window.Chart.getChart(ctx);
    if (existing) existing.destroy();
    new window.Chart(ctx, config);
  }

  async function renderChartsWithData({ batVals = [], gluVals = [], preSist = [], preDiast = [] } = {}) {
    const batData = batVals.length ? batVals : await (getBatimentos(pacienteID).then(data => data.map(item => item.valor)));
    const gluData = gluVals.length ? gluVals : await (getGlicose(pacienteID).then(data => data.map(item => item.valor)));
    const preSistolica = preSist.length ? preSist : await (getPressao(pacienteID).then(data => data.map(item => item.sistolica)));
    const preDiastolica = preDiast.length ? preDiast : await (getPressao(pacienteID).then(data => data.map(item => item.diastolica)));
    createOrUpdateChart("heartChart", {
      type: "bar",
      data: { labels: Array.from({ length: batData.length }, () => ""), datasets: [{ data: batData, backgroundColor: "#ef9a9a", borderRadius: 4 }] },
      options: commonOptions,
    });
    createOrUpdateChart("glucoseChart", {
      type: "bar",
      data: { labels: Array.from({ length: gluData.length }, () => ""), datasets: [{ data: gluData, backgroundColor: "#ffcc80", borderRadius: 4 }] },
      options: commonOptions,
    });
    createOrUpdateChart("pressureChart", {
      type: "bar",
      data: {
        labels: Array.from({ length: Math.max(preSistolica.length, preDiastolica.length) }, () => ""),
        datasets: [
          { label: "Sistólica", data: preSistolica, backgroundColor: "#7dd3fc", borderRadius: 4 },
          { label: "Diastólica", data: preDiastolica, backgroundColor: "#93c5fd", borderRadius: 4 },
        ]
      },
      options: { ...commonOptions, plugins: { legend: { display: true } } },
    });
  }
  function renderCharts() {
    renderChartsWithData();
  }
  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", renderCharts);
  } else {
    renderCharts();
  }