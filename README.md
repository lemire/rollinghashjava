## Rolling hash functions in Java

License: [Apache 2.0](LICENSE)

## What is this?

This is a set of Java classes implementing various recursive n-gram hashing techniques, also called rolling hashing (https://en.wikipedia.org/wiki/Rolling_hash), including:

* Randomized Karp-Rabin (sometimes called Rabin-Karp)
* Hashing by Cyclic Polynomials (also known as Buzhash)


## Code sample

```java
import rollinghash.CyclicHash;

String s = "some string";
int n = 3; // hash all sequences of 3 characters
CyclicHash ch = new CyclicHash(n);
for (int k = 0; k < n; ++k) {
  ch.eat(s.charAt(k));
}
int rollinghash = ch.hashvalue; // the first or last 32-(n-1) bits are strongly universal
// do something with the hash value
for (int k = n; k < s.length(); ++k) {
  rollinghash = ch.update(s.charAt(k - n), s.charAt(k));
  // do something with the hash value
}
```

The hash functions are chosen at random when the library is loaded: do not store hash values or
compare them across runs.

## Building

You need JDK 17 or better. Maven is downloaded by the wrapper.

```shell
./mvnw verify   # compile, test, and build the jars in target/
./mvnw install  # install in your local Maven repository
```

Once installed, you can use the library from another Maven project:

```xml
<dependency>
  <groupId>me.lemire</groupId>
  <artifactId>rollinghash</artifactId>
  <version>1.0.0-SNAPSHOT</version>
</dependency>
```

The module name is `me.lemire.rollinghash`.

## Reference 

Daniel Lemire, Owen Kaser: Recursive n-gram hashing is pairwise independent, at best, Computer Speech & Language, Volume 24, Issue 4, October 2010, Pages 698-710 https://arxiv.org/abs/0705.4676
