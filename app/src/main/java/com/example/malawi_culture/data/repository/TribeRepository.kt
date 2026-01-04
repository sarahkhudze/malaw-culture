package com.example.malawi_culture.data.repository

import com.example.malawi_culture.R
import com.example.malawi_culture.data.model.CultureItem
import com.example.malawi_culture.data.model.CultureType
import com.example.malawi_culture.data.model.Tribe

object TribeRepository {

    val tribes = listOf(
        Tribe(
            id = 1,
            name = "Chewa",
            description = "The largest ethnic group in Malawi, known for their Gule Wamkulu (Great Dance) ceremony which is a UNESCO Intangible Cultural Heritage. They are predominantly found in the central region and are known for their rich cultural traditions.",
            region = "Central Region",
            population = "~2 million",
            traditionalFoods = listOf(
                "Nsima (maize porridge)",
                "Ndiwo (vegetable relish)",
                "Mbewa (field mice)",
                "Kholowa (pumpkin leaves)"
            ),
            dances = listOf(
                "Gule Wamkulu (Great Dance)",
                "Chimtali (women's dance)",
                "Manganje (celebration dance)"
            ),
            culturalPractices = listOf(
                "Initiation ceremonies (Chinamwali)",
                "Nyau secret society",
                "Ancestral worship",
                "Rain-making rituals"
            ),
            foodImages = listOf(
                R.drawable.nsima,
                R.drawable.mbewa
            ),
            danceImages = listOf(
                R.drawable.gulewamkulu,
                R.drawable.chimtali
            ),
            practiceImages = listOf(
                R.drawable.chewa_chinamwali,
                R.drawable.gule_wamkulu
            )
        ),
        Tribe(
            id = 2,
            name = "Yao",
            description = "Known for their Islamic influence and traditional male initiation ceremonies (Jando). Originally from Mozambique, they are skilled traders and are concentrated in the southern region.",
            region = "Southern Region",
            population = "~1.5 million",
            traditionalFoods = listOf(
                "Nsima with fish",
                "Matemba (small dried fish)",
                "Cassava leaves",
                "Rice dishes"
            ),
            dances = listOf(
                "Msondo (wedding dance)",
                "Likwata (harvest dance)",
                "Chitelele (celebration)"
            ),
            culturalPractices = listOf(
                "Lupanda festival",
                "Islamic practices",
                "Male initiation (Jando)",
                "Traditional healing"
            ),
            foodImages = listOf(
                R.drawable.nsima,
                R.drawable.yao_matemba
            ),
            danceImages = listOf(
                R.drawable.yawo_dance,
                R.drawable.yao_likawata
            ),
            practiceImages = listOf(
                R.drawable.yao_lupanda,
                R.drawable.yao_jando
            )
        ),
        Tribe(
            id = 3,
            name = "Tumbuka",
            description = "Known for their Vimbuza healing dance and strong cultural identity. They inhabit the northern region and have a rich history of kingdom and chieftainship.",
            region = "Northern Region",
            population = "~1 million",
            traditionalFoods = listOf(
                "Kondowole (cassava flour dish)",
                "Vegetable stews",
                "Groundnuts",
                "Beans"
            ),
            dances = listOf(
                "Vimbuza (healing dance)",
                "Malipenga (band dance)",
                "Chiwoda (celebration)"
            ),
            culturalPractices = listOf(
                "Vimbuza healing ceremonies",
                "Initiation schools",
                "Ancestral communication",
                "Harvest festivals"
            ),
            foodImages = listOf(
                R.drawable.tumbuka_kondowole,
                R.drawable.tumbuka_vegetables
            ),
            danceImages = listOf(
                R.drawable.tumbuka_vimbuza,
                R.drawable.tumbuka_malipenga
            ),
            practiceImages = listOf(
                R.drawable.vimbuza_ritual,
                R.drawable.tumbuka_initiation
            )
        ),
        Tribe(
            id = 4,
            name = "Lomwe",
            description = "Originally from Mozambique, known for their migration history and rich agricultural traditions. They are mainly found in the southern highlands.",
            region = "Southern Region",
            population = "~1 million",
            traditionalFoods = listOf(
                "Sweet potato dishes",
                "Pumpkin leaves",
                "Mushrooms",
                "Traditional vegetables"
            ),
            dances = listOf(
                "Chisamba",
                "Masewe",
                "Mganda"
            ),
            culturalPractices = listOf(
                "Harvest festivals",
                "Rainmaking ceremonies",
                "Traditional pottery",
                "Basket weaving"
            ),
            foodImages = listOf(
                R.drawable.lomwe_sweet_potato,
                R.drawable.lomwe_pumpkin
            ),
            danceImages = listOf(
                R.drawable.lomwe_chisamba,
                R.drawable.lomwe_masewe
            ),
            practiceImages = listOf(
                R.drawable.lomwe_pottery,
                R.drawable.lomwe_basket
            )
        ),
        Tribe(
            id = 5,
            name = "Ngoni",
            description = "Descendants of the Zulu people from South Africa, known for their warrior traditions and vibrant ceremonies. They migrated to Malawi in the 19th century.",
            region = "Central & Northern Regions",
            population = "~750,000",
            traditionalFoods = listOf(
                "Beef dishes",
                "Milk products",
                "Maize dishes",
                "Traditional beer"
            ),
            dances = listOf(
                "Ingoma (war dance)",
                "Chioda",
                "Mchopwe"
            ),
            culturalPractices = listOf(
                "First fruit ceremonies",
                "Warrior traditions",
                "Cattle keeping rituals",
                "Reed dance"
            ),
            foodImages = listOf(
                R.drawable.ngoni_cattle,
                R.drawable.ngoni_milk
            ),
            danceImages = listOf(
                R.drawable.ngoni_ingoma,
                R.drawable.ngoni_chioda
            ),
            practiceImages = listOf(
                R.drawable.ngoni_cattle,
                R.drawable.ngoni_dance
            )
        ),
        Tribe(
            id = 6,
            name = "Tonga",
            description = "Indigenous people of the Lake Malawi shoreline, known for their fishing culture and unique boat-making skills. They have a deep connection with the lake and its resources.",
            region = "Northern Lakeshore (Nkhata Bay, Likoma Island)",
            population = "~300,000",
            traditionalFoods = listOf(
                "Chambo (tilapia fish)",
                "Usipa (small sardine-like fish)",
                "Cassava",
                "Lake vegetables",
                "Dried fish (matemba)"
            ),
            dances = listOf(
                "Malipenga (drum dance)",
                "Chiwoda (celebration dance)",
                "Fishing dance",
                "Manganje"
            ),
            culturalPractices = listOf(
                "Fishing rituals and ceremonies",
                "Boat-making tradition (Ng'wina)",
                "Lake worship and offerings",
                "Rain-making ceremonies",
                "Traditional fishing methods"
            ),
            foodImages = listOf(
                R.drawable.tonga_chambo,
                R.drawable.tonga_usipa
            ),
            danceImages = listOf(
                R.drawable.tonga_malipenga,
                R.drawable.tonga_fishing_dance
            ),
            practiceImages = listOf(
                R.drawable.tonga_boat_making,
                R.drawable.tonga_fishing_ritual
            )
        ),
        Tribe(
            id = 7,
            name = "Sena",
            description = "Known for their fishing culture along the Shire River. They have unique river-based traditions and are skilled fishermen and farmers.",
            region = "Lower Shire Valley",
            population = "~500,000",
            traditionalFoods = listOf(
                "Fish varieties",
                "River cabbage",
                "Wild rice",
                "Water lilies"
            ),
            dances = listOf(
                "Manganje",
                "Chitelele",
                "Fishing dance"
            ),
            culturalPractices = listOf(
                "Fishing rituals",
                "River worship",
                "Basket weaving",
                "Boat making"
            ),
            foodImages = listOf(
                R.drawable.sena_fish,
                R.drawable.sena_river_cabbage
            ),
            danceImages = listOf(
                R.drawable.sena_manganje,
                R.drawable.sena_fishing_dance
            ),
            practiceImages = listOf(
                R.drawable.sena_river_worship,
                R.drawable.sena_basket_weaving
            )
        ),
        Tribe(
            id = 8,
            name = "Ngonde",
            description = "Also known as Nyakyusa, they are the original inhabitants of the Karonga district. Known for their banana plantations, traditional kingship (Kyungu), and unique age-set system.",
            region = "Northern Region (Karonga District)",
            population = "~200,000",
            traditionalFoods = listOf(
                "Bananas (plantains)",
                "Beans with bananas",
                "Fish from Lake Malawi",
                "Cassava",
                "Banana beer"
            ),
            dances = listOf(
                "Ingoma (traditional dance)",
                "Masewe",
                "Malipenga",
                "Kisokwe"
            ),
            culturalPractices = listOf(
                "Kyungu kingship traditions",
                "Age-set system (Lipya)",
                "Banana cultivation rituals",
                "Rain-making ceremonies",
                "Traditional healing practices"
            ),
            foodImages = listOf(
                R.drawable.ngonde_bananas,
                R.drawable.ngonde_banana_beer
            ),
            danceImages = listOf(
                R.drawable.ngonde_ingoma,
                R.drawable.ngonde_masewe
            ),
            practiceImages = listOf(
                R.drawable.ngonde_kyungu,
                R.drawable.ngonde_banana_ritual
            )
        ),
        Tribe(
            id = 9,
            name = "Lambya",
            description = "A Bantu ethnic group living in the mountainous regions of Northern Malawi. Known for their agricultural skills, particularly coffee cultivation, and unique cultural ceremonies.",
            region = "Northern Region (Chitipa District)",
            population = "~150,000",
            traditionalFoods = listOf(
                "Finger millet dishes",
                "Beans and peas",
                "Groundnuts",
                "Traditional vegetables",
                "Coffee"
            ),
            dances = listOf(
                "Vimbuza (spirit dance)",
                "Malipenga",
                "Chisamba",
                "Ngoma"
            ),
            culturalPractices = listOf(
                "Coffee cultivation rituals",
                "Mountain worship",
                "Traditional iron smelting",
                "Harvest festivals",
                "Initiation ceremonies"
            ),
            foodImages = listOf(
                R.drawable.lambya_millet,
                R.drawable.lambya_coffee
            ),
            danceImages = listOf(
                R.drawable.lambya_vimbuza,
                R.drawable.lambya_chisamba
            ),
            practiceImages = listOf(
                R.drawable.lambya_coffee_ritual,
                R.drawable.lambya_iron_smelting
            )
        )
    )

    fun getCultureItemsForTribe(tribeId: Int): List<CultureItem> {
        val tribe = tribes.find { it.id == tribeId } ?: return emptyList()

        return listOf(
            CultureItem(
                id = 1,
                title = "🍲 Traditional Foods",
                description = tribe.traditionalFoods.joinToString("\n"),
                type = CultureType.FOOD,
                tribeId = tribeId,
                imageResList = tribe.foodImages
            ),
            CultureItem(
                id = 2,
                title = "💃 Cultural Dances",
                description = tribe.dances.joinToString("\n"),
                type = CultureType.DANCE,
                tribeId = tribeId,
                imageResList = tribe.danceImages
            ),
            CultureItem(
                id = 3,
                title = "🎭 Cultural Practices",
                description = tribe.culturalPractices.joinToString("\n"),
                type = CultureType.CEREMONY,
                tribeId = tribeId,
                imageResList = tribe.practiceImages
            )
        )
    }


}