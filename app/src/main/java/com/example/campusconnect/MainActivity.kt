package com.example.campusconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import androidx.compose.ui.platform.LocalContext
import java.text.NumberFormat
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

data class CampusResource(
    @StringRes val nameRes: Int,
    @StringRes val categoryRes: Int,
    @StringRes val hoursRes: Int,
    val lastUpdatedDate: LocalDate,
    val reviewCount: Int,
    val fee: Double
)

val sampleResources = listOf(
    CampusResource(
        nameRes = R.string.resource_intl_office_name,
        categoryRes = R.string.resource_intl_office_category,
        hoursRes = R.string.resource_intl_office_hours,
        lastUpdatedDate = LocalDate.of(2026,8,3),
        reviewCount = 0,
        fee = 0.0
    ),
    CampusResource(
        nameRes = R.string.resource_library_name,
        categoryRes = R.string.resource_library_category,
        hoursRes = R.string.resource_library_hours,
        lastUpdatedDate = LocalDate.of(2026,8,3),
        reviewCount = 1,
        fee = 0.10
    ),
    CampusResource(
        nameRes = R.string.resource_veterans_name,
        categoryRes = R.string.resource_veterans_category,
        hoursRes = R.string.resource_veterans_hours,
        lastUpdatedDate = LocalDate.of(2026,8,3),
        reviewCount = 2,
        fee = 0.0
    ),
    CampusResource(
        nameRes = R.string.resource_tutoring_name,
        categoryRes = R.string.resource_tutoring_category,
        hoursRes = R.string.resource_tutoring_hours,
        lastUpdatedDate = LocalDate.of(2026,8,4),
        reviewCount = 10,
        fee = 0.30
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CampusConnectScreen()
            }
        }
    }
}

@Composable
fun CampusConnectScreen() {
    Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp)) {
        Text(stringResource(R.string.app_title), style = MaterialTheme.typography.headlineMedium)

        Text(stringResource(R.string.app_subtitle), style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(sampleResources) { resource ->
                ResourceCard(resource)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun ResourceCard(resource: CampusResource) {
    val context = LocalContext.current
    val locale = Locale.getDefault()

    val dateFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(locale)
    val currencyFormatter = NumberFormat.getCurrencyInstance(locale)

    val reviewText = context.resources.getQuantityString(
        R.plurals.review_count, resource.reviewCount, resource.reviewCount
    )

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(start = 12.dp, end = 12.dp)) {
            Text(stringResource(resource.nameRes), style = MaterialTheme.typography.titleMedium)
            Text(stringResource(resource.categoryRes), style = MaterialTheme.typography.bodySmall)
            Text(stringResource(R.string.hours_label, stringResource(resource.hoursRes)))
            Text(reviewText)
            if (resource.fee > 0.0) {
                Text(stringResource(R.string.fee_label, currencyFormatter.format(resource.fee)))
            }
            Text(
                stringResource(R.string.last_updated_label, resource.lastUpdatedDate.format(dateFormatter)),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
