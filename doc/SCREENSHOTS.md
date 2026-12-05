# Screenshots – REST API extension

Screenshots to take for the "First Java CRUD – REST API Extension" assignment.
Save them in this `doc/` folder with the file names below.

Screenshots 01–15 were taken automatically (Playwright, headless Chromium) from the running app.
API screenshots show the real `curl -i` output (status, headers, body), unchanged.
15 was taken after the partner's Pull Request was merged. 16 is not needed: the PR links are listed in the README instead.

Tip: use `requests.http` in IntelliJ / VS Code, or `curl -i ...` in a terminal
(`-i` shows the status code and headers, which should be visible in the screenshot).

| #  | File name | What to show | Done |
|----|-----------|--------------|------|
| 01 | `01-app-running.png` | Console with `Started CrudWithVaadinApplication` **and** the browser at http://localhost:8080 with the email column | [x] |
| 02 | `02-ui-filter.png` | Vaadin UI: grid filtered by last name (e.g. `Bauer`) | [x] |
| 03 | `03-ui-editor-form.png` | Vaadin UI: editor form with First name, Last name, Email for a selected customer | [x] |
| 04 | `04-ui-email-validation.png` | Vaadin UI: "Email is required" error after clicking Save with an empty email | [x] |
| 05 | `05-get-info.png` | `GET /api/info` → 200 with `studentId: 72348` | [x] |
| 06 | `06-get-all.png` | `GET /api/customers` → 200 with the list | [x] |
| 07 | `07-get-by-id.png` | `GET /api/customers/1` → 200 | [x] |
| 08 | `08-post-created.png` | `POST /api/customers` → **201** with the `Location` header visible | [x] |
| 09 | `09-put-updated.png` | `PUT /api/customers/1` → 200 with the changed data | [x] |
| 10 | `10-delete.png` | `DELETE /api/customers/2` → **204** (no body) | [x] |
| 11 | `11-filter-by-name.png` | `GET /api/customers?name=bauer` → 200, only matching customers | [x] |
| 12 | `12-error-404.png` | `GET /api/customers/999` → 404 with the JSON error body | [x] |
| 13 | `13-error-400-validation.png` | `POST /api/customers` with blank firstName / bad email → 400 with `fieldErrors` | [x] |
| 14 | `14-ui-and-api-same-data.png` | A customer created via `POST` is visible in the Vaadin grid (refresh the page) | [x] |
| 15 | `15-statistics.png` | After the partner's Pull Request is merged: `GET /api/customers/statistics` → 200 | [x] |
| 16 | ~~`16-pull-request.png`~~ | ~~The merged Pull Request on GitHub~~ – not needed (PR links are in the README) | n/a |
