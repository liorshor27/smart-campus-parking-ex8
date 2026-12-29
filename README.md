# Smart Campus Parking - Exercise 8 Submission

## Team Details
* **Student 1:** Lior Shor
* **Student 2:** Guy Gabi Kikozashvili
* **GitHub Repository:** https://github.com/liorshor27/smart-campus-parking-ex8
* **Course:** 61756 - Software Engineering Methods, Braude College of Engineering, Karmiel

## Build & Verify (No MySQL Needed for Domain Tests)
1. Open `ex8/pom.xml` in IntelliJ IDEA Ultimate (BellSoft Liberica Full JDK 25) and run **Sync All Maven Projects** (`Ctrl + Shift + O`).
2. Run `ParkingDomainPatternsTest` directly from IntelliJ (or `mvn test -pl parking-server -Dtest=ParkingDomainPatternsTest`) -> **6/6 GREEN** in-memory.
3. Verify existing suites remain GREEN (`OcsfPlusFrameworkTest`, `ParkingClientServiceTest`, `ParkingBoardControllerTest`).

## Verification Checklist
- [x] `AvailableState` & `ReservedState` (`test01`) - PASSED
- [x] `StandardZoneStrategy` & `PeakHoursPricingStrategy` (`test02`) - PASSED
- [x] `AuditLogReservationDecorator` (`test03`) - PASSED
- [x] `QuotaValidationDecorator` (`test04`) - PASSED
- [x] AI-assisted `test05_maintenanceSpotAndQuotaReleaseRecovery` - PASSED
- [x] `SpotEventPublisher` & `AuditSpotObserver` (`test06`) - PASSED
- [x] `OcsfPlusFrameworkTest` (1/1), `ParkingClientServiceTest` (2/2), `ParkingBoardControllerTest` (5/5) - PASSED

## Note: Restored Missing Resource
`parking-board.fxml` was missing from the supplied `smart-campus-ex8.zip`, so all `ParkingBoardControllerTest` tests failed with "parking-board.fxml must exist on classpath". It was copied unchanged from Exercise 7. No other file in `parking-client` or `braude-ocsf-plus` was modified.
