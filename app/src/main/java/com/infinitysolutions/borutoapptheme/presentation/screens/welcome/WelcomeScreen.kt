package com.infinitysolutions.borutoapptheme.presentation.screens.welcome

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.PagerState
import com.google.accompanist.pager.rememberPagerState
import com.infinitysolutions.borutoapptheme.domain.modal.OnBoardingPage
import com.infinitysolutions.borutoapptheme.navigation.Screen
import com.infinitysolutions.borutoapptheme.ui.theme.EXTRA_LARGE_PADDING
import com.infinitysolutions.borutoapptheme.ui.theme.PAGING_INDICATOR_SPACING
import com.infinitysolutions.borutoapptheme.ui.theme.PAGING_INDICATOR_WIDTH
import com.infinitysolutions.borutoapptheme.ui.theme.SMALL_PADDING
import com.infinitysolutions.borutoapptheme.ui.theme.activeIndicatorColor
import com.infinitysolutions.borutoapptheme.ui.theme.inactiveIndicatorColor
import com.infinitysolutions.borutoapptheme.ui.theme.welcomeScreenBackgroundColor
import com.infinitysolutions.borutoapptheme.util.Constants.LAST_ON_BOARDING_COUNT
import com.infinitysolutions.borutoapptheme.util.Constants.ON_BOARDING_PAGE_COUNT


@Composable
fun WelcomeScreen(navController: NavHostController, welcomeViewModel: WelcomeViewModel = hiltViewModel()) {
    val pages = listOf(
        OnBoardingPage.First,
        OnBoardingPage.Second,
        OnBoardingPage.Third
    )

    val pagerState = rememberPagerState(
        initialPage = 0
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.welcomeScreenBackgroundColor),
        horizontalAlignment = Alignment.CenterHorizontally
    ){        HorizontalPager (
        modifier = Modifier.weight(10f),
             count = ON_BOARDING_PAGE_COUNT,
            state= pagerState,
            verticalAlignment = Alignment.Top) { page ->
            PagerScreen(onBoardingPage = pages[page])

        }

        HorizontalPagerIndicator(
            modifier = Modifier.weight(1f).align(Alignment.CenterHorizontally),
            pagerState = pagerState,
            activeColor = MaterialTheme.colorScheme.activeIndicatorColor,
            inactiveColor = MaterialTheme.colorScheme.inactiveIndicatorColor,
            indicatorWidth = PAGING_INDICATOR_WIDTH,
            spacing = PAGING_INDICATOR_SPACING
        )

        FinishButton(modifier = Modifier.weight(1f),pagerState) {
            navController.popBackStack()
            navController.navigate(Screen.Home.route)
            welcomeViewModel.saveOnBoardingState(completed = true)
        }

    }
}


@Composable
fun FinishButton(
    modifier: Modifier,
    pagerState: PagerState,
    onClick:() -> Unit
){
    Row(modifier = modifier.padding(horizontal = EXTRA_LARGE_PADDING).fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Center){
        AnimatedVisibility(modifier = modifier.padding(horizontal = EXTRA_LARGE_PADDING),
            visible = pagerState.currentPage == LAST_ON_BOARDING_COUNT) {
            Button(onClick = onClick) {
                Text(text= "Finish")
            }
        }
    }
}

@Composable
fun PagerScreen(onBoardingPage: OnBoardingPage) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = EXTRA_LARGE_PADDING),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween // push content apart
    ) {
        Spacer(modifier = Modifier.weight(1f)) // Push image to center

        // Image
        Image(
            painter = painterResource(id = onBoardingPage.image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .fillMaxHeight(0.4f) // fixed height portion
        )

        Spacer(modifier = Modifier.weight(1f)) // Center image vertically

        // Bottom section (closer to indicators)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = SMALL_PADDING),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Title
            Text(
                text = onBoardingPage.title,
                fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            // Description
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = SMALL_PADDING),
                text = onBoardingPage.description,
                fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}



