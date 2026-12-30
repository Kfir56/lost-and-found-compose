package com.colman.lostfound.list

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.colman.lostfound.R
import com.colman.lostfound.item.Item
import com.colman.lostfound.item.sampleItems
import com.colman.lostfound.ui.theme.LostFoundTheme

/** Screen 1: every item (1.1). It only shows [items] and reports a tap on a checkbox; the Activity changes the data. */
@Composable
fun ItemsListScreen(
    items: List<Item>,
    onReturnedChange: (id: String, returned: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp),
            )
            if (items.isEmpty()) {
                Text(text = stringResource(R.string.list_empty), modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    // The key ties each row to its item, not to its place in the list.
                    items(items, key = { it.id }) { item ->
                        ItemRow(item = item, onReturnedChange = { returned -> onReturnedChange(item.id, returned) })
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}

/** One row: picture, title, ID and the Returned checkbox (1.1). */
@Composable
private fun ItemRow(item: Item, onReturnedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(R.drawable.item_picture),
            contentDescription = null, // the same picture for every item, so it tells a screen reader nothing
            modifier = Modifier
                .size(56.dp)
                .clip(MaterialTheme.shapes.medium),
        )
        // weight(1f): the text takes all the width that the picture and the checkbox leave.
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(R.string.item_id, item.id),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        ReturnedCheckbox(returned = item.returned, onReturnedChange = onReturnedChange)
    }
}

/** The checkbox and its label are one button, so a tap on the word "Returned" changes the status too (1.2). */
@Composable
private fun ReturnedCheckbox(returned: Boolean, onReturnedChange: (Boolean) -> Unit) {
    Column(
        modifier = Modifier
            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
            .toggleable(value = returned, role = Role.Checkbox, onValueChange = onReturnedChange)
            .padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Checkbox(checked = returned, onCheckedChange = null) // null: the Column around it handles the tap
        Text(text = stringResource(R.string.item_returned), style = MaterialTheme.typography.labelMedium)
    }
}

@Preview(name = "Light")
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Hebrew", locale = "iw")
@Preview(name = "Large text", fontScale = 2f)
@Composable
private fun ItemsListPreview() {
    LostFoundTheme { ItemsListScreen(items = sampleItems, onReturnedChange = { _, _ -> }) }
}

@Preview(name = "Empty list")
@Composable
private fun EmptyListPreview() {
    LostFoundTheme { ItemsListScreen(items = emptyList(), onReturnedChange = { _, _ -> }) }
}
