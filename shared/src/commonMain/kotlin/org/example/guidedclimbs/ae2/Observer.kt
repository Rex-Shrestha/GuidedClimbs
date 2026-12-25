package org.example.guidedclimbs.ae2

// Observer pattern interfaces, from the Topic 11 notes.
fun interface Observer<T> {
    fun observe(data: T)
}

interface Observable<T> {
    val observers: MutableList<Observer<T>>

    fun addObserver(o: Observer<T>) {
        observers.add(o)
    }

    fun notifyAll(data: T) {
        observers.forEach { it.observe(data) }
    }
}
