---
name: data-clump-refactoring
description: Refactor data clumps (values that always travel together) into domain classes with behaviour. Use whenever the user mentions data clumps, primitive obsession, long parameter lists, extract class, introduce parameter object, feature envy, or asks to give a procedural class cohesion.
---

* Stack replies with emoji: 🧱

Three phases, in this order, each committed separately. Stop after any one of them
and the clump is still there — "the class exists" is not the goal.

1. **Extract the class, change every signature.** All of them, not the easy ones.
   Delete multi-return holder classes: they exist only because primitives can't be
   mutated, and each holder is the same clump wearing a hat.
2. **Add a constructor.** Callers assigning fields after `new` is the clump leaking back.
3. **Move the methods in.** Each method goes where the data it *mutates* lives — not
   where its first parameter came from. Rendering functions become `toString`.

A method that writes another object's fields is not done: compute locally, delegate
the write to a method on the owner. That is what lets the fields go private.

Name the leftovers (statics, public fields) as next steps. Don't fix them unasked.
