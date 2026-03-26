function navLink(href, label) {
    const isActive = window.location.pathname === href;
    return `
        <li class="nav-item">
            <a class="nav-link ${isActive ? "active" : ""}" href="${href}">${label}</a>
        </li>
    `;
}

function renderNavbar() {
    const user = getUser();
    const guestLinks = [
        navLink("/", "Home"),
        navLink("/list-cars", "Cars"),
        navLink("/register", "Register"),
        navLink("/login", "Login")
    ].join("");

    const customerLinks = [
        navLink("/", "Home"),
        navLink("/list-cars", "Cars"),
        navLink("/rent-car", "My Bookings")
    ].join("");

    const agencyLinks = [
        navLink("/", "Home"),
        navLink("/list-cars", "Cars"),
        navLink("/add-car", "Manage Cars"),
        navLink("/booked-cars", "Bookings")
    ].join("");

    const links = !user
        ? guestLinks
        : user.roleName === "AGENCY"
            ? agencyLinks
            : customerLinks;

    const authActions = user
        ? `
            <span class="navbar-text small text-secondary me-lg-2">Signed in as ${user.email}</span>
            <button class="btn btn-outline-dark btn-sm" id="logoutBtn" type="button">Logout</button>
        `
        : `
            <a class="btn btn-dark btn-sm" href="/login">Sign in</a>
        `;

    document.getElementById("navbar").innerHTML = `
        <nav class="navbar navbar-expand-lg bg-white border-bottom sticky-top">
            <div class="container">
                <a class="navbar-brand fw-semibold" href="/">DriveLite</a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav" aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="mainNav">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        ${links}
                    </ul>
                    <div class="d-flex align-items-center gap-2 flex-column flex-lg-row">
                        ${authActions}
                    </div>
                </div>
            </div>
        </nav>
    `;

    const logoutButton = document.getElementById("logoutBtn");
    if (logoutButton) {
        logoutButton.addEventListener("click", () => {
            clearUser();
            window.location.href = "/";
        });
    }
}

renderNavbar();
