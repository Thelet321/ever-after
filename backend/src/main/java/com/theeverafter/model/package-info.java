/**
 * The Entity layer - one class per database table, each annotated with @Entity so Hibernate maps it
 * to a real table (its name set by @Table). Each field becomes a column; @Id marks the primary key,
 * @ManyToOne/@JoinColumn describe a foreign key to another entity.
 *
 * The Lombok annotations (@Getter, @Setter, @NoArgsConstructor, @AllArgsConstructor) generate the
 * getters, setters and constructors automatically - nothing is hand-written here beyond the fields
 * themselves, so there is nothing at the "function" level to comment on in this package.
 *
 * Each class below only carries a short comment noting what real-world thing it represents and
 * anything non-obvious about its relationships - the general explanation above isn't repeated per file.
 */
package com.theeverafter.model;
