# Feature Modules Test Coverage Report

This report summarizes the unit test coverage for the feature modules in the Green&Tasty project.

## Coverage Summary

| Module | Line Coverage | Branch Coverage | Status |
|:---|:---:|:---:|:---:|
| **:feature:auth:login** | 53% | 41% | 🟢 Healthy |
| **:feature:auth:register** | 42% | 31% | 🟡 Improving |
| **:feature:dashboard:book_table** | 61% | 43% | 🟢 Healthy |
| **:feature:dashboard:cart** | 12% | 5% | 🔴 Low Coverage |
| **:feature:dashboard:home** | 72% | 55% | 🟢 Healthy |
| **:feature:dashboard:reservations** | 68% | 41% | 🟢 Healthy |
| **:feature:dashboard:shared** | 35% | 22% | 🟡 Improving |

---

## Visual Comparison (Line Coverage)

```mermaid
gantt
    title Feature Coverage Overview (%)
    dateFormat  X
    axisFormat %
    
    section Dashboard
    Home           :0, 72
    Reservations   :0, 68
    Book Table     :0, 61
    Shared         :0, 35
    Cart           :0, 12
    
    section Authentication
    Login          :0, 53
    Register       :0, 42
```

---

## Detailed Breakdown

### 🟢 High Coverage (>50%)
*   **Home**: Strong coverage of `HomeViewModel` logic and pagination states.
*   **Reservations**: Comprehensive tests for reservation cancellation, editing, and dish management.
*   **Book Table**: Covers the core booking flow and table searching logic.
*   **Login**: Validates authentication states and error handling.

### 🟡 Moderate Coverage (30% - 50%)
*   **Register**: Basic registration flow is tested; error paths for verification need more coverage.
*   **Shared**: Common logic (Feedback, Interactors) has initial tests but requires expansion.

### 🔴 Low Coverage (<30%)
*   **Cart**: Currently only has boilerplate tests. Needs `CartViewModel` and `CartRepository` tests to ensure order accuracy.

---

## How to update this report
Run the following command to refresh coverage data:
```bash
./gradlew jacocoFullReport
```
Then check the HTML report at: `build/reports/jacoco/jacocoFullReport/html/index.html`
