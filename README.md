# Campus Cafe Inventory Manager

A Java console program that manages up to 10 cafe products in memory. Add,
display, restock, and duplicate products, or calculate the stock value and
average price; inventory is cleared when the program exits.

## Run

Install a standard JDK, then run these commands from this folder:

```sh
javac Product.java Main.java Warmup.java
java Main
java Warmup
```

Choose a menu number and follow the prompts. `output.txt` contains a sample
session covering all menu options and an invalid product.

## Questions

### What did you predict for Warmup.java, and what did it actually print?

An example prediction is `7 5.0 130` followed by `Two`; replace this with your
own prediction if it was different. The actual output is `7 5.0 -126`, then
`Two` and `Three` on separate lines: casting 130 to a signed byte wraps it to
-126, and the missing `break` causes the switch to fall through.

### What is the difference between static `totalProducts` and instance `name`?

`totalProducts` belongs to the `Product` class and is shared by all products;
each constructor increments that one counter. Each product has its own `name`
field, so assigning a new name to one product does not rename the others.

### What does the copy constructor do, and why does changing `p2.name` not change `p1.name`?

The copy constructor creates a separate `Product`, copies the name, price and
quantity from the original, and increments `totalProducts`. Reassigning
`p2.name` changes only the new object's field; strings are immutable, and
`p1.name` still refers to its original string.

### Why is `(int) average` required, and what happens to the decimal part?

Converting a `double` to an `int` is a narrowing conversion that can lose
information, so Java requires an explicit cast. The cast discards the decimal
part toward zero (which is rounding down for the positive prices used here);
values outside the `int` range are clamped to its limits.
