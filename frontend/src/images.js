// Product images are files in public/ (e.g. "images/notebook-a4.jpg").
export function productImage(image) {
    if (!image) return import.meta.env.BASE_URL + 'orange-logo.png';
    if (image.startsWith('http')) return image;
    return import.meta.env.BASE_URL + image;
}

// Products added from Postman may point to images that do not exist: show the logo instead.
export function hideBrokenImage(e) {
    const fallback = import.meta.env.BASE_URL + 'orange-logo.png';
    if (!e.currentTarget.src.endsWith('orange-logo.png')) {
        e.currentTarget.src = fallback;
    }
}
