# Campus Cafe Inventory Manager

This is a simple Java console program for managing a campus cafe's inventory.
It can store up to 10 products and lets the user add, display, restock, and
duplicate them. It also calculates the total stock value and average price.
The inventory is kept in memory, so it resets when the program exits.

## How to run

The `src` folder contains the Java source files. The `build` folder holds the
compiled `.class` files and is created when you compile the project.

With a JDK installed, open a terminal in the `cafe_inventory` folder and run:

```sh
javac -d build src/Product.java src/Main.java src/Warmup.java
java -cp build Main
java -cp build Warmup
```

Choose a menu option and follow the prompts. I saved a full test session in
`output.txt`; it covers every menu option and includes an invalid product.
The `build` folder is generated and does not need to be uploaded; compile the
source files again using the command above whenever needed.

## Warmup: predicted and actual output

Before running `Warmup.java`, I predicted:

```text
7 5.0 130
Two
```

The actual output was:

```text
7 5.0 -126
Two
Three
```

I thought the number would stay as `130` and only `Two` would print. The number
becomes `-126` because a byte can only hold numbers from -128 to 127, and
`Three` also prints because there is no `break` after case 2.

## Questions

### What is the difference between static `totalProducts` and instance `name`?

`totalProducts` is shared by all products and counts how many were created.
Each product has its own `name`, so changing one name does not change the others.

### What does the copy constructor do, and why does changing `p2.name` not change `p1.name`?

The copy constructor makes a new product with the same details as the original
and increases `totalProducts`. Changing `p2.name` does not change `p1.name`
because they are separate products.

### Why is `(int) average` required, and what happens to the decimal part?

Java requires `(int)` because changing a `double` to an `int` can lose
information. It removes the decimal part, so a positive average like `12.75`
becomes `12`; numbers outside the `int` range are limited to its bounds.
