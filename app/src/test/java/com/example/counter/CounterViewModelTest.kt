package com.example.counter

import org.junit.Assert.assertEquals
import org.junit.Test

class CounterViewModelTest {

    @Test
    fun initialState_isZero() {
        val viewModel = CounterViewModel()
        assertEquals(0, viewModel.count.value)
    }

    @Test
    fun increment_increasesCount() {
        val viewModel = CounterViewModel()
        viewModel.increment()
        assertEquals(1, viewModel.count.value)
    }

    @Test
    fun decrement_decreasesCount() {
        val viewModel = CounterViewModel()
        viewModel.decrement()
        assertEquals(-1, viewModel.count.value)
    }

    @Test
    fun multipleOperations_calculateCorrectly() {
        val viewModel = CounterViewModel()
        viewModel.increment()
        viewModel.increment()
        viewModel.decrement()
        viewModel.increment()
        assertEquals(2, viewModel.count.value)
    }
}
