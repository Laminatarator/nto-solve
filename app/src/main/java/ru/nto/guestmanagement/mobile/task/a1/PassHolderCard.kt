package ru.nto.guestmanagement.mobile.task.a1

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.nto.guestmanagement.mobile.R
import ru.nto.guestmanagement.mobile.model.PassDetails
import ru.nto.guestmanagement.mobile.ui.TestIds
import java.time.format.DateTimeFormatter
import java.util.Locale

private val dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale.ROOT)
private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT)
private val dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm", Locale.ROOT)

@Composable
fun PassHolderCard(pass: PassDetails, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 128.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = pass.visitor.fullName,
            modifier = Modifier
                .fillMaxWidth()
                .testTag(TestIds.PASS_HOLDER),
            textAlign = TextAlign.Center,
        )

        val organization = pass.visitor.organization
        if (!organization.isNullOrBlank()) {
            Text(
                text = organization,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(TestIds.PASS_ORGANIZATION),
                textAlign = TextAlign.Center,
            )
        }

        val sameDay = pass.validFrom.toLocalDate() == pass.validTo.toLocalDate()
        Text(
            text = if (sameDay) {
                stringResource(
                    R.string.pass_valid_same_day,
                    dateFormatter.format(pass.validFrom),
                    timeFormatter.format(pass.validFrom),
                    timeFormatter.format(pass.validTo),
                )
            } else {
                stringResource(
                    R.string.pass_valid_range,
                    dateTimeFormatter.format(pass.validFrom),
                    dateTimeFormatter.format(pass.validTo),
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag(TestIds.PASS_VALID_PERIOD),
            textAlign = TextAlign.Center,
        )

        Text(
            text = if (pass.maxEntries == 1) {
                stringResource(R.string.pass_single_entry)
            } else {
                stringResource(entriesLimitRes(pass.maxEntries), pass.maxEntries)
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag(TestIds.PASS_ENTRIES_LIMIT),
            textAlign = TextAlign.Center,
        )
    }
}

private fun entriesLimitRes(count: Int): Int {
    val mod100 = count % 100
    val mod10 = count % 10
    return when {
        mod10 == 1 && mod100 != 11 -> R.string.pass_entries_limit_one
        mod10 in 2..4 && mod100 !in 12..14 -> R.string.pass_entries_limit_few
        else -> R.string.pass_entries_limit_many
    }
}