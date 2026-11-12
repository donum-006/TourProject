package com.example.TourProject.config;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.repository.DestinationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseSeeder {

    @Bean
    CommandLineRunner initDatabase(DestinationRepository repository) {
        return args -> {
            // --- Oromia Region ---
            seedIfNotExist(repository, "Wonchi Crater Lake", "Oromia", "Weliso", 155.0, "18°C", "Nature",
                    "Breathtaking volcanic crater lake featuring hot springs, waterfalls, and an ancient island monastery.");

            seedIfNotExist(repository, "Sof Omar Caves", "Oromia", "Bale Robe", 570.0, "22°C", "Nature",
                    "One of Africa's most spectacular underground limestone cave systems, carved by the Weyib River.");

            seedIfNotExist(repository, "Bale Mountains National Park", "Oromia", "Robe", 440.0, "8°C", "Nature",
                    "High-altitude alpine plateau featuring the Sanetti Plateau, dense Harenna forest, and endemic Ethiopian wolves.");

            seedIfNotExist(repository, "Lake Langano", "Oromia", "Ziway", 200.0, "24°C", "Nature",
                    "A popular brown-water resort lake nestled against the Rift Valley escarpment and acacia forests.");

            seedIfNotExist(repository, "Abijatta-Shalla National Park", "Oromia", "Ziway", 210.0, "25°C", "Nature",
                    "Twin Rift Valley alkaline lakes surrounded by geothermal hot springs and massive flocks of flamingos.");

            seedIfNotExist(repository, "Bishoftu Crater Lakes", "Oromia", "Bishoftu", 45.0, "22°C", "Nature",
                    "A scenic cluster of volcanic crater lakes close to the capital, popular for weekend getaways and resort retreats.");


            // --- Amhara Region ---
            seedIfNotExist(repository, "Lalibela", "Amhara", "Woldia", 635.0, "20°C", "Historical",
                    "World-famous monolithic rock-hewn churches carved out of living rock during the Zagwe dynasty.");

            seedIfNotExist(repository, "Gondar", "Amhara", "Bahir Dar", 748.0, "20°C", "Historical",
                    "17th-century imperial capital featuring the Fasil Ghebbi castle compound and historic churches.");

            seedIfNotExist(repository, "Simien Mountains National Park", "Amhara", "Gondar", 850.0, "10°C", "Nature",
                    "Dramatic mountain landscape with deep gorges, Africa's 4th highest peak (Ras Dashen), and Gelada baboons.");

            seedIfNotExist(repository, "Bahir Dar & Lake Tana", "Amhara", "Gondar", 578.0, "24°C", "Nature",
                    "Lakeside city beside Lake Tana, gateway to historic island monasteries and the Blue Nile Falls.");

            seedIfNotExist(repository, "Tis Abay (Blue Nile Falls)", "Amhara", "Bahir Dar", 605.0, "25°C", "Nature",
                    "Dramatic waterfalls along the Blue Nile River near Bahir Dar, known locally as Tis Issat ('Smoke of Fire').");

            seedIfNotExist(repository, "Debre Libanos & Jemma Gorge", "Amhara", "Fiche", 110.0, "19°C", "Historical",
                    "Historic 13th-century monastery perched near the spectacular Jemma River Gorge and Portuguese Bridge.");


            // --- Tigray Region ---
            seedIfNotExist(repository, "Axum", "Tigray", "Adwa", 1020.0, "23°C", "Historical",
                    "Ancient capital of the Aksumite Empire, famous for monolithic stelae, royal tombs, and ancient history.");

            seedIfNotExist(repository, "Gheralta Mountains", "Tigray", "Hawzen", 900.0, "24°C", "Historical",
                    "Towering sandstone cliffs hiding centuries-old cliff-face churches like Abuna Yemata Guh.");

            seedIfNotExist(repository, "Yeha Temple", "Tigray", "Adwa", 990.0, "24°C", "Historical",
                    "Great stone temple dating back to the 7th century BC, considered the oldest standing structure in Ethiopia.");


            // --- Southern & Central Regions (Sidama, South Ethiopia, Southwest, Central) ---
            seedIfNotExist(repository, "Hawassa", "Sidama", "Shashemene", 275.0, "23°C", "Nature",
                    "Relaxing lakeside city beside Lake Hawassa, renowned for its bustling morning fish market and birdlife.");

            seedIfNotExist(repository, "Nech Sar National Park", "South Ethiopia", "Arba Minch", 505.0, "27°C", "Nature",
                    "Land bridge between Lake Chamo and Lake Abaya, famous for giant Nile crocodiles and Swayne's Hartebeest.");

            seedIfNotExist(repository, "Konso Cultural Landscape", "South Ethiopia", "Arba Minch", 590.0, "25°C", "Cultural",
                    "UNESCO landscape famous for stone-walled terraced hills, fortified villages, and wooden Waga grave markers.");

            seedIfNotExist(repository, "Lower Omo Valley", "South Ethiopia", "Jinka", 750.0, "29°C", "Cultural",
                    "Historic river valley home to distinct indigenous communities with rich body art and ancient traditions.");

            seedIfNotExist(repository, "Kaffa Biosphere Reserve", "Southwest Ethiopia", "Bonga", 460.0, "20°C", "Nature",
                    "Lush wild cloud forests celebrated globally as the historic birthplace of wild Arabica coffee.");

            seedIfNotExist(repository, "Chebera Churchura National Park", "Southwest Ethiopia", "Jimma", 470.0, "23°C", "Nature",
                    "Densely forested valley reserve known for harboring one of Ethiopia's largest African elephant populations.");

            seedIfNotExist(repository, "Tiya Stelae Site", "Central Ethiopia", "Butiya", 85.0, "21°C", "Historical",
                    "UNESCO World Heritage site featuring ancient carved standing stones marking prehistoric burial grounds.");


            // --- Eastern Region (Harari & Somali) ---
            seedIfNotExist(repository, "Harar Jugol", "Harari", "Dire Dawa", 525.0, "26°C", "Cultural",
                    "Historic walled Islamic citadel with 82 mosques, narrow alleyways, and long-standing hyena feeding traditions.");

            seedIfNotExist(repository, "Awash National Park", "Afar/Oromia", "Awash", 225.0, "28°C", "Nature",
                    "Rift Valley savanna park featuring Fantale volcano, hot springs, Awash River gorge, and rich birdlife.");


            // --- Afar Region ---
            seedIfNotExist(repository, "Danakil Depression & Erta Ale", "Afar", "Semera", 810.0, "34°C", "Nature",
                    "One of Earth's lowest and hottest places, featuring neon Dallol sulfur springs and the active Erta Ale lava lake.");

        };
    }
    private void seedIfNotExist(DestinationRepository repo,String name,
                                String state,String nearByCity,
                                double distanceFromAddis,String averageTemp,
                                String category,String description) {
        if (!repo.existsByName(name)) {
            repo.save(new Destination(null,name,state,nearByCity,
                    distanceFromAddis,averageTemp,
                    category,description));
            System.out.println("Seeded missing destination: " + name);
        }
    }
}
