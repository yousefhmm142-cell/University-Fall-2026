## Decorating Objects

I used to think real men subclassed everything. That was until I learned the power of extension at runtime, rather than at compile time. Now look at me!

## Just call this chapter “Design Eye for the Inheritance Guy.”

We’ll re-examine the typical overuse of inheritance and you’ll learn how to decorate

your classes at runtime using a form of object composition. Why? Once you know the

techniques of decorating, you’ll be able to give your (or someone else’s) objects new

responsibilities without making any code changes to the underlying classes.


## Welcome to Starbuzz Coffee

Starbuzz Coffee has made a name for itself as the fastest- growing coffee shop around. If you’ve seen one on your local corner, look across the street; you’ll see another one.

Because they’ve grown so quickly, they’re scrambling to update their ordering systems to match their beverage offerings.

When they first went into business they designed their classes like this...


In addition to your coffee, you can also ask for several condiments like steamed milk, soy, and mocha (otherwise known as chocolate), and have it all topped off with whipped milk. Starbuzz charges a bit for each condiment, so they really need to get them built into their order system.

Here’s their first attempt...


It’s pretty obvious that Starbuzz has created a maintenance nightmare for themselves. What happens when the price of milk goes up? What do they do when they add a new caramel topping?

Thinking beyond the maintenance problem, which of the design principles that we’ve covered so far are they violating?

Hint: they’re violating two of them in a big way!

This is stupid; why

do we need all these classes? Can’t we just use instance variables and inheritance in the superclass to keep track of the condiments?

Well, let’s give it a try. Let’s start with the Beverage base class and add instance variables to represent whether or not each beverage has milk, soy, mocha, and whip...

New boolean values for each condiment.

Now we’ll implement cost() in Beverage (instead of keeping it abstract), so that it can calculate the costs associated with the condiments for a particular beverage instance. Subclasses will still override cost(), but they will also invoke the super version so that they can calculate the total cost of the basic beverage plus the costs of the added condiments.

These get and set the boolean values for the condiments.


See, five classes total. This is definitely the way to go.

I’m not so sure; I can see some potential problems with this approach by thinking about how the design might need to change in the future.

What requirements or other factors might change that will impact this design?

Price changes for condiments will force us to alter existing code.

New condiments will force us to add new methods and alter the cost method in the superclass.

As we saw in Chapter 1, this is a very bad idea!

We may have new beverages. For some of these beverages (iced tea?), the condiments may not be appropriate, yet the Tea subclass will still inherit methods like hasWhip().

What if a customer wants a double mocha?

Your turn:


## Guru and Student...

Guru: It has been some time since our last meeting. Have you been deep in meditation on inheritance?

Student: Yes, Guru. While inheritance is powerful, I have learned that it doesn’t always lead to the most flexible or

maintainable designs.

Guru: Ah yes, you have made some progress. So, tell me, my student, how then will you achieve reuse if not through inheritance?

Student: Guru, I have learned there are ways of “inheriting” behavior at runtime through composition and delegation.

Guru: Please, go on...

Student: When I inherit behavior by subclassing, that behavior is set statically at compile time. In addition, all subclasses must inherit the same behavior. If, however, I can extend an object’s behavior through composition, then I can do this dynamically at runtime.

Guru: Very good; you are beginning to see the power of composition.

Student: Yes, it is possible for me to add multiple new responsibilities to objects through this technique, including responsibilities that were not even thought of by the designer of the superclass. And I don’t have to touch their code!

Guru: What have you learned about the effect of composition on maintaining your code?

Student: Well, that is what I was getting at. By dynamically composing objects, I can add new functionality by writing new code rather than altering existing code. Because I’m not changing existing code, the chances of introducing bugs or causing unintended side effects in pre-existing code are much reduced.

Guru: Very good. Enough for today. I would like for you to go and meditate further on this topic... Remember, code should be closed (to change) like the lotus flower in the evening, yet open (to extension) like the lotus flower in the morning.


## The Open-Closed Principle

## We're on to one of the most important design principles:

## Design Principle

Classes should be open for extension, but closed for modification.

Come on in; we’re

open. Feel free to extend our

classes with any new behavior you like. If your

needs or requirements change (and we know they will), just go ahead and make your own extensions.

Sorry, we’re closed.

That’s right, we spent a lot of time getting this code correct and bug free, so we can’t let you alter the existing code. It must remain closed to modification. If you don’t like it, you can speak to the manager.

Our goal is to allow classes to be easily extended to incorporate new behavior without modifying existing code. What do we get if we accomplish this? Designs that are resilient to change and flexible enough to take on new functionality to meet changing requirements.


## Q: Open for extension and closed for modification? That sounds very contradictory. How can a design be both?

A: That’s a very good question. It certainly sounds contradictory at first. After all, the less modifiable something is, the harder it is to extend, right?

As it turns out, though, there are some clever OO techniques for allowing systems underlying code. Think about the Observer to be extended, even if we can’t change the Pattern (in Chapter 2)...by adding new any time, without adding code to the Subject. Observers, we can extend the Subject at You’ll see quite a few more ways of extending behavior with other OO design techniques.

## Q: Okay, I understand Observer, but how do I generally design something to be extensible yet closed for modification?

A: Many of the patterns give us time-tested designs that protect your code from being In this chapter you’ll see a good example of modified by supplying a means of extension. using the Decorator Pattern to follow the Open-

Closed Principle. Q: How can I make every part of my design follow the Open-Closed Principle?

A: Usually, you can’t. Making OO design flexible and open to extension without modifying existing code takes time and effort. In every part of our designs (and it would probably general, we don’t have the luxury of tying down be wasteful). Following the Open-Closed Principle usually introduces new levels of abstraction, which adds complexity to our code. You want to concentrate on those areas that are most likely to change in your designs and apply the principles there.

## Q: How do I know which areas of change are more important?

A: That is partly a matter of experience in designing OO systems and also a matter of knowing the domain you are working in. Looking at other examples will help you learn to identify areas of change in your own designs.

While it may seem like a contradiction, there are techniques for allowing code to be extended without direct modification.

Be careful when choosing the areas of code that need to be extended; applying the Open-Closed Principle EVERYWHERE is wasteful and unnecessary, and can lead to complex, hard-to-understand code.


Okay, enough of the

“Object-Oriented Design Club.” We

have real problems here! Remember us?

Starbuzz Coffee? Do you think you could use

some of those design principles to actually

## Meet the Decorator Pattern

Okay, we’ve seen that representing our beverage and condiments with inheritance has not worked out very well—we get class explosions and rigid designs, or we add functionality to the base class that isn’t appropriate for

some of the subclasses.

So, here’s what we’ll do instead: we’ll start with a beverage and “decorate”

it with the condiments at runtime. For example, if the customer wants a Dark Roast with Mocha and Whip, then we’ll:

- 1 Start with a DarkRoast object.

- 2 Decorate it with a Mocha object.

- 3 Decorate it with a Whip object.

- 4 Call the cost() method and rely on delegation to add up the condiment costs.

Okay, but how do you “decorate” an object, and how does delegation come into this? A hint: think of decorator objects as “wrappers.” Let’s see how this works...

help us?


## Constructing a drink order with Decorators

- 2 The customer wants Mocha, so we create a Mocha object and wrap it around the DarkRoast.

The Mocha object is a decorator. Its

type mirrors the object it is decorating—

in this case, a Beverage. (By “mirror,”

we mean it is the same type.)

So, Mocha has a cost() method too,

and through polymorphism we can treat

any Beverage wrapped in Mocha as

a Beverage, too (because Mocha is a

subtype of Beverage).

- 3 The customer also wants Whip, so we create a Whip decorator and wrap Mocha with it.

Whip is a decorator, so it also mirrors DarkRoast’s type and includes a cost() method.

So, a DarkRoast wrapped in Mocha and Whip is still a Beverage and we can do anything with it we can do with a DarkRoast, including call its cost() method.


- 4 Now it’s time to compute the cost for the customer. We do this by calling cost() on the outermost decorator, Whip, and Whip is going to delegate computing the cost to the objects it decorates. And so on. Let’s see how this works:

## Okay, here’s what we know about Decorators, so far...

- Decorators have the same supertype as the objects they decorate.

- You can use one or more decorators to wrap an object.

- Given that the decorator has the same supertype as the object it decorates, we can pass around a decorated object in place of the original (wrapped) object.

- The decorator adds its own behavior before and/or after delegating to the object it decorates to do the rest of the job.

- Objects can be decorated at any time, so we can decorate objects dynamically at runtime with as many decorators as we like.

## Now let’s see how this all really works by looking at the Decorator Pattern definition and writing some code.


## The Decorator Pattern defined

Let’s first take a look at the Decorator Pattern description:

The Decorator Pattern attaches additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality.

While that describes the role of the Decorator Pattern, it doesn’t give us a lot of insight into how we’d apply the pattern to our own implementation. Let’s take a look at the class diagram, which is a little more revealing (on the next page we’ll look at the same structure applied to the beverage problem).


## Decorating our Beverages

Let’s rework our Starbuzz beverages using the Decorator Pattern...

Before going further, think about how you’d implement the cost() method of the coffees and the condiments. Also think about how you’d implement the getDescription() method of the condiments.


## Cubicle Conversation

## Some confusion over Inheritance versus Composition

Okay, I’m a little confused...I thought we weren’t going to use inheritance in this pattern? I thought we were going to rely on composition

instead?

Sue: What do you mean?

Mary: Look at the class diagram. The CondimentDecorator is extending the Beverage class. That’s inheritance, right?

Sue: True. I think the point is that it’s vital that the decorators have the same type as the objects they are going to decorate. So here we’re using inheritance to achieve the type matching, but we aren’t using inheritance to get behavior.

Mary: Okay, I can see how decorators need the same “interface” as the components they wrap because they need to stand in place of the component. But where does the behavior come in?

Sue: When we compose a decorator with a component, we are adding new behavior. We are acquiring new behavior not by inheriting it from a superclass, but by composing objects together.

Mary: Okay, so we’re subclassing the abstract class Beverage in order to have the correct type, not to inherit its behavior. The behavior comes in through the composition of decorators with the base components as well as other decorators.

Sue: That’s right.

Mary: Oh, I get it! And because we are using object composition, we get a whole lot more flexibility about how to mix and match condiments and beverages. Very slick.

Sue: Yes, if we rely on inheritance, then our behavior can only be determined statically at compile time. In other words, we get only whatever behavior the superclass gives us or that we override. With composition, we can mix and match decorators any way we like...at runtime.

Mary: I get it—we can implement new decorators at any time to add new behavior. If we relied on inheritance, we’d have to go in and change existing code anytime we wanted new behavior.

Sue: Exactly.

Mary: I just have one more question: if all we need to inherit is the type of the component, how come we didn’t use an interface instead of an abstract class for the Beverage class?

Sue: Well, remember, when we got this code, Starbuzz already had an abstract Beverage class. Traditionally the Decorator Pattern does specify an abstract component, but in Java, obviously, we could use an interface. But we always try to avoid altering existing code, so don’t “fix” it if the abstract class will work just fine.


## Writing the Starbuzz code

It’s time to whip this design into some real code.

Let’s start with the Beverage class, which doesn’t need to change from Starbuzz’s original design.

Let’s take a look:

## Beverage is simple enough. Let’s implement the abstract class for the Condiments (the Decorator) as well:


## Coding beverages

Now that we’ve got our base classes out of the way, let’s implement some beverages. We’ll start with Espresso. Remember, we need to set a description for the specific beverage and also implement the cost() method.

public class Espresso extends Beverage {

To take care of the description, we set

public Espresso() {

this in the constructor for the class.

description = "Espresso";

Remember, the description instance

}

variable is inherited from Beverage.

public double cost() {

return 1.99;

Finally, we need to compute the cost of an Espresso. We don’t

need to worry about adding in condiments in this class, we just

}

}

need to return the price of an Espresso: \$1.99.

public class HouseBlend extends Beverage {

public HouseBlend() {

description = "House Blend Coffee";

}

public double cost() {

return .89;

Okay, here’s another Beverage. All we

}

do is set the appropriate description,

}

“House Blend Coffee,” and then return

the correct cost: 89¢.

You can create the other two Beverage classses (DarkRoast and Decaf) in exactly the same way.


## Coding condiments

If you look back at the Decorator Pattern class diagram, you’ll see we’ve now written our abstract component (Beverage), we have our concrete components (HouseBlend), and we have our abstract decorator (CondimentDecorator). Now it’s time to implement the concrete decorators. Here’s Mocha:

On the next page we’ll actually instantiate the beverage and wrap it with all its condiments (decorators), but first...

Write and compile the code for the other Soy and Whip condiments. You’ll need them to finish and test the application.


## Serving some coffees

Congratulations. It’s time to sit back, order a few coffees, and marvel at the flexible design you created with the Decorator Pattern.

## Here’s some test code to make orders:

```
public class StarbuzzCoffee {
Order up an espresso, no condiments,
and print its description and cost.
public static void main(String args[]) {
Beverage beverage = new Espresso();
System.out.println(beverage.getDescription()
+ " $" + beverage.cost());
Make a DarkRoast object.
Beverage beverage2 = new DarkRoast(); Wrap it with a Mocha.
beverage2 = new Mocha(beverage2);
beverage2 = new Mocha(beverage2); Wrap it in a second Mocha.
beverage2 = new Whip(beverage2); Wrap it in a Whip.
System.out.println(beverage2.getDescription()
+ " $" + beverage2.cost());
Beverage beverage3 = new HouseBlend();
Finally, give us a HouseBlend
beverage3 = new Soy(beverage3); with Soy, Mocha, and Whip.
beverage3 = new Mocha(beverage3);
beverage3 = new Whip(beverage3);
System.out.println(beverage3.getDescription()
+ " $" + beverage3.cost());
}
} We’re going to see a much better way of creating
decorated objects when we cover the Factory and
Now, let’s get those orders in: Builder Design Patterns. Please note that the
Builder Pattern is covered in the Appendix.
```

File Edit Window Help CloudsInMyCoffee

```
% java StarbuzzCoffee
Espresso $1.99
Dark Roast Coffee, Mocha, Mocha, Whip $1.49
File Edit Window Help CloudsInMyCoffee House Blend Coffee, Soy, Mocha, Whip $1.34
%
```


## Write the cost() methods for the following classes (pseudo-Java is okay). Here’s our solution:

```
public class Beverage {
// declare instance variables for milkCost,
// soyCost, mochaCost, and whipCost, and
// getters and setters for milk, soy, mocha
// and whip.
public double cost() {
double condimentCost = 0.0;
if (hasMilk()) {
condimentCost += milkCost;
}
if (hasSoy()) {
condimentCost += soyCost;
}
if (hasMocha()) {
condimentCost += mochaCost;
}
if (hasWhip()) {
condimentCost += whipCost;
}
return condimentCost;
}
}
public class DarkRoast extends Beverage {
public DarkRoast() {
description = "Most Excellent Dark Roast";
}
public double cost() {
return 1.99 + super.cost();
}
}
```


## pencil

New barista training

- First, we call cost() on the 1 outermost decorator, Whip.

“double mocha soy latte with whip”

- 2 Whip calls cost() on Mocha.

- 3 Mocha calls cost() on another Mocha.

- 4 Next, Mocha calls cost() on Soy.

- 5 Last topping! Soy calls cost() on HouseBlend.

- the stack.6 HouseBlend’s cost() method returns .89 and pops off

- 7 Soy’s cost() method adds .15 and returns the result, then pops off the stack.

- 8 The second Mocha’s cost() method adds .20 and returns the result, then pops off the stack.

- 10 Finally, the result returns to Whip’s cost(), which adds .10, giving us a final cost of \$1.54.

- 9 The first Mocha’s cost() method adds .20 and returns the result, then pops off the stack.


Our friends at Starbuzz have introduced sizes to their menu. You can now order a coffee in tall, grande, and venti sizes (translation: small, medium, and large). Starbuzz saw this as an intrinsic part of the coffee class, so they’ve added two methods to the Beverage class: setSize() and getSize(). They’d also like for the condiments to be charged according to size, so for instance, Soy costs 10¢, 15¢, and 20¢, respectively, for tall, grande, and venti coffees.

How would you alter the decorator classes to handle this change in requirements? Here’s our solution.

```
public abstract class CondimentDecorator extends Beverage {
public Beverage beverage;
We added a method, getSize(), for
public abstract String getDescription();
the decorators that simply returns
the size of the beverage.
public Size getSize() {
return beverage.getSize();
}
}
public class Soy extends CondimentDecorator {
public Soy(Beverage beverage) {
this.beverage = beverage;
}
public String getDescription() {
return beverage.getDescription() + ", Soy";
}
Here we get the size (which
public double cost() {
propagates all the way to the
double cost = beverage.cost(); concrete beverage) and then
if (beverage.getSize() == Size.TALL) { add the appropriate cost.
cost += .10;
} else if (beverage.getSize() == Size.GRANDE) {
cost += .15;
} else if (beverage.getSize() == Size.VENTI) {
cost += .20;
}
return cost;
}
}
```
