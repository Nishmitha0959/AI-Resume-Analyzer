// =======================================
// AI Resume Analyzer - script.js
// =======================================

document.addEventListener("DOMContentLoaded", () => {

    // ==========================
    // Smooth Scroll
    // ==========================

    document.querySelectorAll('a[href^="#"]').forEach(anchor => {

        anchor.addEventListener("click", function (e) {

            e.preventDefault();

            const target = document.querySelector(this.getAttribute("href"));

            if (target) {

                target.scrollIntoView({
                    behavior: "smooth"
                });

            }

        });

    });


    // ==========================
    // Navbar Shadow
    // ==========================

    const navbar = document.querySelector(".navbar");

    window.addEventListener("scroll", () => {

        if (navbar) {

            if (window.scrollY > 50) {

                navbar.style.boxShadow = "0 15px 35px rgba(0,0,0,0.15)";

            } else {

                navbar.style.boxShadow = "0 8px 20px rgba(0,0,0,0.08)";

            }

        }

    });


    // ==========================
    // Scroll To Top
    // ==========================

    const scrollBtn = document.getElementById("scrollTop");

    if (scrollBtn) {

        window.addEventListener("scroll", () => {

            if (window.scrollY > 400) {

                scrollBtn.style.display = "flex";

            } else {

                scrollBtn.style.display = "none";

            }

        });

        scrollBtn.addEventListener("click", () => {

            window.scrollTo({
                top: 0,
                behavior: "smooth"
            });

        });

    }


    // ==========================
    // Resume Upload
    // ==========================

    const upload = document.getElementById("resumeUpload");

    if (upload) {

        upload.addEventListener("change", function () {

            const file = this.files[0];

            if (file) {

                alert("Selected Resume: " + file.name);

            }

        });

    }


    // ==========================
    // Upload Button
    // ==========================

    const uploadBtn = document.querySelector(".upload-btn");

    if (uploadBtn && upload) {

        uploadBtn.addEventListener("click", () => {

            const file = upload.files[0];

            if (file) {

                alert("Uploading " + file.name);

            } else {

                alert("Please select a resume.");

            }

        });

    }


    // ==========================
    // Animated Counter
    // ==========================

    const counters = document.querySelectorAll(".stat-box h2");

    counters.forEach(counter => {

        let text = counter.innerText;

        let target = parseInt(text.replace(/\D/g, ""));

        if (isNaN(target)) return;

        let count = 0;

        const increment = target / 80;

        const timer = setInterval(() => {

            count += increment;

            if (count >= target) {

                if (text.includes("%")) {

                    counter.innerText = target + "%";

                } else if (text.includes("+")) {

                    counter.innerText = target + "+";

                } else {

                    counter.innerText = target;

                }

                clearInterval(timer);

            } else {

                counter.innerText = Math.floor(count);

            }

        }, 20);

    });


    // ==========================
    // Fade Animation
    // ==========================

    if ("IntersectionObserver" in window) {

        const observer = new IntersectionObserver(entries => {

            entries.forEach(entry => {

                if (entry.isIntersecting) {

                    entry.target.classList.add("fade-up");

                }

            });

        });

        document.querySelectorAll("section").forEach(section => {

            observer.observe(section);

        });

    }


    // ==========================
    // FAQ
    // ==========================

    document.querySelectorAll(".faq-item").forEach(item => {

        item.addEventListener("click", () => {

            const p = item.querySelector("p");

            if (!p) return;

            p.style.display = (p.style.display === "block") ? "none" : "block";

        });

    });


    // ==========================
    // Newsletter
    // ==========================

    const newsletterBtn = document.querySelector(".newsletter-form button");

    if (newsletterBtn) {

        newsletterBtn.addEventListener("click", () => {

            const emailInput = document.querySelector(".newsletter-form input");

            if (!emailInput) return;

            if (emailInput.value.trim() === "") {

                alert("Please enter your email.");

            } else {

                alert("Subscribed Successfully!");

                emailInput.value = "";

            }

        });

    }


    // ==========================
    // Hero Button Animation
    // ==========================

    const startBtn = document.querySelector(".primary-btn");

    if (startBtn) {

        startBtn.addEventListener("mouseenter", () => {

            startBtn.style.transform = "scale(1.05)";

        });

        startBtn.addEventListener("mouseleave", () => {

            startBtn.style.transform = "scale(1)";

        });

    }


    // ==========================
    // Dark Mode
    // ==========================

    const themeToggle = document.getElementById("themeToggle");

    if (themeToggle) {

        themeToggle.addEventListener("click", () => {

            document.body.classList.toggle("dark-mode");

            if (document.body.classList.contains("dark-mode")) {

                themeToggle.innerHTML = "☀️ Light Mode";

            } else {

                themeToggle.innerHTML = "🌙 Dark Mode";

            }

        });

    }

    console.log("✅ AI Resume Analyzer Loaded Successfully");

});