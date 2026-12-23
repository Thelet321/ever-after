/**
 * The Service layer - one class per entity, holding the business logic for that entity.
 *
 * A Repository only knows how to read and write rows - it has no rules. A Service sits between the
 * Controller and the Repository and is where the rules live: what counts as valid, what to check
 * before saving, what to compute from the data (e.g. BudgetService adding up costs, or
 * SeatingAssignmentService checking a table isn't already full). Most Services here also expose plain
 * create/get/update/delete methods that just call through to their Repository with no extra rules -
 * those are the simple cases; the interesting ones are called out in each file below.
 */
package com.theeverafter.service;
