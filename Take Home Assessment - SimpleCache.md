## Code Review

You are reviewing the following code submitted as part of a task to implement an item cache in a highly concurrent application. The anticipated load includes: thousands of reads per second, hundreds of writes per second, tens of concurrent threads.
Your objective is to identify and explain the issues in the implementation that must be addressed before deploying the code to production. Please provide a clear explanation of each issue and its potential impact on production behaviour.

```kotlin
import java.util.concurrent.ConcurrentHashMap

class SimpleCache<K, V> {
    private val cache = ConcurrentHashMap<K, CacheEntry<V>>()
    // TTL should be configurable and not hardcoded
    private val ttlMs = 60000 // 1 minute

    data class CacheEntry<V>(val value: V, val timestamp: Long)

    fun put(key: K, value: V) {
        // it is better to use System.nanoTime() instead of currentTimeMillis
        // because current time could be manually changed and TTL will be broken
        cache[key] = CacheEntry(value, System.currentTimeMillis())
    }

    fun get(key: K): V? {
        val entry = cache[key]
        if (entry != null) {
            if (System.currentTimeMillis() - entry.timestamp < ttlMs) {
                return entry.value
            }
            // expired items are never removed if no read operation for particular key
            // cache should have some eviction mechanism to avoid memory bloating
        }
        return null
    }
    
    fun size(): Int {
        // 1) this implementation will include number of expired entries which is not expected
        // 2) Frequent calls of this method may slow down entire cache because of ConcurrentHashMap implementation of counting a number of entries
        return cache.size
    }
}
```