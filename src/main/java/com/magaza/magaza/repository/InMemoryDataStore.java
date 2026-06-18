package com.magaza.magaza.repository;

import com.magaza.magaza.model.*;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;
import jakarta.annotation.PostConstruct;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Component
@ApplicationScope
public class InMemoryDataStore {
    private final List<Category> categories = new CopyOnWriteArrayList<>();
    private final List<Manufacturer> manufacturers = new CopyOnWriteArrayList<>();
    private final List<Toy> toys = new CopyOnWriteArrayList<>();
    private final List<Review> reviews = new CopyOnWriteArrayList<>();
    private final List<CartItem> cartItems = new CopyOnWriteArrayList<>();

    private final AtomicLong categoryIdGenerator = new AtomicLong(1);
    private final AtomicLong manufacturerIdGenerator = new AtomicLong(1);
    private final AtomicLong toyIdGenerator = new AtomicLong(1);
    private final AtomicLong reviewIdGenerator = new AtomicLong(1);
    private final AtomicLong cartItemIdGenerator = new AtomicLong(1);

    @PostConstruct
    public void init() {
        // Seed Categories
        Category boardGames = new Category(categoryIdGenerator.getAndIncrement(), "Društvene Igre", "Zabavne i strateške društvene igre za celu porodicu.", "puzzle-piece");
        Category cardGames = new Category(categoryIdGenerator.getAndIncrement(), "Igre sa Kartama", "Klasične i moderne igre sa kartama za sve uzraste.", "cards");
        Category plushToys = new Category(categoryIdGenerator.getAndIncrement(), "Plišane Igračke", "Meke, tople plišane igračke i mede za najmlađe.", "heart");
        Category construction = new Category(categoryIdGenerator.getAndIncrement(), "Konstruktori i Lego", "Setovi za sklapanje koji podstiču kreativnost i logiku.", "cubes");
        Category educational = new Category(categoryIdGenerator.getAndIncrement(), "Edukativne Igračke", "Igračke koje pomažu u učenju, nauci i razvoju veština.", "graduation-cap");

        categories.add(boardGames);
        categories.add(cardGames);
        categories.add(plushToys);
        categories.add(construction);
        categories.add(educational);

        // Seed Manufacturers
        Manufacturer lego = new Manufacturer(manufacturerIdGenerator.getAndIncrement(), "LEGO Group", "Danska", "https://www.lego.com");
        Manufacturer ravensburger = new Manufacturer(manufacturerIdGenerator.getAndIncrement(), "Ravensburger", "Nemačka", "https://www.ravensburger.com");
        Manufacturer hasbro = new Manufacturer(manufacturerIdGenerator.getAndIncrement(), "Hasbro", "SAD", "https://www.hasbro.com");
        Manufacturer konami = new Manufacturer(manufacturerIdGenerator.getAndIncrement(), "Konami", "Japan", "https://www.konami.com");

        manufacturers.add(lego);
        manufacturers.add(ravensburger);
        manufacturers.add(hasbro);
        manufacturers.add(konami);

        // Seed Toys
        Toy monopoly = new Toy(
                toyIdGenerator.getAndIncrement(),
                "Monopoly Classic",
                "Najpoznatija društvena igra trgovine nekretninama na svetu. Kupujte, prodajte i gradite imperije kako biste bankrotirali svoje protivnike.",
                boardGames.getId(),
                hasbro.getId(),
                3499.99,
                15,
                "8+",
                "https://images.unsplash.com/photo-1610890716171-6b1bb98ffd09?w=600&auto=format&fit=crop"
        );
        Toy catan = new Toy(
                toyIdGenerator.getAndIncrement(),
                "Catan (Naseljenici ostrva Catan)",
                "Strateška društvena igra u kojoj igrači pokušavaju da kolonizuju ostrvo Catan sakupljanjem resursa, trgovinom i gradnjom puteva i gradova.",
                boardGames.getId(),
                ravensburger.getId(),
                4599.99,
                8,
                "10+",
                "https://images.unsplash.com/photo-1529699211952-734e80c4d42b?w=600&auto=format&fit=crop"
        );
        Toy yugioh = new Toy(
                toyIdGenerator.getAndIncrement(),
                "Yu-Gi-Oh! Legendary Decks II",
                "Set karata koji sadrži legendarne špilove tri najveća duelista: Yugija, Kaibe i Joeyja. Savršen kolekcionarski set za sve ljubitelje duela.",
                cardGames.getId(),
                konami.getId(),
                3999.00,
                20,
                "6+",
                "https://images.unsplash.com/photo-1606500465376-1a8867cb4290?w=600&auto=format&fit=crop"
        );
        Toy uno = new Toy(
                toyIdGenerator.getAndIncrement(),
                "UNO Express",
                "Brza i zabavna kartaška igra u kojoj je cilj da se što pre oslobodite svih svojih karata koristeći posebne akcione karte. Ne zaboravite da viknete UNO!",
                cardGames.getId(),
                hasbro.getId(),
                899.99,
                50,
                "7+",
                "https://images.unsplash.com/photo-1606500465376-1a8867cb4290?w=600&auto=format&fit=crop"
        );
        Toy legoCastle = new Toy(
                toyIdGenerator.getAndIncrement(),
                "LEGO Star Wars Millennium Falcon",
                "Sastavite legendarni svemirski brod Millennium Falcon iz Star Wars sage. Set sadrži preko 1300 delova i mini-figure popularnih likova.",
                construction.getId(),
                lego.getId(),
                18999.00,
                5,
                "9+",
                "https://images.unsplash.com/photo-1585366119957-e5733f3c7f76?w=600&auto=format&fit=crop"
        );
        Toy teddyBear = new Toy(
                toyIdGenerator.getAndIncrement(),
                "Veliki Plišani Meda 100cm",
                "Nežan i mekan plišani medved visine 100cm. Savršen poklon za rođendane, praznike ili jednostavno kao topli zagrljaj za najmlađe.",
                plushToys.getId(),
                ravensburger.getId(),
                2999.00,
                12,
                "0+",
                "https://images.unsplash.com/photo-1559251606-c623743a6d76?w=600&auto=format&fit=crop"
        );
        Toy rubik = new Toy(
                toyIdGenerator.getAndIncrement(),
                "Originalna Rubikova Kocka 3x3",
                "Najprodavanija slagalica na svetu! Testirajte svoju inteligenciju i strpljenje pokušavajući da složite sve strane kocke u istu boju.",
                educational.getId(),
                hasbro.getId(),
                1499.50,
                30,
                "8+",
                "https://images.unsplash.com/photo-1591815302525-753a9cbd3455?w=600&auto=format&fit=crop"
        );

        toys.add(monopoly);
        toys.add(catan);
        toys.add(yugioh);
        toys.add(uno);
        toys.add(legoCastle);
        toys.add(teddyBear);
        toys.add(rubik);

        // Seed Reviews
        reviews.add(new Review(reviewIdGenerator.getAndIncrement(), monopoly.getId(), "Marko P.", "Odlična igra za porodično veče! Deca je obožavaju.", 5, LocalDate.now().minusDays(10)));
        reviews.add(new Review(reviewIdGenerator.getAndIncrement(), monopoly.getId(), "Jelena K.", "Klasik koji nikada ne dosadi, ali partije znaju da traju predugo.", 4, LocalDate.now().minusDays(5)));
        reviews.add(new Review(reviewIdGenerator.getAndIncrement(), catan.getId(), "Nikola S.", "Najbolja strateška igra ikada! Trgovina resursima je sjajna.", 5, LocalDate.now().minusDays(3)));
        reviews.add(new Review(reviewIdGenerator.getAndIncrement(), legoCastle.getId(), "Ana M.", "Sklapanje je trajalo satima, ali vredi svaku paru. Detalji su neverovatni.", 5, LocalDate.now().minusDays(1)));
        reviews.add(new Review(reviewIdGenerator.getAndIncrement(), rubik.getId(), "Dejan V.", "Super stvar za vežbanje prstiju i mozga.", 4, LocalDate.now().minusDays(15)));
    }

    public List<Category> getCategories() { return categories; }
    public List<Manufacturer> getManufacturers() { return manufacturers; }
    public List<Toy> getToys() { return toys; }
    public List<Review> getReviews() { return reviews; }
    public List<CartItem> getCartItems() { return cartItems; }

    public Long nextToyId() { return toyIdGenerator.getAndIncrement(); }
    public Long nextReviewId() { return reviewIdGenerator.getAndIncrement(); }
    public Long nextCartItemId() { return cartItemIdGenerator.getAndIncrement(); }
}
