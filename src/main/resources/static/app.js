const API_BASE = "http://localhost:8080/api";

function saveUser(data) {
    localStorage.setItem("user", JSON.stringify(data));
}

function getUser() {
    return JSON.parse(localStorage.getItem("user"));
}

function isLoggedIn() {
    return !!getUser();
}

function isCustomer() {
    return getUser()?.roleName === "CUSTOMER";
}

function isAgency() {
    return getUser()?.roleName === "AGENCY";
}

function getAuthHeaders() {
    const user = getUser();
    const headers = { "Content-Type": "application/json" };
    if (user?.token) {
        headers["Authorization"] = `Bearer ${user.token}`;
    }
    return headers;
}