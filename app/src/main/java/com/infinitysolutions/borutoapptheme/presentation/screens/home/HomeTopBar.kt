package com.infinitysolutions.borutoapptheme.presentation.screens.home

import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.infinitysolutions.borutoapptheme.R
import com.infinitysolutions.borutoapptheme.ui.theme.topAppBarBackGroundColor
import com.infinitysolutions.borutoapptheme.ui.theme.topAppBarContentColor

@Composable
fun HomeTopBar(onSearchClicked: () -> Unit) {
    TopAppBar(title = {
        Text(
            text = "Explore", color = MaterialTheme.colors.topAppBarContentColor
        )
    }, backgroundColor = MaterialTheme.colors.topAppBarBackGroundColor, actions = {
        IconButton(
            onClick = onSearchClicked
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = stringResource(R.string.searchicon)
            )
        }

    })
}

@Preview
@Composable
fun HomeTopBarPreview() {
    HomeTopBar { }
}
