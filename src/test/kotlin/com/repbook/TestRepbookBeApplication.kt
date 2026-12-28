package com.repbook

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<RepbookBeApplication>().with(TestcontainersConfiguration::class).run(*args)
}
