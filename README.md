# Java exercises

Java exercises from my Computer Engineering degree at ULPGC (University of Las Palmas de Gran Canaria). Some of the linked list ones are also in my [Python repository](https://github.com/d4vidrg07/Python).

## Contents (`projects/`)

Each folder is an independent program with its own tests.

### Concurrency

Three simulations built on monitors (`synchronized`, `wait` and `notifyAll`).

| Project | What it does |
|---|---|
| [`computing-service`](projects/concurrency/computing-service) | Clients reserve CPU time and memory; requests that can never be served are rejected. |
| [`golf-club`](projects/concurrency/golf-club) | Players share a limited number of balls and sticks. |
| [`process-monitor`](projects/concurrency/process-monitor) | Limits how many images are rescaled and resized at the same time, reserving both processes atomically to avoid deadlock. |

### Linked lists

| Project | What it does |
|---|---|
| [`browser-history`](projects/browser-history) | Browser history with a doubly linked list: visit, back, forward and revisited pages. |
| [`loan-register`](projects/loan-register) | Loan register with a singly linked list: append loans, attend returns while collecting penalties and separate overdue loans. |
| [`checkout-queue`](projects/checkout-queue) | Supermarket checkout queue (linked queue) that tracks daily sales and can split the queue. |
| [`task-list`](projects/task-list) | Task list with completion and time tracking (time spent and time left). |
| [`interest-group`](projects/interest-group) | Group of members: add, remove, membership check and union of two groups. |

### Basics

| Project | What it does |
|---|---|
| [`palindrome`](projects/palindrome) | Checks whether an integer is a palindrome without converting it to a string. |
| [`prime-numbers`](projects/prime-numbers) | Primality test and prime counter. |

### Object-oriented programming

| Project | What it does |
|---|---|
| [`string-set`](projects/string-set) | Set of strings backed by a plain array: union, intersection, difference and equality. |
| [`polynomial`](projects/polynomial) | Polynomials with integer coefficients: add, subtract, evaluate and print. |
| [`file-system`](projects/file-system) | Files and directories (composite pattern): recursive size, search by owner and sorting. |
| [`messenger`](projects/messenger) | Contacts and nested groups that receive messages, without repeated members or cycles. |
| [`org-chart`](projects/org-chart) | Company chart with people and nested sections: recursive hours, sorting and removal by name. |

## Running

Java 17 or later. To run a program that has a `main`, for example:

    cd projects/file-system
    javac -d build *.java
    java -cp build UseFileSystem

It prints each check next to the value it should have. The last lines are:

    Nodes sorted by owner and name:
    	 - file:[alice] - fileB.txt
    	 - file:[alice] - fileC.txt
    	 - file:[bob] - fileA.txt

    - total directory size (expected 38): 38

The concurrency programs start with `java -cp build Simulator`.

To compile and test every project (JUnit 5 is downloaded the first time):

    ./run-tests.sh
    ./run-tests.sh task-list        # only one project

GitHub Actions runs the same script on every pull request.

## Known issues

Each one has a disabled test that describes the expected behaviour.

- `task-list`: `taskCompleted` adds the duration of the wrong task when the position is not 0, and `getTask` fails for positions far beyond the end.
- `prime-numbers`: zero and negative numbers are reported as primes.
- `string-set`: `equals` is overridden but `hashCode` is not.

## Notes

- The exercises are mine. The tests, the stand-in classes and the CI setup of every project were prepared with the help of AI.
- `ContainerBase`, `BaseContainer`, `Client`, `Loan` and `Task` in the linked list projects, and `Tools` and `SMSTools`, are minimal stand-ins. The original helper classes were provided by the course and are not published here.
- `IsPalindrome` and `PrimeNumbers` were written for an online judge.
