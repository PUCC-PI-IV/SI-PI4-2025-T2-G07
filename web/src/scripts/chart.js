  
    // Chart-only module: expose render function; fetching is handled by the page (dashboard.astro)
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

    var batNormal = 60;
    var batNormalMax = 100;
    var sistolNormal = 120;
    var diastolNormal = 80;
    var glicNormal = 100;

    var pacienteId = localStorage.getItem("pacienteID");

    async function sendAlert(tipo, valor, dataLeitura) {
      try {
       
        let data;
        if (dataLeitura) {
     
          const d = new Date(dataLeitura);
          data = new Date(d.getTime() - d.getTimezoneOffset()*60000).toISOString().slice(0,19);
        } else {
          const now = new Date();
          data = new Date(now.getTime() - now.getTimezoneOffset()*60000).toISOString().slice(0,19);
        }
        const payload = {
          tipo: tipo,
          mensagem: `${tipo} acima do normal: ${valor}`,
          data: data,
          paciente: pacienteId ? { pacienteID: Number(pacienteId) } : null
        };
        await fetch("http://127.0.0.1:8080/alertas", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(payload)
        });
      } catch (e) {
        console.warn("Falha ao enviar alerta:", e);
      }
    }

  async function renderChartsWithData({ batVals = [], gluVals = [], preSist = [], preDiast = [], batDates = [], gluDates = [], preDates = [] } = {}) {
      const batData = batVals;
      const gluData = gluVals;
      const preSistolica = preSist;
      const preDiastolica = preDiast;
  // Usa os timestamps oficiais das medições (dataHora ou data)
  const batTimes = Array.isArray(batDates) ? batDates : [];
  const gluTimes = Array.isArray(gluDates) ? gluDates : [];
  const preTimes = Array.isArray(preDates) ? preDates : [];

    
      if (Array.isArray(batData)) {
        batData.forEach((v, i) => {
          if (typeof v === 'number' && batNormal != null && v > batNormalMax) {
            const when = batTimes[i];
            // Envia o timestamp oficial da medição
            sendAlert('BATIMENTOS', v, when);
          }
        });
      }
      if (Array.isArray(gluData)) {
        gluData.forEach((v, i) => {
          if (typeof v === 'number' && glicNormal != null && v > glicNormal) {
            const when = gluTimes[i];
            sendAlert('GLICOSE', v, when);
          }
        });
      }
      if (Array.isArray(preSistolica)) {
        preSistolica.forEach((v, i) => {
          if (typeof v === 'number' && sistolNormal != null && v > sistolNormal) {
            const when = preTimes[i];
            sendAlert('PRESSAO_SISTOLICA', v, when);
          }
        });
      }
      if (Array.isArray(preDiastolica)) {
        preDiastolica.forEach((v, i) => {
          if (typeof v === 'number' && diastolNormal != null && v > diastolNormal) {
            const when = preTimes[i];
            sendAlert('PRESSAO_DIASTOLICA', v, when);
          }
        });
      }
      const batColors = batData.map(v => (typeof v === 'number' && v > 100) ? "#e53935" : "#ef9a9a"); //se for meio assustadora
      const pressaoColors = preSistolica.map(v => (typeof v === 'number' && v > 130) ? "#1e88e5" : "#90caf9");
      const pressaoColors1 = preDiastolica.map(v => (typeof v === 'number' && v > 80) ? "#1e88e5" : "#90caf9");
      const glicColors = gluData.map(v => (typeof v === 'number' && v > 140) ? "#fbc02d" : "#ffcc80");
  createOrUpdateChart("heartChart", {
        type: "bar",
        data: {
          labels: Array.from({ length: batData.length }, () => ""),
          datasets: [{ data: batData, backgroundColor: batColors, borderRadius: 4 }]
        },
        options: commonOptions,
      });
      createOrUpdateChart("glucoseChart", {
        type: "bar",
        data: { labels: Array.from({ length: gluData.length }, () => ""), datasets: [{ data: gluData, backgroundColor: glicColors, borderRadius: 4 }] },
        options: commonOptions,
      });
      createOrUpdateChart("pressureChart", {
        type: "bar",
        data: {
          labels: Array.from({ length: Math.max(preSistolica.length, preDiastolica.length) }, () => ""),
          datasets: [
            { label: "Sistólica", data: preSistolica, backgroundColor: pressaoColors, borderRadius: 4 },
            { label: "Diastólica", data: preDiastolica, backgroundColor: pressaoColors1, borderRadius: 4 },
          ]
        },
        options: { ...commonOptions, plugins: { legend: { display: true } } },
      });
    }

    window.renderChartsWithData = renderChartsWithData;