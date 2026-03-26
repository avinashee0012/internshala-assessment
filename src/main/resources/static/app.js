const API_BASE = "/api";

function saveUser(data) {
    localStorage.setItem("user", JSON.stringify(data));
}

function getUser() {
    const raw = localStorage.getItem("user");
    if (!raw) {
        return null;
    }

    try {
        const parsed = JSON.parse(raw);
        const hasRequiredSessionData = parsed
            && typeof parsed.token === "string" && parsed.token.trim()
            && typeof parsed.email === "string" && parsed.email.trim()
            && typeof parsed.roleName === "string" && parsed.roleName.trim();

        if (!hasRequiredSessionData) {
            localStorage.removeItem("user");
            return null;
        }

        return parsed;
    } catch (error) {
        localStorage.removeItem("user");
        return null;
    }
}

function clearUser() {
    localStorage.removeItem("user");
}

function isLoggedIn() {
    return !!getUser()?.token;
}

function isCustomer() {
    return getUser()?.roleName === "CUSTOMER";
}

function isAgency() {
    return getUser()?.roleName === "AGENCY";
}

function getAuthHeaders() {
    const headers = { "Content-Type": "application/json" };
    const token = getUser()?.token;

    if (token) {
        headers.Authorization = `Bearer ${token}`;
    }

    return headers;
}

async function parseResponse(response) {
    const text = await response.text();
    if (!text) {
        return null;
    }

    try {
        return JSON.parse(text);
    } catch (error) {
        return text;
    }
}

async function apiFetch(path, options = {}) {
    const response = await fetch(`${API_BASE}${path}`, options);
    const data = await parseResponse(response);

    if (!response.ok) {
        const message = typeof data === "object" && data?.message
            ? data.message
            : typeof data === "string" && data
                ? data
                : "Something went wrong.";

        const error = new Error(message);
        error.status = response.status;
        error.data = data;
        throw error;
    }

    return data;
}

function formatCurrency(value) {
    return new Intl.NumberFormat("en-IN", {
        style: "currency",
        currency: "INR",
        maximumFractionDigits: 0
    }).format(value || 0);
}

function formatDate(value) {
    if (!value) {
        return "-";
    }

    const date = new Date(value);
    if (Number.isNaN(date.getTime())) {
        return value;
    }

    return new Intl.DateTimeFormat("en-IN", {
        day: "2-digit",
        month: "short",
        year: "numeric"
    }).format(date);
}

function setAlert(targetId, type, message) {
    const element = document.getElementById(targetId);
    if (!element) {
        return;
    }

    if (!message) {
        element.className = "alert d-none";
        element.textContent = "";
        return;
    }

    element.className = `alert alert-${type}`;
    element.textContent = message;
}

function setLoading(targetId, message = "Loading...") {
    const element = document.getElementById(targetId);
    if (element) {
        element.innerHTML = `
            <div class="text-center py-5 text-secondary">
                <div class="spinner-border spinner-border-sm me-2" role="status" aria-hidden="true"></div>
                ${message}
            </div>
        `;
    }
}

function escapeHtml(value) {
    return String(value ?? "")
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#39;");
}

function requireRole(role) {
    const user = getUser();
    if (!user || user.roleName !== role) {
        clearUser();
        window.location.href = "/login";
        return false;
    }

    return true;
}

function handleAuthFailure(status) {
    if (status === 401 || status === 403) {
        clearUser();
        window.location.href = "/login";
        return true;
    }

    return false;
}

function updatePagination(state, pageData) {
    state.page = pageData?.number ?? 0;
    state.totalPages = pageData?.totalPages ?? 1;
    state.totalElements = pageData?.totalElements ?? 0;
}
