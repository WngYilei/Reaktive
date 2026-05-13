package com.badoo.reaktive.utils

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.UnsafeNumber
import platform.posix.pthread_self

@OptIn(ExperimentalForeignApi::class, UnsafeNumber::class)
internal actual val currentThreadId: Long
    get() = pthread_self()?.rawValue?.toLong() ?: 0L

// No way to get thread name in K/N OHOS
internal actual val currentThreadName: String get() = "thread_$currentThreadId"
