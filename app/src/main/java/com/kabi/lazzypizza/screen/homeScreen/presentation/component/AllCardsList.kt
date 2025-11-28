package com.kabi.lazzypizza.screen.homeScreen.presentation.component

import com.kabi.lazzypizza.core.presentation.cards.item.ItemCard
import com.kabi.lazzypizza.R

val pizzaCards = listOf(
    ItemCard(
        id = 100,
        image = R.drawable.pizza_margherita,
        name = "Margherita",
        description = "Tomato sauce, mozzarella, fresh basil, olive oil",
        price = "8.99"
    ),
    ItemCard(
        id = 101,
        image = R.drawable.pizza_pepperoni,
        name = "Pepperoni",
        description = "Tomato sauce, mozzarella, pepperoni",
        price = "9.99"
    ),
    ItemCard(
        id = 102,
        image = R.drawable.pizza_hawaiian,
        name = "Hawaiian",
        description = "Tomato sauce, mozzarella, ham, pineapple",
        price = "10.99"
    ),
    ItemCard(
        id = 103,
        image = R.drawable.pizza_bbq_chicken,
        name = "BBQ Chicken",
        description = " BBQ sauce, mozzarella, grilled chicken, onion, corn",
        price = "11.49"
    ),
    ItemCard(
        id = 104,
        image = R.drawable.pizza_four_cheese,
        name = "Four Cheese",
        description = "Mozzarella, gorgonzola, parmesan, ricotta",
        price = "11.99"
    ),
    ItemCard(
        id = 105,
        image = R.drawable.pizza_veggie_delight,
        name = "Veggie Delight",
        description = "Tomato sauce, mozzarella, mushrooms, olives, bell pepper, onion, corn",
        price = "9.79"
    ),
    ItemCard(
        id = 106,
        image = R.drawable.pizza_meat_lovers,
        name = "Meat Lovers",
        description = "Tomato sauce, mozzarella, pepperoni, ham, bacon, sausage",
        price = "12.49"
    ),
    ItemCard(
        id = 107,
        image = R.drawable.pizza_spicy_inferno,
        name = "Spicy Inferno",
        description = "Tomato sauce, mozzarella, spicy salami, jalapeños, red chili pepper, garlic",
        price = "11.29"
    ),
    ItemCard(
        id = 108,
        image = R.drawable.pizza_seafood_special,
        name = "Seafood Special",
        description = "Tomato sauce, mozzarella, shrimp, mussels, squid, parsley",
        price = "13.99"
    ),
    ItemCard(
        id = 109,
        image = R.drawable.pizza_truffle_mushroom,
        name = "Truffle Mushroom",
        description = "Cream sauce, mozzarella, mushrooms, truffle oil, parmesan",
        price = "12.99"
    )
)

val drinkCards = listOf(
    ItemCard(
        id = 201,
        image = R.drawable.drink_mineral_water,
        name = "Mineral Water",
        price = "1.49"
    ),
    ItemCard(
        id = 202,
        image = R.drawable.drink_7_up,
        name = "7-up",
        price = "1.89"
    ),
    ItemCard(
        id = 203,
        image = R.drawable.drink_pepsi,
        name = "Pepsi",
        price = "1.99"
    ),
    ItemCard(
        id = 204,
        image = R.drawable.drink_orange_juice,
        name = "Orange Juice",
        price = "2.49"
    ),
    ItemCard(
        id = 205,
        image = R.drawable.drink_apple_juice,
        name = "Apple Juice",
        price = "2.29"
    ),
    ItemCard(
        id = 206,
        image = R.drawable.drink_iced_tea,
        name = "Iced Tea (Lemon)",
        price = "2.19"
    )
)

val sauceCards = listOf(
    ItemCard(
        id = 301,
        image = R.drawable.sauce_garlic_sauce,
        name = "Garlic Sauce",
        price = "0.59"
    ),
    ItemCard(
        id = 302,
        image = R.drawable.sauce_bbq_sauce,
        name = "BBQ Sauce",
        price = "0.59"
    ),
    ItemCard(
        id = 303,
        image = R.drawable.sauce_cheese_sauce,
        name = "Cheese Sauce",
        price = "0.59"
    ),
    ItemCard(
        id = 304,
        image = R.drawable.sauce_spicy_chili_sauce,
        name = "Spicy Chili Sauce",
        price = "0.59"
    )
)

val iceCreamCards = listOf(
    ItemCard(
        id = 401,
        image = R.drawable.ice_cream_vanilla,
        name = "Vanilla Ice Cream",
        price = "2.49"
    ),
    ItemCard(
        id = 402,
        image = R.drawable.ice_cream_chocolate,
        name = "Chocolate Ice Cream",
        price = "2.49"
    ),
    ItemCard(
        id = 403,
        image = R.drawable.ice_cream_strawberry,
        name = "Strawberry Ice Cream",
        price = "2.49"
    ),
    ItemCard(
        id = 404,
        image = R.drawable.ice_cream_cookies,
        name = "Cookies Ice Cream",
        price = "2.79"
    ),
    ItemCard(
        id = 405,
        image = R.drawable.ice_cream_pistachio,
        name = "Pistachio Ice Cream",
        price = "2.99"
    ),
    ItemCard(
        id = 406,
        image = R.drawable.ice_cream_mango_sorbet,
        name = "Mango Sorbet",
        price = "2.69"
    )
)

val allCategories = listOf(
    pizzaCards, drinkCards, sauceCards, iceCreamCards
)

