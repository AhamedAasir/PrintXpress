package com.example.printxpress.data

import com.example.printxpress.models.Product

object ProductCatalog {
    val seedProducts = listOf(
        Product("business_cards", "Business Cards", "Cards", "Premium cards for founders, teams, and events.", 18.0, "350gsm matte or gloss, 90 x 54 mm, CMYK, 300 DPI"),
        Product("flyers", "Flyers", "Marketing", "Single or double-sided flyers for campaigns.", 25.0, "A5/A4, 150gsm to 250gsm, bleed 3 mm"),
        Product("posters", "Posters", "Large Format", "Indoor posters with rich color reproduction.", 40.0, "A3/A2/A1, satin or gloss, PDF/PNG/JPG accepted"),
        Product("banners", "Banners", "Outdoor", "Weather-ready vinyl banners with eyelets.", 65.0, "Vinyl, custom sizes, 150 DPI minimum"),
        Product("stickers", "Stickers", "Labels", "Die-cut and sheet stickers for packaging.", 12.0, "Matte/gloss vinyl, transparent or white stock"),
        Product("tshirts", "T-Shirts", "Merchandise", "Custom printed apparel for brands and teams.", 55.0, "Cotton blend, S-XXL, PNG transparent preferred"),
        Product("mugs", "Mugs", "Merchandise", "Ceramic mugs with vivid wraparound prints.", 30.0, "11oz ceramic, sublimation print, PNG/JPG")
    )
}
