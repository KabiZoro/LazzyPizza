package com.kabi.lazzypizza.screen.homeScreen.presentation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kabi.lazzypizza.core.presentation.cards.item.ItemCard
import com.kabi.lazzypizza.core.presentation.cards.item.ItemCards
import com.kabi.lazypizza.screen.homeScreen.presentation.HomeViewModel
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.CategoryHeader
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.SearchContainer
import com.kabi.lazzypizza.screen.homeScreen.presentation.component.categories
import com.kabi.lazzypizza.R
import com.kabi.lazzypizza.util.instrumentSans
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel()
) {
    val state by viewModel.state.collectAsState()
    val event = viewModel.event
    val lazyGridState = rememberLazyGridState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        event.collect {
            when (it) {
                is HomeEvent.ScrollTo -> {
                    scope.launch {
                        lazyGridState.animateScrollToItem(it.index)
                    }
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.banner),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        SearchContainer(
            searchItem = state.searchQuery,
            onSearchItemChange = {
                viewModel.onAction(HomeAction.OnSearchQueryChange(it))
            },
            modifier = Modifier
                .fillMaxWidth()
        )

        // filter chip ----------------------------------------

        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                FilterChip(
                    selected = state.selectedCategory == category.id,
                    onClick = {
                        viewModel.onAction(HomeAction.OnCategoryClick(category.id))
                    },
                    border = BorderStroke(
                        width = 0.5.dp,
                        color = Color(0xFF03131F)
                    ),
                    label = {
                        Text(
                            text = category.name,
                            color = Color(0xFF03131F),
                            fontFamily = instrumentSans,
                            fontWeight = FontWeight.Medium
                        )
                    }
                )
            }
        }

        // categories ----------------------------------------

        LazyVerticalGrid(
            columns = GridCells.Adaptive(200.dp),
            state = lazyGridState
        ) {
            state.filteredCategories.forEachIndexed { categoryIndex, categoryList ->

                if (categoryList.isNotEmpty()) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        CategoryHeader(
                            text = categories[categoryIndex].name.uppercase(Locale.getDefault()),
                            modifier = Modifier
                                .fillMaxSize()
                        )
                    }
                }

                items(categoryList) { item ->
                    val quantity = state.quantities[item.id] ?: 0

                    ItemCards(
                        item = ItemCard(
                            id = item.id,
                            image = item.image,
                            name = item.name,
                            description = item.description,
                            price = item.price
                        ),
                        quantity = quantity,
                        onQuantityChange = {
                            viewModel.onAction(
                                HomeAction.OnQuantityChange(item.id, it)
                            )
                        },
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }

        }

    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        /*state = HomeState(),
        onAction = {}*/
    )
}