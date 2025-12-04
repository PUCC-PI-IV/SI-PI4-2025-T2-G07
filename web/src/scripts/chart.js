  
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

    window.renderChartsWithData = renderChartsWithData;