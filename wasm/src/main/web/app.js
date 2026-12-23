const module = await TeaVM.wasmGC.load("wasm-gc/fractal.wasm");
const form = document.querySelector("#controls");
const canvas = document.querySelector("#canvas");
const context = canvas.getContext("2d");
const error = document.querySelector("#error");

form.addEventListener("submit", event => {
    event.preventDefault();
    error.textContent = "";

    const width = Number(document.querySelector("#width").value);
    const height = Number(document.querySelector("#height").value);
    const seed = Number(document.querySelector("#seed").value);
    try {
        const pixels = module.exports.render(
            document.querySelector("#equation").value,
            width,
            height,
            seed);
        const image = context.createImageData(width, height);
        for (let i = 0; i < pixels.length; i++) {
            const argb = pixels[i] >>> 0;
            image.data[i * 4] = argb >>> 16 & 0xFF;
            image.data[i * 4 + 1] = argb >>> 8 & 0xFF;
            image.data[i * 4 + 2] = argb & 0xFF;
            image.data[i * 4 + 3] = argb >>> 24;
        }
        canvas.width = width;
        canvas.height = height;
        context.putImageData(image, 0, 0);
    } catch (cause) {
        error.textContent = cause.message;
    }
});
