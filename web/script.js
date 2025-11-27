window.onload = function () {
    let index = 0;
    let slides = document.querySelectorAll(".slide");
    let nextBtn = document.querySelector(".next");
    let prevBtn = document.querySelector(".prev");

    // Safety check
    if (slides.length === 0 || !nextBtn || !prevBtn) {
        console.error("Slider elements not found!");
        return;
    }

    function showSlide(i) {
        slides.forEach(s => s.classList.remove("active"));
        slides[i].classList.add("active");
    }

    nextBtn.onclick = () => {
        index = (index + 1) % slides.length;
        showSlide(index);
    };

    prevBtn.onclick = () => {
        index = (index - 1 + slides.length) % slides.length;
        showSlide(index);
    };

    // Auto slide every 3 seconds
    setInterval(() => {
        index = (index + 1) % slides.length;
        showSlide(index);
    }, 3000);
};
