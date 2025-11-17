# Day 2: Data Types, Strings, and Wrappers - Quiz

Test your understanding of the Day 2 topics. Choose the best answer for each question.

---

**1. Which of the following is a reference type?**
a) `int`
b) `double`
c) `String`
d) `boolean`

**2. What is the output of the following code?**
```java
Integer a = 128;
Integer b = 128;
System.out.println(a == b);
```
a) `true`
b) `false`
c) Compilation Error
d) `128`

**3. What is the output of the following code?**
```java
Integer x = 100;
Integer y = 100;
System.out.println(x == y);
```
a) `true`
b) `false`
c) Compilation Error
d) `100`

**4. What happens when the following code is executed?**
```java
Integer num = null;
int n = num;
System.out.println(n);
```
a) It prints `0`.
b) It prints `null`.
c) It throws a `NullPointerException`.
d) It results in a compilation error.

**5. Which class is best suited for building a complex string in a single-threaded application?**
a) `String`
b) `StringBuffer`
c) `StringBuilder`
d) `StringIntern`

**6. Why is a `String` object in Java considered immutable?**
a) Its methods are `synchronized`.
b) It cannot be extended.
c) Its internal state cannot be changed after it is created.
d) It is stored on the stack.

**7. Which of the following is thread-safe?**
a) `StringBuilder`
b) `ArrayList`
c) `StringBuffer`
d) `HashMap`

**8. What is the primary reason for the existence of the String Pool?**
a) To improve thread safety.
b) To save memory by reusing common string literals.
c) To speed up string concatenation.
d) To allow strings to be mutable.

**9. When you pass an object to a method, what are you actually passing?**
a) A clone of the object.
b) The object itself.
c) A copy of the reference to the object.
d) The object's hash code.

**10. If you do not initialize an instance variable of type `int` and `String`, what will their default values be?**
a) `null` and `null`
b) `0` and `""`
c) It will not compile.
d) `0` and `null`

---
### Answers

1.  **c) `String`**. The others are primitive types.
2.  **b) `false`**. `128` is outside the default Integer cache range (-128 to 127), so two different `Integer` objects are created. `==` compares their memory addresses, which are different.
3.  **a) `true`**. `100` is within the Integer cache range, so `x` and `y` point to the exact same cached object.
4.  **c) It throws a `NullPointerException`**. The line `int n = num;` tries to unbox a `null` reference by calling `num.intValue()`, which causes an NPE.
5.  **c) `StringBuilder`**. It is mutable and not synchronized, making it the fastest option for single-threaded string manipulation.
6.  **c) Its internal state cannot be changed after it is created**. This is the definition of immutability.
7.  **c) `StringBuffer`**. Its methods are `synchronized`, making it safe for use across multiple threads.
8.  **b) To save memory by reusing common string literals**. Immutability makes this caching possible and safe.
9.  **c) A copy of the reference to the object**. This is the core of Java's "pass-by-value" mechanism for objects.
10. **d) `0` and `null`**. Primitives get numeric/boolean defaults, while reference types default to `null`.
