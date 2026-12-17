# Fetch Strategies and Cascade Configuration

## 1. LAZY vs EAGER

The project uses `FetchType.LAZY` for its entity associations.

- **LAZY**: associated entities are loaded only when they are accessed. This avoids loading unnecessary data and improves performance.
- **EAGER**: associated entities are loaded immediately when the parent entity is retrieved. This can generate additional SQL queries or joins and increase the amount of loaded data.

A comparison was performed on the `Contrat` and `Paiement` association by temporarily changing the fetch strategy to `EAGER`. The generated SQL showed a `LEFT JOIN` between the contract and payment tables.

The final configuration was restored to `LAZY`.

## 2. Association Configurations

| Association | Fetch strategy | Cascade | Justification |
|---|---|---|---|
| Contrat → Paiement | LAZY | ALL, orphanRemoval = true | Payments depend on their contract. Removing a payment from the collection also removes it from the database. |
| Agence → Vehicule | LAZY | None | Vehicles can exist independently of an agency. |
| Agence → Employe | LAZY | None | Employees are not automatically deleted with their agency. |
| Vehicule ↔ Equipement | LAZY | None | Equipment can be shared by several vehicles. |
| Client → Reservation | LAZY | PERSIST | New reservations can be persisted with their client, without cascading removal. |
| Reservation → Vehicule | LAZY | None | A vehicle is an independent entity and can be associated with reservations. |
| Reservation ↔ Contrat | LAZY | ALL on Reservation | The contract is associated with its reservation. |
| Vehicule → Maintenance | LAZY | PERSIST | New maintenance records can be persisted with their vehicle, without cascading removal. |

## 3. Cascade Strategy

Cascade operations are configured according to the dependency between entities.

- `CascadeType.ALL` is used for `Contrat → Paiement` because a payment depends on its contract.
- `orphanRemoval = true` ensures that a payment removed from the contract's collection is also deleted from the database.
- `CascadeType.PERSIST` is used for `Client → Reservation` and `Vehicule → Maintenance` to persist new dependent records.
- No cascade is used for independent entities such as vehicles, employees and equipment.

## 4. Database Verification

After implementing each association, the application was restarted and the generated database schema was inspected.

The following database structures were verified:

- Foreign keys between `vehicule` and `agence`.
- Foreign keys between `employe` and `agence`.
- The `vehicle_equipment` join table and its foreign keys.
- Foreign keys between `reservation` and `client`.
- Foreign keys between `reservation` and `vehicule`.
- The one-to-one relationship between `contrat` and `reservation`.
- The foreign key between `maintenance` and `vehicule`.

All associations were successfully created and the application started without errors.