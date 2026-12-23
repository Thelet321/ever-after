/**
 * The Controller layer - one REST controller per entity, each exposing its own base path under /api.
 *
 * A Controller's job is only to receive an HTTP request (via @GetMapping/@PostMapping/etc.,
 * @PathVariable for URL parts like {id}, @RequestBody for a JSON body) and hand it straight to the
 * matching Service method. Spring converts the returned Java object back to JSON automatically - no
 * manual parsing/serializing is written here. Every controller in this package follows the same
 * five-endpoint shape (create/getById/getAll/update/delete), so each file below only notes its own
 * base path.
 *
 * This is the top of the request flow: Controller (receives the HTTP request) -> Service (applies the
 * business rules) -> Repository (reads/writes the database). A Controller never talks to a Repository
 * directly - it only ever calls its Service.
 */
package com.theeverafter.controller;
