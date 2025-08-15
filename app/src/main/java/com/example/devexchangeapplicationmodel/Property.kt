package com.example.devexchangeapplicationmodel

/**
 * A minimal Property object inspired by VisualWorks AspectAdaptor/ValueHolder.
 * Supports get/set and change listeners.
 */
class Property<T>(initial: T) {
    private val listeners = mutableListOf<(T) -> Unit>()
    private var _value: T = initial

    var value: T
        get() = _value
        set(v) {
            if (_value == v) return
            _value = v
            listeners.forEach { it(v) }
        }

    fun addOnChangeListener(listener: (T) -> Unit) {
        listeners.add(listener)
    }

    fun removeOnChangeListener(listener: (T) -> Unit) {
        listeners.remove(listener)
    }
}
