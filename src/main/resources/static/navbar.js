function renderNavbar() {
    const user = getUser();

    let nav = `<nav class="navbar">
        <a href="/">Home</a>
        <a href="/list-cars">Cars</a>
    `;

    if (!user) {
        nav += `
            <a href="/register">Register</a>
            <a href="/login">Login</a>
        `;
    }

    if (user?.roleName === "AGENCY") {
        nav += `
            <a href="/add-car">Add Car</a>
            <a href="/booked-cars">Bookings</a>
        `;
    }

    if (user) {
        nav += `<a href="#" id="logoutBtn">Logout</a>`;
    }

    nav += `</nav>`;

    document.getElementById("navbar").innerHTML = nav;

    if (user) {
        document.getElementById("logoutBtn").onclick = () => {
            localStorage.removeItem("user");
            window.location.href = "/";
        };
    }
}

renderNavbar();