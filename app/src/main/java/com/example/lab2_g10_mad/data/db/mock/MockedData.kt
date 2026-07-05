package com.example.lab2_g10_mad.data.db.mock

import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.data.db.entity.CuisineEntity
import com.example.lab2_g10_mad.data.db.entity.DietaryNeedEntity
import com.example.lab2_g10_mad.data.db.entity.IngredientEntity
import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.data.db.entity.RecipeEntity
import com.example.lab2_g10_mad.domain.model.CookingStep
import com.example.lab2_g10_mad.domain.model.Ingredient
import com.example.lab2_g10_mad.domain.model.IngredientWithQuantity
import com.example.lab2_g10_mad.domain.model.RecipeOwner
import com.example.lab2_g10_mad.domain.model.Review

object ProfileUseCaseData {
    val mockProfile = listOf(
        ProfileEntity(
            id = "cWzA9fpQfEDL9eKxfrDX",
            imageURL = "https://images.unsplash.com/photo-1583394838336-acd977730f90?auto=format&fit=crop&q=80&w=500",
            name = "Marco",
            surname = "Rizzi",
            tag = "il_re_dei_risotti",
            description = "" +
                    "Passionate about simple, " +
                    "flavorful meals made with fresh ingredients. Loves experimenting with international cuisines, " +
                    "sharing family recipes, and discovering quick dishes perfect for busy weekdays.",
            cookingRole = CookingRoleEntity(
                id = "dasocYIdk2WQJfw2hJHG",
                name = "Content Creator",
                description = "Sharing my kitchen journey."
            ),
            followersCount = 0,
            recipesCount = 0,
            preferredCuisineIds = listOf("vyURl1iXIy28EQRTgt56", "0BRuI39F4wZHMqEiePB4", "nMuXhCUGB2dkffX5BKfd"),
            preferredIngredientIds = listOf("ZdwOR7aWbWl92use4iDA", "Sl1uwgNFcwZIkLHTysxt"),
            preferredDietaryNeedIds = listOf("vez77yVDpToIYiLlDLax", "DUdHmH7laylidClyS4Kb"),
            postedRecipeIds = listOf("9xi7L0jG1HiuA4kawQzC", "3Jr8Cwwg5CZH3SWNIrBx"),
            doneRecipeIds = listOf("TCSS6ikOmGwjBwGuFQok", "acD39olCPDbNROXpoSC5"),
            savedRecipeIds = listOf("TCSS6ikOmGwjBwGuFQok", "acD39olCPDbNROXpoSC5")
        ),
        ProfileEntity(
            id = "G3jnurX5P2JP64qOlsyK",
            imageURL = "https://images.unsplash.com/photo-1583394838336-acd977730f90?auto=format&fit=crop&q=80&w=500",
            name = "Eleonora",
            surname = "Bianchi",
            tag = "Ele_Ba",
            description = "Focused on nutritious, high-protein meals that balance taste and wellness. Enjoys meal prep, healthy snacks, " +
                    "and calorie-conscious recipes designed for an active lifestyle. " +
                    "Constantly exploring clean eating trends, smoothie combinations, and energizing dishes.",
            cookingRole = CookingRoleEntity(
                id = "kRR8EQ1ubBqjq6O0bZSu",
                name = "Home Cook",
                description = "Daily meals for the family."
            ),
            followersCount = 0,
            recipesCount = 0,
            preferredCuisineIds = listOf("nMuXhCUGB2dkffX5BKfd"),
            preferredIngredientIds = listOf("FPtOp7YJIwlerw5T0ArK", "vzyrCAdQycfJBhEresWt"),
            preferredDietaryNeedIds = listOf("lmkMczFnxvS5OnopVZYp","rEmkbWlfWYosbfmvEJtO"),
            postedRecipeIds = listOf("TCSS6ikOmGwjBwGuFQok", "acD39olCPDbNROXpoSC5"),
            doneRecipeIds = listOf("TCSS6ikOmGwjBwGuFQok", "acD39olCPDbNROXpoSC5"),
            savedRecipeIds = listOf("3Jr8Cwwg5CZH3SWNIrBx", "TCSS6ikOmGwjBwGuFQok")
        ),
        ProfileEntity(
            id = "e70TZSzd5hcy08um97NO2dZNm5o1",
            imageURL = "https://picsum.photos/id/237/200/300",
            name = "Ben",
            surname = "Dover",
            tag = "ben10",
            description = "I love snacks !",
            cookingRole = CookingRoleEntity(
                id = "kRR8EQ1ubBqjq6O0bZSu",
                name = "Home Cook",
                description = "Daily meals for the family."
            ),
            followersCount = 0,
            recipesCount = 0,
            preferredCuisineIds = listOf(),
            preferredIngredientIds = listOf(),
            preferredDietaryNeedIds = listOf(),
            postedRecipeIds = listOf(),
            doneRecipeIds = listOf(),
            savedRecipeIds = listOf()
        )


    )

    val mockCuisines = listOf(
        CuisineEntity(
            id = "vyURl1iXIy28EQRTgt56",
            name = "Italian",
            description = "Mediterranean tradition rich in pasta, pizza, and authentic flavors.",
            imageURL = ""
        ),
        CuisineEntity(
            id = "0BRuI39F4wZHMqEiePB4",
            name = "Japanese",
            description = "The art of balance between fresh fish, rice, and centuries-old techniques.",
            imageURL = "",
        ),
        CuisineEntity(
            id = "nMuXhCUGB2dkffX5BKfd",
            name = "Mexican",
            description = "An explosion of spices, colors, and bold flavors with tacos and tortillas.",
            imageURL = "",
        ),
        CuisineEntity(
            id = "ES0XJwgPbcoEG9mF5h20",
            name = "French",
            description = "The elegance of classical technique and the refinement of sauces.",
            imageURL = "",
        )
    )

    val mockIngredients = listOf(
        IngredientEntity(id = "FPtOp7YJIwlerw5T0ArK", name = "00 Flour", imageURL = ""),
        IngredientEntity(id = "vzyrCAdQycfJBhEresWt", name = "Fresh Eggs", imageURL = ""),
        IngredientEntity(id = "ZdwOR7aWbWl92use4iDA", name = "Guanciale", imageURL = ""),
        IngredientEntity(id = "Sl1uwgNFcwZIkLHTysxt", name = "Pecorino Romano", imageURL = ""),
        IngredientEntity(id = "YLO9iTEAbT0n7TlzmGO3", name = "Arborio Rice", imageURL = ""),
        IngredientEntity(id = "lVlPwFcV7lyPqVweAWA7", name = "Porcini Mushrooms", imageURL = ""),
        IngredientEntity(id = "ueRHsj9hI68nDbuTkwb5", name = "Fresh Salmon", imageURL = "")
    )

    val mockDietaryNeeds = listOf(
        DietaryNeedEntity(id = "vez77yVDpToIYiLlDLax", name = "Gluten-Free"),
        DietaryNeedEntity(id = "DUdHmH7laylidClyS4Kb", name = "Vegetarian"),
        DietaryNeedEntity(id = "lmkMczFnxvS5OnopVZYp", name = "Vegan"),
        DietaryNeedEntity(id = "rEmkbWlfWYosbfmvEJtO", name = "Lactose-Free")
    )

    val mockCookingRole = listOf(
        CookingRoleEntity(id = "vLkrqOm6Cg3ub9ljcGD9", name = "Professional Chef", description = "Precision and techniques."),
        CookingRoleEntity(id = "dasocYIdk2WQJfw2hJHG", name = "Content Creator", description = "Sharing my kitchen journey."),
        CookingRoleEntity(id = "kRR8EQ1ubBqjq6O0bZSu", name = "Home Cook", description = "Daily meals for the family."),
        CookingRoleEntity(id = "fsV0iITjDV28TJ9nqyZU", name = "Food Lover", description = "Here to explore and taste.")
    )

    val mockRecipes = listOf(
        RecipeEntity(
            id = "9xi7L0jG1HiuA4kawQzC",
            imageURL = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c",
            cuisineList = emptyList(),
            name = "Pasta alla Carbonara",
            recipeOwner = RecipeOwner(
                id = "cWzA9fpQfEDL9eKxfrDX",
                name = "Marco",
                surname = "Rizzi",
                imageURL = ""
            ),
            rating = 0.0f,
            reviewCount = 124,
            prepTime = 20,
            servingCount = 2,
            costRange = 1,
            difficulty = 2,
            courseType = 1,
            dietaryNeed =  DietaryNeedEntity(
                id = "vez77yVDpToIYiLlDLax",
                name = "Gluten-Free"
            ),
            ingredientList = listOf(
                IngredientWithQuantity(Ingredient("ZdwOR7aWbWl92use4iDA", "Guanciale", ""), 150),
                IngredientWithQuantity(Ingredient("Sl1uwgNFcwZIkLHTysxt", "Pecorino Romano", ""), 50)
            ),
            instructionList = listOf(
                CookingStep("Cut the guanciale into cubes and cook until crispy.", ""),
                CookingStep("Boil the pasta in salted water.", ""),
                CookingStep("Mix eggs and Pecorino Romano in a bowl.", ""),
                CookingStep("Combine everything and serve immediately.", "")
            ),
            chefSecret = "This is the chef secret."
        ),
        RecipeEntity(
            id = "3Jr8Cwwg5CZH3SWNIrBx",
            imageURL = "https://images.unsplash.com/photo-1476124369491-e7addf5db371",
            cuisineList = emptyList(),
            name = "Risotto ai Funghi",
            recipeOwner = RecipeOwner(
                id = "cWzA9fpQfEDL9eKxfrDX",
                name = "Marco",
                surname = "Rizzi",
                imageURL = ""
            ),
            rating = 4.5f,
            reviewCount = 2,
            reviewList = listOf(
                Review(
                    reviewerName = "Elena Rossi",
                    reviewerImageURL = "https://picsum.photos/id/237/200/300",
                    cookingRole = "Home Chef",
                    description = "Authentic and delicious. The tip about the residual heat changed my life—no more scrambled eggs",
                    rating = 5,
                    photoListURL = listOf("https://images.unsplash.com/photo-1579871494447-9811cf80d66c","https://images.unsplash.com/photo-1579871494447-9811cf80d66c")
                ),
                Review(
                    reviewerName = "Luca Bianchi",
                    reviewerImageURL = "https://picsum.photos/id/238/200/300",
                    cookingRole = "Content Creator",
                    description = "",
                    rating = 4,
                    photoListURL = emptyList()
                )
            ),
            prepTime = 40,
            servingCount = 4,
            costRange = 2,
            difficulty = 3,
            courseType = 1,
            dietaryNeed = DietaryNeedEntity(
                id = "DUdHmH7laylidClyS4Kb",
                name = "Vegetarian"
            ),
            ingredientList = listOf(
                IngredientWithQuantity(Ingredient("FPtOp7YJIwlerw5T0ArK", "00 Flour", ""), 300),
                IngredientWithQuantity(Ingredient("vzyrCAdQycfJBhEresWt", "Fresh Eggs", ""), 4)
            ),
            instructionList = listOf(
                CookingStep("Clean and slice the porcini mushrooms.", ""),
                CookingStep("Toast the Arborio rice in a pan.", ""),
                CookingStep("Gradually add broth while stirring.", ""),
                CookingStep("Add mushrooms and grated Pecorino Romano before serving.", "")
            ),
            chefSecret = "This is the chef secret."
        ),
        RecipeEntity(
            id = "TCSS6ikOmGwjBwGuFQok",
            imageURL = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c",
            cuisineList = emptyList(),
            name = "Sushi Roll",
            recipeOwner = RecipeOwner(
                id = "G3jnurX5P2JP64qOlsyK",
                name = "Eleonora",
                surname = "Bianchi",
                imageURL = ""
            ),
            rating = 4.9f,
            reviewCount = 210,
            prepTime = 60,
            servingCount = 3,
            costRange = 3,
            difficulty = 0,
            courseType = 2,
            dietaryNeed = DietaryNeedEntity(
                id = "lmkMczFnxvS5OnopVZYp",
                name = "Vegan"
            ),
            ingredientList = listOf(
                IngredientWithQuantity(Ingredient("YLO9iTEAbT0n7TlzmGO3", "Arborio Rice", ""), 250),
                IngredientWithQuantity(Ingredient("lVlPwFcV7lyPqVweAWA7", "Porcini Mushrooms", ""), 120),
                IngredientWithQuantity(Ingredient("Sl1uwgNFcwZIkLHTysxt", "Pecorino Romano", ""), 40)
            ),
            instructionList = listOf(
                CookingStep("Season the fresh salmon with salt and pepper.", ""),
                CookingStep("Cook the salmon in a hot pan for a few minutes per side.", ""),
                CookingStep("Prepare a creamy mushroom sauce.", ""),
                CookingStep("Serve the salmon with the sauce on top.", "")
            ),
            chefSecret = "This is the chef secret"
        ),
        RecipeEntity(
            id = "acD39olCPDbNROXpoSC5",
            imageURL = "https://images.unsplash.com/photo-1565299585323-38d6b0865b47",
            cuisineList = emptyList(),
            name = "Tacos di Pollo",
            recipeOwner = RecipeOwner(
                id = "G3jnurX5P2JP64qOlsyK",
                name = "Eleonora",
                surname = "Bianchi",
                imageURL = ""
            ),
            rating = 4.2f,
            reviewCount = 56,
            prepTime = 30,
            servingCount = 2,
            costRange = 2,
            difficulty = 2,
            courseType = 2,
            dietaryNeed =   DietaryNeedEntity(
                id = "rEmkbWlfWYosbfmvEJtO",
                name = "Lactose-Free"
            ),
            ingredientList = listOf(
                IngredientWithQuantity(Ingredient("ueRHsj9hI68nDbuTkwb5", "Fresh Salmon", ""), 200),
                IngredientWithQuantity(Ingredient("YLO9iTEAbT0n7TlzmGO3", "Arborio Rice", ""), 180),
                IngredientWithQuantity(Ingredient("vzyrCAdQycfJBhEresWt", "Fresh Eggs", ""), 2),
                IngredientWithQuantity(Ingredient("lVlPwFcV7lyPqVweAWA7", "Porcini Mushrooms", ""), 80)
            ),
            instructionList = listOf(
                CookingStep("Mix 00 flour and fresh eggs to prepare the dough.", ""),
                CookingStep("Knead the dough until smooth and elastic.", ""),
                CookingStep("Roll out the dough and cut into fresh pasta.", ""),
                CookingStep("Cook the pasta in boiling water and season as desired.", "")
            ),
            chefSecret = "This is the chef secret"
        ),
    )
}