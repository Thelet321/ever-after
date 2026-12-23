/**
 * The project's overall bean model: Spring scans the codebase at startup and creates exactly ONE
 * instance (singleton) of every class annotated with @Service, @Repository (and every interface
 * extending JpaRepository), @Component and @Controller - all before a single user has opened the app.
 * These are "worker" objects: they hold behavior/methods, not data, so one instance of each is enough
 * for the lifetime of the whole running application. We never write "new" for any of them ourselves
 * (e.g. never "new GuestService(...)") - Spring creates and wires them automatically, injecting each
 * one's dependencies (like a Repository) into its constructor.
 *
 * This is completely different from @Entity classes (Guest, Vendor, WeddingEvent...). Those are plain
 * data objects, not managed by Spring as singletons - we create a fresh one with "new" ourselves every
 * time we need one (e.g. "new Guest()" for every new guest a user adds), exactly like any regular Java
 * object.
 */
package com.theeverafter;
