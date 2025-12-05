  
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

    async function renderChartsWithData({ batVals = [], gluVals = [], preSist = [], preDiast = [] } = {}) {
      const batData = batVals;
      const gluData = gluVals;
      const preSistolica = preSist;
      const preDiastolica = preDiast;
      const batColors = batData.map(v => (typeof v === 'number' && v > 100) ? "#e53935" : "#ef9a9a"); //se for meio assustadora
      const pressaoColors = preSistolica.map(v => (typeof v === 'number' && v > 130) ? "#1e88e5" : "#90caf9");
      const pressaoColors1 = preDiastolica.map(v => (typeof v === 'number' && v > 80) ? "#1e88e5" : "#90caf9");
      const glicColors = gluData.map(v => (typeof v === 'number' && v > 140) ? "#fbc02d" : "#ffcc80");
  // IDs must match dashboard.astro: heartChart, glucoseChart, pressureChart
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