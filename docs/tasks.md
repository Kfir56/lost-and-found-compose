# A2 tasks

What is done, what is missing and who does it. The numbers are from `SPEC.md`. This file on `main` is always up to date, because each pull request ticks its own task.

## How to take a task
1. `git switch main` and `git pull`. Then find your first open task whose "Needs" is done.
2. Make the branch named in the task. Claude sends a short plan first and waits for an OK.
3. Build it. `./gradlew test` and `./gradlew assembleDebug` must pass, and you try the screen yourself.
4. Tick the task here in the same branch and open a pull request. The other partner reviews it before it is merged.

Don't start a task that belongs to the other partner without asking them.

## Tasks
- [x] **Project setup** (Kfir). Branch `feature/project-setup`.
- [x] **Items list** (Kfir): 1.1, 1.2, `Item`, `ItemStore`, sample items, the empty list. Branch `feature/items-list`. Needs: project setup.
- [ ] **Item details** (Kfir): 3.1, and 1.3 so a row opens it. Branch `feature/item-details`. Needs: items list.
- [ ] **New item** (Yuval): 2.1, 2.2, the rules for both forms, and 1.4, an Add button at the bottom of the list. Write the form so that the edit screen can use it too. Branch `feature/new-item`. Needs: items list.
- [ ] **Edit item** (Yuval): 4.1, 4.2, 4.3, and 3.2, an Edit button in the details. Branch `feature/edit-item`. Needs: item details, new item.

## Before we submit (both)
- [ ] Every box under "Done when" in `SPEC.md` is checked on a phone or an emulator, also in Hebrew and in dark mode.
- [ ] `REVIEW_LOG.md` has at least 3 real mistakes, written by us.
- [ ] `README.md` has our full names and the video link.
- [ ] The build passes on a clean clone, and the submitted commit has the tag `a2`.
- [ ] The AI declaration form is filled in, and the repo link is on Moodle.
