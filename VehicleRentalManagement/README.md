# Vehicle Rental Management

This JDBC example requires MySQL and the MySQL Connector/J driver on the classpath.
Run `vehicles.sql` to create the `vehicle_rental_db` database and `vehicles` table.

The connection uses `jdbc:mysql://localhost:3306/vehicle_rental_db`, user `root`,
and an empty password by default. Override these with `VEHICLE_DB_URL`,
`VEHICLE_DB_USER`, and `VEHICLE_DB_PASSWORD` environment variables.

Run `VehicleRentalManagement.Main` to add, search, rent, return, or delete
vehicles, view available vehicles, and calculate rental charges. Each vehicle
subclass calculates rent as its stored daily rate multiplied by the number of
days. Availability is stored as `Available` or `Rented`.
