package com.michi.mobile.ui.auth.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.michi.mobile.R
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

private val onboardingPages = listOf(
    OnboardingPage(
        icon = Icons.Default.Luggage,
        titleRes = R.string.onboarding_title_1,
        descriptionRes = R.string.onboarding_desc_1,
    ),
    OnboardingPage(
        icon = Icons.Default.Map,
        titleRes = R.string.onboarding_title_2,
        descriptionRes = R.string.onboarding_desc_2,
    ),
    OnboardingPage(
        icon = Icons.Default.EmojiEvents,
        titleRes = R.string.onboarding_title_3,
        descriptionRes = R.string.onboarding_desc_3,
    ),
)

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.effects.collectLatest { effect ->
            when (effect) {
                OnboardingEffect.NavigateToWelcome -> onFinished()
            }
        }
    }

    OnboardingScreenContent(
        onEvent = viewModel::onEvent,
        modifier = modifier,
    )
}

@Composable
fun OnboardingScreenContent(
    onEvent: (OnboardingEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val scope = rememberCoroutineScope()
    val isLastPage = pagerState.currentPage == onboardingPages.lastIndex

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            OnboardingSkipButton(
                onClick = { onEvent(OnboardingEvent.SkipClicked) },
                modifier = Modifier.align(Alignment.End),
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
            ) { pageIndex ->
                OnboardingPageContent(page = onboardingPages[pageIndex])
            }

            OnboardingIndicator(
                pageCount = onboardingPages.size,
                currentPage = pagerState.currentPage,
            )

            Spacer(modifier = Modifier.height(32.dp))

            OnboardingPrimaryButton(
                isLastPage = isLastPage,
                onClick = {
                    if (isLastPage) {
                        onEvent(OnboardingEvent.FinishClicked)
                    } else {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
            )
        }
    }
}
