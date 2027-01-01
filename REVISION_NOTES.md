# Java Interview Revision Notes

Personal revision notes for Java backend interviews, with PulseForge as the example for every topic.
Ticks and status for all 185 topics live in the Interview prep tracker sheet.

**Last updated:** 1 Jan 2027

## Contents

- [How to use these notes](#how-to-use-these-notes)
- [A1.1 The 4 pillars of OOP](#a11-the-4-pillars-of-oop)
- [A1.2 Abstraction vs encapsulation](#a12-abstraction-vs-encapsulation)
- [A1.3 Interface vs abstract class](#a13-interface-vs-abstract-class)
- [A1.4 Overloading vs overriding](#a14-overloading-vs-overriding)
- [A1.5 Overriding: how it works and its rules](#a15-overriding-how-it-works-and-its-rules)
- [A1.6 static, final, this, super](#a16-static-final-this-super)
- [A1.7 Composition vs inheritance](#a17-composition-vs-inheritance)
- [A1.8 SOLID principles](#a18-solid-principles)
- [A1.9 Immutable class](#a19-immutable-class)
- [A2.1 String pool, == vs equals()](#a21-string-pool--vs-equals)
- [A2.2 String vs StringBuilder vs StringBuffer](#a22-string-vs-stringbuilder-vs-stringbuffer)
- [A2.3 Java is pass-by-value (even for objects)](#a23-java-is-pass-by-value-even-for-objects)
- [A2.4 Wrapper classes, autoboxing, Integer cache](#a24-wrapper-classes-autoboxing-integer-cache)
- [A2.5 equals() and hashCode() contract](#a25-equals-and-hashcode-contract)
- [A3.1 Checked vs unchecked exceptions, Error vs Exception](#a31-checked-vs-unchecked-exceptions-error-vs-exception)
- [A3.2 try-catch-finally and try-with-resources](#a32-try-catch-finally-and-try-with-resources)
- [A3.4 Custom exceptions and A3.5 throw vs throws, exception chaining](#a34-custom-exceptions-and-a35-throw-vs-throws-exception-chaining)
- [A4.1 Collections hierarchy and A4.2 ArrayList vs LinkedList](#a41-collections-hierarchy-and-a42-arraylist-vs-linkedlist)
- [A4.5 How HashSet uses HashMap](#a45-how-hashset-uses-hashmap)
- [A4.6 TreeMap / TreeSet and A4.9 Comparable vs Comparator](#a46-treemap--treeset-and-a49-comparable-vs-comparator)
- [A4.7 LinkedHashMap and LRU cache](#a47-linkedhashmap-and-lru-cache)
- [A4.8 Fail-fast vs fail-safe iterators, ConcurrentModificationException](#a48-fail-fast-vs-fail-safe-iterators-concurrentmodificationexception)
- [A4.10 PriorityQueue and ArrayDeque](#a410-priorityqueue-and-arraydeque)
- [A4.11 Immutable collections: List.of() vs Collections.unmodifiableList()](#a411-immutable-collections-listof-vs-collectionsunmodifiablelist)
- [A4 Collections: HashMap and ConcurrentHashMap](#a4-collections-hashmap-and-concurrenthashmap)
- [A5.1 Lambdas and functional interfaces](#a51-lambdas-and-functional-interfaces)
- [A5.2 Method references](#a52-method-references)
- [A5.3 Streams: the main operations](#a53-streams-the-main-operations)
- [A5.4 Intermediate vs terminal operations](#a54-intermediate-vs-terminal-operations)
- [A5.5 map vs flatMap](#a55-map-vs-flatmap)
- [A5.6 Optional: right and wrong ways](#a56-optional-right-and-wrong-ways)
- [A5.7 Parallel streams: when they hurt](#a57-parallel-streams-when-they-hurt)
- [A5.8 record, var, text blocks, switch expressions](#a58-record-var-text-blocks-switch-expressions)
- [A5.9 Ten stream questions to write by hand](#a59-ten-stream-questions-to-write-by-hand)
- [A6.1 Thread vs Runnable vs Callable; start() vs run()](#a61-thread-vs-runnable-vs-callable-start-vs-run)
- [A6.2 Thread lifecycle states](#a62-thread-lifecycle-states)
- [A6.3 Race condition and synchronized](#a63-race-condition-and-synchronized)
- [A6.4 volatile vs synchronized](#a64-volatile-vs-synchronized)
- [A6.5 AtomicInteger and CAS](#a65-atomicinteger-and-cas)
- [A6.6 ExecutorService, thread pools, Future](#a66-executorservice-thread-pools-future)
- [A6.7 CompletableFuture](#a67-completablefuture)
- [A6.8 Deadlock: 4 conditions and prevention](#a68-deadlock-4-conditions-and-prevention)
- [A6.9 wait() / notify() vs sleep()](#a69-wait--notify-vs-sleep)
- [A6.10 ReentrantLock vs synchronized](#a610-reentrantlock-vs-synchronized)
- [A6.11 Spring @Async](#a611-spring-async)
- [A6.12 Are Spring singleton beans thread-safe?](#a612-are-spring-singleton-beans-thread-safe)
- [A7.1 JDK vs JRE vs JVM](#a71-jdk-vs-jre-vs-jvm)
- [A7.2 Heap vs stack](#a72-heap-vs-stack)
- [A7.3 Heap generations and Metaspace](#a73-heap-generations-and-metaspace)
- [A7.4 Garbage collection](#a74-garbage-collection)
- [A7.5 OutOfMemoryError vs StackOverflowError](#a75-outofmemoryerror-vs-stackoverflowerror)
- [A7.6 Class loading](#a76-class-loading)
- [A7.7 Strong, soft, weak and phantom references](#a77-strong-soft-weak-and-phantom-references)
- [B1.1 IoC and DI](#b11-ioc-and-di)
- [B1.2 Constructor vs setter vs field injection](#b12-constructor-vs-setter-vs-field-injection)
- [B1.3 @Component vs @Service vs @Repository vs @Controller](#b13-component-vs-service-vs-repository-vs-controller)
- [B1.4 @Bean vs @Component, @Configuration](#b14-bean-vs-component-configuration)
- [B1.5 Bean scopes](#b15-bean-scopes)
- [B1.6 Bean lifecycle](#b16-bean-lifecycle)
- [B1.7 @Primary and @Qualifier](#b17-primary-and-qualifier)
- [B1.8 Circular dependency](#b18-circular-dependency)
- [B1.9 AOP proxies and the self-call problem](#b19-aop-proxies-and-the-self-call-problem)
- [B2.1 Spring vs Spring Boot](#b21-spring-vs-spring-boot)
- [B2.2 @SpringBootApplication](#b22-springbootapplication)
- [B2.3 Auto-configuration](#b23-auto-configuration)
- [B2.4 Starters](#b24-starters)
- [B2.5 Properties, profiles, @Value](#b25-properties-profiles-value)
- [B2.6 Startup flow](#b26-startup-flow)
- [B2.7 Embedded Tomcat](#b27-embedded-tomcat)
- [B2.8 Actuator](#b28-actuator)
- [B3.1 REST principles, HTTP methods, idempotency](#b31-rest-principles-http-methods-idempotency)
- [B3.2 Status codes](#b32-status-codes)
- [B3.3 @PathVariable, @RequestParam, @RequestBody](#b33-pathvariable-requestparam-requestbody)
- [B3.4 ResponseEntity](#b34-responseentity)
- [B3.5 DispatcherServlet request flow](#b35-dispatcherservlet-request-flow)
- [B3.6 Bean Validation](#b36-bean-validation)
- [B3.7 @RestControllerAdvice and @ExceptionHandler](#b37-restcontrolleradvice-and-exceptionhandler)
- [B3.8 DTO vs entity](#b38-dto-vs-entity)
- [B3.9 Pagination, sorting and Specifications](#b39-pagination-sorting-and-specifications)
- [B3.10 Filter vs interceptor](#b310-filter-vs-interceptor)
- [B3.11 API versioning](#b311-api-versioning)
- [B4.1 JPA vs Hibernate vs Spring Data JPA](#b41-jpa-vs-hibernate-vs-spring-data-jpa)
- [B4.2 Entity lifecycle](#b42-entity-lifecycle)
- [B4.3 Dirty checking, save() vs saveAndFlush()](#b43-dirty-checking-save-vs-saveandflush)
- [B4.4 Relationships, owning side, mappedBy](#b44-relationships-owning-side-mappedby)
- [B4.5 Lazy vs eager, LazyInitializationException](#b45-lazy-vs-eager-lazyinitializationexception)
- [B4.6 N+1 problem](#b46-n1-problem)
- [B4.7 Derived queries, @Query, JPQL vs native SQL](#b47-derived-queries-query-jpql-vs-native-sql)
- [B4.8 ddl-auto and migrations](#b48-ddl-auto-and-migrations)
- [B4.9 Optimistic vs pessimistic locking](#b49-optimistic-vs-pessimistic-locking)
- [B4.10 open-in-view](#b410-open-in-view)
- [B5.1 ACID](#b51-acid)
- [B5.2 @Transactional: how it works and where to put it](#b52-transactional-how-it-works-and-where-to-put-it)
- [B5.3 Propagation: REQUIRED, REQUIRES_NEW](#b53-propagation-required-requires_new)
- [B5.4 Rollback rules](#b54-rollback-rules)
- [Progress log](#progress-log)

---

## How to use these notes

Every interview answer follows one formula: **What → How → Example → Why**.
Most lost marks so far came from skipping the example or the why, not from wrong facts.

| Step | What to say | Example (encapsulation) |
| --- | --- | --- |
| What | One-line definition | Hide an object's data and control access to it |
| How | The Java mechanism | `private` fields + methods that validate changes |
| Example | A real class, ideally PulseForge | `JwtService` keeps its secret key `private` |
| Why | The benefit | No outside code can put the object in a bad state |

**Status levels:** Studied → Implemented → Revised → Interview-ready.
A topic is ticked only after a correct answer with an example, and is re-checked 2–3 days later.

**Recurring weak spots (fix these first):**

- Answers stop at the definition: no example, no why.
- Repeating the teacher's sentence instead of explaining in your own words.
- Using the right idea but not the interview term (say "dynamic method dispatch", "method hiding", "fragile base class").
- Claiming code that does not exist. `Incident` has public setters and no `resolve()` method; only quote what is really in PulseForge.

---

## A1.1 The 4 pillars of OOP

OOP has four pillars: encapsulation, abstraction, inheritance and polymorphism.

| Pillar | One-line meaning | How in Java | PulseForge example |
| --- | --- | --- | --- |
| Encapsulation | Protect an object's data; change it only through controlled methods | `private` fields + validating methods | `JwtService` keeps its signing key `private`; DTO fields are `private` |
| Abstraction | Show *what* something does, hide *how* | Interfaces, abstract classes | `IncidentAnalysisService` calls `analyzer.analyze(...)` without knowing if it is Ollama, Claude or the fake |
| Inheritance | A child reuses a parent's fields and methods (IS-A) | `extends`, `implements` | `JwtAuthenticationFilter extends OncePerRequestFilter` |
| Polymorphism | Same call, different behavior depending on the object | Overloading (compile time), overriding (runtime) | `IncidentAnalyzer` has several implementations; Spring injects one |

### Encapsulation is not just private fields + getters/setters

A public setter for every field lets anyone change anything, which breaks encapsulation.
Real encapsulation means the class decides which changes are allowed.

```java
// Weak: any code can set status=RESOLVED and forget resolvedAt
incident.setStatus(IncidentStatus.RESOLVED);

// Strong: one method keeps the two fields consistent
public void resolve() {
    if (status == IncidentStatus.RESOLVED) throw new IllegalStateException("Already resolved");
    this.status = IncidentStatus.RESOLVED;
    this.resolvedAt = LocalDateTime.now();
}
```

> PulseForge's `Incident` currently uses public setters. `resolve()` above is the improved design, not existing code.
> In an interview say "I would add".

### Polymorphism: the term to use

Runtime polymorphism works through **dynamic method dispatch**: the JVM picks the overridden method from the
**actual object type** at runtime, not the reference type.

```java
Employee e = new SalesEmployee();
e.leaveDays();   // SalesEmployee's version runs
```

---

## A1.2 Abstraction vs encapsulation

Abstraction hides **how something works** (design level). Encapsulation hides **an object's data** (implementation level).
Abstraction decides what the outside world sees; encapsulation protects what is inside.

| | Abstraction | Encapsulation |
| --- | --- | --- |
| Hides | Implementation details | Internal state (fields) |
| Question it answers | What does it do? | Who can change its data? |
| Java tools | Interfaces, abstract classes | `private` fields, controlled methods |
| PulseForge | `IncidentAnalyzer` interface: caller doesn't know Ollama vs Claude | `JwtService` keeps the key `private` |

**Car analogy:** the steering wheel and pedals are the abstraction (you drive without knowing the engine).
The locked bonnet is encapsulation (you can't reach in and change the fuel mix).

**One-line answer:** "Abstraction hides *how* through `IncidentAnalyzer`; encapsulation keeps the `JwtService` key `private` so no one can change it."

**Can a class have both?** Yes. `FakeIncidentAnalyzer` implements the `IncidentAnalyzer` abstraction and keeps its own fields private.

---

## A1.3 Interface vs abstract class

An interface is a **contract of abilities** (CAN-DO). An abstract class is a **partly built parent** (IS-A) that shares state and code.

| | Interface | Abstract class |
| --- | --- | --- |
| Relationship | CAN-DO (`Comparable`, `Runnable`) | IS-A (`Employee` → `SalesEmployee`) |
| Fields | Only `public static final` constants | Any fields, including instance state |
| Constructors | None | Yes (called with `super(...)`) |
| Methods | Abstract, `default`, `static`, `private` (Java 9+) | Abstract and normal methods |
| Multiple? | A class can implement many | A class can extend only one |
| Use when | Unrelated classes share a behavior; loose coupling | Related classes share code and state |

**PulseForge:** `IncidentAnalyzer` is an interface. Ollama, Claude and Fake analyzers are unrelated implementations,
and the service depends only on the contract (loose coupling).

### Template Method pattern (where abstract classes shine)

The parent fixes the steps; children fill in one step. Abstraction is the idea; Template Method is one *pattern* built with an abstract class.

```java
abstract class ReportGenerator {
    public final String generate() {   // fixed algorithm
        return header() + body() + footer();
    }
    String header() { return "PulseForge Report\n"; }
    abstract String body();            // each child decides
    String footer() { return "\n-- end --"; }
}
```

### Java 8+ additions

- **`default` methods** add a new method to an interface without breaking every class that already implements it.
- **`static` methods** are helpers that belong to the interface itself.
- **`private` methods** (Java 9) share code between default methods.

### Diamond problem

If a class implements two interfaces with the same `default` method, it **must override** it, or the code does not compile.

```java
class C implements A, B {
    @Override
    public void hello() { A.super.hello(); }
}
```

**Functional interface:** exactly one abstract method (`Runnable`, `Comparator`), so it can be written as a lambda.

**Missing last time:** constructors/state in abstract classes, and single vs multiple inheritance.

---

## A1.4 Overloading vs overriding

Overloading is **same name, different parameters**, decided at compile time.
Overriding is **a child replacing a parent's method with the same signature**, decided at runtime.

| | Overloading | Overriding |
| --- | --- | --- |
| Where | Same class (or inherited) | Parent → child |
| Signature | Must differ in parameters (count, type or order) | Must be the same |
| Return type | Can differ, but **alone is not enough** | Same or a subtype (covariant) |
| Decided | Compile time (static binding) | Runtime (dynamic method dispatch) |
| Polymorphism type | Compile-time | Runtime |

```java
int add(int a, int b)            { return a + b; }
int add(int a, int b, int c)     { return a + b + c; }
// double add(int a, int b)      won't compile: only the return type differs
```

**Why return type alone fails:** for the call `add(1, 2)`, the compiler could not tell which method you mean.

**Real example (Accenture work):** the same feature was needed with one extra parameter, so a second method with the same name and an extra parameter was added.

---

## A1.5 Overriding: how it works and its rules

The **object type** (not the reference type) decides which version runs, at runtime: **dynamic method dispatch**.

```java
class Employee {
    int leaveDays() { return 20; }
}
class SalesEmployee extends Employee {
    @Override
    int leaveDays() { return super.leaveDays() + 5; }   // 25
}

Employee e = new SalesEmployee();
e.leaveDays();   // 25: object is SalesEmployee
```

| Rule | Allowed | Not allowed | Why |
| --- | --- | --- | --- |
| Access | Same or wider (`protected` → `public`) | Narrower (`public` → `protected`) | Code using the parent reference must still be able to call it |
| Return type | Same or a subtype (covariant) | An unrelated type | Callers expect the parent's type |
| Checked exceptions | Same, narrower, or none | New or broader checked exceptions | Callers only catch what the parent declared |
| `static` methods | Redeclaring = **method hiding** | Cannot be overridden | Static belongs to the class; chosen by reference type at compile time |
| `final` / `private` methods | — | Cannot be overridden | `final` locks it; `private` is not visible to the child |

### Why always write `@Override`

Without `@Override`, a typo like `leaveday()` **compiles silently** and creates a new method. The parent's version keeps running.
With `@Override`, the compiler reports an error immediately.

**Mistake recorded:** said a misspelled method without `@Override` gives an error. Wrong: it compiles; only `@Override` catches it.

---

## A1.6 static, final, this, super

| Keyword | Think of it as | Meaning | PulseForge example |
| --- | --- | --- | --- |
| `static` | The classroom whiteboard | One shared copy; belongs to the class | `IncidentPrompts.SYSTEM_PROMPT`, `IncidentPrompts.userPrompt(...)` |
| `final` | A laminated address card | Locked after it is set | `private final IncidentRepository incidentRepository;` |
| `this` | "Me" | The current object's field or constructor | `this.incidentRepository = incidentRepository;` |
| `super` | "My parent" | Parent's constructor or method | `super(name)`, `super.leaveDays()` |

### static

When you call `Student.printName()` there is **no object**, so Java cannot know whose `name` to use, and it refuses to compile.
The reverse works: instance methods can use static members.

### final

| On a | Locks |
| --- | --- |
| Variable | Its value; assigned only once |
| Method | Cannot be overridden |
| Class | Cannot be extended (`String`; records are final) |

**Trap: a final reference is not an immutable object.**

```java
final List<String> tags = new ArrayList<>();
tags.add("urgent");        // compiles: the list's contents change
tags = new ArrayList<>();  // error: the reference can't point elsewhere
```

**Why `private final` for dependencies in PulseForge services:**

1. **Can't be replaced:** no code can reassign it (for example to `null`) after construction.
2. **Must be set:** Java forces a `final` field to be assigned in the constructor, so the service can never exist without its repository.
3. Bonus: `final` fields are safely visible to all threads, which matters because Spring beans are shared by every request.

### this and super

- `this.field` separates the field from a parameter with the same name; `this(...)` calls another constructor of the same class.
- `super(...)` builds the parent part first; `super.method()` calls the parent's version.
- `this(...)` or `super(...)` must be the **first line** of a constructor, and only one of them.

**If you don't write `super(...)`**, Java inserts `super();`. If the parent has **no no-argument constructor**,
that call fails with a **compile error**, so you must write `super(name)` yourself.

**Missing last time:** reason 2 for `private final`, and the no-arg constructor compile error.

---

## A1.7 Composition vs inheritance

Inheritance is **IS-A** (`extends`). Composition is **HAS-A** (a class holds another object as a field and uses it).
Prefer composition unless it is a true, permanent IS-A and the parent was designed to be extended.

```java
@Service
public class IncidentService {
    private final IncidentRepository incidentRepository;   // HAS-A
    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }
}
```

| Reason to prefer composition | PulseForge example |
| --- | --- |
| Loose coupling: parent changes don't break children (avoids the **fragile base class** problem) | Service depends on the `IncidentRepository` interface, not its code |
| Not limited to one parent | `IncidentService` has a repository, a mapper and an event publisher |
| Parts can be swapped without changing the class | `IncidentAnalysisService` has an `IncidentAnalyzer`: Ollama, Claude or Fake via `app.ai.provider` |
| Easy to test: pass a mock in | `IncidentServiceTest` passes a Mockito mock repository |

**Classic trap:** `class Stack extends ArrayList` inherits `add(index, x)` and `remove(0)`, so anyone can break the stack's rules.
Java's own `java.util.Stack extends Vector` has this flaw. Fix: hold an `ArrayDeque` inside and expose only `push`, `pop`, `peek`.

**When inheritance is right:** `JwtAuthenticationFilter extends OncePerRequestFilter`. It is a true IS-A (it *is* a filter),
and Spring designed the parent to be extended: you only fill in `doFilterInternal()`.

**Rule of thumb:** is it really a kind of X, or does it just use X? Uses X → composition.

**Missing last time:** say "it is a true IS-A" in your own words, and name the fragile base class problem.

---

## A1.8 SOLID principles

Five rules that keep code easy to change. PulseForge follows all five; use it as the example for every letter.

| Letter | Name | One line | PulseForge |
| --- | --- | --- | --- |
| S | Single Responsibility | One class, one reason to change | Controller (HTTP) / Service (rules) / Repository (DB) / Mapper (DTO) |
| O | Open/Closed | Add new code, don't edit working code | New AI provider = new `IncidentAnalyzer` class; service untouched |
| L | Liskov Substitution | A child can replace its parent without breaking callers | Ollama, Claude and Fake analyzers all behave as `IncidentAnalyzer` promises |
| I | Interface Segregation | Small focused interfaces, not fat ones | `IncidentAnalyzer` has one method |
| D | Dependency Inversion | Depend on interfaces, not concrete classes | Service holds `IncidentAnalyzer`, not `OllamaIncidentAnalyzer` |

**S:** merging controller, service, repository and mapper into one class means one edit puts every other feature at risk.

**O, why `if/else` is bad:**

```java
AiAnalysisResult analyze(String provider, Incident i) {
    if (provider.equals("ollama"))      { ... }
    else if (provider.equals("claude")) { ... }
    // a new provider = edit this method again
}
```

Every new provider means editing a method that already works, which risks breaking Ollama and Claude, and the method keeps growing.
PulseForge's way: write `OpenAiIncidentAnalyzer implements IncidentAnalyzer`; `IncidentAnalysisService` does not change.

**L, square/rectangle:**

```java
Rectangle r = new Square();
r.setWidth(5); r.setHeight(4);
r.area();   // expected 20, got 16
```

Square changes the height when you set the width, so code written for Rectangle gets 16 instead of 20.
**So Square can't safely replace Rectangle: that is the Liskov violation.** A child throwing `UnsupportedOperationException` is another LSP smell.

**I, fat interface:** `Worker { code(); test(); manageTeam(); }` forces an `Intern` to implement `manageTeam()`. Split into `Coder`, `Tester`, `Manager`.

**D vs DI:** Dependency Inversion is the *principle*: depend on the `IncidentAnalyzer` interface.
Dependency Injection is the *technique*: Spring passes the chosen analyzer **through the constructor**, and `app.ai.provider` decides which one.

**Weak spot:** explaining why `if/else` breaks Open/Closed in your own words.

---

## A1.9 Immutable class

An immutable object cannot change after it is created. To get a different value you create a **new object**
(`s.toUpperCase()` returns a new String; `s` stays the same).

### How: 5 steps

```java
public final class IncidentSnapshot {                 // 1. final class
    private final String title;                       // 2. private final fields
    private final List<String> tags;

    public IncidentSnapshot(String title, List<String> tags) {
        this.title = title;
        this.tags = List.copyOf(tags);                 // 4. defensive copy IN (constructor)
    }

    public String getTitle() { return title; }        // 3. getters only, no setters
    public List<String> getTags() { return tags; }    // 5. safe OUT (List.copyOf is unmodifiable)

    public IncidentSnapshot withTitle(String newTitle) {   // "change" = return a NEW object
        return new IncidentSnapshot(newTitle, tags);
    }
}
```

| Step | Why |
| --- | --- |
| 1. `final` class | A subclass could add setters or override getters |
| 2. `private final` fields | Not reachable from outside; cannot be reassigned |
| 3. No setters | Nothing can change the state |
| 4. Defensive copy in the constructor | The caller still holds the original list and could change it later |
| 5. Return copies or unmodifiable views | Otherwise `getTags().add("x")` changes your object |

**The trap:** `final` locks the reference, not the object. A `final` class with `private final List` whose getter
returns the list directly is **not immutable**: the caller can add to it.

### Records (Java 16+)

A `record` is automatically final, has private final fields, no setters, and generated `equals`/`hashCode`/`toString`.
PulseForge's `AiAnalysisResult` is a record. A record does **not** copy lists for you:

```java
public record AiAnalysisResult(String summary, List<String> suggestedSteps) {
    public AiAnalysisResult {
        suggestedSteps = List.copyOf(suggestedSteps);   // compact constructor
    }
}
```

### Why use immutable objects

1. **Thread-safe for free:** race conditions need something that changes. Kafka events (records) are read safely by consumer threads.
2. **Safe HashMap keys:** the hashCode never changes, so the entry is never "lost" in the wrong bucket.
3. **Safe to share and cache:** no code can change it behind your back.

Cost: every "change" creates a new object; use `StringBuilder` for heavy string building in loops.

### Why String is immutable

1. **String pool:** one `"hello"` is shared by many variables. If one could change it, all would change.
2. **HashMap keys:** String is the most common key; immutability keeps its hashCode stable.
3. **Security:** file paths, URLs and DB usernames are Strings; they cannot be swapped after validation.

**Weak spot:** first answered "I don't know" on the benefits; forgot the HashMap-key reason.

---

## A2.1 String pool, == vs equals()

String literals live in the **String pool** (a special area inside the heap since Java 7). Identical literals share **one object**.
`new String(...)` always creates a **new object on the heap**, outside the pool.

```java
String a = "hello";              // pool
String b = "hello";              // same pool object as a
String c = new String("hello");  // new heap object

a == b        // true:  same object
a == c        // false: different objects
a.equals(c)   // true:  same characters
a == c.intern()  // true: intern() returns the pool copy
```

| | `==` | `.equals()` |
| --- | --- | --- |
| Compares | References: is it the **same object**? (values for primitives) | **Content**: same characters (String overrides it) |
| On objects without an override | Same object | Same as `==` (Object's default) |
| Use for Strings | Never | Always |

**How many objects does `new String("hello")` create?** Up to **2**: one `"hello"` in the pool (if not already there,
created when the class loads the literal) and one new object on the heap. If the literal is already in the pool, just 1.

**Safe comparison:** `"OPEN".equals(status)` cannot throw `NullPointerException` even if `status` is null.
For enums (`IncidentStatus.OPEN`), `==` is correct because each constant is a single object.

**Weak spot:** said `==` checks "type" (it checks the reference), and said `new String` makes 1 object.

---

## A2.2 String vs StringBuilder vs StringBuffer

String is immutable, so every `+` in a loop builds a **brand-new String** and copies all the old characters into it.
StringBuilder is **mutable**: it appends into one growing buffer.

```java
String s = "";
for (int i = 0; i < 10000; i++) s = s + i;   // 10,000 new objects, copying grows each time: O(n^2)

StringBuilder sb = new StringBuilder();
for (int i = 0; i < 10000; i++) sb.append(i); // one buffer: O(n)
String result = sb.toString();
```

| | String | StringBuilder | StringBuffer |
| --- | --- | --- | --- |
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | No | Yes (`synchronized` methods) |
| Speed | Slow for repeated changes | Fastest | Slower (locking cost) |
| Use when | Values that don't change; map keys | Building strings in one thread (almost always) | Legacy code; rarely needed today |

**Compile-time constants:** `"Ja" + "va"` is joined by the compiler, so it is the pool's `"Java"` (`==` true).
`z + "va"` with a normal variable is joined at runtime into a new heap object (`==` false). A `final String z = "Ja"` makes it a constant again (`==` true).

A single `a + b + c` outside a loop is fine: the compiler already optimizes it. The problem is `+` **inside a loop**.

**Weak spot:** one-word answers; say why (immutability → copies every time, locking cost for StringBuffer).

---

## A2.3 Java is pass-by-value (even for objects)

Java is **always pass-by-value**. For objects, the value that gets copied is the **reference** (the address).
The method gets its own copy of the address: it can change the object at that address, but it cannot make the caller's variable point somewhere else.

```java
static void changeName(Incident inc) { inc.setTitle("Changed"); }   // follows the copied address
static void replace(Incident inc)    { inc = new Incident();          // repoints only the COPY
                                       inc.setTitle("New"); }

Incident i = new Incident();
i.setTitle("Original");
changeName(i);  System.out.println(i.getTitle());   // Changed
replace(i);     System.out.println(i.getTitle());   // Changed (not New)
```

**Address-card analogy:** you photocopy a card with a house address and hand the copy to a friend.
They can go to the house and repaint it (`setTitle`): you see the change. If they scribble a new address on *their copy*
(`inc = new Incident()`), your card still points to the old house.

| What the method does | Caller sees it? | Why |
| --- | --- | --- |
| Changes the object (`inc.setTitle(...)`) | Yes | Both copies point to the same object |
| Reassigns the parameter (`inc = new ...`) | No | Only the method's copy of the address changes |
| Changes a primitive (`x = 5`) | No | The value itself was copied |

**Proof it isn't pass-by-reference:** a `swap(a, b)` method that swaps two object parameters does nothing to the caller's variables.

**Mistake recorded:** said the second print is "New" and that Java is pass-by-reference. Both wrong.

---

## A2.4 Wrapper classes, autoboxing, Integer cache

Every primitive has a **wrapper class** (an object version): `int` → `Integer`, `long` → `Long`, `boolean` → `Boolean`.
Collections and generics need objects (`List<Integer>`, not `List<int>`), and wrappers can be `null`.

| Term | What happens | Done by |
| --- | --- | --- |
| Autoboxing | `int` → `Integer` (`Integer a = 100;` becomes `Integer.valueOf(100)`) | The compiler, automatically |
| Unboxing | `Integer` → `int` (`int t = count;` becomes `count.intValue()`) | The compiler, automatically |

### Integer cache (-128 to 127)

`Integer.valueOf` returns **ready-made cached objects** for -128 to 127. Outside that range it creates a **new object** each time.
`==` compares references (A2.1), so:

```java
Integer a = 100,  b = 100;   a == b        // true:  same cached object
Integer c = 1000, d = 1000;  c == d        // false: two different objects
                             c.equals(d)   // true:  same value
```

`Short`, `Byte`, `Character` (0–127), `Long` and `Boolean` cache too. **Always compare wrappers with `.equals()`.**

**Real bug (PulseForge):** entity IDs are `Integer` (`private Integer id;`). Comparing two IDs with `==` works in tests with IDs 1–127, then fails in production once IDs pass 127. Use `.equals()` or `Objects.equals(a, b)`.

### Unboxing null → NullPointerException

```java
Integer count = null;
int total = count;   // compiler calls count.intValue() on null -> NullPointerException
```

Watch for this with DB columns that can be `NULL`, and with `map.get(key)` returning `null` into an `int`.

**Weak spot:** correct but one-word answers; say the mechanism (`valueOf` cache, `intValue()` on null).

---

## A2.5 equals() and hashCode() contract

Hash collections call **`hashCode()` first** to pick the bucket, then **`equals()`** only inside that bucket.
Full HashMap details are in the A4 section below.

**The contract (state these rules):**

1. If `a.equals(b)` is true, then `a.hashCode() == b.hashCode()` **must** be true.
2. Equal hashCodes do **not** mean the objects are equal (that is a collision).
3. Override **both together**, using the **same fields**.

```java
Set<Employee> set = new HashSet<>();
set.add(new Employee("a@x.com"));
set.add(new Employee("a@x.com"));
set.size();   // 2 if only equals() is overridden
```

Without `hashCode()`, each object gets `Object`'s default hash, so they land in different buckets and **`equals()` is never even called**.

```java
@Override public int hashCode() { return Objects.hash(email); }
```

**Never use a mutable field in `hashCode()`:** after you add the object and change that field, its hash changes,
HashSet looks in the wrong bucket, and `contains()` returns false for an object that is in the set.

**Weak spot:** skipped the contract rules twice; lead with the two rules.

---

## A3.1 Checked vs unchecked exceptions, Error vs Exception

**All exceptions happen at runtime.** The difference is whether the **compiler forces you to handle** them.

```
Throwable
├── Error                      (JVM-level, don't catch: OutOfMemoryError, StackOverflowError)
└── Exception                  (CHECKED: IOException, SQLException)
    └── RuntimeException       (UNCHECKED: NullPointerException, IllegalArgumentException,
                                ResourceNotFoundException, AiAnalysisException)
```

| | Checked | Unchecked |
| --- | --- | --- |
| Extends | `Exception` (not `RuntimeException`) | `RuntimeException` |
| Compiler | Forces `try/catch` or `throws` | Does not force anything |
| Usually means | Something outside your control failed (file, network) | A bug or a broken business rule |
| Examples | `IOException`, `SQLException` | `NullPointerException`, `IllegalArgumentException` |

**Error vs Exception:** an `Error` is a serious JVM problem the app can't fix (`OutOfMemoryError`, `StackOverflowError`
from endless recursion); don't catch it. An `Exception` is something the program can handle.

### PulseForge: why our exceptions are unchecked

`ResourceNotFoundException` and `AiAnalysisException` both `extend RuntimeException`.

1. **No `throws` clutter:** controller → service → repository would all need `throws ResourceNotFoundException`.
2. **One central handler:** `@RestControllerAdvice` (`GlobalExceptionHandler`) catches it and returns a 404 `ErrorResponse`, so no layer has to catch it.
3. **Transactions roll back:** Spring's `@Transactional` rolls back by default only for unchecked exceptions.
4. "Incident 999 not found" is a business rule failure the caller can't fix by retrying, which suits unchecked.

**Mistakes recorded:** said "checked = compile time" (it is *checked by* the compiler, but thrown at runtime),
and said `ResourceNotFoundException` is checked (it extends `RuntimeException`, so it is unchecked).

---

## A3.2 try-catch-finally and try-with-resources

| Block | Runs when | Used for |
| --- | --- | --- |
| `try` | Always first | Code that might throw |
| `catch` | Only if a matching exception is thrown | Handle it (log, return a fallback, rethrow) |
| `finally` | **Always**, exception or not, even after `return` | **Cleanup**: close files, DB connections, release locks |

```java
static int test() {
    try     { System.out.println("try");     return 1; }
    catch (Exception e) { System.out.println("catch"); return 2; }
    finally { System.out.println("finally"); }
}
// prints: try, finally, 1
```

`return 1` saves the value, then `finally` runs, then the method returns. Never `return` from `finally`: it overrides the try's return and swallows exceptions.
`finally` does **not** run after `System.exit()` or if the JVM crashes.

### try-with-resources (Java 7+)

Declare the resource in brackets after `try`; Java **closes it automatically** when the block ends, success or failure.
It works with any class that implements **`AutoCloseable`** (files, streams, JDBC connections).

```java
// Old way: long, easy to forget, close() can throw and hide the real error
BufferedReader br = null;
try {
    br = new BufferedReader(new FileReader("a.txt"));
    return br.readLine();
} finally {
    if (br != null) br.close();
}

// try-with-resources
try (BufferedReader br = new BufferedReader(new FileReader("a.txt"))) {
    return br.readLine();
}   // br.close() called automatically
```

Why it is better:

1. **Can't forget to close:** no resource leaks (open files, exhausted DB connection pool).
2. **Less code:** no null check, no nested try in `finally`.
3. **Keeps the real error:** if `close()` also fails, its exception is attached as **suppressed** instead of hiding the original one.
4. Several resources close in **reverse order** of opening.

In Spring, `JdbcTemplate` and JPA open and close connections for you; in plain JDBC code you would use try-with-resources.

**Mistake recorded:** thought try-with-resources is better because `finally` "runs when not needed". It is about **automatic closing**.

---

## A3.4 Custom exceptions and A3.5 throw vs throws, exception chaining

### throw vs throws

| | `throw` | `throws` |
| --- | --- | --- |
| What | Actually throws **one** exception object, now | Declares that a method **might** throw these types |
| Where | Inside a method body | In the method signature |
| Followed by | An object: `throw new X(...)` | Class names: `throws IOException, SQLException` |

```java
// throw (IncidentService)
throw new ResourceNotFoundException("Incident not found with id: " + id);

// throws
String load(Path p) throws IOException { return Files.readString(p); }
```

### Custom exceptions

Extend `RuntimeException` (unchecked, for the A3.1 reasons: no `throws` clutter, one `@RestControllerAdvice` handler,
`@Transactional` rollback). Give it a message constructor **and** a message + cause constructor:

```java
public class AiAnalysisException extends RuntimeException {
    public AiAnalysisException(String message) { super(message); }
    public AiAnalysisException(String message, Throwable cause) { super(message, cause); }
}
```

A clear name (`ResourceNotFoundException`) says what went wrong and lets the handler map it to the right HTTP status (404).

### Exception chaining

Wrapping a low-level exception in your own **without losing the original**. Pass the caught exception as the **cause**:

```java
// Bad: the original error and its stack trace are thrown away
catch (Exception e) { throw new AiAnalysisException("AI analysis failed"); }

// Good: chained. Logs show "Caused by: ConnectException: Connection refused"
catch (Exception e) { throw new AiAnalysisException("AI analysis failed", e); }
```

PulseForge already does this right in `SpringAiIncidentAnalyzer`: `throw new AiAnalysisException("Spring AI call failed: " + e.getMessage(), e);`
Without the cause, you only know *that* it failed, not *why* (Ollama down? timeout? bad JSON?).

**Weak spot:** answers were definitions without code; for chaining, name the actual problem (original exception lost).

---

## A4.1 Collections hierarchy and A4.2 ArrayList vs LinkedList

```
Iterable
└── Collection                 (single elements)
    ├── List   → ArrayList, LinkedList          ordered, duplicates allowed, index access
    ├── Set    → HashSet, LinkedHashSet, TreeSet  no duplicates
    └── Queue  → PriorityQueue, ArrayDeque (Deque), LinkedList

Map (separate: key → value pairs)  → HashMap, LinkedHashMap, TreeMap, ConcurrentHashMap
```

`Map` is **not** a `Collection`: it stores **pairs**, so methods like `add(element)` don't fit. You get collection views from it: `keySet()`, `values()`, `entrySet()`.

### ArrayList vs LinkedList

| | ArrayList | LinkedList |
| --- | --- | --- |
| Inside | A resizable **array** (grows by 1.5×) | A **doubly linked list** of nodes (value + prev + next) |
| `get(i)` | **O(1)**: jump straight to the index | **O(n)**: walk node by node |
| Add/remove at the **end** | O(1) amortized | O(1) |
| Add/remove at the **start** | **O(n)**: shift every element right | **O(1)**: relink the head |
| Add/remove in the middle | O(n) (shifting) | O(n) to walk there, then O(1) to relink |
| Memory | Compact | Extra 2 pointers per element |

**Default: ArrayList.** Most code reads far more than it inserts at the front; `get(i)` is O(1); elements sit next to each other in memory,
so the CPU cache makes it fast even for shifting. In practice ArrayList beats LinkedList almost everywhere.
Need fast add/remove at both ends (queue/stack)? Use `ArrayDeque`, not LinkedList.

**PulseForge:** JPA and `stream().toList()` return list types used for reading results, which is the ArrayList use case.

**Weak spots:** skipped the hierarchy; Big-O answer didn't say which number belonged to which operation; no "why" for ArrayList.

---

## A4.5 How HashSet uses HashMap

A **Set never stores duplicates**. Adding `"payment"` twice leaves size **1**; the second `add` returns `false`.

Inside, HashSet is a HashMap where **your element is the key** and the value is one shared dummy object:

```java
// simplified from the JDK
private transient HashMap<E, Object> map;
private static final Object PRESENT = new Object();

public boolean add(E e)        { return map.put(e, PRESENT) == null; }  // null = key was new
public boolean contains(Object o) { return map.containsKey(o); }
public boolean remove(Object o)   { return map.remove(o) == PRESENT; }
```

Map keys are unique, so the set's elements are unique for free. Duplicates are detected with **`hashCode()` then `equals()`**
(A2.5): a class used in a HashSet must override both.

| `contains(x)` | How it works | Big-O |
| --- | --- | --- |
| HashSet | `hashCode()` → jump to one bucket → `equals()` on the few items there | O(1) average |
| ArrayList | `equals()` against every element, one by one | O(n) |

**PulseForge/DSA use:** removing duplicate IDs, "have I seen this before?" checks (Two Sum, longest substring without repeats).
`LinkedHashSet` keeps insertion order; `TreeSet` keeps sorted order (O(log n)).

**Mistake recorded:** said size 2 (forgot a Set rejects duplicates); skipped the internals.

---

## A4.6 TreeMap / TreeSet and A4.9 Comparable vs Comparator

**TreeSet / TreeMap keep elements sorted** at all times. Inside they are a **red-black tree** (a self-balancing binary search tree).

| | HashSet / HashMap | TreeSet / TreeMap |
| --- | --- | --- |
| Order | None (looks random) | **Sorted** (natural order or a Comparator) |
| Inside | Array of buckets | Red-black tree |
| `add` / `contains` | O(1) average | **O(log n)**: compare and go left/right down the tree |
| Needs | `hashCode()` + `equals()` | `compareTo()` or a `Comparator` |
| Extra powers | — | `first()`, `last()`, `floor()`, `ceiling()`, `headMap()`, `subSet()` |

```java
new HashSet<>(List.of("web-app", "auth", "payment"));   // e.g. [payment, web-app, auth]
new TreeSet<>(List.of("web-app", "auth", "payment"));   // [auth, payment, web-app]
```

Use a Tree when you need sorted order or range queries ("all incidents between 10:00 and 11:00"); otherwise Hash is faster.

### Comparable vs Comparator

| | `Comparable<T>` | `Comparator<T>` |
| --- | --- | --- |
| Method | `int compareTo(T other)` | `int compare(T a, T b)` |
| Where | **Inside** the class itself (`implements Comparable`) | A **separate** object or lambda |
| How many orders | One: the **natural order** | As many as you want |
| Examples | `String` (A–Z), `Integer` (small → big), `LocalDateTime` | Sort by date, by severity, by title... |

Return value: **negative** = this comes first, **0** = equal, **positive** = other comes first.

```java
// Comparable: the class defines its own natural order
public class Employee implements Comparable<Employee> {
    public int compareTo(Employee o) { return Integer.compare(this.id, o.id); }
}

// Comparator: order chosen from outside
incidents.sort(Comparator.comparing(Incident::getStartedAt).reversed());          // newest first
incidents.sort(Comparator.comparing(Incident::getSeverity)
                         .thenComparing(Incident::getStartedAt));                 // tie-breaker
```

Use `Integer.compare(a, b)`, never `a - b`: subtraction can overflow for large values and give the wrong sign.

**Easiest way to remember: who decides the order?**

- **Comparable** = "I know how to sort myself": `String` sorts A→Z with no help. Inside the class, `compareTo(other)`, one order.
- **Comparator** = "I'll tell you how to sort them": `Incident` sorted by date, severity or title, and the class never changes. Outside, `compare(a, b)`, many orders.
- Both are **interfaces**, not methods or libraries.

**Why O(log n):** each step down a balanced tree halves what is left; 1,000,000 elements ≈ 20 levels.

**Mistakes recorded:** called Comparable/Comparator "a library / a method / predefined functions" (took 3 tries);
said TreeSet `add` is O(n) twice (it is O(log n)).

---

## A4.7 LinkedHashMap and LRU cache

`LinkedHashMap` = a HashMap plus a **doubly linked list** through all entries, so it remembers an order:
**insertion order** by default, or **access order** if you ask for it.

**LRU (Least Recently Used):** when the cache is full, remove the item **not touched for the longest time**.
**LFU (Least Frequently Used)** is different: it removes the item used the **fewest times**.

```
size 3, right end = most recent
put A, B, C   [A, B, C]
get A         [B, C, A]     A moves to the recent end
put D         [C, A, D]     full: B (least recently used) is removed
```

```java
public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LRUCache(int capacity) {
        super(16, 0.75f, true);        // true = ACCESS order: get/put moves the entry to the end
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;      // called after every put; true = drop the eldest
    }
}
```

All operations are **O(1)**: the hash part finds the key, the linked list moves/removes the entry.
`extends LinkedHashMap` is inheritance done right (A1.7): the class was designed to be extended via `removeEldestEntry`.

**Interview twist:** "build it without LinkedHashMap" (LeetCode 146) → HashMap + your own doubly linked list.

**Real use:** Redis can evict with LRU when memory is full (`maxmemory-policy allkeys-lru`). PulseForge's Redis cache
instead expires entries after 10 minutes (`spring.cache.redis.time-to-live=10m`). Caches need a limit because memory is finite.

**Weak spot:** gave "B removed" without the why (`get(A)` made A recent, so B was the oldest untouched).

---

## A4.8 Fail-fast vs fail-safe iterators, ConcurrentModificationException

Changing a list **while looping over it** with a for-each loop (except through the iterator) throws `ConcurrentModificationException`.

```java
List<String> services = new ArrayList<>(List.of("web-app", "auth", "payment"));
for (String s : services) {
    if (s.equals("web-app")) services.remove(s);   // ConcurrentModificationException
}
```

**Why (fail-fast):** every `ArrayList` keeps a counter, `modCount`, that goes up on every add/remove. The iterator saves the count when it starts
and checks it on each `next()`. If it changed, the iterator **fails fast**: it throws at once instead of silently skipping or repeating elements.

**Edge case (verified by running it):** removing `"auth"`, the **second-to-last** element, throws **nothing**. After the remove,
the size (2) equals the iterator's cursor (2), so `hasNext()` returns false and the loop ends before the check, silently skipping `"payment"`.
Fail-fast is "best effort", not guaranteed; never rely on it.

### Safe ways to remove

```java
Iterator<String> it = services.iterator();          // 1. Iterator.remove()
while (it.hasNext()) if (it.next().equals("auth")) it.remove();

services.removeIf(s -> s.equals("auth"));           // 2. removeIf (Java 8, simplest)

List<String> kept = services.stream()               // 3. build a new list
        .filter(s -> !s.equals("auth")).toList();
```

### Fail-fast vs fail-safe

| | Fail-fast | Fail-safe (weakly consistent) |
| --- | --- | --- |
| Collections | `ArrayList`, `HashMap`, `HashSet` | `CopyOnWriteArrayList`, `ConcurrentHashMap` |
| Change during loop | Throws `ConcurrentModificationException` | No exception |
| How | Checks `modCount` | Loops over a **copy** (CopyOnWrite) or tolerates changes (CHM) |
| Cost | None | CopyOnWrite copies the whole array on every write; may not see the newest changes |
| Use for | Normal single-thread code | Many threads reading, few writing (e.g. listener lists) |

**Weak spot:** skipped the why (modCount); didn't know fail-safe collections.

---

## A4.10 PriorityQueue and ArrayDeque

### PriorityQueue: always gives the smallest first

Inside it is a **binary min-heap** (an array arranged as a tree where each parent ≤ its children).
`poll()` always returns the **smallest** element, not the first added.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>(List.of(5, 1, 8, 3));
pq.poll();   // 1
pq.poll();   // 3

PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());   // largest first
PriorityQueue<Incident> bySeverity =
        new PriorityQueue<>(Comparator.comparing(Incident::getSeverity));           // any Comparator (A4.9)
```

| Operation | Big-O |
| --- | --- |
| `offer` / `add` | O(log n): bubble up |
| `poll` | O(log n): bubble down |
| `peek` | O(1): smallest is at the top |

Printing or iterating a PriorityQueue is **not** sorted; only `poll()` order is.
**DSA use:** top-K / Kth largest (heap of size K), merge K sorted lists, Dijkstra. **PulseForge idea:** process CRITICAL incidents first.

### ArrayDeque: the stack and queue to use

A resizable **circular array** with head and tail pointers: **O(1)** add/remove at both ends.

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2); stack.push(3);
stack.pop();    // 3  (LIFO: last in, first out)

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1); queue.offer(2);
queue.poll();   // 1  (FIFO: first in, first out)
```

**Why not the old `Stack` class:**

1. `Stack extends Vector`: every method is `synchronized`, so it pays locking costs even in single-thread code.
2. It inherits `get(i)`, `add(index, x)`, `remove(i)`, so anyone can break LIFO: the inheritance mistake from A1.7.
3. ArrayDeque is faster and has no such leaks. It does not allow `null` elements.

**Weak spot:** outputs without the why (min-heap; LIFO); missed the A1.7 inheritance reason.

---

## A4.11 Immutable collections: List.of() vs Collections.unmodifiableList()

| | `List.of(...)` / `List.copyOf(list)` (Java 9/10) | `Collections.unmodifiableList(list)` |
| --- | --- | --- |
| What it is | A **new, truly immutable** list | A read-only **view** over the original list |
| `add` / `remove` / `set` | `UnsupportedOperationException` | `UnsupportedOperationException` |
| Original list changes later | Not affected (it is its own copy) | **Visible through the view** |
| `null` elements | Not allowed (`NullPointerException`) | Allowed |

```java
List<String> a = List.of("web-app", "auth");
a.add("payment");                       // UnsupportedOperationException

List<String> original = new ArrayList<>(List.of("web-app", "auth"));
List<String> b = Collections.unmodifiableList(original);
original.add("payment");
System.out.println(b);                  // [web-app, auth, payment]: b is only a view
```

**For an immutable class (A1.9):** copy what the caller gives you with `List.copyOf(tags)`; use `List.of(...)` for fixed literal values.
An `unmodifiableList` is not enough, because the caller still holds the original and can change it. Same for `Set.of`, `Map.of`, `Set.copyOf`, `Map.copyOf`.

**Weak spot:** say the exception name (`UnsupportedOperationException`) and `List.copyOf` for copying.

---

## A4 Collections: HashMap and ConcurrentHashMap

HashMap stores entries in an array of **buckets**. `hashCode()` picks the bucket, `equals()` finds the exact key inside it.
Average `get`/`put` is O(1).

### How `put(key, value)` works

1. Compute `key.hashCode()`, spread its bits, and take `hash & (n - 1)` to get the bucket index.
2. Bucket empty → store a new node there.
3. Bucket not empty (a **collision**) → walk the nodes. If `equals()` matches a key, replace its value; otherwise append a node.
4. A bucket with more than 8 nodes (and table size ≥ 64) becomes a **red-black tree**: lookup drops from O(n) to O(log n).
5. When size > capacity × **load factor (0.75)**, the array **doubles** (16 → 32) and entries are redistributed (**rehashing**).

### equals and hashCode contract

- Equal objects **must** have the same hashCode.
- The same hashCode does **not** mean equal (that is a collision).
- Override `equals` without `hashCode` → two "equal" keys land in different buckets and `get` returns `null`.
- If a key is mutated after insertion, its hash changes and the entry is "lost". Use immutable keys (`String`, records).

### Thread-safe maps

| | HashMap | Hashtable | ConcurrentHashMap |
| --- | --- | --- | --- |
| Thread-safe | No | Yes | Yes |
| Locking | None | One lock for the whole map | Per bucket (CAS + `synchronized` on the bin head, Java 8+) |
| Speed under load | Fast, unsafe | Slow | Fast |
| Null keys/values | 1 null key, many null values | Not allowed | Not allowed |

`Collections.synchronizedMap(map)` wraps any map with one lock for every call, like Hashtable. You must still lock it yourself while looping over it.

**Why ConcurrentHashMap bans null:** if `get("x")` returns `null`, another thread can't tell whether `"x"` is absent or mapped to null.

**Why plain HashMap is unsafe:** two threads doing `put` at once can overwrite each other's entries, and a resize can lose data.

---

## A5.1 Lambdas and functional interfaces

A lambda is a short way to write a method without a name, so behaviour can be passed as a value.
It works only where Java expects a **functional interface**: an interface with exactly **one abstract method**
(`default` and `static` methods are allowed, because they already have a body).

| Interface | Takes → returns | Method | Example |
| --- | --- | --- | --- |
| `Predicate<T>` | T → boolean | `test` | `i -> i.getSeverity() == IncidentSeverity.CRITICAL` |
| `Function<T,R>` | T → R | `apply` | `i -> i.getTitle()` |
| `Consumer<T>` | T → nothing | `accept` | `i -> log.info(i.getTitle())` |
| `Supplier<T>` | nothing → T | `get` | `() -> new Incident()` |

**PulseForge:** `.orElseThrow(() -> new ResourceNotFoundException(...))` takes a `Supplier`, so the exception is created only if the value is missing.

**Trap:** a lambda can use only local variables that are final or **effectively final** (never reassigned), so `count++` on a local variable inside a lambda does not compile.

---

## A5.2 Method references

A shorter way to write a lambda that only calls one existing method.

| Type | Method reference | Same as this lambda |
| --- | --- | --- |
| Static method | `ResponseEntity::ok` | `x -> ResponseEntity.ok(x)` |
| Method of a specific object | `mapper::toResponse` | `s -> mapper.toResponse(s)` |
| Method of each item | `Incident::getTitle` | `i -> i.getTitle()` |
| Constructor | `ArrayList::new` | `() -> new ArrayList<>()` |

With `mapper::toResponse` the item is the **argument**; with `Incident::getTitle` the method is called **on the item**.

**Weak spot:** name which of the 4 types it is.

---

## A5.3 Streams: the main operations

**What:** a stream is a pipeline over data: **source → intermediate operations (lazy) → one terminal operation**. It never changes the source collection.

| Operation | Type | What it does |
| --- | --- | --- |
| `filter` | Intermediate | Keep the items that match a condition |
| `map` | Intermediate | Change each item into something else (1 → 1) |
| `flatMap` | Intermediate | Turn each item into a stream and flatten (1 → many) |
| `sorted`, `distinct`, `limit`, `skip` | Intermediate | Order, remove duplicates, take first n, skip first n |
| `toList`, `collect`, `count`, `reduce` | Terminal | Build a result |
| `anyMatch`, `allMatch`, `findFirst` | Terminal (short-circuit) | Stop as soon as the answer is known |

### How to choose

| The question says | Use |
| --- | --- |
| "only the ones that…" | `filter` |
| "get the names/titles of…" | `map` |
| "for each…" or "per…" | `groupingBy` |
| "how many per…" | `groupingBy` + `counting()` |
| "split into two" | `partitioningBy` |
| "highest per…" | `groupingBy` + `maxBy(...)` |
| "combine into one value" | `reduce`, or `sum()` on an `IntStream` |

### groupingBy and partitioningBy

The pattern is `groupingBy(KEY, WHAT_TO_DO_WITH_EACH_GROUP)`.

```java
// Full incidents per status (no second argument)
Map<IncidentStatus, List<Incident>> byStatus = incidents.stream()
        .collect(Collectors.groupingBy(Incident::getStatus));

// Count per severity: counting() returns Long
Map<IncidentSeverity, Long> countBySeverity = incidents.stream()
        .collect(Collectors.groupingBy(Incident::getSeverity, Collectors.counting()));

// Only the titles per severity
Map<IncidentSeverity, List<String>> titles = incidents.stream()
        .collect(Collectors.groupingBy(Incident::getSeverity,
                Collectors.mapping(Incident::getTitle, Collectors.toList())));

// Yes/no split: both keys, true and false, always exist
Map<Boolean, List<Incident>> parts = incidents.stream()
        .collect(Collectors.partitioningBy(i -> i.getStatus() == IncidentStatus.RESOLVED));
```

- `groupingBy` leaves out a key that has no items, so `get()` can return `null`.
- Filter **before** `map`: after `map(Incident::getTitle)` the severity is gone.

### reduce

Combines all items into one value: a start value, then a rule for joining two values.

```java
int total = nums.stream().reduce(0, Integer::sum);
int same  = nums.stream().mapToInt(Integer::intValue).sum();   // clearer, and avoids repeated boxing
```

**Say it in the interview:** "In PulseForge I use a stream to map entities to DTOs: `repository.findAll().stream().map(mapper::toResponse).toList()`. For counting rows per status I would use SQL `GROUP BY`, not load every row into Java."

**Common mistakes:** forgetting the terminal operation, using a stream twice, changing outside variables inside a lambda, trying to `add` to the result of `toList()` (it is unmodifiable).

**Weak spot:** fill-in-the-blanks correct, but still need to write one alone without help.

---

## A5.4 Intermediate vs terminal operations

| | Intermediate | Terminal |
| --- | --- | --- |
| Returns | Another stream | A result, or nothing |
| Runs | Lazily: waits for a terminal operation | Immediately, and starts the pipeline |
| Examples | `filter`, `map`, `sorted`, `distinct` | `toList`, `collect`, `count`, `forEach`, `findFirst` |

- No terminal operation → nothing runs, so a `println` inside `filter` prints nothing.
- Items go through the pipeline **one at a time**; `findFirst` stops as soon as it has an answer. `sorted` needs every item first.
- A stream can be used **once**; a second terminal operation throws `IllegalStateException`.

**Weak spot:** say the exception name.

---

## A5.5 map vs flatMap

**What:** `map` turns each item into **one** result. `flatMap` turns each item into a **stream**, then joins them all into one stream.

```java
List<List<String>> teams = List.of(List.of("Asha", "Ravi"), List.of("Meera"));

teams.stream().map(List::size).toList();         // [2, 1]
teams.stream().flatMap(List::stream).toList();   // [Asha, Ravi, Meera]
```

| | `map` | `flatMap` |
| --- | --- | --- |
| Each item gives | One value | A stream of 0, 1 or many values |
| Result for lists inside a list | Still nested | One flat list |
| Use when | Changing each item | Each item **contains a collection** |

**On Optional too:** if the function already returns an `Optional`, `map` gives `Optional<Optional<T>>`; `flatMap` gives `Optional<T>`.

**Say it in the interview:** "All items from all orders in one list is `flatMap`, because each order contains a list. With `map` I would get a list of lists."

---

## A5.6 Optional: right and wrong ways

**What:** a box that holds one value or nothing. **Why:** the return type itself warns the caller that the value may be missing, so there are fewer `NullPointerException`s.

| Method | If the box is empty |
| --- | --- |
| `orElse(x)` | Returns `x`. `x` is **always** evaluated, even when a value is present |
| `orElseGet(() -> x)` | Runs the lambda, **only** when empty |
| `orElseThrow(() -> ex)` | Throws your exception |
| `map(...)`, `filter(...)` | Stays empty, no error |
| `ifPresent(...)` | Does nothing |

```java
// MonitoredServiceController: found → 200, empty → 404
return service.getServiceById(id)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.notFound().build());
```

**orElse trap:** `findByEmail(email).orElse(createGuest())` runs `createGuest()` even when the user is found, because Java evaluates method arguments first. If it saves to the database, that is a real bug. Use `orElseGet(() -> createGuest())`.

| Wrong | Why | Right |
| --- | --- | --- |
| `findById(id).get()` | Throws `NoSuchElementException` with no useful message | `orElseThrow(() -> new ResourceNotFoundException(...))` |
| `Optional.of(value)` when it may be null | `NullPointerException` | `Optional.ofNullable(value)` |
| `Optional` as a field or parameter | Not `Serializable`; adds a third state (null, empty, present) | Use it for return types |
| Returning `null` from an `Optional` method | Breaks the whole point | `Optional.empty()` |
| `Optional<List<T>>` | Two ways to say "nothing" | Return an empty list |

---

## A5.7 Parallel streams: when they hurt

**What:** `parallelStream()` splits the data into chunks and processes them on several threads.
**How:** by default all parallel streams in the app share one pool, the **common ForkJoinPool** (about one thread per CPU core).

**When they hurt:**

1. **Small data:** splitting and joining costs more than the work.
2. **Blocking work (DB, HTTP):** it blocks the shared pool, so other parallel streams in the app slow down too.
3. **Shared mutable state:** `list.parallelStream().forEach(result::add)` on an `ArrayList` loses items or throws. Use `collect` or `toList`.
4. **Sources that split badly:** `LinkedList` is poor; `ArrayList`, arrays and ranges are good.
5. **Order:** `forEach` does not keep order; `forEachOrdered` does but loses speed.

**When they help:** a lot of data, CPU-heavy work, independent items, easy to split. **Measure before and after.**

**Say it in the interview:** "I would not use one in a PulseForge request. A web server already handles many requests in parallel, and the slow part is the database, not the CPU."

---

## A5.8 record, var, text blocks, switch expressions

### record (Java 16)

**What:** a short class for immutable data. The compiler writes the constructor, accessors, `equals`, `hashCode` and `toString`.

```java
public record Range(int start, int end) {
    public Range {                                   // compact constructor: validation
        if (start > end) throw new IllegalArgumentException("start > end");
    }
}
```

- Accessors are `start()`, not `getStart()`.
- A record is implicitly `final` and can't extend a class, but it can implement interfaces.
- It is **shallowly** immutable: a `List` field can still be changed unless you use `List.copyOf` in the constructor.
- **Can't be a JPA entity:** Hibernate needs a no-arg constructor and fields it can change. Good for DTOs, events and map keys.
- **PulseForge:** `PageResponse<T>`, `IncidentCreatedEvent`, `AnalysisInput`, `AiAnalysisResult`.

### var (Java 10)

The compiler works out the type of a **local variable**: `var titles = new ArrayList<String>();`

- Still **statically typed**: the type is fixed at compile time. It is not like JavaScript's `var`.
- Not allowed for fields, method parameters, return types, or without a value (`var x;`, `var x = null;`).

### Text blocks (Java 15)

Multi-line strings between `"""`. No `\n` or `+` needed, and common indentation is removed.
**PulseForge:** `IncidentPrompts.SYSTEM_PROMPT`, and `userPrompt()` uses a text block with `.formatted(...)`.

### Switch expressions (Java 14)

```java
int responseMinutes = switch (severity) {
    case CRITICAL -> 15;
    case HIGH -> 60;
    case MEDIUM, LOW -> 480;
};
```

- Returns a value, and `->` has **no fall-through**, so no `break`.
- With an enum it must cover **every** value. Add a new severity later and the code stops compiling, which is good: the compiler finds what you forgot.
- For several lines in one case, use `{ ... yield value; }`.

---

## A5.9 Ten stream questions to write by hand

Cover the code, write it yourself, then compare. Data for the employee questions:

```java
record Employee(String name, String dept, int salary) {}
```

**1. Squares of the even numbers**

```java
nums.stream().filter(n -> n % 2 == 0).map(n -> n * n).toList();
```

**2. Frequency of each character** (`LinkedHashMap` keeps the order of the word)

```java
Map<Character, Long> freq = word.chars()
        .mapToObj(c -> (char) c)
        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
```

**3. First non-repeating character** (uses `freq` from question 2)

```java
Optional<Character> first = freq.entrySet().stream()
        .filter(e -> e.getValue() == 1)
        .map(Map.Entry::getKey)
        .findFirst();
```

**4. Second highest salary** (`distinct` matters: 90, 90, 70 must give 70)

```java
Optional<Integer> second = employees.stream()
        .map(Employee::salary)
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst();
```

**5. Duplicates in a list** (`Set.add` returns `false` if the item is already there; not safe for parallel streams)

```java
Set<Integer> seen = new HashSet<>();
Set<Integer> duplicates = nums.stream().filter(n -> !seen.add(n)).collect(Collectors.toSet());
```

**6. Average salary per department**

```java
Map<String, Double> avg = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept, Collectors.averagingInt(Employee::salary)));
```

**7. Highest paid employee per department**

```java
Map<String, Optional<Employee>> top = employees.stream()
        .collect(Collectors.groupingBy(Employee::dept,
                Collectors.maxBy(Comparator.comparingInt(Employee::salary))));
```

**8. Keys of a map sorted by value, highest first**

```java
List<String> keys = map.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .map(Map.Entry::getKey)
        .toList();
```

**9. Group anagrams** (words with the same sorted letters share a key)

```java
Map<String, List<String>> groups = words.stream()
        .collect(Collectors.groupingBy(w -> {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            return new String(c);
        }));
```

**10. List to Map, and duplicate keys**

```java
Map<String, Integer> salaryByName = employees.stream()
        .collect(Collectors.toMap(Employee::name, Employee::salary));

// Two employees share a dept: without the third argument this throws IllegalStateException
Map<String, String> namesByDept = employees.stream()
        .collect(Collectors.toMap(Employee::dept, Employee::name, (a, b) -> a + "&" + b));
```

### Check yourself: A5

<details><summary>1. Can a functional interface have default methods?</summary>

Yes. The rule is exactly one **abstract** method. Default methods already have a body, so the lambda still has only one method to implement. Example: `Comparator` has `reversed()`.
</details>

<details><summary>2. Why does count++ on a local variable inside a lambda not compile?</summary>

A lambda captures a copy of a local variable, so the variable must be final or effectively final. Use `stream().count()`.
</details>

<details><summary>3. Rewrite mapper::toResponse as a lambda. Which functional interface is it?</summary>

`s -> mapper.toResponse(s)`. It is a `Function`: it takes one type and returns another.
</details>

<details><summary>4. orElse vs orElseGet?</summary>

`orElse` always evaluates its argument; `orElseGet` runs its lambda only when the Optional is empty.
</details>

<details><summary>5. Why can't a record be a JPA entity?</summary>

Hibernate needs a no-arg constructor and must set the fields later. A record's fields are final.
</details>

---

## A6.1 Thread vs Runnable vs Callable; start() vs run()

**What:** a thread is a separate path of execution inside one program. Threads of one program share the **heap**, but each has its own **stack**.

| | `extends Thread` | `Runnable` | `Callable<V>` |
| --- | --- | --- | --- |
| Method | `run()` | `run()` | `call()` |
| Returns a value | No | No | **Yes** |
| Can throw checked exceptions | No | No | **Yes** |
| Can extend another class | No | Yes | Yes |
| Run it with | `start()` | `new Thread(r).start()` or a pool | `ExecutorService.submit()` → `Future<V>` |

**Why Runnable over Thread:** Java allows only one parent class, and it separates the **task** from the **thread that runs it**, so a pool can run it.

**start() vs run():** `start()` creates a new thread, which then calls `run()`. Calling `run()` directly is a normal method call on the **current** thread. Calling `start()` twice throws `IllegalThreadStateException`.

---

## A6.2 Thread lifecycle states

| State | Meaning | How it gets there |
| --- | --- | --- |
| `NEW` | Created, not started | `new Thread(r)` |
| `RUNNABLE` | Running, or ready and waiting for the CPU | `start()` |
| `BLOCKED` | Waiting to **get a lock** | Another thread is inside the `synchronized` block |
| `WAITING` | Waiting for another thread, no time limit | `wait()`, `join()` |
| `TIMED_WAITING` | Waiting with a time limit | `sleep(1000)`, `wait(1000)` |
| `TERMINATED` | Finished | `run()` ended or threw an exception |

**Traps:** Java has no separate `RUNNING` state; `RUNNABLE` covers both. `BLOCKED` waits for a **lock**, `WAITING` waits for a **signal or for another thread to finish**. A finished thread can't be started again.

---

## A6.3 Race condition and synchronized

**What:** a race condition is when the result depends on the timing of threads that share data.
**Example:** `count++` is three steps: read, add 1, write. Two threads can both read 5 and both write 6, so one update is lost.

**Fix:** `synchronized` lets only one thread at a time hold an object's **intrinsic lock** (monitor).

```java
public synchronized void increment() { count++; }     // locks "this"

public void increment() {
    prepare();                                        // not locked: other threads can run this
    synchronized (lock) { count++; }                  // locks only the part that needs it
}
private final Object lock = new Object();
```

| | Synchronized method | Synchronized block |
| --- | --- | --- |
| Lock | `this` (or the `Class` object if the method is `static`) | Any object you choose |
| Covers | The whole method | Only the lines that need it |
| Prefer | Short methods | Usually: the lock is held for less time |

- It gives **atomicity** (one at a time) and **visibility** (the next thread sees the changes).
- It is **reentrant**: a thread that holds a lock can enter another block with the same lock.
- **Trap:** a `static synchronized` and an instance `synchronized` method use **different locks**, so they don't block each other.

**In PulseForge:** "check that an incident has no analysis, then save" is also a race, but between app instances. `synchronized` works only inside one JVM, so the real protection is the **unique constraint** in the database.

---

## A6.4 volatile vs synchronized

**What:** `volatile` makes sure every read sees the latest write. Without it, a thread may keep using an old value and never notice a change.

```java
private volatile boolean running = true;

public void stop() { running = false; }                // called by thread A
public void run()  { while (running) { doWork(); } }   // thread B sees the change and stops
```

| | `volatile` | `synchronized` |
| --- | --- | --- |
| Visibility | Yes | Yes |
| Atomicity of `count++` | **No** | Yes |
| Blocks other threads | No | Yes |
| Use for | A simple flag | Several steps that must happen together |

**Say it in the interview:** "`volatile` gives visibility only. It suits a stop flag, but `count++` still loses updates, because read-add-write is three steps."

**Follow-up:** double-checked locking in a singleton needs a `volatile` instance field; otherwise another thread can see a half-built object.

---

## A6.5 AtomicInteger and CAS

**What:** `AtomicInteger` is a counter that is thread-safe **without a lock**.
**How: CAS (compare-and-swap)**, one CPU instruction: "set it to 6 **only if** it is still 5". If another thread changed it, read again and retry.

```java
AtomicInteger count = new AtomicInteger();
count.incrementAndGet();             // like ++count
count.compareAndSet(5, 6);           // true only if the value was 5
```

| | `synchronized` | `AtomicInteger` |
| --- | --- | --- |
| Approach | Pessimistic: lock first | Optimistic: try, retry if changed |
| Blocks threads | Yes | No |
| Use for | Several variables or steps together | One counter or one value |

**Follow-ups:** with very many threads, retries add up, so `LongAdder` is faster for counters. **ABA problem:** a value goes A → B → A and CAS doesn't notice; `AtomicStampedReference` adds a version number. Same idea as `@Version` optimistic locking in JPA.

---

## A6.6 ExecutorService, thread pools, Future

**What:** a thread pool keeps some threads alive and gives them tasks from a queue.
**Why:** creating a thread is expensive (each has its own stack, often about 1 MB reserved), and unlimited threads can crash the app.

```java
ExecutorService pool = Executors.newFixedThreadPool(4);
try {
    Future<Integer> future = pool.submit(() -> 40 + 2);   // a Callable
    Integer result = future.get(2, TimeUnit.SECONDS);     // BLOCKS until done or timeout
} finally {
    pool.shutdown();
}
```

| Pool | Behaviour | Risk |
| --- | --- | --- |
| `newFixedThreadPool(n)` | n threads | Unlimited queue: memory can fill up |
| `newCachedThreadPool()` | Creates threads as needed | Unlimited threads |
| `newSingleThreadExecutor()` | One thread, tasks in order | Slow if tasks pile up |
| `newScheduledThreadPool(n)` | Delayed or repeated tasks | — |

**`shutdown()` vs `shutdownNow()`:** `shutdown()` takes no new tasks but finishes the queued ones. `shutdownNow()` interrupts running tasks and returns the ones that never started. Forget both and the app may never exit.

**ThreadPoolExecutor order (common question):** core threads fill up → tasks go to the **queue** → only when the queue is **full** are extra threads created, up to the maximum → then new tasks are **rejected** (`RejectedExecutionException`). For production, use this class with a **bounded queue**.

**Trap:** an exception inside `submit()` is hidden in the `Future`. You see it only when you call `get()`, wrapped in `ExecutionException`.

---

## A6.7 CompletableFuture

**What:** a `Future` you can chain. With a plain `Future` you must block with `get()`; here you say what happens next.

```java
CompletableFuture<String> user  = CompletableFuture.supplyAsync(() -> loadUser());
CompletableFuture<Integer> open = CompletableFuture.supplyAsync(() -> countOpen());

String text = user
        .thenCombine(open, (u, n) -> u + " has " + n + " incidents")
        .exceptionally(ex -> "unavailable")
        .join();
```

| Method | Use |
| --- | --- |
| `supplyAsync` / `runAsync` | Start a task with / without a result |
| `thenApply` | Change the result (like `map`) |
| `thenCompose` | The next step also returns a CompletableFuture (like `flatMap`) |
| `thenCombine` | Join the results of **two** independent tasks |
| `allOf` | Wait for many |
| `exceptionally`, `handle`, `whenComplete` | Deal with errors |
| `join` vs `get` | Both block; `join` throws unchecked `CompletionException`, `get` throws checked exceptions |

**Trap:** without your own executor, tasks run on the common ForkJoinPool. For blocking work, pass one: `supplyAsync(task, executor)`.

**PulseForge:** `IncidentEventPublisher` calls `kafkaTemplate.send(...).whenComplete((result, ex) -> ...)`. The thread doesn't wait for Kafka; the callback logs success or failure.

**Say it in the interview:** "Two independent 200 ms calls take about 200 ms together instead of 400 ms, because `thenCombine` lets them run at the same time."

---

## A6.8 Deadlock: 4 conditions and prevention

**What:** two or more threads wait for each other forever. Thread A holds lock 1 and wants lock 2; thread B holds lock 2 and wants lock 1.

All **four Coffman conditions** must be true at once:

| Condition | Meaning | How to break it |
| --- | --- | --- |
| Mutual exclusion | Only one thread can hold the lock | Share nothing, or use immutable data |
| Hold and wait | Holds one lock while waiting for another | Take all locks at once |
| No preemption | A lock can't be taken away | `tryLock` with a timeout, then release and retry |
| Circular wait | A waits for B, B waits for A | **Always take locks in the same order** (the usual fix) |

```java
// Transfer: always lock the smaller id first, whichever way the money moves
Account first  = from.id() < to.id() ? from : to;
Account second = from.id() < to.id() ? to : from;
synchronized (first) {
    synchronized (second) { move(from, to, amount); }
}
```

**How to find one:** take a thread dump with `jstack <pid>`; it prints "Found one Java-level deadlock".
**Databases too:** two transactions updating rows in opposite order can deadlock. MySQL notices, rolls one back, and you retry it.

**Weak spot:** name all 4 conditions, then say lock ordering.

---

## A6.9 wait() / notify() vs sleep()

| | `wait()` | `sleep()` |
| --- | --- | --- |
| Belongs to | `Object` | `Thread` (static) |
| Lock | **Releases** it | **Keeps** it |
| Must be inside `synchronized` | Yes, or `IllegalMonitorStateException` | No |
| Wakes up when | `notify()` / `notifyAll()`, or a timeout | The time is over |
| Use for | Threads working together | A pause |

```java
// Producer-consumer: the consumer side
synchronized (queue) {
    while (queue.isEmpty()) queue.wait();   // while, NOT if
    process(queue.remove());
    queue.notifyAll();
}
```

- **Why `while`, not `if`:** a thread can wake up with no signal (a **spurious wakeup**), or another thread may have taken the item first. Always check again.
- **Why are they in `Object`?** Because every object can be a lock, and you wait on the lock.
- `notify()` wakes one waiting thread; `notifyAll()` wakes all and is safer.
- **In real code** use a `BlockingQueue`: `put()` and `take()` do all of this for you.

---

## A6.10 ReentrantLock vs synchronized

**What:** `ReentrantLock` is a lock you take and release yourself, with more control.

```java
private final ReentrantLock lock = new ReentrantLock();

if (lock.tryLock(1, TimeUnit.SECONDS)) {
    try { update(); }
    finally { lock.unlock(); }          // ALWAYS in finally
} else {
    // could not get the lock: do something else
}
```

| | `synchronized` | `ReentrantLock` |
| --- | --- | --- |
| Release | Automatic, even on an exception | You must call `unlock()` in `finally` |
| Give up after a time | No | `tryLock(timeout)` |
| Can be interrupted while waiting | No | `lockInterruptibly()` |
| Fair order (longest waiting first) | No | `new ReentrantLock(true)`, slower |
| Several wait conditions | One per lock | `newCondition()` many times |

**Both are reentrant.** Default to `synchronized` because it is simpler and can't be left locked. Use `ReentrantLock` when you need a timeout, fairness or interruption. For many readers and few writers, look at `ReentrantReadWriteLock`.

---

## A6.11 Spring @Async

**What:** runs a method on another thread, so the caller doesn't wait.
**How:** `@EnableAsync` on a config class, `@Async` on a method. Spring wraps the bean in a **proxy**; the proxy hands the call to a thread pool.

```java
@Async
public CompletableFuture<Report> buildReport(Integer id) {
    return CompletableFuture.completedFuture(createReport(id));
}
```

**Rules and traps:**

1. **Self-call doesn't work:** `this.buildReport()` skips the proxy, so it runs on the same thread. Call it from another bean. Same reason as `@Transactional` and `@Cacheable`.
2. The method can't be `private`: the proxy can't override it.
3. Return `void` or a `CompletableFuture`. With `void`, the caller never sees the exception; handle it with an `AsyncUncaughtExceptionHandler`.
4. **Transactions and the logged-in user don't follow** to the new thread, because both are stored per thread (`ThreadLocal`).
5. Configure the pool. Spring Boot's default has 8 core threads and an unlimited queue.
6. If the app crashes, waiting tasks are **lost**.

**PulseForge:** measured while learning: about 3 s without `@EnableAsync`, about 85–200 ms with it. `@Async` is **not in the current code**; notifications go through Kafka.

**Say it in the interview:** "I tried `@Async` first, then used Kafka, because `@Async` tasks live in memory and are lost in a crash. Kafka stores the event, and I get retries and a dead-letter topic."

---

## A6.12 Are Spring singleton beans thread-safe?

**No, not automatically.** Spring creates **one** object and every request thread shares it. Spring does nothing to protect its fields.

**In practice they are safe when they are stateless.** Local variables live on each thread's own stack, so they are not shared.

```java
@Service
public class IncidentService {
    private final IncidentRepository repository;   // safe: never changes after construction
    private int requestCount;                      // UNSAFE: shared and changing (example, not real code)
}
```

**Fixes, best first:** keep no state → use `AtomicInteger` or `ConcurrentHashMap` → keep state in the database or Redis → use another scope (`request`, `prototype`).

**PulseForge:** services only have `private final` dependencies, so they are stateless. The logged-in user isn't in a field; it is in the `SecurityContextHolder`, which keeps it per thread.

### Check yourself: A6

<details><summary>1. Two threads run count++ 50,000 times each on a volatile int. Is the result 100,000?</summary>

Not guaranteed. `volatile` gives visibility, not atomicity, so updates are lost. Use `AtomicInteger` or `synchronized`.
</details>

<details><summary>2. A thread calls sleep() inside a synchronized block. Can another thread enter the block?</summary>

No. `sleep()` keeps the lock. `wait()` would release it.
</details>

<details><summary>3. A pool has core 2, max 4 and a queue of 10. How many threads run when 5 tasks arrive?</summary>

Two. The other three wait in the queue. Extra threads are created only when the queue is full.
</details>

<details><summary>4. Name the four deadlock conditions and the usual fix.</summary>

Mutual exclusion, hold and wait, no preemption, circular wait. Take locks in the same order everywhere.
</details>

<details><summary>5. Why did @Async not work when called from the same class?</summary>

A self-call uses `this`, not the Spring proxy, and the proxy is what moves the call to another thread.
</details>

---

## A7.1 JDK vs JRE vs JVM

| | What it is | Contains |
| --- | --- | --- |
| **JVM** | The engine that runs bytecode | Class loader, memory areas, interpreter, JIT compiler, garbage collector |
| **JRE** | What you need to **run** Java | JVM + standard libraries |
| **JDK** | What you need to **write** Java | JRE + tools: `javac`, `jar`, `jstack`, `jmap`, debugger |

**How code runs:** `Incident.java` → `javac` → `Incident.class` (**bytecode**) → the JVM interprets it → the **JIT** compiler turns code that runs often ("hot" code) into fast machine code.

**Why "write once, run anywhere":** bytecode is the same on every system. The **JVM** is different for each operating system. So Java is platform-independent, but the JVM is not.

**PulseForge:** the project targets Java 17. Building needs a JDK; running the finished jar needs only a Java runtime, so a Docker image can use the smaller one.

---

## A7.2 Heap vs stack

| | Stack | Heap |
| --- | --- | --- |
| Holds | Method calls, local variables, references | Objects, arrays, instance fields |
| Belongs to | One thread | All threads (shared) |
| Freed | When the method returns | By the garbage collector |
| Size | Small (`-Xss`) | Large (`-Xms` start, `-Xmx` maximum) |
| When full | `StackOverflowError` | `OutOfMemoryError` |
| Thread-safe | Yes, it isn't shared | No, needs coordination |

```java
void create() {
    int id = 7;                         // stack: the value
    Incident incident = new Incident(); // stack: the reference; heap: the object
}                                       // both locals are gone; the object can now be collected
```

**Traps:** a primitive that is a **field** lives on the **heap**, inside its object. The String pool is in the heap too (since Java 7). Static fields belong to the class and are kept on the heap in modern JVMs.

**Link to A2.3:** pass-by-value copies what is on the stack. For objects, that is the reference, so both copies point to the same heap object.

---

## A7.3 Heap generations and Metaspace

**Why generations:** most objects **die young** (a DTO lives for one request). So the JVM checks the new objects often and the old ones rarely.

| Area | What is in it |
| --- | --- |
| **Eden** (young) | Newly created objects |
| **Survivor S0 / S1** (young) | Objects that survived at least one young GC |
| **Old** | Objects that survived many GCs, for example Spring beans and caches |
| **Metaspace** (not heap) | Class information: methods, field names, annotations |

**Life of an object:** created in Eden → Eden fills up → **minor GC** → survivors move to a survivor space and their age goes up by 1 → after enough rounds (at most 15) they move to Old (**promotion**).

- **G1** keeps the same idea, but splits the heap into many equal **regions**, each acting as Eden, survivor or old.
- **Metaspace replaced PermGen in Java 8.** It uses native memory and grows by default, so set `-XX:MaxMetaspaceSize` to limit it.

---

## A7.4 Garbage collection

**What:** the JVM automatically frees objects that can't be reached any more.

**When can an object be collected?** When there is no path to it from a **GC root**: local variables of running threads, static fields, active threads, JNI references.

```java
Incident i = new Incident();
i = null;                       // no reference left: the object can be collected
```

**Circular references are fine:** if A and B point only to each other, no root reaches them, so both are collected. Java doesn't count references.

**Steps:** **mark** the reachable objects → **sweep** the rest → **compact** so free memory is in one piece.

| | Minor GC | Full GC |
| --- | --- | --- |
| Cleans | Young generation | The whole heap |
| Speed | Fast, frequent | Slow, should be rare |

| Collector | Good for |
| --- | --- |
| Serial | Small apps, one CPU |
| Parallel | Highest throughput, batch jobs |
| **G1** (default since Java 9 on server-class machines) | A balance: aims for a pause goal, 200 ms by default |
| ZGC | Very short pauses, very large heaps |

- **Stop-the-world:** the app's threads pause during parts of a GC. Modern collectors keep these pauses short.
- `System.gc()` is only a **request**; the JVM may ignore it. `finalize()` is deprecated; use try-with-resources.

**Can Java leak memory?** Yes: objects you no longer need but still reference. Examples: a static `Map` that only grows, a cache with no limit, a `ThreadLocal` not cleared in a thread pool.

**PulseForge:** the Redis cache has a TTL and lives outside the JVM, so it can't fill the heap the way a static `HashMap` could.

---

## A7.5 OutOfMemoryError vs StackOverflowError

Both are **`Error`s**, not exceptions (A3.1). Fix the cause; don't catch them.

| | `StackOverflowError` | `OutOfMemoryError` |
| --- | --- | --- |
| Which memory | One thread's stack | Usually the heap |
| Usual cause | Recursion with no or wrong base case | Too many live objects, or a leak |
| Affects | That thread | The whole app |
| Fix | Correct the base case, or use a loop | Find the leak, load less, then maybe raise `-Xmx` |

**OutOfMemoryError messages:** `Java heap space` · `Metaspace` · `GC overhead limit exceeded` (nearly all the time goes to GC) · `unable to create native thread` (too many threads).

**How to investigate:** run with `-XX:+HeapDumpOnOutOfMemoryError`, open the dump in Eclipse MAT, and see which objects hold the memory.

**PulseForge examples:**

- **StackOverflowError:** two entities that point at each other and are turned into JSON directly loop forever. Returning DTOs avoids it.
- **OutOfMemoryError:** `findAll()` on a huge table loads every row. `GET /api/incidents` uses `Pageable` so it loads one page. `getAllServices()` still uses `findAll()`: fine for a small table, but say you know the limit.

---

## A7.6 Class loading

**What:** the JVM loads a class the **first time it is needed**, not all at startup.

| Loader | Loads |
| --- | --- |
| **Bootstrap** | Core Java (`java.lang.String`). `String.class.getClassLoader()` returns `null` |
| **Platform** (called Extension before Java 9) | Other JDK modules, such as `java.sql` |
| **Application** | Your classes and your dependencies |

**Parent delegation:** a loader asks its **parent first** and loads the class itself only if the parent can't. **Why:** security, so nobody can replace `java.lang.String` with their own; and core classes are loaded only once.

**Steps:** **Load** (read the `.class` file) → **Link** (verify the bytecode, prepare static fields with default values, resolve references) → **Initialize** (run static blocks and set static values).

| Error | Meaning |
| --- | --- |
| `ClassNotFoundException` | **Checked exception.** You asked by name (`Class.forName`) and it isn't on the classpath |
| `NoClassDefFoundError` | **Error.** It was there at compile time but is missing at runtime |
| `NoSuchMethodError` | **Error.** The class was found, but in a **different version** without that method |

**PulseForge:** the dependency conflict was a `NoSuchMethodError`: two libraries needed different versions of the same jar. `./mvnw dependency:tree` shows where each version comes from.

---

## A7.7 Strong, soft, weak and phantom references

They tell the garbage collector how much you want to keep an object.

| Reference | Collected when | Used for |
| --- | --- | --- |
| **Strong** (`Incident i = ...`) | Never, while it is reachable | Normal code |
| **Soft** (`SoftReference`) | Memory is running low, before an `OutOfMemoryError` | Simple memory-sensitive caches |
| **Weak** (`WeakReference`) | The next GC that finds it | `WeakHashMap`: the entry goes when nobody else uses the key |
| **Phantom** (`PhantomReference`) | Already unreachable; `get()` always returns `null` | Cleanup work after collection |

**Say it in the interview:** "I haven't needed them directly. For caching I use Redis with a TTL, because soft references give no control over when entries disappear."

### Check yourself: A7

<details><summary>1. Is Java platform-independent? Is the JVM?</summary>

Java bytecode is. The JVM is not: each operating system has its own.
</details>

<details><summary>2. An object has an int field. Is that int on the stack or the heap?</summary>

On the heap, inside the object. Only local variables are on the stack.
</details>

<details><summary>3. Objects A and B reference each other and nothing else references them. Are they collected?</summary>

Yes. No GC root can reach them, and Java uses reachability, not reference counting.
</details>

<details><summary>4. Can Java have a memory leak with a garbage collector?</summary>

Yes. If something still references an object, it can't be collected, for example a static Map that only grows.
</details>

<details><summary>5. ClassNotFoundException vs NoClassDefFoundError?</summary>

The first is a checked exception from loading a class by name. The second is an Error: the class existed at compile time but is missing at runtime.
</details>

---

## B1.1 IoC and DI

- **IoC (Inversion of Control)** is the **principle**: Spring creates, connects and manages your objects, instead of your code using `new`.
- **DI (Dependency Injection)** is the **technique**: Spring passes a class the objects it needs, usually through the constructor.
- A **bean** is an object that Spring creates and manages. Beans live in the **ApplicationContext** (the IoC container).

```java
// Without DI: tightly coupled to one implementation
private final IncidentAnalyzer analyzer = new FakeIncidentAnalyzer();

// With DI (IncidentAnalysisService, shortened): Spring passes it in
public IncidentAnalysisService(IncidentAnalyzer analyzer) {
    this.analyzer = analyzer;
}
```

**Why:** loose coupling, easy tests (pass a mock), and the implementation changes with one property (`AI_PROVIDER`).

**What Spring does at startup:** scan for `@Component`, `@Service`, ... → record bean definitions → check conditions → create beans in dependency order → inject → keep them in the ApplicationContext.

| Problem at startup | Exception | Fix |
| --- | --- | --- |
| No bean of that type | `NoSuchBeanDefinitionException` | Add the annotation, or check the package and conditions |
| Two beans of that type | `NoUniqueBeanDefinitionException` | `@Primary` or `@Qualifier` |

**Trap:** an object you create with `new` is **not a bean**. It has no proxy, so `@Transactional`, `@Async` and `@Cacheable` do nothing on it.

**Weak spot:** say it in your own words, with the `IncidentAnalyzer` example.

---

## B1.2 Constructor vs setter vs field injection

| | Constructor | Setter | Field (`@Autowired`) |
| --- | --- | --- | --- |
| Can be `final` | Yes | No | No |
| Object without its dependency | Impossible: you must pass one | Possible | Possible: it is `null` if you use `new` |
| Unit test without Spring | `new Service(mock)` | Call the setter | Needs reflection or Mockito |
| Use for | Required dependencies | Optional ones | Avoid |

**Why constructor:** fields can be `final`; the object is never half-built; tests don't need Spring; a constructor with 9 parameters shows that the class does too much; circular dependencies fail at startup.

**Why field injection gives a `NullPointerException` in a test:** `@Autowired` works only when **Spring** creates the object. With `new IncidentService()`, nobody fills the field, so it stays `null` and fails on first use.

With only **one** constructor, `@Autowired` isn't needed.

**Weak spot:** the reason why the field is `null`.

---

## B1.3 @Component vs @Service vs @Repository vs @Controller

All four tell Spring to create a bean. `@Component` is the general one; the others are specialised versions with `@Component` inside.

| Annotation | Layer | Anything extra? | PulseForge |
| --- | --- | --- | --- |
| `@Component` | Any | No | `IncidentMapper`, `JwtAuthenticationFilter` |
| `@Service` | Business logic | No, it only shows the purpose | `IncidentService` |
| `@Repository` | Database | Translates database exceptions into Spring's `DataAccessException` family | See below |
| `@Controller` | Web | Spring MVC looks here for `@GetMapping` and similar | We use `@RestController` |

- **Why not `@Component` everywhere?** Layers are less clear, and `@WebMvcTest` loads controllers but not `@Service` or plain `@Component` beans.
- **`IncidentRepository` has no `@Repository`:** it extends `JpaRepository`, so Spring Data creates the implementation and adds exception translation.

**`@RestController` = `@Controller` + `@ResponseBody`.** What a method returns decides the result:

| Method returns | `@Controller` | `@RestController` |
| --- | --- | --- |
| `ResponseEntity<T>` | JSON | JSON |
| A DTO | **Not** JSON: Spring looks for an HTML page | JSON |
| `String` | Name of an HTML page | The text itself |

`ResponseEntity` works in both because it **is** the full response: status, headers and body.

**Weak spot:** thought `@Controller` always returns HTML.

---

## B1.4 @Bean vs @Component, @Configuration

Both create a bean. The difference is **who creates the object**.

| | `@Component` | `@Bean` |
| --- | --- | --- |
| Goes on | A class | A method, usually in a `@Configuration` class |
| Object created by | Spring, by calling the constructor | Your method; Spring keeps what it returns |
| Use for | Classes you wrote | Library classes, or objects that need setup |
| Default bean name | Class name: `incidentMapper` | Method name: `passwordEncoder` |

```java
@Bean
public PasswordEncoder passwordEncoder() {      // SecurityConfig: a Spring Security class, we can't annotate it
    return new BCryptPasswordEncoder();
}
```

**@Configuration protects singletons:** Spring wraps the class in a CGLIB **proxy**. When one `@Bean` method calls another, the proxy returns the existing bean instead of creating a new object.

If the class has `@Component` instead, there is no such proxy. Example: a `passwordEncoder()` bean, plus two other `@Bean` methods that call `passwordEncoder()` directly = **3 objects** (1 bean + 2 extra). With `@Configuration` it is 1.

**Cleaner:** take the bean as a method parameter, as `authenticationProvider(..., PasswordEncoder passwordEncoder)` does.

**Weak spot:** the 3-objects question was skipped; say "no CGLIB proxy".

---

## B1.5 Bean scopes

A scope says how many objects Spring creates and how long each one lives.

| Scope | How many objects | Use for |
| --- | --- | --- |
| `singleton` (default) | One per ApplicationContext | Stateless services, repositories, mappers |
| `prototype` | A new one each time the bean is requested | Objects that keep state |
| `request` | One per HTTP request | Data for one request |
| `session` | One per user session | Shopping cart (not useful in a stateless JWT API) |

- **Spring singleton vs Singleton pattern:** Spring's is one per **container**, per bean definition; the pattern is one per class loader.
- **Trap, prototype inside a singleton:** the singleton is injected once, so it keeps the **same** prototype object forever. Fix: inject `ObjectProvider<T>` and call `getObject()` each time.
- Singletons are not automatically thread-safe (A6.12).

---

## B1.6 Bean lifecycle

1. Spring calls the **constructor** (constructor injection happens here).
2. Setter and field injection.
3. **`@PostConstruct`** runs: everything is injected.
4. The **proxy** is created, if needed (`@Transactional`, `@Async`, `@Cacheable`).
5. The bean is ready and used.
6. At shutdown, **`@PreDestroy`** runs: close connections, stop threads.

- **Why not do setup in the constructor?** With field or setter injection, dependencies are still `null` there.
- **Trap:** `@Transactional` on a `@PostConstruct` method does nothing, because the proxy isn't in use yet. For database work at startup use a `CommandLineRunner`, as `AdminSeeder` does: it runs when the whole context is ready.
- **Trap:** Spring does **not** call `@PreDestroy` on prototype beans.

---

## B1.7 @Primary and @Qualifier

**Problem:** two beans of one type → `NoUniqueBeanDefinitionException`, and the app doesn't start.

| | `@Primary` | `@Qualifier("name")` |
| --- | --- | --- |
| Goes on | The bean | The place where it is injected |
| Meaning | "Use me by default" | "I want exactly this one" |
| If both are used | Loses | **Wins** |

```java
@Component @Primary
class EmailSender implements NotificationSender { }

@Component
class SmsSender implements NotificationSender { }

public AlertService(NotificationSender sender) { }                             // EmailSender
public OtpService(@Qualifier("smsSender") NotificationSender sender) { }       // SmsSender
```

- With neither, Spring tries to match the **parameter name** to a bean name (`smsSender`) before it fails.
- To get all of them, inject `List<NotificationSender>` or `Map<String, NotificationSender>` (bean name → bean).

**PulseForge** needs neither: `@ConditionalOnProperty` registers only **one** `IncidentAnalyzer`. Use a condition when only one should exist; use `@Primary` / `@Qualifier` when both must exist together.

---

## B1.8 Circular dependency

**What:** A needs B and B needs A. With constructor injection neither can be created first, so startup fails with `BeanCurrentlyInCreationException`.

Field and setter injection could get round it, because Spring can create the objects first and connect them later. Spring Boot **blocks that by default since 2.6**.

**Fixes, best first:**

1. **Move the shared code to a third class** that both use. A cycle usually means the responsibilities are mixed up.
2. **Use an event:** A publishes, B listens, so A doesn't know B. PulseForge: `IncidentService` publishes `IncidentCreatedEvent` and doesn't know the Kafka publisher.
3. `@Lazy` on one parameter: Spring injects a proxy and finds the real bean on first use. A workaround, not a fix.
4. `spring.main.allow-circular-references=true`: only for old code.

---

## B1.9 AOP proxies and the self-call problem

**AOP (Aspect-Oriented Programming)** keeps repeated code (transactions, caching, security, logging) out of your business methods.
**How:** Spring puts a **proxy** around the bean. Other beans get the proxy, not the real object.

```text
Controller → PROXY (begin transaction) → real method → PROXY (commit or roll back)
```

**These work through proxies:** `@Transactional`, `@Cacheable` / `@CacheEvict`, `@Async`, `@PreAuthorize`.

| Proxy type | How | When |
| --- | --- | --- |
| CGLIB | A generated **subclass** of your class | Default in Spring Boot |
| JDK dynamic proxy | Implements the same **interface** | Only for beans with an interface |

### Self-call problem

```java
@Service
public class ReportService {
    public void createAll() {
        createOne();              // this.createOne(): skips the proxy, so NO transaction
    }
    @Transactional
    public void createOne() { }
}
```

`this` is the real object, not the proxy, so the annotation does nothing. **There is no error**, which makes it hard to find.

**Fix:** move the method to another bean (best), or use `TransactionTemplate` for transactions.

**Also ignored:** `private` and `final` methods (a subclass can't override them), and objects created with `new`.

### AOP words

| Word | Meaning |
| --- | --- |
| Aspect | The class that holds the extra code |
| Advice | The code that runs: `@Before`, `@After`, `@Around` |
| Pointcut | The rule that says which methods it applies to |
| Join point | One method call where it can run |

---

## B2.1 Spring vs Spring Boot

**Spring** is the framework: IoC, DI, MVC, transactions, security. **Spring Boot** is built **on top of** Spring and removes most of the setup.

| | Spring | Spring Boot |
| --- | --- | --- |
| Configuration | You write it | Auto-configuration with sensible defaults |
| Dependencies | You choose each one and matching versions | Starters, with versions managed for you |
| Server | You deploy a WAR to an external Tomcat | Tomcat is inside the jar |
| Run | Build, deploy, start the server | `java -jar app.jar` |
| Production tools | Add your own | Actuator |

**Trap:** Spring Boot doesn't replace Spring. The beans, DI and MVC are still Spring.

---

## B2.2 @SpringBootApplication

It is three annotations in one:

| Annotation | What it does |
| --- | --- |
| `@SpringBootConfiguration` | A special `@Configuration`: the class can hold `@Bean` methods |
| `@EnableAutoConfiguration` | Configures beans from what is on the classpath |
| `@ComponentScan` | Finds your beans in **this package and the packages below it** |

**Trap:** a class outside the main class's package is not found, so you get `NoSuchBeanDefinitionException`. That is why `PulseforgeApplication` is in the top package, `com.aditya.pulseforge`.

---

## B2.3 Auto-configuration

**What:** Spring Boot creates beans for you, based on the **libraries on the classpath**, your **properties**, and the **beans you already defined**.

**How:**

1. `@EnableAutoConfiguration` reads a list of auto-configuration classes from the jars (`META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`).
2. Each class has **conditions**. Only the ones that match create beans.

| Condition | Applies when |
| --- | --- |
| `@ConditionalOnClass` | A class is on the classpath |
| `@ConditionalOnMissingBean` | **You** haven't defined that bean yourself |
| `@ConditionalOnProperty` | A property has a certain value |

**Your bean wins:** auto-configuration steps back when you define your own.

**PulseForge:**

- We never wrote a `KafkaTemplate` bean. Boot creates it, and `IncidentEventPublisher` injects it.
- We defined our own `SecurityFilterChain`, so Boot's default login setup is not used.
- We use the same idea: `@ConditionalOnProperty(name = "app.ai.provider", ...)` picks the analyzer.

**See what was applied and why:** start with `--debug` and read the conditions report. **Turn one off:** `@SpringBootApplication(exclude = ...)`.

---

## B2.4 Starters

**What:** one dependency that brings a tested group of libraries.

| Starter in PulseForge | Brings |
| --- | --- |
| `spring-boot-starter-webmvc` | Spring MVC, embedded Tomcat, JSON (Jackson) |
| `spring-boot-starter-data-jpa` | Spring Data JPA, Hibernate, HikariCP, transactions |
| `spring-boot-starter-security` | Spring Security |
| `spring-boot-starter-validation` | Bean Validation (Hibernate Validator) |

**Versions:** `spring-boot-starter-parent` manages versions that work together, so most dependencies need no `<version>`. Libraries it doesn't know, such as `jjwt`, need one.

**Starter vs auto-configuration:** the starter puts the **libraries** on the classpath; auto-configuration sees them and creates the **beans**.

---

## B2.5 Properties, profiles, @Value

**What:** settings live outside the code, so the same jar runs on a laptop, in tests and in production.

```properties
spring.datasource.password=${DB_PASSWORD}
app.admin.email=${ADMIN_EMAIL:}
app.ai.provider=${AI_PROVIDER:fake}
```

| Syntax | If the environment variable is missing |
| --- | --- |
| `${DB_PASSWORD}` | Startup fails: could not resolve placeholder |
| `${ADMIN_EMAIL:}` | Empty string |
| `${AI_PROVIDER:fake}` | `fake` |

**Read a value:** `@Value("${app.admin.email}") String adminEmail` in a constructor (`AdminSeeder`). For a group of related settings use `@ConfigurationProperties(prefix = "app.ai")`: type-safe and can be validated.

**Profiles:** `application-dev.properties` and `application-prod.properties` hold the differences. Turn one on with `spring.profiles.active=prod`. `@Profile("dev")` creates a bean only in that profile.

**Who wins (highest first):** command line → environment variables → `application-prod.properties` → `application.properties`.

**PulseForge:** no profiles yet. Tests use their own `src/test/resources/application.properties` with H2. Secrets come from environment variables, never from git.

---

## B2.6 Startup flow

What `SpringApplication.run(PulseforgeApplication.class, args)` does:

1. **Prepares the environment:** properties, environment variables, active profiles.
2. **Creates the ApplicationContext**, the container for beans.
3. **Finds the beans:** component scan + auto-configuration (bean definitions only).
4. **Creates the singletons** and injects dependencies; proxies are added here.
5. **Starts Tomcat** on port 8080.
6. **Runs `CommandLineRunner`s:** `AdminSeeder`.
7. **Ready:** `ApplicationReadyEvent`.

**Why it matters:** a missing bean or a wrong password fails at startup, not on the first request. Read the **last `Caused by:`** first, because it holds the real reason.

---

## B2.7 Embedded Tomcat

**What:** Tomcat is the web server that receives HTTP requests and passes them to Spring MVC. In Spring Boot it is a **library inside your jar**, not a separate program.

| | Old way (WAR) | Spring Boot (jar) |
| --- | --- | --- |
| Server | Installed separately | Inside the jar |
| Start | Copy the WAR to Tomcat | `java -jar app.jar` |
| Server version | May differ on each machine | Same everywhere |
| Docker | Needs a Tomcat image | Needs only Java |

**How it handles requests:** one **thread per request** from a pool, 200 threads at most by default (`server.tomcat.threads.max`). When all are busy, new requests wait.

**Why it matters:** a slow call holds its thread. That is why the PulseForge AI analysis runs in a Kafka consumer and not in the HTTP request. The same shared threads are why singleton beans must be stateless.

**Change it:** `server.port=9090`; exclude `spring-boot-starter-tomcat` and add Jetty to switch servers.

---

## B2.8 Actuator

**What:** ready-made endpoints that show how the running app is doing. Add `spring-boot-starter-actuator`.

| Endpoint | Shows |
| --- | --- |
| `/actuator/health` | Is the app up? Also checks the database, Redis and disk |
| `/actuator/metrics` | Memory, request counts, response times |
| `/actuator/loggers` | Read or change log levels without a restart |
| `/actuator/env`, `/actuator/beans` | Settings and beans |

- **By default only `health` is open over HTTP.** Open more with `management.endpoints.web.exposure.include=health,metrics`.
- **Security:** never expose everything (`*`) publicly. `env` and `heapdump` can leak secrets. Allow only `health` without login.
- **Who uses it:** Kubernetes and load balancers call `health`; Prometheus collects metrics and Grafana draws them.

**PulseForge does not have it yet.** Say "I would add it", not "I use it". Before adding it, note that `SecurityConfig` ends with `anyRequest().permitAll()`, so `/actuator/**` would be open without login: permit only `/actuator/health` and protect the rest.

---

## B3.1 REST principles, HTTP methods, idempotency

**What:** REST is a style for designing APIs. URLs name **things** (resources) and the HTTP **method** says what to do.

- Good: `DELETE /api/incidents/7`. Bad: `POST /deleteIncident?id=7`.
- Use plural nouns, no verbs: `/api/incidents`, `/api/incidents/7/analysis`.
- **Stateless:** every request carries all it needs (for us, the JWT). The server keeps no session, so any instance can answer.

| Method | Use | Safe (changes nothing) | Idempotent |
| --- | --- | --- | --- |
| `GET` | Read | Yes | Yes |
| `POST` | Create | No | **No** |
| `PUT` | Replace the whole resource | No | Yes |
| `PATCH` | Change some fields | No | Not guaranteed |
| `DELETE` | Remove | No | Yes |

**Idempotent:** sending the same request many times leaves the server in the **same state** as sending it once.

**DELETE trap:** the first call returns 204 and the second 404, but it is still idempotent. The rule is about the server's **state** (the incident is gone), not the response.

**Why it matters:** if the network fails, the client can safely retry a `PUT` or `DELETE`. Retrying a `POST` can create two incidents. Fix: the client sends a unique **idempotency key** and the server ignores repeats.

---

## B3.2 Status codes

**First digit:** 2xx = success, 4xx = the **client** made a mistake, 5xx = the **server** failed.

| Code | Meaning | PulseForge |
| --- | --- | --- |
| 200 OK | Success with a body | `GET`, `PUT`, login |
| 201 Created | Something was created | `POST /api/incidents`, register |
| 204 No Content | Success, no body | `DELETE /api/incidents/{id}` |
| 400 Bad Request | Invalid input | Bean Validation fails |
| 401 Unauthorized | **Who are you?** No token, or a bad one | `HttpStatusEntryPoint` |
| 403 Forbidden | **I know you, but not allowed** | A VIEWER sends a `DELETE` |
| 404 Not Found | Doesn't exist | `ResourceNotFoundException` |
| 409 Conflict | Clashes with existing data | Deleting a service that still has incidents |
| 500 Internal Server Error | Bug or unhandled exception | Unexpected errors |

**Trap:** don't return 200 with `"error": "..."` in the body. Clients and monitoring look at the code.

---

## B3.3 @PathVariable, @RequestParam, @RequestBody

They say **where in the request** a value comes from.

| Annotation | Reads from | Example | Use for |
| --- | --- | --- | --- |
| `@PathVariable` | The path | `/api/incidents/7` | **Which** resource |
| `@RequestParam` | After the `?` | `/api/incidents?severity=HIGH` | Filters, sorting, paging |
| `@RequestBody` | The JSON body | `{"title": "..."}` | Data to create or update |
| `@RequestHeader` | A header | `Authorization: Bearer ...` | Tokens, metadata |

```java
@PutMapping("/{id}")
public ResponseEntity<IncidentResponse> updateIncident(
        @PathVariable Integer id,
        @Valid @RequestBody IncidentRequest request) { ... }
```

- `@RequestParam` is **required** by default: a missing one gives 400. Use `required = false` or `defaultValue = "10"`. `getAllIncidents` uses `required = false` for every filter.
- **How JSON becomes an object:** an `HttpMessageConverter` using Jackson reads the body into the DTO. Broken JSON gives 400.
- A value of the wrong type (`/api/incidents/abc` for an `Integer`) gives 400.
- `@RequestBody` can be used only once per method, because there is one body.
- **Security:** never put passwords or tokens in the URL. URLs are saved in logs and browser history.

---

## B3.4 ResponseEntity

**What:** the full HTTP response: **status + headers + body**. If you return only a DTO, the status is always 200 (unless `@ResponseStatus` changes it).

```java
return ResponseEntity.ok(dto);                    // 200 + body
return ResponseEntity.status(201).body(dto);      // 201 + body
return ResponseEntity.noContent().build();        // 204, no body
return ResponseEntity.notFound().build();         // 404, no body
```

- `body(...)` finishes a response that has a body; `build()` finishes one without.
- `ResponseEntity<Void>` tells the reader there is no body (`deleteIncident`).
- **Better 201:** `ResponseEntity.created(uri).body(dto)` also sends a `Location` header with the new resource's URL. PulseForge doesn't do this yet.

---

## B3.5 DispatcherServlet request flow

**What:** the `DispatcherServlet` is the **front controller**: every request that Spring MVC handles goes through this one servlet, which finds the right method and calls it.

`POST /api/incidents`, step by step:

1. **Tomcat** receives the request and gives it a thread.
2. **Filters** run, including `JwtAuthenticationFilter`. No valid token → 401, and the controller is never reached.
3. **DispatcherServlet** asks the **HandlerMapping**: "which method handles `POST /api/incidents`?"
4. The **HandlerAdapter** prepares the arguments: JSON → `IncidentRequest` (Jackson), then `@Valid` checks it.
5. The controller method runs (`@PreAuthorize` is checked by its proxy first) → service → repository.
6. The returned object becomes JSON, and the response goes back through the filters.

**If something throws:** the DispatcherServlet looks for an `@ExceptionHandler`, here in `GlobalExceptionHandler`.

**Trap:** an exception thrown inside a **filter** does not reach `@RestControllerAdvice`, because the request hasn't got to the DispatcherServlet yet.

**Trap:** step 4 is before step 5, so a VIEWER who sends invalid JSON data gets 400, not 403.

---

## B3.6 Bean Validation

**What:** rules on the DTO fields, checked **before** your controller method runs.

```java
@NotBlank(message = "Incident title is required")
@Size(max = 200, message = "Incident title must not exceed 200 characters")
private String title;

@NotNull(message = "Severity is required")
private IncidentSeverity severity;
```

| Annotation | `null` | `""` | `"   "` | Use for |
| --- | --- | --- | --- | --- |
| `@NotNull` | Rejects | Allows | Allows | Any type |
| `@NotEmpty` | Rejects | Rejects | Allows | Strings, collections |
| `@NotBlank` | Rejects | Rejects | Rejects | Strings only |

**What happens on failure:** `@Valid` finds an error → `MethodArgumentNotValidException` → `GlobalExceptionHandler` → **400** with a map of field → message.

- **Forget `@Valid` on the parameter and nothing is checked**, with no error.
- For a nested object, put `@Valid` on that field too.
- `@Size` and `@Email` allow `null`; add `@NotNull` or `@NotBlank` if the field is required.
- Keep the database constraints too (`NOT NULL`, `UNIQUE`): validation gives good messages, the database is the last line of defence.

---

## B3.7 @RestControllerAdvice and @ExceptionHandler

**What:** one class that turns exceptions into error responses for **all** controllers. No try-catch in each controller, and every error has the same JSON shape (`ErrorResponse`).

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) { ... }   // 404
}
```

| PulseForge handles | Status |
| --- | --- |
| `ResourceNotFoundException` | 404 |
| `MethodArgumentNotValidException` | 400 + a message per field |
| `DataIntegrityViolationException` | 409 (raw database message is only logged) |
| `ResponseStatusException` | The status inside it (401, 409) |

- **Most specific handler wins:** a handler for `ResourceNotFoundException` beats one for `RuntimeException`.
- `@RestControllerAdvice` = `@ControllerAdvice` + `@ResponseBody`.
- Exceptions thrown in a **filter** are not caught here (B3.5).
- Never send stack traces or SQL messages to the client: they leak table names and internals.

**Gap in PulseForge:** no handler for other exceptions, so an unexpected bug returns Spring Boot's default 500 JSON, in a different shape.

**Trap when adding `@ExceptionHandler(Exception.class)`:** it also catches the `AccessDeniedException` from `@PreAuthorize`, so a 403 would become a 500. Add a separate handler for `AccessDeniedException` that returns 403.

---

## B3.8 DTO vs entity

**What:** an **entity** matches a database table. A **DTO** (Data Transfer Object) matches what the API receives or returns.

**Why never return entities:**

1. **Security:** `User` has a `password` hash. The DTO simply doesn't have that field.
2. **Input safety:** if a client could send a whole `User`, they could add `"role": "ADMIN"` (**mass assignment**). `RegisterRequest` has no role field.
3. **Endless JSON:** two entities that point at each other loop until a `StackOverflowError`.
4. **Lazy loading:** turning a lazy field into JSON after the session is closed throws `LazyInitializationException`.
5. **Freedom to change:** rename a column without breaking the clients.

**Where to convert:** in a mapper. PulseForge has hand-written `IncidentMapper` and `MonitoredServiceMapper`. MapStruct generates the same code at compile time.

**Downside:** more classes and mapping code. Worth it for anything public.

---

## B3.9 Pagination, sorting and Specifications

### Pagination

**What:** return one page of rows, not the whole table. **Why:** 1,000,000 rows would fill the memory and be slow.

`GET /api/incidents?page=0&size=10&sort=createdAt,desc` → Spring fills a `Pageable` → SQL `ORDER BY created_at DESC LIMIT 10 OFFSET 0`.

- Pages start at **0**, not 1.
- `@PageableDefault(size = 10, sort = "createdAt", direction = DESC)` is used when the client sends nothing.

| | `Page` | `Slice` |
| --- | --- | --- |
| Knows the total | Yes | No, only "is there a next page?" |
| Extra `COUNT` query | Yes | No |
| Use for | Page numbers | Infinite scroll |

**Deep pages are slow:** `OFFSET 100000` still reads and throws away 100,000 rows. Fix: **keyset pagination**, `WHERE id < lastSeenId ORDER BY id DESC LIMIT 10`.

**PulseForge:** returns `PageResponse<T>`, not Spring's `Page`, so the JSON stays stable if Spring changes its class.

### Specifications

**What:** small filter conditions in Java that can be combined into one query.
**Why:** 4 optional filters have 16 combinations. Without this you would need many `findBySeverityAndStatus...` methods.

```java
Specification.where(IncidentSpecification.hasSeverity(severity))
        .and(IncidentSpecification.hasStatus(status))
        .and(IncidentSpecification.hasEnvironment(environment))
        .and(IncidentSpecification.hasServiceId(serviceId));
```

- A filter the client didn't send returns `null`, which means "no condition".
- The repository must extend `JpaSpecificationExecutor<Incident>`.
- Values are sent as parameters, so it is safe from SQL injection.

---

## B3.10 Filter vs interceptor

Both run code around a request. The difference is **where**.

```text
Tomcat → FILTER → DispatcherServlet → INTERCEPTOR → Controller
```

| | Filter | Interceptor |
| --- | --- | --- |
| Belongs to | Servlet container (Tomcat) | Spring MVC |
| Runs | Before the DispatcherServlet | After it, before the controller |
| Knows which controller method will run | No | **Yes** (`handler`) |
| Applies to | Every request | Only requests Spring MVC handles |
| Methods | `doFilter` | `preHandle`, `postHandle`, `afterCompletion` |
| Use for | Security, CORS, compression | Logging or timing per controller method, locale |

**PulseForge:** `JwtAuthenticationFilter` is a filter, because Spring Security itself is a chain of filters and must decide **before** the controller is reached. It extends `OncePerRequestFilter` so it runs once per request. There is no interceptor.

**Trap:** a filter must call `filterChain.doFilter(request, response)`, or the request stops there and never reaches the controller.

---

## B3.11 API versioning

**What:** running an old and a new version of an API at the same time, so a **breaking change** doesn't break existing clients.

| Style | Example | Notes |
| --- | --- | --- |
| **URL path** (most common) | `/api/v1/incidents` | Clear, easy to test and cache |
| Request parameter | `/api/incidents?version=1` | Simple, easy to forget |
| Header | `X-API-Version: 1` | Clean URL, harder to test in a browser |
| Media type | `Accept: application/vnd.pulseforge.v1+json` | Closest to REST theory, most complex |

- **Breaking:** removing or renaming a field, changing its type, making an optional input required.
- **Not breaking:** adding a new response field, a new endpoint or an optional parameter. No new version needed.
- Announce an end date for the old version, then remove it.
- Spring Framework 7 (Spring Boot 4) has built-in support: `@GetMapping(version = "1")`.

**PulseForge has no versioning yet:** paths are `/api/incidents`. Say "I would use `/api/v1` because it is the clearest for clients".

---

## B4.1 JPA vs Hibernate vs Spring Data JPA

| | What it is | Example |
| --- | --- | --- |
| **JPA** (Jakarta Persistence) | A **specification**: interfaces and annotations, no working code | `@Entity`, `@Id`, `EntityManager` |
| **Hibernate** | An **implementation** of JPA: it creates and runs the SQL | `Session`, dirty checking |
| **Spring Data JPA** | A **layer on top**: writes repositories for you | `JpaRepository`, `findByEmail` |

```text
IncidentRepository → Spring Data JPA → JPA (EntityManager) → Hibernate → JDBC → MySQL
```

**Think of it as:** JPA is the interface, Hibernate is the class that implements it, Spring Data JPA saves you from writing the calls.

**ORM (Object-Relational Mapping):** class ↔ table, object ↔ row, field ↔ column.

**Why use JPA annotations and not Hibernate's own?** The code isn't tied to one implementation (EclipseLink is another).

**Trap:** Spring Data JPA does **not** replace Hibernate. It still needs a JPA implementation underneath.

---

## B4.2 Entity lifecycle

**Persistence context:** Hibernate's working memory for one transaction. It holds the entities being tracked. It is also the **first-level cache**: loading the same id twice in one transaction runs one query.

| State | Meaning | Example |
| --- | --- | --- |
| **Transient** | New object, Hibernate doesn't know it, no row | `new Incident()` |
| **Managed** | Tracked: changes are saved automatically | After `save()` of a new entity, or `findById()` inside a transaction |
| **Detached** | Has a row, but is no longer tracked | After the transaction ends |
| **Removed** | Will be deleted at commit | After `delete()` |

```text
new → TRANSIENT → save → MANAGED → transaction ends → DETACHED → save (merge) → MANAGED copy
                            └→ delete → REMOVED
```

**Trap:** changing a **detached** entity does nothing to the database until you save it.

---

## B4.3 Dirty checking, save() vs saveAndFlush()

**Dirty checking:** when an entity is loaded, Hibernate keeps a snapshot of its values. Before commit it compares, and writes an `UPDATE` for the entities that changed. No `save()` needed.

**PulseForge has both cases:**

| Method | `@Transactional`? | Is `save()` needed? |
| --- | --- | --- |
| `IncidentService.updateIncident()` | Yes | No: the entity stays **managed**, dirty checking would do it. `save()` is harmless |
| `MonitoredServiceService.updateService()` | No | **Yes**: the entity is **detached** after `findById()`, so without `save()` the change is lost |

**Flush** = send the waiting SQL to the database. **Commit** = make it permanent. After a flush you can still roll back.

| | `save()` | `saveAndFlush()` |
| --- | --- | --- |
| SQL is sent | Later: at commit, or before a query that needs it | Now |
| Use for | Almost always | When you need a constraint error now, or run native SQL next |

- **Exception:** with `GenerationType.IDENTITY` (PulseForge), `save()` of a **new** entity runs the `INSERT` at once, because MySQL creates the id.
- `save()` calls `persist` for a new entity and `merge` for an existing one. `merge` returns the managed copy, so use the **returned** object.

---

## B4.4 Relationships, owning side, mappedBy

| Annotation | Meaning | Example |
| --- | --- | --- |
| `@ManyToOne` | Many of these belong to one | Many incidents → one service |
| `@OneToMany` | One has many | One service → many incidents |
| `@OneToOne` | One to one | One incident → one analysis |
| `@ManyToMany` | Many on both sides, uses a join table | Students ↔ courses |

```java
// Incident: the OWNING side, because its table has the foreign key
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "service_id")
private MonitoredService service;
```

**Owning side** = the side whose field controls the **foreign key** column. In one-to-many it is the "many" side.

**mappedBy** goes on the **other** (inverse) side and names the owning field. Example, not in PulseForge:

```java
@OneToMany(mappedBy = "service")
private List<Incident> incidents = new ArrayList<>();
```

- **Trap:** Hibernate writes the foreign key only from the owning side. `service.getIncidents().add(incident)` alone saves nothing in `service_id`; you must call `incident.setService(service)`.
- **Without `mappedBy`** Hibernate treats them as two separate relationships and creates an extra join table.
- **Cascade** (`CascadeType.ALL`): what you do to the parent is also done to the children. `orphanRemoval = true`: a child removed from the list is deleted.

**PulseForge is unidirectional:** `Incident` knows its service, but the service has no list. Simpler, no endless JSON, and no risk of loading thousands of incidents. To get them, query with paging: `GET /api/incidents?serviceId=3`.

---

## B4.5 Lazy vs eager, LazyInitializationException

| | Lazy | Eager |
| --- | --- | --- |
| Loads the related entity | Only when you use it | Always, right away |
| Default for | `@OneToMany`, `@ManyToMany` | `@ManyToOne`, `@OneToOne` |

**Memory line:** ends in "ToMany" → lazy. Ends in "ToOne" → eager.

**How lazy works:** Hibernate puts a **proxy** in the field. The first call, such as `incident.getService().getName()`, runs the SQL.

**Best practice:** make everything `LAZY` and load what you need per query. Eager can't be switched off later.

**LazyInitializationException:** you use a lazy field after the session is closed, so the proxy can't run its SQL.

| Fix | |
| --- | --- |
| Load it in the same query: `@EntityGraph` or `JOIN FETCH` | Best |
| Convert to a DTO inside the `@Transactional` method | Good: `getIncidentById` does this |
| Change to `EAGER` or turn on `open-in-view` | Avoid: hides the problem and costs queries |

**PulseForge:** `analyzeIncident()` is not `@Transactional`, so a lazy `service` would fail there. It uses `findWithServiceById()`, which has `@EntityGraph(attributePaths = "service")`.

---

## B4.6 N+1 problem

**What:** 1 query loads a list, then **one more query for each item** to load its related entity.

`GET /api/incidents` with 10 incidents from 10 different services, without a fix:

```text
SELECT * FROM incidents LIMIT 10;                    -- 1
SELECT * FROM monitored_services WHERE id = 1;       -- +1 for each service
SELECT * FROM monitored_services WHERE id = 2;       -- ... 10 more = 11 queries
```

**Why it happens:** `service` is lazy, and the mapper calls `incident.getService().getName()` for every incident. (Incidents that share a service reuse it from the persistence context.)

**How to notice it:** turn on `spring.jpa.show-sql=true` and look for the same `SELECT` repeated.

| Fix | Example |
| --- | --- |
| `@EntityGraph` (PulseForge) | `@EntityGraph(attributePaths = "service")` on `findAll(spec, pageable)` |
| `JOIN FETCH` | `@Query("SELECT i FROM Incident i JOIN FETCH i.service")` |
| Batch loading | `@BatchSize(size = 20)` or `hibernate.default_batch_fetch_size`: loads 20 at a time with `IN (...)` |

- **Trap: `EAGER` does not fix it.** For JPQL and Specification queries, Hibernate still runs an extra query per service.
- **Trap:** `JOIN FETCH` of a **collection** together with paging makes Hibernate page in memory. Use batch loading for collections.

---

## B4.7 Derived queries, @Query, JPQL vs native SQL

| Way | Example | Use for |
| --- | --- | --- |
| **Derived query** | `findByEmail(String email)`, `existsByService_Id(...)` | Simple conditions: Spring reads the method name |
| **JPQL** with `@Query` | `SELECT i FROM Incident i WHERE i.severity = :severity` | Joins and longer conditions |
| **Native SQL** | `@Query(value = "SELECT * FROM incidents ...", nativeQuery = true)` | Database-specific features |
| **Specification** | `hasSeverity(...).and(...)` | Optional filters |

**JPQL vs SQL:** JPQL uses **class and field** names (`Incident`, `i.startedAt`); SQL uses **table and column** names (`incidents`, `started_at`). JPQL works with any database; native SQL may not.

- **SQL injection:** use parameters (`:severity`). Never join user text into a query string.
- For `UPDATE` / `DELETE` with `@Query`, add `@Modifying` and run it in a transaction. It skips the persistence context, so loaded entities can be out of date.
- A wrong field name in a derived query or in JPQL fails at **startup**; a mistake in native SQL normally fails when it runs.

**PulseForge** uses derived queries, `@EntityGraph` and Specifications. It has no `@Query` yet, so don't claim one.

---

## B4.8 ddl-auto and migrations

**What:** `spring.jpa.hibernate.ddl-auto` decides what Hibernate does to your **tables** at startup.

| Value | What it does | Use for |
| --- | --- | --- |
| `none` | Nothing | Production |
| `validate` | Checks that the tables match the entities; the app fails to start if not | Production |
| `update` | Adds missing tables and columns | Local development |
| `create` | Drops and creates the tables at startup: **data is lost** | Experiments |
| `create-drop` | Same, and drops them again at shutdown | Tests |

**Why not `update` in production?**

1. It never removes or renames. Rename a field and you get a **new empty column**; the old data stays in the old one.
2. There is no record of what changed, no review and no rollback.

**Use a migration tool instead:** Flyway or Liquibase. You write numbered SQL files, such as `V2__add_priority.sql`. Each runs once, in order, and is recorded in a history table. Then set `ddl-auto=validate`.

**PulseForge** uses `update` and has no Flyway. Say: "I use `update` locally; for production I would add Flyway and switch to `validate`."

---

## B4.9 Optimistic vs pessimistic locking

**Problem (lost update):** two people load incident 7 at the same time. Asha saves, then Ravi saves. Asha's change is silently overwritten.

| | Optimistic | Pessimistic |
| --- | --- | --- |
| Idea | Conflicts are rare: check when saving | Conflicts are likely: lock the row first |
| How | A `@Version` column | `@Lock(LockModeType.PESSIMISTIC_WRITE)` = `SELECT ... FOR UPDATE` |
| Others | Can work, but the later save fails | Must wait to change or lock that row |
| Risk | The user has to retry | Waiting, deadlocks |
| Use for | Most web apps, editing forms | Money, last seat, stock |

```java
@Version
private Integer version;
```

```sql
UPDATE incidents SET title = ?, version = 6 WHERE id = 7 AND version = 5
```

If someone else already saved, the version is no longer 5, so **0 rows** change and Spring throws `ObjectOptimisticLockingFailureException`. Return **409 Conflict**.

**Follow-up:** `@Version` alone protects transactions that overlap. If two users have the same form open for minutes, the client must also send back the version it read, and the service must compare it.

**PulseForge** has no `@Version` yet. Say "I would add it".

---

## B4.10 open-in-view

**What:** keeps the Hibernate session open for the **whole web request**, until the response is written. Spring Boot's default is `true`; PulseForge sets `false`.

| | `true` (default) | `false` (PulseForge) |
| --- | --- | --- |
| Session ends | After the response is written | When the transaction ends |
| Lazy field used in the controller | Works, runs hidden SQL | `LazyInitializationException` |
| Database connection | Can be held for the whole request | Released sooner |

**Why `false`:** queries stay in the service, N+1 problems show up early instead of hiding, and slow requests don't hold connections.

**What it asks of you:** convert to a DTO inside the `@Transactional` service method, or load what you need with `@EntityGraph`.

---

## B5.1 ACID

**Transaction:** several database steps treated as **one unit**. Example: move 500 from Asha to Ravi = take 500 from Asha + add 500 to Ravi.

| Letter | Meaning | In the example |
| --- | --- | --- |
| **A**tomicity | All steps happen, or none | If adding to Ravi fails, Asha gets the 500 back |
| **C**onsistency | The data follows the rules before and after | A rule such as "balance can't be negative" still holds |
| **I**solation | Transactions running together don't disturb each other | Nobody sees the money missing halfway |
| **D**urability | After commit, it survives a crash | The server restarts and the transfer is still there |

**Trap:** atomicity is about one transaction (all or nothing). Isolation is about **several** transactions at the same time.

---

## B5.2 @Transactional: how it works and where to put it

**How:** Spring wraps the bean in a **proxy** (B1.9).

```text
Controller → PROXY: begin → createIncident() → commit
                              └ RuntimeException → rollback, and the exception goes on to the caller
```

**Where:** on **service** methods. One service method is usually one business action, and it may call several repositories. In the controller it would be open too long; on each repository call it would be several separate transactions.

**When it does not work (no error, no warning):**

| Case | Why |
| --- | --- |
| Self-call: `this.save()` from the same class | Skips the proxy |
| `private` method | The proxy can't override it |
| Object made with `new` | Not a bean, so no proxy |

**Without it:** each repository call is its own short transaction. If the second one fails, the first stays saved.

**PulseForge:** `createIncident`, `updateIncident`, `deleteIncident`, `deleteService` and `register` are `@Transactional`; `getAllIncidents`, `getIncidentById` and `getAnalysis` use `readOnly = true`.

---

## B5.3 Propagation: REQUIRED, REQUIRES_NEW

**What:** decides what happens when a `@Transactional` method is called while a transaction is **already running**.

| | `REQUIRED` (default) | `REQUIRES_NEW` |
| --- | --- | --- |
| A transaction is running | Joins it | Pauses it and starts its own |
| None is running | Starts one | Starts one |
| The outer one rolls back later | Inner work is rolled back too | Inner work **stays saved** |
| Use for | Almost everything | An audit or error log that must survive a failure |

```java
@Transactional(propagation = Propagation.REQUIRES_NEW)
public void saveAuditLog(String message) { ... }
```

- **Trap:** the `REQUIRES_NEW` method must be in **another bean**. A self-call skips the proxy, so no new transaction starts.
- **Trap:** it needs a **second** database connection while the first one waits. Under load this can use up the pool.
- **Trap:** with `REQUIRED`, if the inner method throws a `RuntimeException` and the outer one catches it, the shared transaction is already marked for rollback. The commit fails with `UnexpectedRollbackException`.

**PulseForge** uses only the default, `REQUIRED`.

---

## B5.4 Rollback rules

| The method throws | Default result |
| --- | --- |
| Unchecked: `RuntimeException` or `Error` | **Rollback** |
| Checked: `IOException`, `Exception` | **Commit** |

```java
@Transactional(rollbackFor = Exception.class)   // roll back for checked ones too
```

**Why:** Spring treats a checked exception as an expected result that the caller can handle, and an unchecked one as a real failure.

**Trap:** catching the exception inside the method and not rethrowing it means the proxy never sees it, so the transaction **commits**.

**PulseForge:** `ResourceNotFoundException` and `AiAnalysisException` extend `RuntimeException`, so they trigger a rollback by default.

---

## Progress log

One topic is interview-ready (A1.4). Eight OOP topics are at Revised; section A1 (OOP) is complete. Section A2 (String & basics) done. Section A3 (Exceptions) done. Section A4 (Collections) done. Notes for all of A5, A6 and A7 are written, ready to revise; most of those topics are not quizzed yet, so written does not mean Revised.

| Topic | Status | Last checked | What to fix |
| --- | --- | --- | --- |
| B5.4 Rollback rules | Studied | — | Quiz to do |
| B5.3 Propagation | Not started | — | Notes written; quiz to do |
| B5.2 @Transactional proxy | Revised | 1 Jan | Say "a self-call skips the proxy" |
| B5.1 ACID | Revised | 1 Jan | Explain C, I and D in own words |
| B4.10 open-in-view | Revised | 1 Jan | Second reason: connections released sooner |
| B4.9 Locking | Revised | 1 Jan | PulseForge has no `@Version`: "I would add it" |
| B4.8 ddl-auto | Revised | 1 Jan | Add the alternative: Flyway + `validate` |
| B4.7 Queries | Implemented | 1 Jan | SQL injection fix is the **parameter**, not JPQL itself |
| B4.6 N+1 problem | Revised | 1 Jan | Say the cause; name `@EntityGraph` |
| B4.5 Lazy vs eager | Implemented | 1 Jan | Needs one correct cold answer: `@ManyToOne` default is **eager** |
| B4.4 Relationships, mappedBy | Revised | 29 Dec | Explain `mappedBy` in own words |
| B4.3 Dirty checking | Revised | 29 Dec | Correct after a hint; say "dirty checking" |
| B4.2 Entity lifecycle | Revised | 29 Dec | Know the persistence context and first-level cache |
| B4.1 JPA vs Hibernate | Revised | 29 Dec | Say it directly: Spring Data JPA uses Hibernate underneath |
| B3.11 API versioning | Revised | 29 Dec | Know what counts as a breaking change |
| B3.10 Filter vs interceptor | Revised | 29 Dec | Correct on the 2nd try; re-check cold |
| B3.9 Pagination, Specifications | Revised | 29 Dec | Why pages: speed and memory |
| B3.8 DTO vs entity | Revised | 29 Dec | Say "password hash" and mass assignment |
| B3.7 @RestControllerAdvice | Revised | 29 Dec | Fix for the broad handler: add one for `AccessDeniedException` |
| B3.6 Bean Validation | Revised | 28 Dec | Know what happens on failure, and without `@Valid` |
| B3.5 DispatcherServlet flow | Revised | 28 Dec | Say the full flow from memory |
| B3.4 ResponseEntity | Revised | 28 Dec | Returning only the DTO gives 200, not 201 |
| B3.3 Request annotations | Revised | 28 Dec | `@RequestParam` is required by default |
| B3.2 Status codes | Revised | 28 Dec | 401 vs 403 correct; 409 correct on 2nd try, add the why |
| B3.1 REST, idempotency | Revised | 28 Dec | Add the idempotency key for POST |
| B2.8 Actuator | Studied | 28 Dec | Don't claim it: not in PulseForge yet |
| B2.7 Embedded Tomcat | Revised | 28 Dec | Say "same version everywhere" |
| B2.6 Startup flow | Revised | 28 Dec | Say the full order from memory |
| B2.5 Properties, profiles | Revised | 28 Dec | Default after `:` now correct; profiles not asked yet |
| B2.4 Starters | Revised | 28 Dec | Starter = libraries; auto-configuration = beans |
| B2.3 Auto-configuration | Revised | 28 Dec | Use the word "conditions" |
| B2.2 @SpringBootApplication | Revised | 28 Dec | Say the result: startup fails with `NoSuchBeanDefinitionException` |
| B2.1 Spring vs Spring Boot | Revised | 28 Dec | Boot is built on Spring, doesn't replace it |
| B1.9 AOP proxies | Revised | 28 Dec | Add: `this` is the real object; no error; fix = another bean |
| B1.8 Circular dependency | Revised | 28 Dec | Why a third class beats `@Lazy`: it removes the cycle |
| B1.7 @Primary, @Qualifier | Revised | 28 Dec | Name the bean that is injected |
| B1.6 Bean lifecycle | Revised | 28 Dec | Own words; add the proxy reason |
| B1.5 Bean scopes | Revised | 28 Dec | Injected once; fix = `ObjectProvider` |
| B1.4 @Bean vs @Component | Revised | 27 Dec | `@Component` on a config class: no proxy, so extra objects |
| B1.3 Stereotype annotations | Revised | 27 Dec | `@Controller` + `ResponseEntity` is still JSON |
| B1.2 Injection types | Implemented | 27 Dec | Why the field is null: with `new`, Spring isn't involved |
| B1.1 IoC and DI | Revised | 27 Dec | Own words + `IncidentAnalyzer` example |
| A5.4 Intermediate vs terminal operations | Revised | 26 Dec | Say `IllegalStateException`; items flow one at a time |
| A5.2 Method references | Studied | 26 Dec | Name the 4 types |
| A5.1 Lambdas, functional interfaces | Studied | — | Quiz still to do |
| A4.11 Immutable collections | Revised | 26 Dec | Name UnsupportedOperationException; List.copyOf |
| A4.10 PriorityQueue, ArrayDeque | Revised | 26 Dec | Say min-heap / LIFO; Stack extends Vector (A1.7) |
| A4.8 Fail-fast vs fail-safe | Revised | 26 Dec | Re-check correct; say "iterator checks modCount on next()" |
| A4.7 LinkedHashMap, LRU cache | Revised | 26 Dec | Say why B is evicted; LRU ≠ LFU |
| A4.9 Comparable vs Comparator | Revised | 26 Dec | Took 3 tries; both are interfaces; name compareTo vs compare(a,b) |
| A4.6 TreeMap / TreeSet | Revised | 28 Dec | O(log n) with the why; add "balanced red-black tree" |
| A4.5 HashSet uses HashMap | Revised | 26 Dec | Re-check correct; say "hashCode -> bucket", not only the analogy |
| A4.2 ArrayList vs LinkedList | Revised | 25 Dec | Re-check correct; add cache locality + less memory |
| A4.1 Collections hierarchy | Revised | 25 Dec | Re-check correct |
| A3.5 throw vs throws, chaining | Revised | 25 Dec | Re-check correct; add "original error + stack trace lost" |
| A3.4 Custom exceptions | Revised | 26 Dec | Re-check correct; add stack trace / `Caused by`, and that the service catches it in one place |
| A3.3 finally after return / System.exit() | Revised | 25 Dec | Runs after return (value saved first); not after System.exit() |
| A3.2 try-catch-finally, try-with-resources | Revised | 25 Dec | Re-check from memory correct; add "less code" |
| A3.1 Checked vs unchecked | Revised | 25 Dec | Re-check OK, but reasons were pasted; say them from memory |
| A2.5 equals/hashCode contract | Revised | 25 Dec | State the two rules; skipped them twice |
| A2.4 Wrappers, Integer cache | Revised | 25 Dec | Explain the mechanism, not one word |
| A2.3 Pass-by-value | Revised | 25 Dec | First said pass-by-reference; swap() re-check correct. Lead with "always pass-by-value" |
| A2.2 String vs StringBuilder vs StringBuffer | Revised | 24 Dec | Explain the why, not one word |
| A2.1 String pool, == vs equals() | Revised | 24 Dec | `new String("x")` = up to 2 objects; `==` compares references, not type |
| A1.9 Immutable class | Revised | 24 Dec | Benefits from memory: thread-safe, HashMap keys, sharing |
| A1.8 SOLID principles | Revised | 24 Dec | Why `if/else` breaks Open/Closed, in own words |
| A1.7 Composition vs inheritance | Revised | 24 Dec | Say "true IS-A" for the filter; name the fragile base class problem |
| A1.6 static, final, this, super | Revised | 24 Dec | Second reason for `private final`; no-arg `super()` compile error |
| A1.5 Overriding rules | Revised | 15 Dec | Misspelled method without `@Override` compiles; say "method hiding" |
| A1.4 Overloading vs overriding | Interview-ready | 15 Dec | — |
| A1.2 Abstraction vs encapsulation | Revised | 15 Dec | Give an example for each |
| A1.1 4 pillars of OOP | Revised | 15 Dec | Say "dynamic method dispatch"; don't claim `resolve()` exists |
| A1.3 Interface vs abstract class | Revised | 14 Dec | Constructors/state; single vs multiple inheritance |
| A5.3 Streams | Studied | — | Fill-in correct 26 Dec; write one alone |
| A6 Multithreading | Studied | — | Notes written 26 Dec; not quizzed yet |
| A7 JVM & memory | Not started | — | Notes written 26 Dec; read, then quiz |
| A4.3 HashMap internals | Revised | 26 Dec | Steps correct; add `equals()`, linked list then tree after 8, resize at 0.75 |
| A4.4 ConcurrentHashMap | Studied | Late Nov | Not re-checked yet |
