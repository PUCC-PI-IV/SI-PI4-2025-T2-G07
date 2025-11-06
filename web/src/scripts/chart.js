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

    function renderCharts() {
      createOrUpdateChart("heartChart", {
        type: "bar",
        data: {
          labels,
          datasets: [
            {
              data: [72, 85, 78, 92, 88, 95, 82, 90, 87, 93, 85, 88, 91, 86, 89],
              backgroundColor: "#ef9a9a",
              borderRadius: 4,
            },
          ],
        },
        options: commonOptions,
      });

      createOrUpdateChart("glucoseChart", {
        type: "bar",
        data: {
          labels,
          datasets: [
            {
              data: [95, 102, 88, 110, 98, 105, 92, 100, 96, 108, 94, 99, 103, 97, 101],
              backgroundColor: "#ffcc80",
              borderRadius: 4,
            },
          ],
        },
        options: commonOptions,
      });

      createOrUpdateChart("pressureChart", {
        type: "bar",
        data: {
          labels,
          datasets: [
            {
              data: [120, 125, 118, 130, 122, 128, 115, 126, 121, 129, 119, 124, 127, 120, 125],
              backgroundColor: "#9ce7e0",
              borderRadius: 4,
            },
          ],
        },
        options: commonOptions,
      });
    }

    if (document.readyState === "loading") {
      document.addEventListener("DOMContentLoaded", renderCharts);
    } else {
      renderCharts();
    }