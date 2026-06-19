// STRETCH CHALLENGE: Using a Data Class to model a structured Recipe entity.
// Kotlin data classes auto-generate toString(), equals(), and hashCode() behind the scenes.
data class Recipe(
    val id: Int,
    val title: String,
    val ingredients: List<String>,
    val instructions: String,
    val category: String
)

// Main domain class handling the business logic, storage, and retrieval of recipes.
class RecipeManager {
    // Declaring an immutable reference to a mutable list (Collection Manipulation)
    private val recipes = mutableListOf<Recipe>()

    // Mutable counter tracker tracking unique, auto-incrementing identifier keys
    private var nextId = 1

    /**
     * Instantiates a new Recipe data class object and appends it to our managed collection.
     */
    fun addRecipe(title: String, ingredients: List<String>, instructions: String, category: String) {
        // Enforcing standardized lower-case categories to avoid casing mismatch errors later
        val newRecipe = Recipe(nextId++, title, ingredients, instructions, category.lowercase().trim())
        recipes.add(newRecipe)
        println("\n>>> SUCCESS: '${title}' has been successfully cataloged!")
    }

    /**
     * Loops through all recipes to match a search string against titles or ingredient lists.
     * Demonstrates: Expressions, Loops, and Conditionals
     */
    fun searchRecipes(query: String) {
        println("\n--- Search Results for Match: '$query' ---")
        var matchFound = false

        // Core looping algorithm evaluating matching parameters
        for (recipe in recipes) {
            val matchesTitle = recipe.title.contains(query, ignoreCase = true)
            val matchesIngredient = recipe.ingredients.any { it.contains(query, ignoreCase = true) }

            // Logical OR expression block executing conditional matching routing
            if (matchesTitle || matchesIngredient) {
                displayRecipeDetails(recipe)
                matchFound = true
            }
        }

        if (!matchFound) {
            println("No matching recipes located for your search term.")
        }
    }

    /**
     * Filters collection records to display entries matching a specific categorical tag.
     */
    fun listByCategory(category: String) {
        val targetCategory = category.lowercase().trim()
        println("\n--- Displaying Category: ${category.uppercase()} ---")

        // Lambda filtration pipeline returning matching subsets
        val filteredList = recipes.filter { it.category == targetCategory }

        if (filteredList.isEmpty()) {
            println("No recipes found filed under that specific category folder.")
        } else {
            for (recipe in filteredList) {
                println("  • [#${recipe.id}] ${recipe.title}")
            }
        }
    }

    /**
     * Private structural formatting print helper function to output clean, scannable data profiles.
     */
    private fun displayRecipeDetails(recipe: Recipe) {
        println("ID Placement: #${recipe.id} | Name: ${recipe.title}")
        println("Category tag: [${recipe.category.uppercase()}]")
        println("Ingredients Required: ${recipe.ingredients.joinToString(", ")}")
        println("Preparation Steps: ${recipe.instructions}")
        println("-".repeat(50))
    }
}

// ============================================================================
// INTERACTIVE ENGINE / DRIVER CODE EXECUTOR
// ============================================================================

// Instantiate the database management orchestrator wrapper object
val manager = RecipeManager()

// Seed initialization dummy dataset records
manager.addRecipe(
    "Chocolate Cake",
    listOf("Flour", "Sugar", "Cocoa", "Eggs", "Milk"),
    "Mix ingredients thoroughly. Bake inside oven at 350°F for exactly 30 minutes.",
    "Dessert"
)
manager.addRecipe(
    "Street Tacos",
    listOf("Beef", "Tortillas", "Cilantro", "Onions", "Lime"),
    "Sear seasoned meat on hot skillet grid. Assemble protein across warm corn tortillas.",
    "Dinner"
)

// Active system control flag regulating operational runtime processing loop state
var userIsOperating = true

println("\n==============================================")
println("WELCOME TO THE CORE KOTLIN RECIPE ORGANIZER SYSTEM")
println("==============================================")

// Continuous processing program run loop framework execution pipeline
while (userIsOperating) {
    println("\nMAIN MENU ACTIONS SYSTEM:")
    println("1. Add New Custom Recipe")
    println("2. Search Recipes Matrix")
    println("3. Filter Out By Category Tag")
    println("4. Terminate Program System Execution")
    print("Select operational node directive code (1-4): ")

    // Catch system string arrays mapping inputs safely or default fallback string error states
    val userChoice = readlnOrNull() ?: ""

    // Evaluating routing options via structured programmatic patterns
    when (userChoice) {
        "1" -> {
            println("\n--- Create New Entry ---")
            print("Enter title: ")
            val title = readlnOrNull() ?: "Untitled"
            print("Enter ingredients (separated cleanly by commas): ")
            val ingInput = readlnOrNull() ?: ""
            val ingredientsList = ingInput.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            print("Enter cooking instructions text: ")
            val instructions = readlnOrNull() ?: "No instructions provided."
            print("Enter category designation: ")
            val category = readlnOrNull() ?: "Unassigned"

            manager.addRecipe(title, ingredientsList, instructions, category)
        }
        "2" -> {
            print("\nEnter search phrase keyword (Title/Ingredient text): ")
            val query = readlnOrNull() ?: ""
            manager.searchRecipes(query)
        }
        "3" -> {
            print("\nEnter target categorization text folder to filter: ")
            val catQuery = readlnOrNull() ?: ""
            manager.listByCategory(catQuery)
        }
        "4" -> {
            println("\nDeactivating system processing nodes... Execution shutdown complete. Goodbye!")
            userIsOperating = false // Updates the mutable conditional loop controller flag
        }
        else -> {
            println("\n[!] CRITICAL ERROR: Unrecognized directive value node target tracking designation index code.")
        }
    }
}
