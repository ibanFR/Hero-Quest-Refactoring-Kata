# Session prompts

User prompts from this session, verbatim and in order.

---

## 1

notice that in this codebase enemyName and enemyPower are appearing consistently together. The same goes for various player values, as well as item values. These are all examples of the data clumps code smell. To resolve this code smell please introduce these three classes and refactor the code to use them appropriately. Make sure to change the signature of all relevant methods.

## 2

look at the selected lines and notice that values are still set after class creation from the outside. Can you create a constructor that receives the values as parameters and use those instead.

> Attached IDE selection — `java/src/test/java/codingdojo/HeroQuestAcceptanceTest.java` lines 12-22:
>
> ```java
> QuestData questData = new QuestData();
>         questData.player.name = "Conan";
>         questData.player.health = 100;
>         questData.player.strength = 7;
>         questData.player.magic = 15;
>         questData.player.craftingSkill = 12;
>         questData.item.name = "Healing Potion";
>         questData.item.kind = "Health";
>         questData.item.power = 20;
>         questData.enemy.name = "Goblin Warlord";
>         questData.enemy.power = 12;
> ```

## 3

please reorganize the code into the new classes so that you get high cohesion between data and methods

## 4

commit

## 5

please create a skill from what we did in the session. a good skill is short, concise, step by step, and only contains information that you didn't know by yourself, but had you get instructions from me or the internet. keep it terse.

## 6

> Preceded by the `/skills` slash command.

this skill is too long. good skill is short and doesn't contain information that you didn't have to get from outside source and doesn't contain any information specific about the example that we are basing the skill on.

## 7

commit

## 8

create a new skill with this content:

```markdown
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
```

## 9

> Preceded by the `/skills` slash command. Sent four times in a row.

can you write all my prompts in this session to /harness/prompts.md?
