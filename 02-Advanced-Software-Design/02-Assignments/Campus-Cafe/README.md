# Campus Cafe Ordering System

Console application for the Advanced Software Design project. A customer orders drinks and food with extras, chooses a discount and pays. The staff move the order to pickup.

## Requirements

- JDK 11 or newer (`java -version` and `javac -version` should both work)
- Nothing else. JUnit is included in `lib/` and is used only by the tests.

## Build and run

| | Windows | Linux / macOS |
|---|---|---|
| Run (builds the first time) | `run.bat` | `sh run.sh` |
| Build again after a change | `build.bat` | `sh build.sh` |
| Run the tests | `test.bat` | `sh test.sh` |

Without the scripts, from this folder:

```
javac -encoding UTF-8 -sourcepath src -d out src/cafe/Main.java
java -cp out cafe.Main
```

## A quick tour (about two minutes)

1. Choose **1**, type a name, then add item **1** (Espresso) with extras **1, 2, 3** and **0** when done. The price grows from 5.00 to 9.50.
2. Choose **3** to pick a discount. Choose it again and pick another one: the total changes.
3. Choose **4**, then **2** for a card. `1234123412340000` is refused and `4111111111111111` is accepted. These are invented test numbers, no real payment happens.
4. Back in the main menu, choose **3** to move the order to the next step, and **2** to read the customer messages.
5. Choose **4** to see the takings and the stock.

## Where the patterns are

| Pattern | Package | Main classes |
|---|---|---|
| Strategy | `cafe.strategy` | `DiscountStrategy`, `StudentDiscount`, `DrinkBundleDiscount` |
| Observer | `cafe.observer`, `cafe.order` | `Subject`, `Observer`, `Order`, `KitchenScreen` |
| Decorator | `cafe.decorator` | `MenuItem`, `ExtraDecorator`, `Milk`, `Syrup` |
| Singleton | `cafe.singleton` | `OrderNumberSequence` |
| Adapter | `cafe.payment`, `cafe.vendor` | `PaymentProcessor`, `QuickPayAdapter`, `QuickPayGateway` |
| Facade | `cafe.facade` | `CheckoutFacade` |

The reasons behind each choice are in `docs/Design-Report.pdf`. Test results are in `docs/Test-Report.pdf`.
