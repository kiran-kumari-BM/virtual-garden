const GRID_SIZE = 5;
const gardenGrid = document.getElementById("garden-grid");
const addPlantForm = document.getElementById("add-plant-form");

const plantDetailsDiv = document.getElementById("plant-details");
const waterBtn = document.getElementById("water-btn");
const harvestBtn = document.getElementById("harvest-btn");
const removeBtn = document.getElementById("remove-btn");

const recipesTitle = document.getElementById("recipes-title");
const recipesList = document.getElementById("recipes-list");

let plants = [];
let selectedPlantId = null;

async function fetchPlants() {
    const res = await fetch("/api/garden");
    plants = await res.json();
    renderGrid();
    updateSelectedPlantSection();
}

function renderGrid() {
    gardenGrid.innerHTML = "";

    for (let row = 0; row < GRID_SIZE; row++) {
        for (let col = 0; col < GRID_SIZE; col++) {
            const cell = document.createElement("div");
            cell.classList.add("grid-cell");

            const plant = plants.find(p => p.rowIndex === row && p.colIndex === col);

            if (!plant) {
                cell.classList.add("empty");
                cell.textContent = `Empty (${row},${col})`;
            } else {
                cell.dataset.id = plant.id;

                const title = document.createElement("div");
                title.className = "title";
                title.textContent = plant.herbName;

                const stage = document.createElement("div");
                stage.className = "stage";
                stage.textContent = `Stage: ${plant.stage}`;

                const progressBar = document.createElement("div");
                progressBar.className = "progress-bar";

                const fill = document.createElement("div");
                fill.className = "progress-fill";
                fill.style.width = (plant.progress || 0) + "%";
                progressBar.appendChild(fill);

                cell.appendChild(title);
                cell.appendChild(stage);
                cell.appendChild(progressBar);

                if (plant.stage === "MATURE" && !plant.harvested) {
                    const ready = document.createElement("div");
                    ready.className = "ready-label";
                    ready.textContent = "Ready to harvest!";
                    cell.appendChild(ready);
                }

                if (selectedPlantId === plant.id) {
                    cell.style.outline = "2px solid #4caf50";
                }
            }

            cell.addEventListener("click", () => {
                if (!plant) {
                    selectedPlantId = null;
                } else {
                    selectedPlantId = plant.id;
                }
                updateSelectedPlantSection();
                renderGrid();
            });

            gardenGrid.appendChild(cell);
        }
    }
}

function updateSelectedPlantSection() {
    const plant = plants.find(p => p.id === selectedPlantId);
    if (!plant) {
        plantDetailsDiv.textContent = "No plant selected.";
        waterBtn.disabled = true;
        harvestBtn.disabled = true;
        removeBtn.disabled = true;
        recipesTitle.textContent = "Select a harvested plant to see recipes.";
        recipesList.innerHTML = "";
        return;
    }

    plantDetailsDiv.innerHTML = `
        <strong>${plant.herbName}</strong><br>
        Position: (${plant.rowIndex}, ${plant.colIndex})<br>
        Stage: ${plant.stage}<br>
        Progress: ${plant.progress}%<br>
        Harvested: ${plant.harvested ? "Yes" : "No"}
    `;

    waterBtn.disabled = plant.harvested;
    harvestBtn.disabled = !(plant.stage === "MATURE" && !plant.harvested);
    removeBtn.disabled = false;

    // If harvested, load recipes
    if (plant.harvested || plant.stage === "MATURE") {
        loadRecipesForHerb(plant.herbName);
    } else {
        recipesTitle.textContent = "Plant not mature/harvested yet.";
        recipesList.innerHTML = "";
    }
}

async function loadRecipesForHerb(herbName) {
    recipesTitle.textContent = `Recipes using ${herbName}:`;
    recipesList.innerHTML = "<li>Loading...</li>";

    try {
        const res = await fetch(`/api/recipes?herb=${encodeURIComponent(herbName)}`);
        const recipes = await res.json();

        recipesList.innerHTML = "";
        if (recipes.length === 0) {
            recipesList.innerHTML = "<li>No recipes found.</li>";
            return;
        }

        recipes.forEach(r => {
            const li = document.createElement("li");
            li.innerHTML = `
                <strong>${r.name}</strong><br>
                <em>${r.description}</em><br>
                <small>${r.instructions}</small>
            `;
            recipesList.appendChild(li);
        });
    } catch (e) {
        recipesList.innerHTML = "<li>Error loading recipes.</li>";
    }
}

addPlantForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const herbName = document.getElementById("herb-name").value;
    const rowIndex = parseInt(document.getElementById("row-index").value, 10);
    const colIndex = parseInt(document.getElementById("col-index").value, 10);

    if (
        Number.isNaN(rowIndex) ||
        Number.isNaN(colIndex) ||
        rowIndex < 0 || rowIndex >= GRID_SIZE ||
        colIndex < 0 || colIndex >= GRID_SIZE
    ) {
        alert("Row and column must be between 0 and 4.");
        return;
    }

    await fetch("/api/garden", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ herbName, rowIndex, colIndex })
    });

    addPlantForm.reset();
    await fetchPlants();
});

waterBtn.addEventListener("click", async () => {
    if (!selectedPlantId) return;
    await fetch(`/api/garden/${selectedPlantId}/water`, { method: "POST" });
    await fetchPlants();
});

harvestBtn.addEventListener("click", async () => {
    if (!selectedPlantId) return;
    await fetch(`/api/garden/${selectedPlantId}/harvest`, { method: "POST" });
    await fetchPlants();
});

removeBtn.addEventListener("click", async () => {
    if (!selectedPlantId) return;
    if (!confirm("Remove this plant from the garden?")) return;
    await fetch(`/api/garden/${selectedPlantId}`, { method: "DELETE" });
    selectedPlantId = null;
    await fetchPlants();
});

// Auto-refresh plants every 5 seconds to see growth updates
setInterval(fetchPlants, 5000);

// Initial load
fetchPlants();
