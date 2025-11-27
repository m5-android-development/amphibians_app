package dev.wailin.amphibiansapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import dev.wailin.amphibiansapp.R
import dev.wailin.amphibiansapp.network.Amphibian


@Composable
fun AmphibiansScreen(
    uiState: AmphibiansUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    when (uiState) {
        is AmphibiansUiState.Loading -> LoadingScreen(
            modifier = modifier
                .padding(dimensionResource(R.dimen.space_md))
                .fillMaxSize(),
        )

        is AmphibiansUiState.Error -> ErrorScreen(
            onRetry = onRetry,
            modifier = modifier
                .padding(dimensionResource(R.dimen.space_md))
                .fillMaxSize(),
        )

        is AmphibiansUiState.Success -> AmphibiansListScreen(
            amphibians = uiState.items,
            contentPadding = contentPadding,
            modifier = modifier
                .padding(
                    start = dimensionResource(R.dimen.space_md),
                    end = dimensionResource(R.dimen.space_md),
                )
                .fillMaxSize(),
        )
    }
}

@Composable
fun Img(
    src: String,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
) {
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(src)
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        placeholder = painterResource(R.drawable.image_loading),
        error = painterResource(R.drawable.image_error),
        modifier = modifier,
    )
}

@Composable
fun AmphibiansListScreen(
    amphibians: List<Amphibian>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        verticalArrangement = Arrangement
            .spacedBy( dimensionResource(R.dimen.space_md)),
        modifier = modifier,
        contentPadding = contentPadding,
    ) {
        item {
            Spacer(Modifier.height(dimensionResource(R.dimen.space_sm)))
        }

        items(amphibians) { amphibian ->
            AmphibianCard(
                amphibian = amphibian,
                modifier = Modifier
            )
        }

        item {
            Spacer(Modifier.height(dimensionResource(R.dimen.end_of_content)))
        }
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier
) {
    Text(
        text = stringResource(R.string.loading_message),
        textAlign = TextAlign.Center,
        modifier = modifier,
    )
}

@Composable
fun ErrorScreen(
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.space_md)),
        modifier = modifier,
    ) {
        Text(text = stringResource(R.string.error_message))
        Button(
            onClick = onRetry,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.space_sm))
        ) { Text(text = stringResource(R.string.retry)) }
    }
}

@Composable
fun AmphibianCard(
    amphibian: Amphibian,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        modifier = modifier,
    ) {
        Img(
            src = amphibian.imgSrc,
            modifier = Modifier
                .fillMaxWidth()
        )

        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.space_md))
        ) {
            Text(
                text = amphibian.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = dimensionResource(R.dimen.space_xs))
            )

            Text(
                text = amphibian.type,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                    .padding(bottom = dimensionResource(R.dimen.space_sm))
            )

            Text(
                text = amphibian.description,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}