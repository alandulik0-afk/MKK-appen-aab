# Mitt MKK

Android app project for Mitt MKK.

## Build an Android App Bundle (AAB)

The repository includes a GitHub Actions workflow at `.github/workflows/build-aab.yml`.

1. Open the **Actions** tab.
2. Select **Build Mitt MKK AAB**.
3. Choose **Run workflow** (or push a commit to `main`).
4. Download the `mitt-mkk-release-aab` artifact after the workflow succeeds.

## Current implementation

- Native Android app using Kotlin and Jetpack Compose.
- Initial Swedish interface with Hem, MKP, Kort and Butik sections.
- AAB build workflow.

## Important integration status

This is an initial app foundation, not a connected financial service. Account balances, transfers, card payments, NFC and merchant terminals are not connected. Do not enter real payment credentials into this app. Real payment functionality requires an authorized provider, secure backend and the applicable approvals.

## Package

`se.mkk.app`
