# Lost & Found App: spec (A2)

## Goal
A simple board where students and staff at Colman College report lost and found items, so the items get back to their owners.

## An item has
- **Title:** text
- **ID:** text, unique, can be changed later
- **Contact phone:** text, so a leading 0 is kept
- **Location:** text, where it was lost or found
- **Returned:** yes or no

## Screens
1. **Items list**
   - 1.1 Shows every item. Each row has the item's picture, title, ID and a Returned checkbox.
   - 1.2 Tapping the checkbox changes the status and stays on the list.
   - 1.3 Tapping the rest of the row opens that item's details.
   - 1.4 An Add button opens the new item screen.
2. **New item**
   - 2.1 A form for the title, ID, phone and location. The picture is fixed: no camera or gallery.
   - 2.2 Save adds the item, not returned, and goes back to the list. Cancel adds nothing.
3. **Item details**
   - 3.1 Shows the picture and all five fields of the chosen item.
   - 3.2 An Edit button opens the edit screen.
4. **Edit item**
   - 4.1 The same form, filled in, plus the Returned status. Every field can be changed, including the ID.
   - 4.2 Save updates that same item, which keeps its place in the list, and goes back to the details.
   - 4.3 Delete removes the item and goes back to the list. Cancel changes nothing.

## Rules for both forms
- Every text field is required. An empty one shows an error next to it and nothing is saved.
- An ID that another item already uses shows an error and nothing is saved.

## Set by the brief
- Each screen is a separate Activity, opened with an `Intent`.
- The list is a `LazyColumn`.
- The items are a model in memory, with no real database. Closing the app loses the changes.
- Every item uses the same static picture from the project.

## Our choices
- The app starts with three sample items.
- An empty list says that there are no items yet.

## Not in this version
- One Activity with navigation, dialogs, date and time (A3)
- Login, cloud storage, a real database, the user's own pictures (A4)

## Done when
- [ ] A new item appears in the list with the right details.
- [ ] Changing the checkbox in the list also changes the status in the details.
- [ ] Changing every field, including the ID, updates the details and the list, with no duplicate.
- [ ] Saving an item without changing its ID works.
- [ ] An empty field or a used ID is not saved, and the form says why.
- [ ] A deleted item is gone from the list, and Back does not return to it.
- [ ] Rotating the phone keeps the text typed in a form.
- [ ] `./gradlew test` and `./gradlew assembleDebug` pass on a clean clone.
- [ ] Each of us can explain every file without Claude.
